package com.example.phamminhphuc;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.squareup.picasso.Picasso;
public class DetailActivity extends AppCompatActivity {
    private Button trove;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        Home product = (Home) getIntent().getSerializableExtra("product");
        TextView title = findViewById(R.id.foodtitleTextView);
        TextView price = findViewById(R.id.priceTextView);
        ImageView image = findViewById(R.id.imageView);
        TextView description = findViewById(R.id.detailTextView);
        title.setText(product.getTitle());
        price.setText(String.valueOf(product.getPrice()));
        description.setText(product.getDescription());
        Picasso.get().load(product.getImage()).into(image);
        trove = findViewById(R.id.huymuahang);
        trove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


    }
}