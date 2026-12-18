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
import com.ifpa.manutencaoveiculos.repository.ManutencaoRepository;
import java.util.List;
import java.util.concurrent.Executors;

public class HistoricoManutencaoActivity extends AppCompatActivity {
    private int idVeiculo;
    private int kmAtual;
    private ListView listViewHistorico;
    private final ManutencaoRepository manutencaoRepo = new ManutencaoRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico_manutencao);

        idVeiculo = getIntent().getIntExtra("ID_VEICULO", 0);
        kmAtual = getIntent().getIntExtra("KM_ATUAL", 0);
        String descVeiculo = getIntent().getStringExtra("DESC_VEICULO");

        TextView txtTitulo = findViewById(R.id.txtTituloVeiculoHistorico);
        txtTitulo.setText(descVeiculo);

        listViewHistorico = findViewById(R.id.listViewHistoricoManutencao);
        Button btnNova = findViewById(R.id.btnNovaManutencao);

        btnNova.setOnClickListener(v -> {
            Intent i = new Intent(this, RegistroManutencaoActivity.class);
            i.putExtra("ID_VEICULO", idVeiculo);
            i.putExtra("KM_ATUAL", kmAtual);
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarHistorico();
    }

    private void carregarHistorico() {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                List<String> historico = manutencaoRepo.listarHistoricoDetalhadoPorVeiculo(idVeiculo);
                runOnUiThread(() -> listViewHistorico.setAdapter(
                        new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, historico)));
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Erro ao carregar histórico: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        });
    }
}