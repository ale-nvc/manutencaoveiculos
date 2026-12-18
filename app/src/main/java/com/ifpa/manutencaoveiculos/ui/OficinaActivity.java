package com.ifpa.manutencaoveiculos.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ifpa.manutencaoveiculos.R;
import com.ifpa.manutencaoveiculos.model.Oficina;
import com.ifpa.manutencaoveiculos.repository.OficinaRepository;
import java.util.List;
import java.util.concurrent.Executors;

public class OficinaActivity extends AppCompatActivity {
    private EditText edtNome, edtCnpj, edtEndereco, edtEspecialidade, edtTelefone;
    private ListView listViewOficinas;
    private final OficinaRepository oficinaRepo = new OficinaRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_oficina);

        edtNome = findViewById(R.id.edtOficinaNome);
        edtCnpj = findViewById(R.id.edtOficinaCnpj);
        edtEndereco = findViewById(R.id.edtOficinaEndereco);
        edtEspecialidade = findViewById(R.id.edtOficinaEspecialidade);
        edtTelefone = findViewById(R.id.edtOficinaTelefone);
        listViewOficinas = findViewById(R.id.listViewOficinas);
        Button btnSalvar = findViewById(R.id.btnSalvarOficina);

        btnSalvar.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            if (nome.isEmpty()) {
                Toast.makeText(this, "Informe o nome da oficina.", Toast.LENGTH_SHORT).show();
                return;
            }
            Oficina o = new Oficina(nome, edtCnpj.getText().toString().trim(),
                    edtEndereco.getText().toString().trim(),
                    edtEspecialidade.getText().toString().trim(),
                    edtTelefone.getText().toString().trim());

            Executors.newSingleThreadExecutor().execute(() -> {
                try {
                    if (oficinaRepo.inserir(o)) {
                        runOnUiThread(() -> {
                            edtNome.setText("");
                            edtCnpj.setText("");
                            edtEndereco.setText("");
                            edtEspecialidade.setText("");
                            edtTelefone.setText("");
                            Toast.makeText(this, "Oficina cadastrada!", Toast.LENGTH_SHORT).show();
                            carregarOficinas();
                        });
                    }
                } catch (Exception e) {
                    runOnUiThread(() -> Toast.makeText(this, "Erro: " + e.getMessage(), Toast.LENGTH_LONG).show());
                }
            });
        });

        carregarOficinas();
    }

    private void carregarOficinas() {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                List<Oficina> lista = oficinaRepo.listarTodas();
                runOnUiThread(() -> listViewOficinas.setAdapter(
                        new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista)));
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Erro ao listar: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        });
    }
}