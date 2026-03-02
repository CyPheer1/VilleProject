package com.example.appiagi2_26;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class SpinnerActivity extends AppCompatActivity {

    Spinner spinner;
    ArrayAdapter<String> adapter;
    ArrayList<String> listePaysSpinner;
    int positionSelectionnee = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner);

        spinner = findViewById(R.id.mySpinner);
        Button btnCrud = findViewById(R.id.btn_add_spinner);

        String[] paysInitiaux = {"Maroc", "Algérie", "Tunisie", "France", "Espagne"};
        listePaysSpinner = new ArrayList<>(Arrays.asList(paysInitiaux));

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listePaysSpinner);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); //
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                positionSelectionnee = position;
                Toast.makeText(getBaseContext(), "Sélectionné: " + listePaysSpinner.get(position), Toast.LENGTH_SHORT).show(); //
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Rien à faire ici
            }
        });

        btnCrud.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogOptionsGenerales();
            }
        });
    }

    private void dialogOptionsGenerales() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Opérations CRUD");

        String paysActuel = "";
        if(!listePaysSpinner.isEmpty()){
            paysActuel = listePaysSpinner.get(positionSelectionnee);
        }

        String[] options = {"+ Ajouter un nouveau pays", "✎ Modifier (" + paysActuel + ")", "🗑 Supprimer (" + paysActuel + ")"};

        builder.setItems(options, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) {
                    dialogAjouter();
                } else if (which == 1 && !listePaysSpinner.isEmpty()) {
                    dialogModifier(positionSelectionnee, listePaysSpinner.get(positionSelectionnee));
                } else if (which == 2 && !listePaysSpinner.isEmpty()) {
                    listePaysSpinner.remove(positionSelectionnee);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(SpinnerActivity.this, "Supprimé!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.show();
    }

    private void dialogAjouter() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Ajouter au Spinner");
        final EditText input = new EditText(this);
        builder.setView(input);
        builder.setPositiveButton("Ajouter", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String nouveau = input.getText().toString();
                if (!nouveau.isEmpty()) {
                    listePaysSpinner.add(nouveau);
                    adapter.notifyDataSetChanged();
                }
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    private void dialogModifier(final int position, String nomActuel) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Modifier");
        final EditText input = new EditText(this);
        input.setText(nomActuel);
        builder.setView(input);
        builder.setPositiveButton("Enregistrer", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String modifie = input.getText().toString();
                if (!modifie.isEmpty()) {
                    listePaysSpinner.set(position, modifie);
                    adapter.notifyDataSetChanged();
                }
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }
}
//resycle liste view
//cardViews
//Crud