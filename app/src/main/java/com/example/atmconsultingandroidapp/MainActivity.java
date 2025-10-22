package com.example.atmconsultingandroidapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.atmconsultingandroidapp.databinding.ActivityMainBinding;

public class MainActivity extends Activity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.empresaId.setOnClickListener(view -> {
                irParaEmpresaActivity(view);
        });

        binding.clienteId.setOnClickListener(view -> {
                irParaClienteActivity(view);
        });

        binding.servicoId.setOnClickListener(view -> {
                irParaServicosActivity(view);
        });

        binding.contatoId.setOnClickListener(view -> {
                irParaContatoActivity(view);
        });





    }

    public void irParaEmpresaActivity(View view) {
        Intent intent = new Intent(this, EmpresaActivity.class);
        startActivity(intent);
    }

    public void irParaServicosActivity(View view) {
        Intent intent = new Intent(this, ServicosActivity.class);
        startActivity(intent);
    }

    public void irParaClienteActivity(View view) {
        Intent intent = new Intent(this, ClienteActivity.class);
        startActivity(intent);
    }

    public void irParaContatoActivity(View view) {
        Intent intent = new Intent(this, ContatoActivity.class);
        startActivity(intent);

    }
}