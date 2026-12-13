package com.example.noteproject.ui;

import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.noteproject.R;
import com.example.noteproject.dao.NoteDao;
import com.example.noteproject.model.Note;
import com.example.noteproject.validator.InvalidDataException;
import com.example.noteproject.validator.NoteValidator;

public class EditNoteActivity extends AppCompatActivity {

    private NoteDao dao;
    private EditText etTitulo, etConteudo;
    private int noteId = -1; // indicador de que ainda não existe no db (== -1)

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_note);

        dao = new NoteDao(this);
        etTitulo = findViewById(R.id.etTitulo);
        etConteudo = findViewById(R.id.etConteudo);
        Button btnSalvar = findViewById(R.id.btnSalvar);

        noteId = getIntent().getIntExtra("id", -1);
        if(noteId != -1){
            Note existentNote = dao.buscarPorId(noteId);
            if(existentNote != null){
                etTitulo.setText(existentNote.getTitulo());
                etConteudo.setText(existentNote.getConteudo());
            }
        }

        btnSalvar.setOnClickListener(v -> saveNote());
    }

    private void saveNote(){
        Log.d("TESTE_CLIQUE", "Metodo saveNote() chamado com sucesso");

        String titulo = etTitulo.getText().toString();
        String conteudo = etConteudo.getText().toString();

        Log.d("TESTE_APP", "Botão Salvar clicado");
        try{
            // 1 - Executa a validação fora da Activity
            NoteValidator.validar(titulo, conteudo);

            // 2 - Decide entre inserir ou atualizar dependendo do ID da nota
            if(noteId == -1){ // se não existe, então cria

                dao.adicionar(new Note(titulo, conteudo));
                Toast.makeText(this, "Nota criada com sucesso", Toast.LENGTH_SHORT).show();
            }
            else{ // se existe, então atualiza
                dao.atualizar(new Note(noteId, titulo, conteudo));
                Toast.makeText(this, "Nota atualizada com sucesso", Toast.LENGTH_SHORT).show();
            }

            // Fecha a Activity e retorna para a MainActivity
            finish();

        } catch (InvalidDataException e){
            // Alerta de erro de regra de negócio para o usuário via Toast
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();

        } catch (SQLiteException e){
            // Alerta falhas de banco de dados no Logcat e avisa o usuário
            Log.e("DB_ERROR", "Falha ao manter a nota no SQLite", e);
            Toast.makeText(this, "Erro interno ao salvar no banco de dados.", Toast.LENGTH_LONG).show();
        }
    }
}
