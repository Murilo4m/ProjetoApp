package com.example.projetointegrador;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class activity_esqueceu_senha extends AppCompatActivity {

    EditText etEmail, etNovaSenha, etConfirmarSenha;
    Button btnRedefinir;
    TextView tvVoltar;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_esqueceu_senha);

        dbHelper = new DatabaseHelper(this);

        etEmail = findViewById(R.id.etEmail);
        etNovaSenha = findViewById(R.id.etNovaSenha);
        etConfirmarSenha = findViewById(R.id.etConfirmarSenha);
        btnRedefinir = findViewById(R.id.btnRedefinir);
        tvVoltar = findViewById(R.id.tvVoltar);

        btnRedefinir.setOnClickListener(v -> redefinirSenha());
        tvVoltar.setOnClickListener(v -> finish());
    }

    private void redefinirSenha() {
        String email = etEmail.getText().toString().trim();
        String novaSenha = etNovaSenha.getText().toString().trim();
        String confirmar = etConfirmarSenha.getText().toString().trim();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(novaSenha) || TextUtils.isEmpty(confirmar)) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!novaSenha.equals(confirmar)) {
            Toast.makeText(this, "As senhas não coincidem!", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Verificar se email existe
        Cursor cursor = db.query(DatabaseHelper.TABLE_USUARIOS,
                new String[]{DatabaseHelper.COL_USER_ID},
                DatabaseHelper.COL_USER_EMAIL + "=?",
                new String[]{email}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            cursor.close();
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.COL_USER_SENHA, novaSenha);
            db.update(DatabaseHelper.TABLE_USUARIOS, values,
                    DatabaseHelper.COL_USER_EMAIL + "=?", new String[]{email});
            Toast.makeText(this, "Senha redefinida com sucesso!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Email não encontrado!", Toast.LENGTH_SHORT).show();
        }
        if (cursor != null) cursor.close();
    }
}
