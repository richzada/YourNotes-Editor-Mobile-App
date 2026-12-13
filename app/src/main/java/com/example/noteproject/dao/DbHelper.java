package com.example.noteproject.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {

    public DbHelper(Context context) {
        super(context, "notes.db", null, 1);
    }


    /* [RF07] Persistência dos dados mesmo fechando o app (ou virando a tela, que por algum motivo reinicia o banco de dadosklkkkkkk*/
    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE note ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "titulo TEXT NOT NULL,"
                + "conteudo TEXT NOT NULL)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS note");
        onCreate(db);
    }
}
