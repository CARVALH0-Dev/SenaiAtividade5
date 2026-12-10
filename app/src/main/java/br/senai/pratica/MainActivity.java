package br.senai.pratica;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import br.senai.pratica.repositores.ClienteAdapter;
import br.senai.pratica.repositores.ClienteValidador;
import br.senai.pratica.repositores.DAO;
import br.senai.pratica.repositores.DadosInvalidosException;

public class MainActivity extends AppCompatActivity {

    private final DAO dao = new DAO(this);
    private TextInputEditText etNome;
    private TextInputEditText etTelefone;
    private MaterialButton butaoSalvar;
    private ClienteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etNome = findViewById(R.id.editNome);
        etTelefone = findViewById(R.id.editTelefone);
        butaoSalvar = findViewById(R.id.buttonSalvar);

        RecyclerView rv = findViewById(R.id.rvClientes);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ClienteAdapter(dao.listar());
        rv.setAdapter(adapter);

        butaoSalvar.setOnClickListener(v -> {
            CharSequence nomeCs = etNome.getText();
            CharSequence telCs = etTelefone.getText();
            String nome = nomeCs != null ? nomeCs.toString().trim() : "";
            String tel = telCs != null ? telCs.toString().trim() : "";

            try {
                ClienteValidador.validar(nome, tel);
                dao.adicionar(nome, tel);
                adapter.atualizar(dao.listar());
                etNome.setText("");
                etTelefone.setText("");
                Toast.makeText(this, "Cliente salvo", Toast.LENGTH_SHORT).show();
            } catch (DadosInvalidosException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
