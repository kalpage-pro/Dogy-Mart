package com.example.dogymart;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.ByteArrayInputStream;
import java.util.List;

public class productadapter extends ArrayAdapter<product> {
    private final Context context;
    private final List<product> products;

    public productadapter(Context context, List<product> products) {
        super(context, R.layout.list_item, products);
        this.context = context;
        this.products = products;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        }

        product product = products.get(position);

        TextView txtName = convertView.findViewById(R.id.txtName);
        TextView txtPrice = convertView.findViewById(R.id.txtPrice);
        TextView txtCategory = convertView.findViewById(R.id.txtCategory);
        ImageView imgProductItem = convertView.findViewById(R.id.imgProductItem);

        txtName.setText(product.getName());
        txtPrice.setText("$" + product.getPrice());
        txtCategory.setText(product.getCategory());

        if (product.getImage() != null) {
            ByteArrayInputStream inputStream = new ByteArrayInputStream(product.getImage());
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
            imgProductItem.setImageBitmap(bitmap);
        } else {
            imgProductItem.setImageResource(R.drawable.image); // Ensure you have this placeholder image
        }

        return convertView;
    }
}


