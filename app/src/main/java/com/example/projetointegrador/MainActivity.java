package com.example.projetointegrador;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etSenha;
    Button btnLogin;
    TextView tvCadastro, tvEsqueceuSenha;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        etEmail = findViewById(R.id.etEmail);
        etSenha = findViewById(R.id.etSenha);
        btnLogin = findViewById(R.id.btnLogin);
        tvCadastro = findViewById(R.id.tvCadastro);
        tvEsqueceuSenha = findViewById(R.id.tvEsqueceuSenha);

        // Verificar se já está logado
        SharedPreferences prefs = getSharedPreferences("ls_barber_prefs", MODE_PRIVATE);
        int userId = prefs.getInt("usuario_id", -1);
        if (userId != -1) {
            irParaServicos();
            return;
        }

        btnLogin.setOnClickListener(v -> realizarLogin());

        tvCadastro.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, activity_cadastro.class));
        });

        tvEsqueceuSenha.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, activity_esqueceu_senha.class));
        });
    }

    private void realizarLogin() {
        String email = etEmail.getText().toString().trim();
        String senha = etSenha.getText().toString().trim();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(senha)) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_USUARIOS,
                new String[]{DatabaseHelper.COL_USER_ID, DatabaseHelper.COL_USER_NOME},
                DatabaseHelper.COL_USER_EMAIL + "=? AND " + DatabaseHelper.COL_USER_SENHA + "=?",
                new String[]{email, senha},
                null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USER_ID));
            String nome = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_USER_NOME));
            cursor.close();

            // Salvar sessão
            SharedPreferences.Editor editor = getSharedPreferences("ls_barber_prefs", MODE_PRIVATE).edit();
            editor.putInt("usuario_id", id);
            editor.putString("usuario_nome", nome);
            editor.apply();

            Toast.makeText(this, "Bem-vindo, " + nome + "!", Toast.LENGTH_SHORT).show();
            irParaServicos();
        } else {
            Toast.makeText(this, "Email ou senha incorretos!", Toast.LENGTH_SHORT).show();
        }
        if (cursor != null) cursor.close();
    }

    private void irParaServicos() {
        startActivity(new Intent(MainActivity.this, activity_servicos.class));
        finish();
    }
}
