package com.example.dogymart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class foodadapter extends ArrayAdapter<String> {

    private final LayoutInflater inflater;

    public foodadapter(@NonNull Context context, @NonNull List<String> foods) {
        super(context, 0, foods);
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Use the ViewHolder pattern for better performance
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(android.R.layout.simple_list_item_1, parent, false);
            holder = new ViewHolder();
            holder.foodTextView = convertView.findViewById(android.R.id.text1);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // Get the food item for the current position
        String food = getItem(position);
        if (food != null) {
            holder.foodTextView.setText(food);
        }

        return convertView;
    }

    // ViewHolder pattern for better performance
    private static class ViewHolder {
        TextView foodTextView;
    }
}
