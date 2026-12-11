package com.example.campofresco;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// Sensores: acelerómetro y sensor de luz
public class SensoresActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private TextView tvAcelerometro, tvLuz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sensores);
        tvAcelerometro = findViewById(R.id.tvAcelerometro);
        tvLuz = findViewById(R.id.tvLuz);
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        Sensor acel = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        Sensor luz = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
        if (acel != null) sensorManager.registerListener(this, acel, SensorManager.SENSOR_DELAY_NORMAL);
        if (luz != null) sensorManager.registerListener(this, luz, SensorManager.SENSOR_DELAY_NORMAL);
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            tvAcelerometro.setText(String.format(
                    "Acelerómetro:\nX: %.2f  Y: %.2f  Z: %.2f",
                    event.values[0], event.values[1], event.values[2]));
        } else if (event.sensor.getType() == Sensor.TYPE_LIGHT) {
            tvLuz.setText(String.format("Sensor de luz: %.1f lx", event.values[0]));
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) { }
}