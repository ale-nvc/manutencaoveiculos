package com.ifpa.manutencaoveiculos.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ifpa.manutencaoveiculos.R;
import com.ifpa.manutencaoveiculos.model.ServicoPeca;
import com.ifpa.manutencaoveiculos.repository.ServicoPecaRepository;
import java.util.List;
import java.util.concurrent.Executors;

public class ServicoPecaActivity extends AppCompatActivity {
    private EditText edtNome, edtCategoria, edtKm, edtMeses;
    private ListView listView;
    private final ServicoPecaRepository repo = new ServicoPecaRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_servico_peca);

        edtNome = findViewById(R.id.edtNomeServico);
        edtCategoria = findViewById(R.id.edtCategoriaServico);
        edtKm = findViewById(R.id.edtIntervaloKm);
        edtMeses = findViewById(R.id.edtIntervaloMeses);
        listView = findViewById(R.id.listViewServicosPecas);
        Button btnSalvar = findViewById(R.id.btnSalvarServicoPeca);

        btnSalvar.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            String cat = edtCategoria.getText().toString().trim();
            if (nome.isEmpty() || cat.isEmpty()) {
                Toast.makeText(this, "Preencha nome e categoria.", Toast.LENGTH_SHORT).show();
                return;
            }

            String kmStr = edtKm.getText().toString().trim();
            String mesesStr = edtMeses.getText().toString().trim();
            Integer km = kmStr.isEmpty() ? null : Integer.parseInt(kmStr);
            Integer meses = mesesStr.isEmpty() ? null : Integer.parseInt(mesesStr);

            ServicoPeca sp = new ServicoPeca(nome, cat, km, meses);
            Executors.newSingleThreadExecutor().execute(() -> {
                try {
                    if (repo.inserir(sp)) {
                        runOnUiThread(() -> {
                            edtNome.setText("");
                            edtCategoria.setText("");
                            edtKm.setText("");
                            edtMeses.setText("");
                            Toast.makeText(this, "Item salvo no catálogo!", Toast.LENGTH_SHORT).show();
                            carregarCatalogo();
                        });
                    }
                } catch (Exception e) {
                    runOnUiThread(() -> Toast.makeText(this, "Erro: " + e.getMessage(), Toast.LENGTH_LONG).show());
                }
            });
        });

        carregarCatalogo();
    }

    private void carregarCatalogo() {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                List<ServicoPeca> lista = repo.listarTodos();
                runOnUiThread(() -> listView.setAdapter(
                        new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista)));
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Erro ao listar: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        });
    }
}