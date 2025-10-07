package com.example.ac_missensores_710;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class myAdapter extends RecyclerView.Adapter<myAdapter.ViewHolder> {
    private List<String> nombres;
    private List<String> ids;
    private List<String> versions;
    private List<String> tipos;
    private LayoutInflater mInflater;


    // data is passed into the constructor
    myAdapter(Context context, List<String> nombres, List<String> id, List<String> version, List<String> tipo) {
        this.mInflater = LayoutInflater.from(context);
        this.nombres = nombres;
        this.ids = id;
        this.versions = version;
        this.tipos = tipo;

    }

    // inflates the row layout from xml when needed
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.item_card_view, parent, false);

        return new ViewHolder(view) {
            @Override
            public void onClick(View v) {

            }
        };
    }

    // binds the data to the TextView in each row
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        String nombre = nombres.get(position);
        String id = ids.get(position);
        String version = versions.get(position);
        String tipo = tipos.get(position);

        holder.SensorName.setText(nombre);
        holder.SensorId.setText(id);
        holder.SensorVersion.setText(version);
        holder.SensorType.setText(tipo);
    }

    // total number of rows
    @Override
    public int getItemCount() {
        return nombres.size();
    }


    // stores and recycles views as they are scrolled off screen
    public abstract static class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView SensorName;
        TextView SensorId;
        TextView SensorVersion;
        TextView SensorType;

        ViewHolder(View itemView) {
            super(itemView);
            SensorName = itemView.findViewById(R.id.SensorName);
            SensorId = itemView.findViewById(R.id.SensorID);
            SensorVersion = itemView.findViewById(R.id.SensorVersion);
            SensorType = itemView.findViewById(R.id.SensorType);
            itemView.setOnClickListener(this);
        }


    }



}
