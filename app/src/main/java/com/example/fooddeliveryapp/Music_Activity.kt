package com.example.fooddeliveryapp

import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.SeekBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fooddeliveryapp.databinding.ActivityMusicBinding
import okhttp3.internal.http2.Http2Reader

class Music_Activity : AppCompatActivity() {
    private lateinit var binding: ActivityMusicBinding
    private lateinit var mediaPlayer: MediaPlayer
    var MusicTime=0
    val handler= Handler(Looper.getMainLooper())

    val runnable=object : Runnable{
        override fun run() {
            try {
                binding.seekBar.progress=mediaPlayer.currentPosition
                handler.postDelayed(this,50)

            }catch (e:java.lang.Exception){
                e.printStackTrace()
            }
        }

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMusicBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        mediaPlayer= MediaPlayer.create(this@Music_Activity,R.raw.ride_it)
        mediaPlayer.setVolume(1F,1F)
       MusicTime= mediaPlayer.duration
        mediaPlayer.isLooping=true
       binding.start.setOnClickListener {
         if(::mediaPlayer.isInitialized && ! mediaPlayer.isPlaying){
             mediaPlayer.start()
         }
       }
        binding.pause.setOnClickListener {
            if (::mediaPlayer.isInitialized && mediaPlayer.isPlaying) {
                mediaPlayer.pause()
            }

        }
        binding.stops.setOnClickListener {
            mediaPlayer.stop()
            mediaPlayer.release()
            mediaPlayer= MediaPlayer.create(this@Music_Activity,R.raw.ride_it)
            MusicTime = mediaPlayer.duration
            binding.seekBar.max = MusicTime
        }
        binding.seekBar.max=MusicTime
        binding.seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(p0: SeekBar?, p1: Int, p2: Boolean) {
                if(p2){
                    mediaPlayer.seekTo(p1)
                }
            }

            override fun onStartTrackingTouch(p0: SeekBar?) {

            }

            override fun onStopTrackingTouch(p0: SeekBar?) {

            }
        })


        handler.post (runnable)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)

        if (::mediaPlayer.isInitialized) {
            mediaPlayer.release()
        }
    }

}