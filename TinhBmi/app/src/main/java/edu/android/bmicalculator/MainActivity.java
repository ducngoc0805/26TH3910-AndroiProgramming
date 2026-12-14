package edu.android.bmicalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void tinhBMI(View view) {
        EditText etCanNang = findViewById(R.id.etCanNang);
        EditText etChieuCao = findViewById(R.id.etChieuCao);
        TextView tvChiSoBMI = findViewById(R.id.tvChiSoBMI);
        TextView tvNhanXet = findViewById(R.id.tvNhanXet);

        String sCanNang = etCanNang.getText().toString().trim();
        String sChieuCao = etChieuCao.getText().toString().trim();

        if (sCanNang.isEmpty() || sChieuCao.isEmpty()) {
            Toast.makeText(this, "Hãy nhập đủ cân nặng và chiều cao", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double canNang = Double.parseDouble(sCanNang);
            double chieuCaoCm = Double.parseDouble(sChieuCao);

            if (canNang <= 0 || chieuCaoCm <= 0) {
                Toast.makeText(this, "Giá trị phải lớn hơn 0", Toast.LENGTH_SHORT).show();
                return;
            }

            double chieuCaoM = chieuCaoCm / 100.0;
            double bmi = canNang / (chieuCaoM * chieuCaoM);

            tvChiSoBMI.setText(String.format(Locale.US, "BMI: %.2f", bmi));
            tvNhanXet.setText(danhGiaBMI(bmi));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Số nhập vào không hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    private String danhGiaBMI(double bmi) {
        if (bmi < 18.5) {
            return "Gầy (Cân nặng thấp)";
        } else if (bmi < 25.0) {
            return "Bình thường";
        } else if (bmi < 30.0) {
            return "Thừa cân (Tiền béo phì)";
        } else if (bmi < 35.0) {
            return "Béo phì độ I";
        } else if (bmi < 40.0) {
            return "Béo phì độ II";
        } else {
            return "Béo phì độ III";
        }
    }
}
