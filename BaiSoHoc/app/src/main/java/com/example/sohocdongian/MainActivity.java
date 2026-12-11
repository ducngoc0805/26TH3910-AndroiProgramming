package com.example.sohocdongian;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtA;
    private EditText edtB;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        tvResult = findViewById(R.id.tvResult);
    }

    private Double parseInput(EditText edt) {
        String s = edt.getText().toString().trim();
        if (s.isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public void Xuly_Cong(View view) {
        Double soA = parseInput(edtA);
        Double soB = parseInput(edtB);
        if (soA == null || soB == null) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ số A và B", Toast.LENGTH_SHORT).show();
            return;
        }
        double ketQua = soA + soB;
        tvResult.setText(String.valueOf(ketQua));
    }

    public void Xuly_Tru(View view) {
        Double soA = parseInput(edtA);
        Double soB = parseInput(edtB);
        if (soA == null || soB == null) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ số A và B", Toast.LENGTH_SHORT).show();
            return;
        }
        double ketQua = soA - soB;
        tvResult.setText(String.valueOf(ketQua));
    }

    public void Xuly_Nhan(View view) {
        Double soA = parseInput(edtA);
        Double soB = parseInput(edtB);
        if (soA == null || soB == null) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ số A và B", Toast.LENGTH_SHORT).show();
            return;
        }
        double ketQua = soA * soB;
        tvResult.setText(String.valueOf(ketQua));
    }

    public void Xuly_Chia(View view) {
        Double soA = parseInput(edtA);
        Double soB = parseInput(edtB);
        if (soA == null || soB == null) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ số A và B", Toast.LENGTH_SHORT).show();
            return;
        }
        if (soB == 0) {
            Toast.makeText(this, "Không thể chia cho 0", Toast.LENGTH_SHORT).show();
            return;
        }
        double ketQua = soA / soB;
        tvResult.setText(String.valueOf(ketQua));
    }
}
