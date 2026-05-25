package com.example.projetointegrador;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class activity_servicos extends AppCompatActivity {

    TextView tvBemVindo;
    Button btnCorte, btnBarba, btnCorteBarba, btnHidratacao;
    Button btnMeusAgendamentos, btnAvisos, btnSair;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_servicos);

        SharedPreferences prefs = getSharedPreferences("ls_barber_prefs", MODE_PRIVATE);
        String nome = prefs.getString("usuario_nome", "Cliente");

        tvBemVindo = findViewById(R.id.tvBemVindo);
        tvBemVindo.setText("Olá, " + nome + "! Escolha um serviço:");

        btnCorte = findViewById(R.id.btnCorte);
        btnBarba = findViewById(R.id.btnBarba);
        btnCorteBarba = findViewById(R.id.btnCorteBarba);
        btnHidratacao = findViewById(R.id.btnHidratacao);
        btnMeusAgendamentos = findViewById(R.id.btnMeusAgendamentos);
        btnAvisos = findViewById(R.id.btnAvisos);
        btnSair = findViewById(R.id.btnSair);

        btnCorte.setOnClickListener(v -> abrirAgendamento("Corte de Cabelo"));
        btnBarba.setOnClickListener(v -> abrirAgendamento("Barba"));
        btnCorteBarba.setOnClickListener(v -> abrirAgendamento("Corte + Barba"));
        btnHidratacao.setOnClickListener(v -> abrirAgendamento("Hidratação"));

        btnMeusAgendamentos.setOnClickListener(v ->
                startActivity(new Intent(this, activity_meus_agendamentos.class)));

        btnAvisos.setOnClickListener(v ->
                startActivity(new Intent(this, activity_avisos.class)));

        btnSair.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }

    private void abrirAgendamento(String servico) {
        Intent intent = new Intent(this, activity_agendamento.class);
        intent.putExtra("servico", servico);
        startActivity(intent);
    }
}
