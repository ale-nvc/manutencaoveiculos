package com.ifpa.manutencaoveiculos.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ifpa.manutencaoveiculos.R;
import com.ifpa.manutencaoveiculos.model.ItemManutencao;
import com.ifpa.manutencaoveiculos.model.Manutencao;
import com.ifpa.manutencaoveiculos.model.Oficina;
import com.ifpa.manutencaoveiculos.model.ServicoPeca;
import com.ifpa.manutencaoveiculos.repository.ManutencaoRepository;
import com.ifpa.manutencaoveiculos.repository.OficinaRepository;
import com.ifpa.manutencaoveiculos.repository.ServicoPecaRepository;
import com.ifpa.manutencaoveiculos.service.PreventivaService;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

public class RegistroManutencaoActivity extends AppCompatActivity {
    private Spinner spnTipo, spnOficina, spnStatus, spnServicoPeca;
    private EditText edtData, edtKm, edtDescricao, edtQtd, edtValorUnit, edtGarantia;
    private TextView txtItens, txtTotal;

    private final Manutencao manutencaoAtual = new Manutencao();
    private final PreventivaService preventivaService = new PreventivaService();
    private final ManutencaoRepository manutencaoRepo = new ManutencaoRepository();
    private final OficinaRepository oficinaRepo = new OficinaRepository();
    private final ServicoPecaRepository servicoRepo = new ServicoPecaRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_manutencao);

        int idVeiculo = getIntent().getIntExtra("ID_VEICULO", 0);
        int kmAtual = getIntent().getIntExtra("KM_ATUAL", 0);
        manutencaoAtual.setFkVeiculoIdVeiculo(idVeiculo);

        spnTipo = findViewById(R.id.spnTipoManutencao);
        spnOficina = findViewById(R.id.spnOficinaManutencao);
        spnStatus = findViewById(R.id.spnStatusManutencao);
        spnServicoPeca = findViewById(R.id.spnServicoPecaItem);

        edtData = findViewById(R.id.edtDataRealizacao);
        edtKm = findViewById(R.id.edtKmRegistro);
        edtDescricao = findViewById(R.id.edtDescricaoGeral);
        edtQtd = findViewById(R.id.edtQtdItem);
        edtValorUnit = findViewById(R.id.edtValorUnitarioItem);
        edtGarantia = findViewById(R.id.edtGarantiaMesesItem);

        txtItens = findViewById(R.id.txtItensAdicionados);
        txtTotal = findViewById(R.id.txtValorTotalManutencao);

        edtData.setText(new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date()));
        edtKm.setText(String.valueOf(kmAtual));

        spnTipo.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Preventiva", "Corretiva"}));
        spnStatus.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Concluída", "Em andamento", "Agendada"}));

        carregarSpinnersDoBanco();

        Button btnAddItem = findViewById(R.id.btnAdicionarItemLista);
        btnAddItem.setOnClickListener(v -> adicionarItem());

        Button btnSalvar = findViewById(R.id.btnFinalizarManutencao);
        btnSalvar.setOnClickListener(v -> salvarManutencao());
    }

    private void carregarSpinnersDoBanco() {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                List<Oficina> oficinas = new ArrayList<>();
                Oficina semOficina = new Oficina();
                semOficina.setIdOficina(0);
                semOficina.setNome("Conta própria (Sem oficina)");
                oficinas.add(semOficina);
                oficinas.addAll(oficinaRepo.listarTodas());

                List<ServicoPeca> servicos = servicoRepo.listarTodos();

                runOnUiThread(() -> {
                    spnOficina.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, oficinas));
                    spnServicoPeca.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, servicos));
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Erro ao carregar listas: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        });
    }

    private void adicionarItem() {
        if (spnServicoPeca.getSelectedItem() == null) {
            Toast.makeText(this, "Cadastre serviços/peças no catálogo primeiro.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            ServicoPeca sp = (ServicoPeca) spnServicoPeca.getSelectedItem();
            int qtd = Integer.parseInt(edtQtd.getText().toString().trim());
            double valorUnit = Double.parseDouble(edtValorUnit.getText().toString().trim());
            int garantia = Integer.parseInt(edtGarantia.getText().toString().trim());
            int kmReg = Integer.parseInt(edtKm.getText().toString().trim());
            String dataReg = edtData.getText().toString().trim();

            ItemManutencao item = new ItemManutencao();
            item.setFkServicoPecaIdServico(sp.getIdServico());
            item.setNomeServicoAuxiliar(sp.getNomeServico());
            item.setQuantidade(qtd);
            item.setValorUnitario(valorUnit);
            item.setGarantiaMeses(garantia);

            preventivaService.preencherPrevisoes(item, sp, kmReg, dataReg);
            manutencaoAtual.adicionarItem(item);

            StringBuilder sb = new StringBuilder();
            for (ItemManutencao i : manutencaoAtual.getItens()) {
                sb.append("• ").append(i.getNomeServicoAuxiliar())
                        .append(" (").append(i.getQuantidade()).append("x R$ ")
                        .append(String.format(Locale.US, "%.2f", i.getValorUnitario())).append(")\n");
            }
            txtItens.setText(sb.toString());
            txtTotal.setText(String.format(Locale.US, "Valor Total: R$ %.2f", manutencaoAtual.getValorTotal()));
            edtValorUnit.setText("");
        } catch (Exception e) {
            Toast.makeText(this, "Verifique quantidade e valor unitário.", Toast.LENGTH_SHORT).show();
        }
    }

    private void salvarManutencao() {
        if (manutencaoAtual.getItens().isEmpty()) {
            Toast.makeText(this, "Adicione pelo menos 1 serviço ou peça.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            manutencaoAtual.setTipoManutencao(spnTipo.getSelectedItem().toString());
            manutencaoAtual.setDataRealizacao(edtData.getText().toString().trim());
            manutencaoAtual.setQuilometragemRegistro(Integer.parseInt(edtKm.getText().toString().trim()));
            manutencaoAtual.setStatus(spnStatus.getSelectedItem().toString());
            manutencaoAtual.setDescricaoGeral(edtDescricao.getText().toString().trim());

            Oficina oficinaSel = (Oficina) spnOficina.getSelectedItem();
            if (oficinaSel != null && oficinaSel.getIdOficina() > 0) {
                manutencaoAtual.setFkOficinaIdOficina(oficinaSel.getIdOficina());
            } else {
                manutencaoAtual.setFkOficinaIdOficina(null);
            }

            Executors.newSingleThreadExecutor().execute(() -> {
                try {
                    if (manutencaoRepo.registrarManutencaoCompleta(manutencaoAtual)) {
                        runOnUiThread(() -> {
                            Toast.makeText(this, "Manutenção registrada com sucesso!", Toast.LENGTH_SHORT).show();
                            finish();
                        });
                    }
                } catch (Exception e) {
                    runOnUiThread(() -> Toast.makeText(this, "Erro ao salvar: " + e.getMessage(), Toast.LENGTH_LONG).show());
                }
            });
        } catch (Exception e) {
            Toast.makeText(this, "Preencha data e quilometragem corretamente.", Toast.LENGTH_SHORT).show();
        }
    }
}