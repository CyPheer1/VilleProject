package com.example.appiagi2_26;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    ImageView img;
    TextView txt;
    Button btnSound;
    MediaPlayer player;
    int soundID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        img = findViewById(R.id.img_detail);
        txt = findViewById(R.id.txt_desc);
        btnSound = findViewById(R.id.btn_play);

        String type = getIntent().getStringExtra("animal_key");

        if (type.equals("chat")) {
            img.setImageResource(R.drawable.chat);
            txt.setText("Le chat Il fait 'Miaou'.");
            // ✅ TASHIH: sta3mel 'chat' (dyal chat.mp3) machi 'chat_audio'
            soundID = R.raw.chat;
        }
        else if (type.equals("chien")) {
            img.setImageResource(R.drawable.chien);
            txt.setText("Le chien Il fait 'Wouf Wouf'.");
            // ✅ TASHIH: sta3mel 'chien' (dyal chien.mp3) machi 'chien_audio'
            soundID = R.raw.chien;
        }

        btnSound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // ... (Reste du code s7i7) ...
                if (player != null) {
                    player.release();
                }
                player = MediaPlayer.create(DetailsActivity.this, soundID);
                player.start();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) {
            player.release();
        }
    }
}