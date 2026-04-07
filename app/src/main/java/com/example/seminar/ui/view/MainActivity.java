package com.example.seminar.ui.view;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.seminar.R;
import com.example.seminar.viewmodel.MainViewModel;

public class MainActivity extends AppCompatActivity {

    private MainViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Khởi tạo ViewModel
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        // Quan sát dữ liệu từ ViewModel
        viewModel.getDataResult().observe(this, resource -> {
            switch (resource.status) {
                case LOADING:
                    Log.d("MainActivity", "Đang tải dữ liệu...");
                    break;
                case SUCCESS:
                    Log.d("MainActivity", "Thành công: " + resource.data);
                    Toast.makeText(this, "Data: " + resource.data, Toast.LENGTH_SHORT).show();
                    break;
                case ERROR:
                    Log.e("MainActivity", "Lỗi: " + resource.message);
                    Toast.makeText(this, "Error: " + resource.message, Toast.LENGTH_SHORT).show();
                    break;
            }
        });

        // Gọi hàm load dữ liệu mẫu
        viewModel.loadData();
    }
}