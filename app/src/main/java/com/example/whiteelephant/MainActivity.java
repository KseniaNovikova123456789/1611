package com.example.whiteelephant;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }


    public void AlertDialog(String title, String message) {

        AlertDialog.Builder builder =
                new AlertDialog.Builder(MainActivity.this);

        builder.setTitle(title)
                .setMessage(message)
                .setCancelable(false)
                .setNegativeButton("OK",
                        (dialog, which) -> dialog.cancel());

        AlertDialog alert = builder.create();
        alert.show();
    }

    public void OnArrange(View view) {

        EditText fio = findViewById(R.id.fio);
        EditText phone = findViewById(R.id.phone);
        EditText adress = findViewById(R.id.adress);

        if (fio.getText().toString().trim().isEmpty()) {

            AlertDialog("Уведомление",
                    "Пожалуйста, укажите Фамилию, Имя и Отчество.");

        } else if (phone.getText().toString().trim().isEmpty()) {

            AlertDialog("Уведомление",
                    "Пожалуйста, укажите номер телефона.");

        } else if (adress.getText().toString().trim().isEmpty()) {

            AlertDialog("Уведомление",
                    "Пожалуйста, укажите адрес доставки.");
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}