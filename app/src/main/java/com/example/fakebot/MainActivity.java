package com.example.fakebot;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.fakebot.databinding.ActivityMainBinding;

import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private List<String> respuestas = List.of("Si", "No", "Pregunta de nuevo", "Es muy probable", "No lo creo", "No sé", "Tal vez");


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnSend.setOnClickListener(V -> {
            if (!binding.txtMessage.getText().toString().trim().isEmpty()) {
                generateTextView(binding.txtMessage.getText().toString(), binding.linearlayout, "hum");

                binding.scrollView2.post(() -> binding.scrollView2.fullScroll(View.FOCUS_DOWN));

                binding.txtMessage.setText("");
                binding.txtMessage.requestFocus();

                new android.os.Handler().postDelayed(() -> {
                    String response = generateRandomResponse();
                    generateTextView(response, binding.linearlayout, "bot");

                    binding.scrollView2.post(() -> binding.scrollView2.fullScroll(View.FOCUS_DOWN));

                }, 1000);

            } else {
                Toast.makeText(this, "Debes insertar un mensaje para enviarlo", Toast.LENGTH_SHORT).show();
            }
        });
    }


    public void generateTextView(String text, LinearLayout linearLayout, String type) {
        // Asegurar que el contenedor principal sea vertical
        linearLayout.setOrientation(LinearLayout.VERTICAL);

        // Crear un row que ocupe todo el ancho
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        // Centrar verticalmente los elementos dentro del row
        row.setGravity(Gravity.CENTER_VERTICAL);

        // Crear un TextView para el mensaje
        TextView txtMessage = new TextView(this);
        txtMessage.setText(text);
        txtMessage.setTextSize(22);
        txtMessage.setTextColor(Color.BLACK);


        // Configurar LayoutParams del TextView con margen
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        int marginInDp = (int) (10 * getResources().getDisplayMetrics().density);
        params.setMargins(marginInDp, marginInDp, marginInDp, marginInDp);

        // Configurar según el tipo
        if ("hum".equals(type)) {
            row.setBackgroundColor(Color.parseColor("#D0FDD7")); // verde claro
            row.setGravity(Gravity.END | Gravity.CENTER_VERTICAL); // alineado a la izquierda
        } else if ("bot".equals(type)) {
            row.setBackgroundColor(Color.parseColor("#BDBDBD")); // gris
            row.setGravity(Gravity.START | Gravity.CENTER_VERTICAL); // alineado a la derecha
        }

        // Aplicar LayoutParams al TextView
        txtMessage.setLayoutParams(params);

        // Agregar el TextView al row
        row.addView(txtMessage);

        // Agregar la fila al contenedor principal
        linearLayout.addView(row);
    }




    public String generateRandomResponse(){
        Random random = new Random();
        int index = random.nextInt(respuestas.size());
        return respuestas.get(index);
    }
}