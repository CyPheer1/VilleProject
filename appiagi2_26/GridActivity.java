package com.example.appiagi2_26;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class GridActivity extends AppCompatActivity {

    GridView grid;
    ArrayAdapter<String> adapter;
    ArrayList<String> listePaysGrid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid);

        grid = findViewById(R.id.myGridView);
        Button btnAdd = findViewById(R.id.btn_add_grid);

        listePaysGrid = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            listePaysGrid.add("Pays " + i);
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listePaysGrid);
        grid.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogAjouter();
            }
        });

        grid.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                dialogModifierSupprimer(position);
            }
        });
    }

    private void dialogAjouter() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Ajouter (Grid)");
        final EditText input = new EditText(this);
        builder.setView(input);
        builder.setPositiveButton("Ajouter", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String nouveau = input.getText().toString();
                if (!nouveau.isEmpty()) {
                    listePaysGrid.add(nouveau);
                    adapter.notifyDataSetChanged();
                }
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    private void dialogModifierSupprimer(final int position) {
        String paysActuel = listePaysGrid.get(position);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Options : " + paysActuel);
        String[] options = {"Modifier", "Supprimer"};
        builder.setItems(options, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) {
                    dialogModifier(position, paysActuel);
                } else if (which == 1) {
                    listePaysGrid.remove(position);
                    adapter.notifyDataSetChanged();
                }
            }
        });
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
                    listePaysGrid.set(position, modifie);
                    adapter.notifyDataSetChanged();
                }
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }
}