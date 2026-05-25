package com.example.projetointegrador;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class activity_meus_agendamentos extends AppCompatActivity {

    ListView listView;
    Button btnVoltar;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meus_agendamentos);

        dbHelper = new DatabaseHelper(this);
        listView = findViewById(R.id.listAgendamentos);
        btnVoltar = findViewById(R.id.btnVoltar);

        btnVoltar.setOnClickListener(v -> finish());

        carregarAgendamentos();
    }

    private void carregarAgendamentos() {
        SharedPreferences prefs = getSharedPreferences("ls_barber_prefs", MODE_PRIVATE);
        int usuarioId = prefs.getInt("usuario_id", -1);

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_AGENDAMENTOS,
                null,
                DatabaseHelper.COL_AG_USUARIO_ID + "=?",
                new String[]{String.valueOf(usuarioId)},
                null, null,
                DatabaseHelper.COL_AG_DATA + " ASC"
        );

        ArrayList<String> lista = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String servico = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_AG_SERVICO));
                String data = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_AG_DATA));
                String hora = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_AG_HORA));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_AG_STATUS));
                lista.add("📋 " + servico + "\n📅 " + data + " às " + hora + "\n🔖 Status: " + status);
            } while (cursor.moveToNext());
            cursor.close();
        }

        if (lista.isEmpty()) {
            lista.add("Nenhum agendamento encontrado.");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, lista);
        listView.setAdapter(adapter);
    }
}
