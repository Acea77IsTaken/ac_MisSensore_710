package com.example.ac_missensores_710;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView listaSensores;


    private SensorManager gestorSensores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listaSensores = findViewById(R.id.listaSensores);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        cargarSensores();


    }

    private void cargarSensores() {
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        List<String> nombreSensores = new ArrayList<>();
        List<String> ids = new ArrayList<>();
        List<String> versions = new ArrayList<>();
        List<String> types = new ArrayList<>();

        for (Sensor sensor : lista)
        {
            nombreSensores.add(sensor.getName());
            ids.add("id sensor:"+String.valueOf(sensor.getId()));
            versions.add("version sensor:"+String.valueOf(sensor.getVersion()));
            types.add("tipo sensor:"+String.valueOf(sensor.getType()));

        }

        listaSensores.setLayoutManager(new GridLayoutManager(this,2));
        myAdapter adapter = new myAdapter(this, nombreSensores,ids,versions,types);
        listaSensores.setAdapter(adapter);
    }


}