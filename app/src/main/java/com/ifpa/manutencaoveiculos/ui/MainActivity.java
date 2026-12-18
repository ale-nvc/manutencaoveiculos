package com.ifpa.manutencaoveiculos.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ifpa.manutencaoveiculos.R;
import com.ifpa.manutencaoveiculos.model.Veiculo;
import com.ifpa.manutencaoveiculos.repository.VeiculoRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    private int idUser;
    private ListView listViewVeiculos;
    private final VeiculoRepository veiculoRepo = new VeiculoRepository();
    private List<Veiculo> listaVeiculos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        idUser = getIntent().getIntExtra("ID_USER", 0);
        String nomeUser = getIntent().getStringExtra("NOME_USER");

        TextView txtBoasVindas = findViewById(R.id.txtBoasVindas);
        txtBoasVindas.setText("Olá, " + (nomeUser != null ? nomeUser : "Condutor") + "!");

        listViewVeiculos = findViewById(R.id.listViewVeiculos);
        Button btnNovoVeiculo = findViewById(R.id.btnNovoVeiculo);
        Button btnOficinas = findViewById(R.id.btnGerenciarOficinas);
        Button btnServicos = findViewById(R.id.btnCatalogoServicos);

        btnNovoVeiculo.setOnClickListener(v -> {
            Intent i = new Intent(this, CadastroVeiculoActivity.class);
            i.putExtra("ID_USER", idUser);
            startActivity(i);
        });

        btnOficinas.setOnClickListener(v -> startActivity(new Intent(this, OficinaActivity.class)));
        btnServicos.setOnClickListener(v -> startActivity(new Intent(this, ServicoPecaActivity.class)));

        listViewVeiculos.setOnItemClickListener((parent, view, position, id) -> {
            Veiculo selecionado = listaVeiculos.get(position);
            Intent i = new Intent(this, HistoricoManutencaoActivity.class);
            i.putExtra("ID_VEICULO", selecionado.getIdVeiculo());
            i.putExtra("DESC_VEICULO", selecionado.obterDescricaoResumo());
            i.putExtra("KM_ATUAL", selecionado.getQuilometragemAtual());
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarVeiculos();
    }

    private void carregarVeiculos() {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                listaVeiculos = veiculoRepo.listarPorUsuario(idUser);
                List<String> descricoes = new ArrayList<>();
                for (Veiculo v : listaVeiculos) {
                    descricoes.add(v.obterDescricaoResumo());
                }
                runOnUiThread(() -> {
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, descricoes);
                    listViewVeiculos.setAdapter(adapter);
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Erro ao carregar veículos: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        });
    }
}