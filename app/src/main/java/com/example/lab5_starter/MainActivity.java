package com.example.lab5_starter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class MainActivity extends AppCompatActivity implements CityDialogFragment.CityDialogListener {

    private Button addCityButton;
    private ListView cityListView;

    private ArrayList<City> cityArrayList;
    private ArrayAdapter<City> cityArrayAdapter;


    private FirebaseFirestore db;
    private CollectionReference citiesRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Set views
        addCityButton = findViewById(R.id.buttonAddCity);
        cityListView = findViewById(R.id.listviewCities);

        // create city array + adapter
        cityArrayList = new ArrayList<>();
        cityArrayAdapter = new CityArrayAdapter(this, cityArrayList);
        cityListView.setAdapter(cityArrayAdapter);

        // addDummyData();

        db = FirebaseFirestore.getInstance();
        citiesRef = db.collection("cities");

        citiesRef.addSnapshotListener((value, error) -> {
            if (error != null || value == null) return;

            cityArrayList.clear();

            for (QueryDocumentSnapshot doc : value) {
                City city = doc.toObject(City.class);
                cityArrayList.add(city);
            }

            cityArrayAdapter.notifyDataSetChanged();
        });

        // set listeners
        addCityButton.setOnClickListener(view -> {
            CityDialogFragment cityDialogFragment = new CityDialogFragment();
            cityDialogFragment.show(getSupportFragmentManager(), "Add City");
        });

        cityListView.setOnItemClickListener((adapterView, view, i, l) -> {
            City city = cityArrayAdapter.getItem(i);
            CityDialogFragment cityDialogFragment = CityDialogFragment.newInstance(city);
            cityDialogFragment.show(getSupportFragmentManager(), "City Details");
        });

        cityListView.setOnItemLongClickListener((parent, view, position, id) -> {
            City city = cityArrayAdapter.getItem(position);
            if (city == null) return true;

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Delete City")
                    .setMessage("Delete " + city.getName() + " (" + city.getProvince() + ")?")
                    .setPositiveButton("Delete", (dialog, which) -> deleteCityFromFirestore(city))
                    .setNegativeButton("Cancel", null)
                    .show();

            return true;
        });
    }

    @Override
    public void updateCity(City city, String title, String year) {
        // We need to persist update in Firestore.
        // Since docId = city name (old), if name changes we must delete old doc then add new doc.
        String oldDocId = city.getName(); // original name before change (because CityDialogFragment passed the existing City)
        city.setName(title);
        city.setProvince(year);

        String newDocId = city.getName();

        if (!oldDocId.equals(newDocId)) {
            citiesRef.document(oldDocId).delete();
        }
        citiesRef.document(newDocId).set(city);

    }

    @Override
    public void addCity(City city) {

        String docId = city.getName();
        citiesRef.document(docId).set(city);

    }

    private void deleteCityFromFirestore(City city) {
        // Using city name as document id
        String docId = city.getName();
        citiesRef.document(docId).delete();
        // Snapshot listener updates UI automatically
    }


    public void addDummyData() {
        City m1 = new City("Edmonton", "AB");
        City m2 = new City("Vancouver", "BC");
        cityArrayList.add(m1);
        cityArrayList.add(m2);
        cityArrayAdapter.notifyDataSetChanged();
    }
}