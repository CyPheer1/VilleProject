package com.example.appiagi2_26;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;

public class ListesActivity extends AppCompatActivity {

    ListView list;
    ArrayAdapter<String> adapter;
    ArrayList<String> listePays;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listes);

        list = findViewById(R.id.myListView);
        Button btnAdd = findViewById(R.id.btn_add_pays);

        String[] paysInitiaux = {"Maroc", "Algérie", "Tunisie", "Mauritanie", "Libye", "Egypte",
                "Sénégal", "Mali", "Côte d'Ivoire", "Cameroun", "France", "Espagne", "Italie",
                "Portugal", "Belgique", "Canada", "USA", "Mexique", "Brésil", "Japon"};

        listePays = new ArrayList<>(Arrays.asList(paysInitiaux));

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listePays);
        list.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogAjouter();
            }
        });

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                dialogModifierSupprimer(position);
            }
        });
    }


    private void dialogAjouter() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Ajouter un Pays");

        final EditText input = new EditText(this);
        builder.setView(input);

        builder.setPositiveButton("Ajouter", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String nouveau = input.getText().toString();
                if (!nouveau.isEmpty()) {
                    listePays.add(nouveau);
                    adapter.notifyDataSetChanged(); // Actualiser l'affichage
                    Toast.makeText(ListesActivity.this, nouveau + " ajouté", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    private void dialogModifierSupprimer(final int position) {
        String paysActuel = listePays.get(position);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Options pour : " + paysActuel);

        String[] options = {"Modifier", "Supprimer"};
        builder.setItems(options, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) { // Modifier
                    dialogModifier(position, paysActuel);
                } else if (which == 1) { // Supprimer
                    listePays.remove(position);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(ListesActivity.this, "Pays supprimé", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.show();
    }

    private void dialogModifier(final int position, String nomActuel) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Modifier le Pays");

        final EditText input = new EditText(this);
        input.setText(nomActuel);

        builder.setView(input);

        builder.setPositiveButton("Enregistrer", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String modifie = input.getText().toString();
                if (!modifie.isEmpty()) {
                    listePays.set(position, modifie);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(ListesActivity.this, "Modifié avec succès", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }
}