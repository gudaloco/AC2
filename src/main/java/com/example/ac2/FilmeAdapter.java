package com.example.ac2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class FilmeAdapter extends RecyclerView.Adapter<FilmeAdapter.ViewHolder> {

    private List<Filme> filmes;
    private OnItemClickListener clickListener;
    private OnItemLongClickListener longClickListener;



    public interface OnItemClickListener {
        void onItemClick(Filme filme);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Filme filme);
    }

    public FilmeAdapter(List<Filme> filmes) {
        this.filmes = filmes;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.clickListener = listener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener longClickListener) {
        this.longClickListener = longClickListener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Filme f = filmes.get(position);
        holder.txt1.setText(f.getNome() + " | Diretor: " +f.getDiretor());
        holder.txt2.setText("Ano: " + f.getAno() + " | Nota: " + f.getNota() + " | " + f.getGenero() + " | Já Viu? " + f.getCheck());
        /*if (f.getCheck()){
            holder.txt3.setText("Já Visto");
        } else {
            holder.txt3.setText("não Visto");
        }*/

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) clickListener.onItemClick(f);
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) longClickListener.onItemLongClick(f);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return filmes.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txt1, txt2;

        public ViewHolder(View itemView) {
            super(itemView);
            txt1 = itemView.findViewById(android.R.id.text1);
            txt2 = itemView.findViewById(android.R.id.text2);
        }
    }
}
