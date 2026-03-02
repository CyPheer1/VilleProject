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
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class MainVille extends AppCompatActivity {
    private RecyclerView mRecyclerView;
    private VilleAdapter mAdapter;
    private ArrayList<Ville> listeVilles;
    private boolean isGrid = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_ville);

        listeVilles = new ArrayList<>();
        listeVilles.add(new Ville("Tanger", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Asila", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Laaraych", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Chefchaouen", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Fès", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Marrakech", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Asfi", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Sidi Bennour", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("El Jadida", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Casablanca", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("El Hajeb", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Agadir", R.mipmap.ic_launcher));
        listeVilles.add(new Ville("Essaouira", R.mipmap.ic_launcher));

        mRecyclerView = findViewById(R.id.myRecyclerView);
        mRecyclerView.setHasFixedSize(true);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        mAdapter = new VilleAdapter(listeVilles);
        mRecyclerView.setAdapter(mAdapter);

        final Button btnToggleGrid = findViewById(R.id.btn_toggle_grid);
        btnToggleGrid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isGrid) {
                    mRecyclerView.setLayoutManager(new GridLayoutManager(MainVille.this, 2)); // 2 colonnes
                    btnToggleGrid.setText("Transformer en Liste");
                    isGrid = true;
                } else {
                    mRecyclerView.setLayoutManager(new LinearLayoutManager(MainVille.this)); // Liste 3adiya
                    btnToggleGrid.setText("Transformer en Grid");
                    isGrid = false;
                }
            }
        });

        Button btnAdd = findViewById(R.id.btn_add_ville);
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogAjouter();
            }
        });

        mAdapter.setOnItemClickListener(new VilleAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                dialogModifierSupprimer(position);
            }
        });
    }

    private void dialogAjouter() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Ajouter une Ville");

        final EditText input = new EditText(this);
        input.setHint("Entrez le nom de la ville");
        builder.setView(input);

        builder.setPositiveButton("Ajouter", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String nom = input.getText().toString();
                if (!nom.isEmpty()) {
                    listeVilles.add(new Ville(nom, R.mipmap.ic_launcher));
                    mAdapter.notifyItemInserted(listeVilles.size() - 1);
                    Toast.makeText(MainVille.this, nom + " ajoutée !", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    private void dialogModifierSupprimer(final int position) {
        final Ville villeSelectionnee = listeVilles.get(position);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Options pour : " + villeSelectionnee.getNom());

        String[] options = {"Modifier le nom", "Supprimer la ville"};
        builder.setItems(options, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0) {
                    dialogModifier(position, villeSelectionnee);
                } else if (which == 1) {
                    listeVilles.remove(position);
                    mAdapter.notifyItemRemoved(position);
                    Toast.makeText(MainVille.this, "Ville supprimée", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.show();
    }

    private void dialogModifier(final int position, Ville villeActuelle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Modifier la Ville");

        final EditText input = new EditText(this);
        input.setText(villeActuelle.getNom());
        builder.setView(input);

        builder.setPositiveButton("Enregistrer", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String nomModifie = input.getText().toString();
                if (!nomModifie.isEmpty()) {
                    listeVilles.get(position).setNom(nomModifie);
                    mAdapter.notifyItemChanged(position);
                    Toast.makeText(MainVille.this, "Modification réussie", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Annuler", null);
        builder.show();
    }
}