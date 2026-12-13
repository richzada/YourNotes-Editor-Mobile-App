package com.example.noteproject.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.noteproject.R;
import com.example.noteproject.model.Note;

import java.util.ArrayList;
import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteHolder> {

    // Interface para notificar a Activity sobre toques simples (tocar) e longos (segurar)
    public interface OuvinteNota{
        void aoTocar(Note note);
        void aoSegurar(Note note);
    }

    private final List<Note> dados = new ArrayList<>();
    private OuvinteNota ouvinte;

    public NoteAdapter(List<Note> iniciais){
        if(iniciais != null){
            this.dados.addAll(iniciais);
        }
    }

    public void setOuvinte(OuvinteNota ouvinte){
        this.ouvinte = ouvinte;
    }

    // Atualiza a lista na memória e passa para a RecycleView (notify)
    public void atualizar(List<Note> novas){
        dados.clear();
        if(novas != null){
            dados.addAll(novas);
        }
        notifyDataSetChanged(); // isso não é um erro fatal
    }

    @NonNull
    @Override
    public NoteHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.note_item, parent, false);
        return new NoteHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteHolder holder, int position){
        Note note = dados.get(position);
        holder.tvTitulo.setText(note.getTitulo());
        holder.tvConteudo.setText(note.getConteudo());


        if(ouvinte != null) {
            holder.itemView.setOnClickListener(v -> ouvinte.aoTocar(note));
            holder.itemView.setOnLongClickListener(v -> {
                ouvinte.aoSegurar(note);
                return true;
            });
        }
    }

    @Override
    public int getItemCount(){
        return dados.size();
    }
    // ViewHolder que guarda as referência dos componentes visuais da linha
    static class NoteHolder extends RecyclerView.ViewHolder{
        final TextView tvTitulo;
        final TextView tvConteudo;

        NoteHolder(@NonNull View itemView){
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvConteudo = itemView.findViewById(R.id.tvConteudo);
        }
    }
}
