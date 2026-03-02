package com.example.appiagi2_26;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Animal extends AppCompatActivity {

    ImageView imgChat, imgChien;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animal);

        imgChat = findViewById(R.id.img_chat_menu);
        imgChien = findViewById(R.id.img_chien_menu);

        imgChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Animal.this, DetailsActivity.class);
                i.putExtra("animal_key", "chat");
                startActivity(i);
            }
        });

        // Clic sur CHIEN
        imgChien.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(Animal.this, DetailsActivity.class);
                i.putExtra("animal_key", "chien");
                startActivity(i);
            }
        });
    }
}