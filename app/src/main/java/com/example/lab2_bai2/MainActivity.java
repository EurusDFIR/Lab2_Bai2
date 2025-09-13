package com.example.lab2_bai2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    EditText etInput;
    RadioGroup rgAlgo;
    RadioButton rbSelection, rbInsertion, rbInterchange;
    Button btnSort, btnClose;
    TextView tvResult;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etInput = findViewById(R.id.etInput);
        rgAlgo = findViewById(R.id.rgAlgo);
        rbSelection = findViewById(R.id.rbSelection);
        rbInsertion = findViewById(R.id.rbInsertion);
        rbInterchange = findViewById(R.id.rbInterchange);
        btnSort = findViewById(R.id.btnSort);
        btnClose = findViewById(R.id.btnClose);
        tvResult = findViewById(R.id.tvResult);

        btnSort.setOnClickListener(v -> {
            String s = etInput.getText().toString().trim();
            if (s.isEmpty()) { Toast.makeText(this, "Nhập dãy số!", Toast.LENGTH_SHORT).show(); return; }

            // tách theo dấu phẩy hoặc khoảng trắng
            String[] parts = s.split("[,\\s]+");
            List<Integer> nums = new ArrayList<>();
            try {
                for (String p : parts) {
                    if (!p.isEmpty()) {
                        nums.add(Integer.parseInt(p));
                    }
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Dãy số không hợp lệ! Vui lòng nhập lại.", Toast.LENGTH_SHORT).show();
                return;
            }
            int[] a = nums.stream().mapToInt(i->i).toArray();

            int checkedId = rgAlgo.getCheckedRadioButtonId();
            if (checkedId == -1) { Toast.makeText(this, "Chọn 1 giải thuật!", Toast.LENGTH_SHORT).show(); return; }

            if (checkedId == R.id.rbSelection)      selectionSort(a);
            else if (checkedId == R.id.rbInsertion)  insertionSort(a);
            else if (checkedId == R.id.rbInterchange) interchangeSort(a);

            tvResult.setText(Arrays.toString(a));
        });

        btnClose.setOnClickListener(v -> finish());
    }

    /* ===== Bước 3: 3 giải thuật đơn giản ===== */

    // Selection Sort: tìm min đưa về đầu dãy
    private void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < a.length; j++)
                if (a[j] < a[minIdx]) minIdx = j;
            if (minIdx != i) swap(a, i, minIdx);
        }
    }

    // Insertion Sort: chèn phần tử i vào đoạn [0..i-1] đã có thứ tự
    private void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i], j = i - 1;
            while (j >= 0 && a[j] > key) { a[j + 1] = a[j]; j--; }
            a[j + 1] = key;
        }
    }

    // Interchange Sort: so cặp và đổi chỗ khi a[j] < a[i]
    private void interchangeSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++)
            for (int j = i + 1; j < a.length; j++)
                if (a[j] < a[i]) swap(a, i, j);
    }

    private void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
}
