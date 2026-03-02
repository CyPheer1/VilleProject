package com.example.appiagi2_26;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random; // Zidna had l-import dyal Random

public class Proj1V2 extends AppCompatActivity implements View.OnClickListener {

    MediaPlayer media;
    Random generateur = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        int[] ids = {
                R.id.button1, R.id.button2, R.id.button3,
                R.id.button4, R.id.button5, R.id.button6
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


        int randomNum = generateur.nextInt(9) + 1;

        int sonId = 0;


        if (randomNum == 1) sonId = R.raw.a1;
        else if (randomNum == 2) sonId = R.raw.a2;
        else if (randomNum == 3) sonId = R.raw.a3;
        else if (randomNum == 4) sonId = R.raw.a4;
        else if (randomNum == 5) sonId = R.raw.a5;
        else if (randomNum == 6) sonId = R.raw.a6;
        else if (randomNum == 7) sonId = R.raw.a7;
        else if (randomNum == 8) sonId = R.raw.a8;
        else if (randomNum == 9) sonId = R.raw.a9;


        jouerSon(sonId);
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