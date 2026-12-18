package com.ifpa.manutencaoveiculos.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ifpa.manutencaoveiculos.R;
import com.ifpa.manutencaoveiculos.model.Usuario;
import com.ifpa.manutencaoveiculos.repository.UsuarioRepository;
import java.util.concurrent.Executors;

public class LoginActivity extends AppCompatActivity {
    private EditText edtEmail, edtSenha;
    private final UsuarioRepository usuarioRepo = new UsuarioRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtLoginEmail);
        edtSenha = findViewById(R.id.edtLoginSenha);
        Button btnEntrar = findViewById(R.id.btnEntrar);
        Button btnIrCadastro = findViewById(R.id.btnIrCadastroUsuario);

        btnIrCadastro.setOnClickListener(v ->
                startActivity(new Intent(this, CadastroUsuarioActivity.class)));

        btnEntrar.setOnClickListener(v -> {
            String email = edtEmail.getText().toString().trim();
            String senha = edtSenha.getText().toString().trim();

            if (email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha e-mail e senha.", Toast.LENGTH_SHORT).show();
                return;
            }

            Executors.newSingleThreadExecutor().execute(() -> {
                try {
                    Usuario u = usuarioRepo.autenticar(email, senha);
                    runOnUiThread(() -> {
                        if (u != null) {
                            Intent intent = new Intent(this, MainActivity.class);
                            intent.putExtra("ID_USER", u.getIdUser());
                            intent.putExtra("NOME_USER", u.getNome());
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(this, "Credenciais inválidas.", Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (Exception e) {
                    runOnUiThread(() -> Toast.makeText(this, "Erro de conexão: " + e.getMessage(), Toast.LENGTH_LONG).show());
                }
            });
        });
    }
}