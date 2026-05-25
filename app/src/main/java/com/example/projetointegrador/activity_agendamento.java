package com.example.projetointegrador;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class activity_agendamento extends AppCompatActivity {

    TextView tvServico, tvData, tvHora;
    Button btnSelecionarData, btnSelecionarHora, btnConfirmar, btnVoltar;
    String servicoSelecionado, dataSelecionada = "", horaSelecionada = "";
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agendamento);

        dbHelper = new DatabaseHelper(this);

        servicoSelecionado = getIntent().getStringExtra("servico");

        tvServico = findViewById(R.id.tvServico);
        tvData = findViewById(R.id.tvData);
        tvHora = findViewById(R.id.tvHora);
        btnSelecionarData = findViewById(R.id.btnSelecionarData);
        btnSelecionarHora = findViewById(R.id.btnSelecionarHora);
        btnConfirmar = findViewById(R.id.btnConfirmar);
        btnVoltar = findViewById(R.id.btnVoltar);

        tvServico.setText("Serviço: " + servicoSelecionado);

        btnSelecionarData.setOnClickListener(v -> selecionarData());
        btnSelecionarHora.setOnClickListener(v -> selecionarHora());
        btnConfirmar.setOnClickListener(v -> confirmarAgendamento());
        btnVoltar.setOnClickListener(v -> finish());
    }

    private void selecionarData() {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) -> {
            dataSelecionada = day + "/" + (month + 1) + "/" + year;
            tvData.setText("Data: " + dataSelecionada);
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void selecionarHora() {
        Calendar cal = Calendar.getInstance();
        new TimePickerDialog(this, (view, hour, minute) -> {
            horaSelecionada = String.format("%02d:%02d", hour, minute);
            tvHora.setText("Hora: " + horaSelecionada);
        }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show();
    }

    private void confirmarAgendamento() {
        if (dataSelecionada.isEmpty() || horaSelecionada.isEmpty()) {
            Toast.makeText(this, "Selecione data e hora!", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("ls_barber_prefs", MODE_PRIVATE);
        int usuarioId = prefs.getInt("usuario_id", -1);

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_AG_USUARIO_ID, usuarioId);
        values.put(DatabaseHelper.COL_AG_SERVICO, servicoSelecionado);
        values.put(DatabaseHelper.COL_AG_DATA, dataSelecionada);
        values.put(DatabaseHelper.COL_AG_HORA, horaSelecionada);
        values.put(DatabaseHelper.COL_AG_STATUS, "Pendente");

        long resultado = db.insert(DatabaseHelper.TABLE_AGENDAMENTOS, null, values);

        if (resultado != -1) {
            Toast.makeText(this, "Agendamento confirmado!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Erro ao agendar. Tente novamente.", Toast.LENGTH_SHORT).show();
        }
    }
}
