package com.ifpa.manutencaoveiculos.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ifpa.manutencaoveiculos.R;
import com.ifpa.manutencaoveiculos.model.Usuario;
import com.ifpa.manutencaoveiculos.repository.UsuarioRepository;
import java.util.concurrent.Executors;

public class CadastroUsuarioActivity extends AppCompatActivity {
    private EditText edtNome, edtEmail, edtSenha, edtTel;
    private final UsuarioRepository usuarioRepo = new UsuarioRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_usuario);

        edtNome = findViewById(R.id.edtCadNome);
        edtEmail = findViewById(R.id.edtCadEmail);
        edtSenha = findViewById(R.id.edtCadSenha);
        edtTel = findViewById(R.id.edtCadTel);
        Button btnSalvar = findViewById(R.id.btnSalvarUsuario);

        btnSalvar.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String senha = edtSenha.getText().toString().trim();
            String tel = edtTel.getText().toString().trim();

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha os campos obrigatórios (*).", Toast.LENGTH_SHORT).show();
                return;
            }

            Usuario novo = new Usuario(nome, email, senha, tel);
            Executors.newSingleThreadExecutor().execute(() -> {
                try {
                    boolean ok = usuarioRepo.cadastrar(novo);
                    runOnUiThread(() -> {
                        if (ok) {
                            Toast.makeText(this, "Usuário cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
                            finish();
                        }
                    });
                } catch (Exception e) {
                    runOnUiThread(() -> Toast.makeText(this, "Erro ao cadastrar: " + e.getMessage(), Toast.LENGTH_LONG).show());
                }
            });
        });
    }
}