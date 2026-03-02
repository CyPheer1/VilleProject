package com.example.appiagi2_26;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.MediaController;
import android.widget.VideoView;

public class AnimalVd extends AppCompatActivity implements View.OnClickListener {

     View layoutGallery, layoutVideo;
     VideoView videoView;
     MediaController mediaController;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animal_vd);

        layoutGallery = findViewById(R.id.layoutGallery);
        layoutVideo = findViewById(R.id.layoutVideo);
        videoView = findViewById(R.id.videoView);

        mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);

        int[] clickableIds = {
                R.id.btnCat, R.id.btnDog,
                R.id.btnElephant, R.id.btnKangaroo,
                R.id.btnHorse, R.id.btnCow,
                R.id.btnClose
        };


        for (int id : clickableIds) {
            View v = findViewById(id);
            if (v != null) v.setOnClickListener(this);
        }

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (layoutVideo.getVisibility() == View.VISIBLE) {
                    stopVideo();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        int videoResId = 0;

        if (id == R.id.btnClose) {
            stopVideo();
            return;
        }

        if (id == R.id.btnCat) videoResId = R.raw.b1;
        else if (id == R.id.btnDog) videoResId = R.raw.b2;
        else if (id == R.id.btnElephant) videoResId = R.raw.b3;
        else if (id == R.id.btnKangaroo) videoResId = R.raw.b6;
        else if (id == R.id.btnHorse) videoResId = R.raw.b4;
        else if (id == R.id.btnCow) videoResId = R.raw.b5;

        if (videoResId != 0) {
            playVideo(videoResId);
        }
    }

    private void playVideo(int resId) {
        layoutGallery.setVisibility(View.GONE);
        layoutVideo.setVisibility(View.VISIBLE);

        String path = "android.resource://" + getPackageName() + "/" + resId;
        videoView.setVideoURI(Uri.parse(path));
        videoView.start();
    }

    private void stopVideo() {
        videoView.stopPlayback();
        layoutVideo.setVisibility(View.GONE);
        layoutGallery.setVisibility(View.VISIBLE);
    }
}