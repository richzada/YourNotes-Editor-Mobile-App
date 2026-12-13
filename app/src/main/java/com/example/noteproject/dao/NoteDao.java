package com.example.noteproject.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.noteproject.model.Note;

import java.util.ArrayList;
import java.util.List;

public class NoteDao {

    private final DbHelper helper;

    public NoteDao(Context context) {
        this.helper = new DbHelper(context);
    }

    /** [RF01] Grava uma nova nota usando ContentValues */
    public long adicionar(Note note){

        ContentValues values = new ContentValues();
        values.put("titulo", note.getTitulo());
        values.put("conteudo", note.getConteudo());
        SQLiteDatabase db = helper.getWritableDatabase();
        long id = db.insert("note", null, values);
        db.close();
        return id;
    }

    /** [RF03] Lista todas as notas salvas */
    public List<Note> listar(){
        List<Note> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, titulo, conteudo FROM note ORDER BY id DESC", null);
        while(c.moveToNext()){
            lista.add(new Note(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2)
                    ));
        }
        c.close();
        db.close();
        return lista;
    }

    /** [RF04] Busca nota pelo ID no banco de dados usando parâmetro "?"*/
    public Note buscarPorId(int id){
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, titulo, conteudo FROM note WHERE id = ?",
                new String[]{ String.valueOf(id) });

        Note note = null;
        if(c.moveToFirst()){
            int idBanco = c.getInt(0);
            String titulo = c.getString(1);
            String conteudo = c.getString(2);
            note = new Note(idBanco, titulo, conteudo);
        }
        c.close();
        db.close();
        return note;
    }

    /** Atualiza uma nota existente */
    public int atualizar(Note note){
        ContentValues values = new ContentValues();
        values.put("titulo", note.getTitulo());
        values.put("conteudo", note.getConteudo());
        SQLiteDatabase db = helper.getWritableDatabase();
        int linhas = db.update("note", values, "id = ?", new String[]{ String.valueOf(note.getId()) });
        db.close();
        return linhas;
    }

    // [RF05] Método responsável por apagar uma nota do banco de dados
    public int excluir(int id){
        SQLiteDatabase db = helper.getWritableDatabase();
        int linhas = db.delete("note", "id = ?", new String[]{ String.valueOf(id) });
        db.close();
        return linhas;
    }
}

