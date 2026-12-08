package com.tiilaz.demoapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    // Các điều khiển khai báoowrowr đây
    Button ntuThoat;
    Button nutChao;
    EditText edSayHi;
    //Code ở đây
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Code ở đây
        // Mapping các Id trên file XML vào thành đối tượng trong file Java để lập trình
        ntuThoat = findViewById(R.id.btnThoat);
        //btnThoat là id của điều khiển trên file XML
        //ntuThoat  là biến đối tượng, giúp ta thao tác với điều khiển trên XML
        nutChao = findViewById(R.id.btnChao);
        edSayHi = findViewById(R.id.edHienChaoHoi);

        // Cài đặt lắng nghe và xử lý sự kiện tương tác của người dùng
        //... code ở đây

        // hoặc ta code ở ngoài hàm onCreate
    }

    //Code ở đây
}