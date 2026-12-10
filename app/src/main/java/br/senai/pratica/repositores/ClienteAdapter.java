package br.senai.pratica.repositores;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import br.senai.pratica.R;
import br.senai.pratica.models.Cliente;

public class ClienteAdapter
        extends RecyclerView.Adapter<ClienteAdapter.ClienteHolder> {

    private final List<Cliente> dados = new ArrayList<>();

    public ClienteAdapter(List<Cliente> iniciais) {
        dados.addAll(iniciais);
    }

    static class ClienteHolder extends RecyclerView.ViewHolder {
        final TextView tvNome;
        final TextView tvTelefone;

        ClienteHolder(View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvNome);
            tvTelefone = itemView.findViewById(R.id.tvTelefone);
        }
    }

    @NonNull
    @Override
    public ClienteHolder onCreateViewHolder(@NonNull ViewGroup pai, int tipo) {
        View v = LayoutInflater.from(pai.getContext())
                .inflate(R.layout.item_cliente, pai, false);
        return new ClienteHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteHolder h, int posicao) {
        Cliente c = dados.get(posicao);
        h.tvNome.setText(c.getNome());
        h.tvTelefone.setText(c.getTelefone());
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }

    public void atualizar(List<Cliente> novos) {
        dados.clear();
        dados.addAll(novos);
        notifyDataSetChanged();
    }
}
