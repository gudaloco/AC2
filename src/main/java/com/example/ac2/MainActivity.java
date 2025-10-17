package com.example.ac2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.Firebase;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private EditText edtFilme, edtDiretor, edtAno, edtGenero, edtNota;
    private CheckBox checkBox;
    private Button buttonSalvar;
    private RecyclerView recyclerFilme;
    private List<Filme> listaFilme = new ArrayList<>();
    private FilmeAdapter adapter;
    private Filme filmeEditando = null;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = FirebaseFirestore.getInstance();
        edtFilme = findViewById(R.id.edtFilme);
        edtDiretor = findViewById(R.id.edtDiretor);
        edtAno = findViewById(R.id.edtAno);
        edtNota = findViewById(R.id.edtNota);
        recyclerFilme = findViewById(R.id.recyclerFilme);
        recyclerFilme.setLayoutManager(new LinearLayoutManager(this));
        adapter = new FilmeAdapter(listaFilme);
        recyclerFilme.setAdapter(adapter);
        findViewById(R.id.buttonSalvar).setOnClickListener(v -> salvarFilme());
        carregarFilmes();
        edtGenero = findViewById(R.id.edtGenero);
        checkBox = findViewById(R.id.checkBox);
        buttonSalvar = findViewById(R.id.buttonSalvar);



    }

    private void carregarFilmes() {
        db.collection("filmes")
                .get()
                .addOnSuccessListener(query -> {
                    listaFilme.clear();
                    for (QueryDocumentSnapshot doc : query) {
                        Filme f = doc.toObject(Filme.class);
                        f.setId(doc.getId());
                        listaFilme.add(f);
                    }
                    adapter.notifyDataSetChanged();
                });

        adapter.setOnItemClickListener(filme -> {
            edtFilme.setText(filme.getNome());
            edtDiretor.setText(filme.getDiretor());
            edtAno.setText(String.valueOf(filme.getAno()));
            edtNota.setText(String.valueOf(filme.getNota()));
            edtGenero.setText(filme.getGenero());
            checkBox.setChecked(filme.getCheck());
            filmeEditando = filme;
            buttonSalvar.setText("Atualizar Filme");
        });

    }

    private void limparCampos() {
        edtFilme.setText("");
        edtDiretor.setText("");
        edtAno.setText("");
        edtNota.setText("");
        edtGenero.setText("");
        filmeEditando = null;
        ((Button) findViewById(R.id.buttonSalvar)).setText("Salvar Filme");
    }

    private void salvarFilme() {
            String nome = edtFilme.getText().toString().trim();
            String diretor = edtDiretor.getText().toString().trim();
            String genero = edtGenero.getText().toString().trim();
            String anoStr = edtAno.getText().toString().trim();
            String notaStr = edtNota.getText().toString().trim();
            boolean jaViu = checkBox.isChecked();

            if (nome.isEmpty() || diretor.isEmpty() || genero.isEmpty() || anoStr.isEmpty() || notaStr.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            int ano = Integer.parseInt(anoStr);
            int nota = Integer.parseInt(notaStr);

            if (filmeEditando == null) {
                // Novo filme
                Filme filme = new Filme(null, nome, diretor, ano, nota, genero, jaViu);
                db.collection("filmes")
                        .add(filme)
                        .addOnSuccessListener(doc -> {
                            filme.setId(doc.getId());
                            Toast.makeText(this, "Filme salvo!", Toast.LENGTH_SHORT).show();
                            limparCampos();
                            carregarFilmes();
                        });
            } else {
                filmeEditando.setNome(nome);
                filmeEditando.setDiretor(diretor);
                filmeEditando.setAno(ano);
                filmeEditando.setNota(nota);
                filmeEditando.setGenero(genero);
                filmeEditando.setCheck(jaViu);

                db.collection("filmes").document(filmeEditando.getId())
                        .set(filmeEditando)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(this, "Filme atualizado!", Toast.LENGTH_SHORT).show();
                            limparCampos();
                            carregarFilmes();
                            filmeEditando = null;
                        });
            }
    }
    private void excluirFilme(Filme filme, int position) {
        db.collection("filmes").document(filme.getId())
                .delete()
                .addOnSuccessListener(aVoid -> {
                    listaFilme.remove(position);
                });

    }
}