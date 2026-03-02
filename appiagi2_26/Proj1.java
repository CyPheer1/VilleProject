package com.example.appiagi2_26; // <-- T2kked mn smiyat l-package dyalk

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Proj1 extends AppCompatActivity implements View.OnClickListener {

    MediaPlayer media;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app1);

        int[] ids = {
                R.id.button1, R.id.button2, R.id.button3,
                R.id.button4, R.id.button5, R.id.button6,
                R.id.button7, R.id.button8, R.id.button9
        };

        for (int id : ids) {
            Button btn = findViewById(id);
            if (btn != null) {
                btn.setOnClickListener(this);
            }
        }
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        int sonId = 0;

        if (id == R.id.button1) sonId = R.raw.a1;
        else if (id == R.id.button2) sonId = R.raw.a2;
        else if (id == R.id.button3) sonId = R.raw.a3;
        else if (id == R.id.button4) sonId = R.raw.a4;
        else if (id == R.id.button5) sonId = R.raw.a5;
        else if (id == R.id.button6) sonId = R.raw.a6;
        else if (id == R.id.button7) sonId = R.raw.a7;
        else if (id == R.id.button8) sonId = R.raw.a8;
        else if (id == R.id.button9) sonId = R.raw.a9;

        if (sonId != 0) {
            jouerSon(sonId);
        }
    }

    private void jouerSon(int ressourceAudio) {
        if (media != null) {
            media.release();
        }
        media = MediaPlayer.create(getApplicationContext(), ressourceAudio);

        if (media != null) {
            media.start();
        }
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (media != null) {
            media.release();
        }
    }
}