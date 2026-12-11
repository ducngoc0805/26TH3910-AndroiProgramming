package edu.android.appcong;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextA;
    private EditText editTextB;
    private Button buttonTinh;
    private TextView tvKetQua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextA = findViewById(R.id.editTextA);
        editTextB = findViewById(R.id.editTextB);
        buttonTinh = findViewById(R.id.buttonTinh);
        tvKetQua = findViewById(R.id.tvKetQua);

        buttonTinh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sA = editTextA.getText().toString().trim();
                String sB = editTextB.getText().toString().trim();

                if (sA.isEmpty() || sB.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Hãy nhập đủ 2 số", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double a = Double.parseDouble(sA);
                    double b = Double.parseDouble(sB);
                    double kq = a + b;
                    tvKetQua.setText(String.valueOf(kq));
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Số nhập vào chưa đúng", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
