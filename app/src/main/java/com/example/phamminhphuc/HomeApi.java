package com.example.phamminhphuc;
import android.view.View;
import android.content.Intent;
import android.widget.ArrayAdapter;
import android.view.ViewGroup;
import com.squareup.picasso.Picasso;
import android.widget.ImageView;
import android.content.Context;
import android.widget.TextView;
import android.view.LayoutInflater;
import java.util.List;
public class HomeApi extends ArrayAdapter<Home> {
    public HomeApi(Context context, List<Home> products) {
        super(context, 0, products);
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item, parent, false);
        }
        Home product = getItem(position);
        TextView title = convertView.findViewById(R.id.food);
        TextView price = convertView.findViewById(R.id.price);
        ImageView image = convertView.findViewById(R.id.image);
        title.setText(product.getTitle());
        price.setText(String.valueOf(product.getPrice()));
        Picasso.get().load(product.getImage()).into(image);

        convertView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), DetailActivity.class);
                intent.putExtra("product", product);
                getContext().startActivity(intent);
            }
        });
        return convertView;
    }

}
