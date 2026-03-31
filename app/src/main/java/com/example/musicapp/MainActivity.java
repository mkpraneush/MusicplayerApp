package com.example.musicapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    String[] songNames = {
            "🎼 Classical 1",
            "🎼 Classical 2",
            "🎶 Melody 1",
            "🎶 Melody 2"
    };

    int[] songs = {
            R.raw.classical1,
            R.raw.classical2,
            R.raw.melody1,
            R.raw.melody2
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        @SuppressLint("MissingInflatedId") Button song1 = findViewById(R.id.song1);
        @SuppressLint("MissingInflatedId") Button song2 = findViewById(R.id.song2);
        @SuppressLint("MissingInflatedId") Button song3 = findViewById(R.id.song3);
        @SuppressLint("MissingInflatedId") Button song4 = findViewById(R.id.song4);

        song1.setOnClickListener(v -> openPlayer(0));
        song2.setOnClickListener(v -> openPlayer(1));
        song3.setOnClickListener(v -> openPlayer(2));
        song4.setOnClickListener(v -> openPlayer(3));
    }

    private void openPlayer(int position) {
        Intent intent = new Intent(this, SongActivity.class);
        intent.putExtra("songsArray", songs);
        intent.putExtra("songNames", songNames);
        intent.putExtra("position", position);
        startActivity(intent);
    }
}