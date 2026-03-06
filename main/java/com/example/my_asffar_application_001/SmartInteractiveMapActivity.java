package com.example.my_asffar_application_001;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class SmartInteractiveMapActivity extends AppCompatActivity implements OnMapReadyCallback {

    private LinearLayout countrySelect;
    private FloatingActionButton btnChatbot;
    private LinearLayout navHome, navMap, navPlan, navProfile;
    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smart_interactive_map);

        countrySelect = findViewById(R.id.country_select_layout);
        btnChatbot = findViewById(R.id.btn_chatbot);
        navHome = findViewById(R.id.navHome);
        navMap = findViewById(R.id.navMap);
        navPlan = findViewById(R.id.navPlan);
        navProfile = findViewById(R.id.navProfile);

        // Initialize Google Map
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.google_map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        setupNavigationClicks();
    }

    private void setupNavigationClicks() {
        countrySelect.setOnClickListener(v -> Toast.makeText(this, "Select Country", Toast.LENGTH_SHORT).show());
        btnChatbot.setOnClickListener(v -> Toast.makeText(this, "AI Chatbot", Toast.LENGTH_SHORT).show());
        navHome.setOnClickListener(v -> Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show());
        navMap.setOnClickListener(v -> Toast.makeText(this, "Map", Toast.LENGTH_SHORT).show());
        navPlan.setOnClickListener(v -> Toast.makeText(this, "Plan", Toast.LENGTH_SHORT).show());
        navProfile.setOnClickListener(v -> Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;

        // 1. تفعيل أدوات التحكم (Zoom & Compass) لزيادة التفاعل
        mMap.getUiSettings().setZoomControlsEnabled(true);
        mMap.getUiSettings().setCompassEnabled(true);

        // 2. إضافة وجهات سياحية (عرض التفاصيل عبر الـ Snippet)
        LatLng riyadh = new LatLng(24.7136, 46.6753);
        LatLng boulevard = new LatLng(24.7615, 46.6293);
        LatLng masmak = new LatLng(24.6312, 46.7133);

        mMap.addMarker(new MarkerOptions()
                .position(riyadh)
                .title("Riyadh City Center")
                .snippet("The heart of KSA. Click here to Navigate."));

        mMap.addMarker(new MarkerOptions()
                .position(boulevard)
                .title("Boulevard City")
                .snippet("Entertainment Hub. Click here to Navigate."));

        mMap.addMarker(new MarkerOptions()
                .position(masmak)
                .title("Al Masmak Palace")
                .snippet("Historical Landmark. Click here to Navigate."));

        // تحريك الكاميرا للرياض
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(riyadh, 11f));

        // 3. إضافة ميزة الملاحة (Navigation) عند الضغط على نافذة المعلومات
        mMap.setOnInfoWindowClickListener(marker -> {
            LatLng position = marker.getPosition();
            // إنشاء Intent لفتح خرائط جوجل وبدء الملاحة فوراً
            Uri gmmIntentUri = Uri.parse("google.navigation:q=" + position.latitude + "," + position.longitude);
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");

            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(this, "Google Maps app is not installed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}