package com.example.appiagi2_26;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Activity8 extends AppCompatActivity {

    Button b1, b2, b3, b4, b5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_8);

        b1 = findViewById(R.id.btn_toast_short);
        b2 = findViewById(R.id.btn_toast_long);
        b3 = findViewById(R.id.btn_dialog_1);
        b4 = findViewById(R.id.btn_dialog_2);
        b5 = findViewById(R.id.btn_dialog_3);



        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Toast Court ", Toast.LENGTH_SHORT).show();
            }
        });


        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "Toast Long (Dure)...", Toast.LENGTH_LONG).show();
            }
        });

        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder boite = new AlertDialog.Builder(Activity8.this);

                boite.setTitle("Information");

                boite.setMessage("Ceci est une boite simple.");
                boite.setIcon(R.mipmap.ic_launcher);

                boite.setPositiveButton("OK", null);

                boite.show();
            }
        });




        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder boite = new AlertDialog.Builder(Activity8.this);
                boite.setTitle("Confirmation");
                boite.setMessage("Voulez-vous vraiment quitter ?");

                //  OUI
                boite.setPositiveButton("OUI", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(getApplicationContext(), "Vous avez clique OUI", Toast.LENGTH_SHORT).show();
                    }
                });



                // NON
                boite.setNegativeButton("NON", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(getApplicationContext(), "Annule", Toast.LENGTH_SHORT).show();
                    }
                });

                boite.show();
            }
        });

        b5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder boite = new AlertDialog.Builder(Activity8.this);
                boite.setTitle("Saisie de texte");
                boite.setMessage("Entrez votre nom :");

                // zone de saisie
                final EditText input = new EditText(Activity8.this);
                boite.setView(input); // <-- Hna fin kan-zido l-EditText f l-boite

                // Valider
                boite.setPositiveButton("Valider", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String txt = input.getText().toString();
                        Toast.makeText(getApplicationContext(), "Bonjour " + txt, Toast.LENGTH_SHORT).show();
                    }
                });

                // Effacer
                boite.setNeutralButton("Effacer", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        input.setText("");
                        Toast.makeText(getApplicationContext(), "Effacé !", Toast.LENGTH_SHORT).show();
                    }
                });

                //  Annuler
                boite.setNegativeButton("Annuler", null);

                boite.show();
            }
        });
    }
}