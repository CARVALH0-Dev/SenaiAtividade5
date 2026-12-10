package br.senai.pratica.repositores;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import br.senai.pratica.DbHelper;
import br.senai.pratica.models.Cliente;

public class DAO{

    public final DbHelper dbHelper;

    public DAO(Context context) {
        this.dbHelper = new DbHelper(context);
    }

    public void adicionar(String nome, String telefone){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nome", nome);
        values.put("telefone", telefone);

        db.insert("Clientes", null, values);
        db.close();
    }

    public List<Cliente> listar() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, nome, telefone FROM Clientes ORDER BY nome ", null);

        List<Cliente> lista = new ArrayList<>();

        while (c.moveToNext()){
            int id = c.getInt(0);
            String nome = c.getString(1);
            String telefone = c.getString(2);
            lista.add(new Cliente(id, nome, telefone));
        }

        c.close();
        db.close();
        return lista;
    }
}
