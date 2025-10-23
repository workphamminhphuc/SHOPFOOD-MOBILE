package com.example.phamminhphuc;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.example.phamminhphuc.api.ApiService;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Callback;
import retrofit2.Call;
import retrofit2.Response;
public class MainActivity extends AppCompatActivity {

    private EditText username;
    private EditText password;
    private Button loginButton;
    private Button registerButton;
    private List<User> mListUser;
    private User mUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.editTextText);
        password = findViewById(R.id.editTextTextPassword);
        loginButton = findViewById(R.id.btnHome);
        registerButton = findViewById(R.id.register); // Kết nối nút đăng ký với giao diện
        mListUser = new ArrayList<>();
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clickLogin();
            }

        });
        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(getApplicationContext(), RegisterActivity.class);
                startActivity(it);
            }
        });
        getListUsers();
    }

    private void clickLogin() {
        String strUsername = username.getText().toString().trim();
        String strPassword = password.getText().toString().trim();

        if (mListUser == null || mListUser.isEmpty()) {
            return;
        }
        boolean isHasUser = false;
        for (User user : mListUser) {
            if (strUsername.equals(user.getUsername()) && strPassword.equals(user.getPassword())) {
                isHasUser = true;
                mUser = user;
                break;
            }
        }
        if (isHasUser) {
            // MainActivity
            Intent intent = new Intent(MainActivity.this, ProductActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("object_user", mUser);
            intent.putExtras(bundle);
            startActivity(intent);
        } else {
            Toast.makeText(MainActivity.this, "Tài khoản hoặc mật khẩu không chính xác", Toast.LENGTH_SHORT).show();

        }
    }
    private void getListUsers() {
        ApiService.apiService.getListUsers("desc").enqueue(new Callback<List<User>>() {
            @Override
            public void onResponse(Call<List<User>> call, Response<List<User>> response) {
                mListUser = response.body();
                Log.e("List User", mListUser.size() + "");
            }

            @Override
            public void onFailure(Call<List<User>> call, Throwable t) {
                Toast.makeText(MainActivity.this,"Không gọi được API", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

