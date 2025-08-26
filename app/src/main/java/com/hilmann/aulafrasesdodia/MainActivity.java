package com.hilmann.aulafrasesdodia;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // Atributo
    String[] frases = {
            "Grandes sonhos começam com pequenas atitudes.",
            "A jornada começa com um simples passo. Não tenha medo de fracassar, tenha medo de não tentar.",
            "Você é a energia que traz ao mundo. O mundo precisa do seu brilho.",
            "O sucesso não é sobre sorte, é sobre trabalho árduo e nunca desistir.",
            "Transforme o negativo em motivação. Use-o para impulsionar-se adiante.",
            "Acredite no poder do agora. É o único momento que realmente temos.",
            "A vida é um mosaico de momentos. Faça cada um contar."
    };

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
    }

    public void gerarFrase(View view) {
        TextView texto = findViewById(R.id.textResultado);

        int numeroAleatorio = new Random().nextInt(7);

        texto.setText(frases[numeroAleatorio]);
    }

    public void exibirTodas(View view) {
        TextView texto = findViewById(R.id.textResultado);

        String exibirFrases = "";

        for (String frase : frases) {
            exibirFrases = exibirFrases + frase + "\n\n";
        }

        texto.setText(exibirFrases);
    }
}