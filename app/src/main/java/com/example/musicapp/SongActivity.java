package com.example.musicapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SongActivity extends AppCompatActivity {

    MediaPlayer mediaPlayer;
    int[] songs;
    String[] songNames;
    int currentPosition;

    TextView tvSongName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_song);

        tvSongName = findViewById(R.id.tvSongName);
        Button btnStop = findViewById(R.id.btnStop);
        Button btnResume = findViewById(R.id.btnResume);
        Button btnNext = findViewById(R.id.btnNext);

        songs = getIntent().getIntArrayExtra("songsArray");
        songNames = getIntent().getStringArrayExtra("songNames");
        currentPosition = getIntent().getIntExtra("position", 0);

        playSong();

        btnStop.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });

        btnResume.setOnClickListener(v -> {
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
        });

        btnNext.setOnClickListener(v -> {
            currentPosition++;
            if (currentPosition >= songs.length) {
                currentPosition = 0;
            }
            playSong();
        });
    }

    private void playSong() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(this, songs[currentPosition]);
        tvSongName.setText(songNames[currentPosition]);
        mediaPlayer.start();
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        super.onDestroy();
    }
}
