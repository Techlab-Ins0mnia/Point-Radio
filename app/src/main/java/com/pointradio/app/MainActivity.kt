package com.pointradio.app

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.ComponentName
import android.content.Intent
import android.graphics.drawable.AnimationDrawable
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.OvershootInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.android.material.button.MaterialButton
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors

class MainActivity : AppCompatActivity() {

    companion object {
        private val STREAM_URLS = arrayOf(
            "https://radio.streamings.gr/proxy/radioepafi?mp=/stream",
            "https://radio.streamings.gr/proxy/radioepafi?mp=/stream2",
            "https://radio.streamings.gr/proxy/radioepafi?mp=/stream3"
        )
    }

    private lateinit var controllerFuture: ListenableFuture<MediaController>
    private var mediaController: MediaController? = null

    private lateinit var btnStream1: MaterialButton
    private lateinit var btnStream2: MaterialButton
    private lateinit var btnStream3: MaterialButton
    private lateinit var btnStop: MaterialButton
    private lateinit var statusContainer: LinearLayout
    private lateinit var statusText: TextView
    private lateinit var equalizerIcon: ImageView

    private var activeStreamIndex = -1
    private lateinit var streamButtons: Array<MaterialButton>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Edge-to-edge immersive mode
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(WindowInsetsCompat.Type.systemBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

        setContentView(R.layout.activity_main)

        // Initialize views
        btnStream1 = findViewById(R.id.btnStream1)
        btnStream2 = findViewById(R.id.btnStream2)
        btnStream3 = findViewById(R.id.btnStream3)
        btnStop = findViewById(R.id.btnStop)
        statusContainer = findViewById(R.id.statusContainer)
        statusText = findViewById(R.id.statusText)
        equalizerIcon = findViewById(R.id.equalizerIcon)

        streamButtons = arrayOf(btnStream1, btnStream2, btnStream3)

        // Set up button click listeners
        btnStream1.setOnClickListener { playStream(0) }
        btnStream2.setOnClickListener { playStream(1) }
        btnStream3.setOnClickListener { playStream(2) }
        btnStop.setOnClickListener { stopPlayback() }

        // Entrance animations
        animateEntrance()
    }

    override fun onStart() {
        super.onStart()
        initializeMediaController()
    }

    override fun onStop() {
        super.onStop()
        // Release the controller but keep the service running for background playback
        MediaController.releaseFuture(controllerFuture)
        mediaController = null
    }

    private fun initializeMediaController() {
        val sessionToken = SessionToken(this, ComponentName(this, RadioService::class.java))
        controllerFuture = MediaController.Builder(this, sessionToken).buildAsync()
        controllerFuture.addListener({
            mediaController = controllerFuture.get()
            setupPlayerListener()
            // Restore UI state if already playing
            mediaController?.let { controller ->
                if (controller.isPlaying) {
                    val currentUrl = controller.currentMediaItem?.localConfiguration?.uri?.toString()
                    activeStreamIndex = STREAM_URLS.indexOf(currentUrl)
                    updateButtonStates()
                    showPlayingStatus()
                }
            }
        }, MoreExecutors.directExecutor())
    }

    private fun setupPlayerListener() {
        mediaController?.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                runOnUiThread {
                    when (playbackState) {
                        Player.STATE_BUFFERING -> showBufferingStatus()
                        Player.STATE_READY -> {
                            if (mediaController?.isPlaying == true) {
                                showPlayingStatus()
                            }
                        }
                        Player.STATE_IDLE, Player.STATE_ENDED -> {
                            hideStatus()
                        }
                    }
                }
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                runOnUiThread {
                    if (isPlaying) {
                        showPlayingStatus()
                    }
                }
            }

            override fun onPlayerError(error: PlaybackException) {
                runOnUiThread {
                    statusContainer.visibility = View.VISIBLE
                    statusText.text = "⚠ Σφάλμα σύνδεσης"
                    statusText.setTextColor(getColor(R.color.btn_stream_3))
                    // Try to reconnect after a delay
                    statusText.postDelayed({
                        if (activeStreamIndex >= 0) {
                            playStream(activeStreamIndex)
                        }
                    }, 3000)
                }
            }
        })
    }

    private fun playStream(index: Int) {
        activeStreamIndex = index
        updateButtonStates()

        mediaController?.let { controller ->
            val mediaItem = MediaItem.fromUri(STREAM_URLS[index])
            controller.setMediaItem(mediaItem)
            controller.prepare()
            controller.play()
        }

        showBufferingStatus()

        // Button press animation
        val button = streamButtons[index]
        animateButtonPress(button)
    }

    private fun stopPlayback() {
        mediaController?.stop()
        activeStreamIndex = -1
        updateButtonStates()
        hideStatus()

        // Animate out
        val fadeOut = ObjectAnimator.ofFloat(btnStop, "alpha", 1f, 0f)
        fadeOut.duration = 200
        fadeOut.start()
        fadeOut.addListener(object : android.animation.AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: android.animation.Animator) {
                btnStop.visibility = View.GONE
                btnStop.alpha = 1f
            }
        })
    }

    private fun updateButtonStates() {
        for (i in streamButtons.indices) {
            val btn = streamButtons[i]
            if (i == activeStreamIndex) {
                btn.alpha = 1f
                btn.scaleX = 1.02f
                btn.scaleY = 1.02f
                btn.strokeWidth = 3
                btn.setStrokeColorResource(R.color.text_primary)
            } else {
                btn.alpha = if (activeStreamIndex >= 0) 0.6f else 1f
                btn.scaleX = 1f
                btn.scaleY = 1f
                btn.strokeWidth = 0
            }
        }
    }

    private fun showBufferingStatus() {
        statusContainer.visibility = View.VISIBLE
        statusText.text = getString(R.string.buffering)
        statusText.setTextColor(getColor(R.color.buffering_amber))
        btnStop.visibility = View.VISIBLE

        // Stop equalizer animation when buffering
        val drawable = equalizerIcon.drawable
        if (drawable is AnimationDrawable) {
            drawable.stop()
        }
    }

    private fun showPlayingStatus() {
        statusContainer.visibility = View.VISIBLE
        statusText.text = getString(R.string.now_playing)
        statusText.setTextColor(getColor(R.color.playing_green))
        btnStop.visibility = View.VISIBLE

        // Start equalizer animation
        val drawable = equalizerIcon.drawable
        if (drawable is AnimationDrawable) {
            drawable.start()
        }

        // Subtle pulse animation on status
        val pulse = ObjectAnimator.ofFloat(statusContainer, "alpha", 0.7f, 1f)
        pulse.duration = 800
        pulse.repeatCount = ObjectAnimator.INFINITE
        pulse.repeatMode = ObjectAnimator.REVERSE
        pulse.start()
    }

    private fun hideStatus() {
        statusContainer.visibility = View.GONE
        btnStop.visibility = View.GONE

        val drawable = equalizerIcon.drawable
        if (drawable is AnimationDrawable) {
            drawable.stop()
        }
    }

    private fun animateButtonPress(button: View) {
        val scaleDownX = ObjectAnimator.ofFloat(button, "scaleX", 1f, 0.95f)
        val scaleDownY = ObjectAnimator.ofFloat(button, "scaleY", 1f, 0.95f)
        val scaleUpX = ObjectAnimator.ofFloat(button, "scaleX", 0.95f, 1.02f)
        val scaleUpY = ObjectAnimator.ofFloat(button, "scaleY", 0.95f, 1.02f)

        scaleDownX.duration = 100
        scaleDownY.duration = 100
        scaleUpX.duration = 200
        scaleUpY.duration = 200
        scaleUpX.interpolator = OvershootInterpolator()
        scaleUpY.interpolator = OvershootInterpolator()

        val set = AnimatorSet()
        set.play(scaleDownX).with(scaleDownY)
        set.play(scaleUpX).with(scaleUpY).after(scaleDownX)
        set.start()
    }

    private fun animateEntrance() {
        val titleText = findViewById<TextView>(R.id.titleText)
        val subtitleText = findViewById<TextView>(R.id.subtitleText)
        val welcomeText = findViewById<TextView>(R.id.welcomeText)

        // Set initial states
        val views = listOf(titleText, subtitleText, welcomeText, btnStream1, btnStream2, btnStream3)
        views.forEach { view ->
            view.alpha = 0f
            view.translationY = 50f
        }

        // Staggered fade-in animations
        views.forEachIndexed { index, view ->
            val fadeIn = ObjectAnimator.ofFloat(view, "alpha", 0f, 1f)
            val slideUp = ObjectAnimator.ofFloat(view, "translationY", 50f, 0f)

            fadeIn.duration = 600
            slideUp.duration = 600
            slideUp.interpolator = AccelerateDecelerateInterpolator()

            val set = AnimatorSet()
            set.playTogether(fadeIn, slideUp)
            set.startDelay = (index * 120L) + 300L
            set.start()
        }
    }
}
