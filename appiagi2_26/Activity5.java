package com.example.appiagi2_26;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class Activity5 extends AppCompatActivity {

    EditText v1, v2, res;
    Button b_plus, b_minus, b_mul, b_div, b_cls;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_5);

        v1 = findViewById(R.id.input_v1);
        v2 = findViewById(R.id.input_v2);
        res = findViewById(R.id.output_res);

        b_plus = findViewById(R.id.btn_plus);
        b_minus = findViewById(R.id.btn_minus);
        b_mul = findViewById(R.id.btn_mul);
        b_div = findViewById(R.id.btn_div);
        b_cls = findViewById(R.id.btn_cls);

        b_plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = v1.getText().toString();
                String s2 = v2.getText().toString();
                if(!s1.isEmpty() && !s2.isEmpty()) {
                    int n1 = Integer.parseInt(s1);
                    int n2 = Integer.parseInt(s2);
                    int r = n1 + n2;
                    res.setText(String.valueOf(r));
                }
            }
        });

        b_minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = v1.getText().toString();
                String s2 = v2.getText().toString();
                if(!s1.isEmpty() && !s2.isEmpty()) {
                    int n1 = Integer.parseInt(s1);
                    int n2 = Integer.parseInt(s2);
                    int r = n1 - n2;
                    res.setText(String.valueOf(r));
                }
            }
        });

        b_mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = v1.getText().toString();
                String s2 = v2.getText().toString();
                if(!s1.isEmpty() && !s2.isEmpty()) {
                    int n1 = Integer.parseInt(s1);
                    int n2 = Integer.parseInt(s2);
                    int r = n1 * n2;
                    res.setText(String.valueOf(r));
                }
            }
        });

        b_div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = v1.getText().toString();
                String s2 = v2.getText().toString();
                if(!s1.isEmpty() && !s2.isEmpty()) {
                    int n1 = Integer.parseInt(s1);
                    int n2 = Integer.parseInt(s2);
                    if (n2 != 0) {
                        int r = n1 / n2;
                        res.setText(String.valueOf(r));
                    } else {
                        res.setText("Erreur");
                    }
                }
            }
        });

        b_cls.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v1.setText("");
                v2.setText("");
                res.setText("");
            }
        });
    }
}