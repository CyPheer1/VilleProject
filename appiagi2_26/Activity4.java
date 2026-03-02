package com.example.appiagi2_26;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class Activity4 extends AppCompatActivity {

    EditText t1, t2, t3;
    Button b_action;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_4);

        t1 = findViewById(R.id.t1);
        t2 = findViewById(R.id.t2);
        t3 = findViewById(R.id.t3);
        b_action = findViewById(R.id.btn_action);

        b_action.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String txt = t1.getText().toString();
                t2.setText(txt);
                int count = txt.length();
                t3.setText(String.valueOf(count));
            }
        });
    }
}