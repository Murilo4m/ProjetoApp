package com.example.projetointegrador;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class activity_avisos extends AppCompatActivity {

    ListView listAvisos;
    Button btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_avisos);

        listAvisos = findViewById(R.id.listAvisos);
        btnVoltar = findViewById(R.id.btnVoltar);

        btnVoltar.setOnClickListener(v -> finish());

        carregarAvisos();
    }

    private void carregarAvisos() {
        ArrayList<String> avisos = new ArrayList<>();
        avisos.add("🔔 Promoção: Corte + Barba com 20% de desconto toda segunda-feira!");
        avisos.add("⏰ Horário de funcionamento: Seg-Sáb das 9h às 19h");
        avisos.add("📍 Endereço: Rua das Barbearias, 123 - Centro");
        avisos.add("📞 Contato: (11) 99999-9999");
        avisos.add("✂️ Novidade: Serviço de hidratação capilar disponível!");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, avisos);
        listAvisos.setAdapter(adapter);
    }
}
