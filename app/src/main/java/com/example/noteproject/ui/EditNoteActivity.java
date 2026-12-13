package com.example.noteproject.ui;

import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.noteproject.dao.NoteDao;

public class EditNoteActivity extends AppCompatActivity {

    private NoteDao dao;
    private EditText etTitulo, etConteudo;
    private int noteId = -1; // indicador de nova nota (-1)
}
