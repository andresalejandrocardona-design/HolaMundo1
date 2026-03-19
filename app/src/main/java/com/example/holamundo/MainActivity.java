package com.example.holamundo;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    private static final long SCAN_DURATION_MS = 3000;

    private Button btnScan;
    private TextView tvResult;
    private ConstraintLayout loadingOverlay;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnScan = findViewById(R.id.btnScan);
        tvResult = findViewById(R.id.tvResult);
        loadingOverlay = findViewById(R.id.loadingOverlay);

        btnScan.setOnClickListener(v -> startScan());
    }

    /**
     * Inicia el flujo de escaneo: deshabilita el botón, muestra el overlay
     * de carga y programa la finalización tras SCAN_DURATION_MS.
     */
    private void startScan() {
        btnScan.setEnabled(false);
        tvResult.setVisibility(View.INVISIBLE);
        loadingOverlay.setVisibility(View.VISIBLE);

        handler.postDelayed(this::onScanComplete, SCAN_DURATION_MS);
    }

    /**
     * Callback ejecutado al terminar el temporizador: oculta el overlay,
     * muestra el resultado en pantalla y lanza un Toast de confirmación.
     */
    private void onScanComplete() {
        loadingOverlay.setVisibility(View.GONE);
        btnScan.setEnabled(true);

        String result = "70 registros encontrados";
        tvResult.setText(result);
        tvResult.setVisibility(View.VISIBLE);

        Toast.makeText(this, result, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
