package com.example.ac_23_10_2025_googlemapsbasickmap;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        myMap = googleMap;

        // Center the camera (optional)
        LatLng santaCruz = new LatLng(-17.780436441694693, -63.18050804687663);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(santaCruz, 12));

        // Define family members
        LatLng hermano = new LatLng(-17.780436441694693, -63.18050804687663);
        LatLng madre = new LatLng(-16.510409805253463, -68.13993439034412);
        LatLng padre = new LatLng(-17.787117139399104, -63.17452226109273);
        LatLng hermana = new LatLng(-17.76671727750735, -63.17027904760038);
        LatLng tio = new LatLng(-17.09559513966564, -63.580108872957254);
        LatLng abuela = new LatLng(-17.834030068820642, -63.12841777219036);

        // Add markers
        myMap.addMarker(new MarkerOptions()
                .position(hermano)
                .title("Hermano")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE)));

        myMap.addMarker(new MarkerOptions()
                .position(madre)
                .title("Madre")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ROSE)));

        myMap.addMarker(new MarkerOptions()
                .position(padre)
                .title("Padre")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));

        myMap.addMarker(new MarkerOptions()
                .position(hermana)
                .title("Hermana")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));

        myMap.addMarker(new MarkerOptions()
                .position(tio)
                .title("Tío")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)));

        myMap.addMarker(new MarkerOptions()
                .position(abuela)
                .title("Abuela")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_YELLOW)));
    }


    @Override
    public void onPointerCaptureChanged(boolean hasCapture){
        super.onPointerCaptureChanged(hasCapture);
    }
}