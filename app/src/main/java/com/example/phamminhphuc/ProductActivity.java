package com.example.phamminhphuc;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import com.example.phamminhphuc.api.ApiService;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
public class ProductActivity extends AppCompatActivity {

    private ListView lvProduct;
    private HomeApi adapter;
    private List<Home> productList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);
        lvProduct = findViewById(R.id.listview1);
        productList = new ArrayList<>();
        adapter = new HomeApi(this, productList);
        lvProduct.setAdapter(adapter);
        loadProducts();
    }
    private void loadProducts() {
        ApiService.apiService.getProducts().enqueue(new Callback<List<Home>>() {
            @Override
            public void onResponse(Call<List<Home>> call, Response<List<Home>> response) {
                if (response.isSuccessful()) {
                    productList.clear();
                    productList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(ProductActivity.this, "Error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<List<Home>> call, Throwable t) {
                Toast.makeText(ProductActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
