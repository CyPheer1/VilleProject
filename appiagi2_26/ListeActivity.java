package com.example.appiagi2_26;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ListeActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_liste);

        findViewById(R.id.btn_list).setOnClickListener(this);
        findViewById(R.id.btn_grid).setOnClickListener(this);
        findViewById(R.id.btn_spinner).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn_list) {
            startActivity(new Intent(this, ListesActivity.class));
        } else if (id == R.id.btn_grid) {
            startActivity(new Intent(this, GridActivity.class));
        } else if (id == R.id.btn_spinner) {
            startActivity(new Intent(this, SpinnerActivity.class));
        }

    }
}