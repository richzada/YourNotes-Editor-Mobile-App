package com.example.noteproject.ui;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.noteproject.R;
import com.example.noteproject.adapter.NoteAdapter;
import com.example.noteproject.dao.NoteDao;
import com.example.noteproject.model.Note;

public class MainActivity extends AppCompatActivity {

    private NoteDao dao;
    private NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        dao = new NoteDao(this);

        RecyclerView rvNotas = findViewById(R.id.rvNotas);
        rvNotas.setLayoutManager(new LinearLayoutManager(this));

        // Inicializa o Adapter com a lista salva no banco SQLite
        adapter = new NoteAdapter(dao.listar());
        rvNotas.setAdapter(adapter);

        // Configura ações de clique simples (para editar) e toque longe (para excluir)
        adapter.setOuvinte(new NoteAdapter.OuvinteNota() {
            @Override
            public void aoTocar(Note note) {
                Intent intent = new Intent(MainActivity.this, EditNoteActivity.class);
                intent.putExtra("id", note.getId()); // Isso envia o ID para edição
                startActivity(intent);
            }

            @Override
            public void aoSegurar(Note note) {
                confirmarExclusao(note);
            }
        });

        // Botão para criar nova nota
        Button btnNovaNota = findViewById(R.id.btnNovaNota);
        btnNovaNota.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EditNoteActivity.class);
            startActivity(intent);
        });
    }

    // Método para atualizar a lista automaticamente quando a tela voltar da edição
    @Override
    protected void onResume() {
        super.onResume();
        if(adapter != null && dao != null){
            adapter.atualizar(dao.listar());
        }
    }

    /* [RF06] Método que pede confirmação do usuário para confirmar exclusão de uma nota após um clique longo*/
    private void confirmarExclusao(Note note){
        new AlertDialog.Builder(this)
                .setTitle("Excluir nota")
                .setMessage("Deseja realmente excluir a nota '" + note.getTitulo() + "'?")
                .setPositiveButton("Excluir", (dialog, which) -> {
                    dao.excluir(note.getId());
                    adapter.atualizar(dao.listar());
                    Toast.makeText(this, "Nota excluída com sucesso", Toast.LENGTH_SHORT).show();
                })
        .setNegativeButton("Cancelar", null)
        .show();
    }
}