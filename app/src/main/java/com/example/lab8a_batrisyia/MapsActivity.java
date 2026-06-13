package com.example.lab8a_batrisyia;

import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.IOException;
import java.util.List;

public class MapsActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        } else {
            Toast.makeText(this,
                    "Map Fragment Not Found",
                    Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        mMap = googleMap;

        Toast.makeText(this,
                "Map Loaded",
                Toast.LENGTH_LONG).show();

        LatLng sydney = new LatLng(-34.0, 151.0);

        mMap.addMarker(new MarkerOptions()
                .position(sydney)
                .title("Sydney"));

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(sydney, 10));
    }

    public void onMapSearch(View view) {

        EditText locationSearch = findViewById(R.id.editText);

        String location = locationSearch.getText().toString().trim();

        if (location.isEmpty()) {
            Toast.makeText(this,
                    "Please enter location",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Geocoder geocoder = new Geocoder(this);

        try {

            List<Address> addressList =
                    geocoder.getFromLocationName(location, 1);

            if (addressList == null || addressList.isEmpty()) {

                Toast.makeText(this,
                        "Location not found",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Address address = addressList.get(0);

            LatLng latLng = new LatLng(
                    address.getLatitude(),
                    address.getLongitude());

            mMap.addMarker(
                    new MarkerOptions()
                            .position(latLng)
                            .title(location));

            mMap.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(
                            latLng,
                            15));

        } catch (IOException e) {

            Toast.makeText(this,
                    "Search Error",
                    Toast.LENGTH_SHORT).show();

            e.printStackTrace();
        }
    }
}