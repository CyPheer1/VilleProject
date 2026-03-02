package com.example.appiagi2_26;

import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

import java.util.ArrayList;

public class VilleAdapter extends RecyclerView.Adapter<VilleAdapter.VilleViewHolder> {

    private ArrayList<Ville> listeVilles;
    private OnItemClickListener mListener;

    // Interface bach n-gériw l-Clic 3la l-CardView (CRUD)
    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        mListener = listener;
    }

    public VilleAdapter(ArrayList<Ville> listeVilles) {
        this.listeVilles = listeVilles;
    }

    @NonNull
    @Override
    public VilleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_ville_adapter, parent, false);
        return new VilleViewHolder(v, mListener);
    }

    @Override
    public void onBindViewHolder(@NonNull VilleViewHolder holder, int position) {
        Ville villeActuelle = listeVilles.get(position);
        holder.tvNom.setText(villeActuelle.getNom());
        holder.imgVille.setImageResource(villeActuelle.getImageResId());
    }

    @Override
    public int getItemCount() {
        return listeVilles.size();
    }

    public static class VilleViewHolder extends RecyclerView.ViewHolder {
        public ImageView imgVille;
        public TextView tvNom;

        public VilleViewHolder(@NonNull View itemView, final OnItemClickListener listener) {
            super(itemView);
            imgVille = itemView.findViewById(R.id.img_ville);
            tvNom = itemView.findViewById(R.id.tv_nom_ville);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        int position = getAdapterPosition();
                        if (position != RecyclerView.NO_POSITION) {
                            listener.onItemClick(position);
                        }
                    }
                }
            });
        }
    }
}