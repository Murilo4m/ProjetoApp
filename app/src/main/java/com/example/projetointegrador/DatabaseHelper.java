package com.example.projetointegrador;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ls_barber.db";
    private static final int DATABASE_VERSION = 1;

    // Tabela Usuários
    public static final String TABLE_USUARIOS = "usuarios";
    public static final String COL_USER_ID = "id";
    public static final String COL_USER_NOME = "nome";
    public static final String COL_USER_EMAIL = "email";
    public static final String COL_USER_TELEFONE = "telefone";
    public static final String COL_USER_SENHA = "senha";

    // Tabela Agendamentos
    public static final String TABLE_AGENDAMENTOS = "agendamentos";
    public static final String COL_AG_ID = "id";
    public static final String COL_AG_USUARIO_ID = "usuario_id";
    public static final String COL_AG_SERVICO = "servico";
    public static final String COL_AG_DATA = "data";
    public static final String COL_AG_HORA = "hora";
    public static final String COL_AG_STATUS = "status";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(@NonNull SQLiteDatabase db) {
        String createUsuarios = "CREATE TABLE " + TABLE_USUARIOS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NOME + " TEXT NOT NULL, " +
                COL_USER_EMAIL + " TEXT UNIQUE NOT NULL, " +
                COL_USER_TELEFONE + " TEXT, " +
                COL_USER_SENHA + " TEXT NOT NULL)";

        String createAgendamentos = "CREATE TABLE " + TABLE_AGENDAMENTOS + " (" +
                COL_AG_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_AG_USUARIO_ID + " INTEGER NOT NULL, " +
                COL_AG_SERVICO + " TEXT NOT NULL, " +
                COL_AG_DATA + " TEXT NOT NULL, " +
                COL_AG_HORA + " TEXT NOT NULL, " +
                COL_AG_STATUS + " TEXT DEFAULT 'Pendente', " +
                "FOREIGN KEY(" + COL_AG_USUARIO_ID + ") REFERENCES " + TABLE_USUARIOS + "(" + COL_USER_ID + "))";

        db.execSQL(createUsuarios);
        db.execSQL(createAgendamentos);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AGENDAMENTOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
        onCreate(db);
    }
}
