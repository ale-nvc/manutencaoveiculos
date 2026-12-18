package com.ifpa.manutencaoveiculos.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ifpa.manutencaoveiculos.R;
import com.ifpa.manutencaoveiculos.model.Veiculo;
import com.ifpa.manutencaoveiculos.repository.VeiculoRepository;
import java.util.concurrent.Executors;

public class CadastroVeiculoActivity extends AppCompatActivity {
    private EditText edtPlaca, edtMarca, edtModelo, edtAno, edtKm;
    private Spinner spnTipo, spnCombustivel;
    private final VeiculoRepository veiculoRepo = new VeiculoRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_veiculo);

        int idUser = getIntent().getIntExtra("ID_USER", 0);

        edtPlaca = findViewById(R.id.edtPlaca);
        edtMarca = findViewById(R.id.edtMarca);
        edtModelo = findViewById(R.id.edtModelo);
        edtAno = findViewById(R.id.edtAnoFabricacao);
        edtKm = findViewById(R.id.edtKmAtual);
        spnTipo = findViewById(R.id.spnTipoVeiculo);
        spnCombustivel = findViewById(R.id.spnCombustivel);
        Button btnSalvar = findViewById(R.id.btnSalvarVeiculo);

        spnTipo.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Carro", "Moto", "Utilitário", "Caminhão"}));
        spnCombustivel.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Flex", "Gasolina", "Etanol", "Diesel", "Elétrico"}));

        btnSalvar.setOnClickListener(v -> {
            try {
                String placa = edtPlaca.getText().toString().trim().toUpperCase();
                String marca = edtMarca.getText().toString().trim();
                String modelo = edtModelo.getText().toString().trim();
                int ano = Integer.parseInt(edtAno.getText().toString().trim());
                int km = Integer.parseInt(edtKm.getText().toString().trim());
                String tipo = spnTipo.getSelectedItem().toString();
                String comb = spnCombustivel.getSelectedItem().toString();

                if (placa.isEmpty() || marca.isEmpty() || modelo.isEmpty()) {
                    Toast.makeText(this, "Preencha todos os campos.", Toast.LENGTH_SHORT).show();
                    return;
                }

                Veiculo veiculo = new Veiculo(placa, marca, modelo, ano, tipo, comb, km, idUser);
                Executors.newSingleThreadExecutor().execute(() -> {
                    try {
                        if (veiculoRepo.inserir(veiculo)) {
                            runOnUiThread(() -> {
                                Toast.makeText(this, "Veículo salvo!", Toast.LENGTH_SHORT).show();
                                finish();
                            });
                        }
                    } catch (Exception e) {
                        runOnUiThread(() -> Toast.makeText(this, "Erro: " + e.getMessage(), Toast.LENGTH_LONG).show());
                    }
                });
            } catch (NumberFormatException ex) {
                Toast.makeText(this, "Ano e Quilometragem devem ser números.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}