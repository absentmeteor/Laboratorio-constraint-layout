package co.edu.unipiloto.constraintlayout;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btnEj1 = findViewById(R.id.btnEj1);
        Button btnEj2 = findViewById(R.id.btnEj2);
        Button btnEj3 = findViewById(R.id.btnEj3);
        Button btnEj4 = findViewById(R.id.btnEj4);
        Button btnEmail = findViewById(R.id.btnEmail);
        Button btnSolicitud = findViewById(R.id.btnSolicitud);

        btnEj1.setOnClickListener(v ->
                startActivity(new Intent(this, Ejercicio1Activity.class)));
        btnEj2.setOnClickListener(v ->
                startActivity(new Intent(this, Ejercicio2Activity.class)));
        btnEj3.setOnClickListener(v ->
                startActivity(new Intent(this, Ejercicio3Activity.class)));
        btnEj4.setOnClickListener(v ->
                startActivity(new Intent(this, Ejercicio4Activity.class)));
        btnEmail.setOnClickListener(v ->
                startActivity(new Intent(this, EmailActivity.class)));
        btnSolicitud.setOnClickListener(v ->
                startActivity(new Intent(this, SolicitudActivity.class)));
    }
}