package com.tiilaz.demoapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    //Code ở đây
    // Các điều khiển khai báo ở đây
    Button ntuThoat;
    Button nutChao;
    EditText edSayHi;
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
        nutChao.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Code xử lý khi user nhấn nút Chào
                // Gán Họ tên vào ô Hiện tên
                edSayHi.setText("Mai Cường Thọ");
            }
        });
        // hoặc ta code ở ngoài hàm onCreate
    }
    //Code ở đây
    // Đây là hàm sẽ được gọi, theo qui định trong tệp giao diện XML
    // có thuộc tính onClick = hamKetThuc
    public void hamKetThuc(View v) {
           finish();  // Hàm có sẵn của Android
    }

}