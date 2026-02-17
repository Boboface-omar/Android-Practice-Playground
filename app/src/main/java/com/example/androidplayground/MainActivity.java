package com.example.androidplayground;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

//    Etape 01 declarartion Variable
    private  RecyclerView recyclerView;

    private List<Product> productList;

    private ProductAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

//       Etape 02
        // Initialise le RecyclerView
        recyclerView = findViewById(R.id.recyclerViewProducts);

        // Initialise la liste de produits
        productList = new ArrayList<>();

        productList.add(new Product("ProductName", "ProductDescription", 11, R.drawable.ic_launcher_background));
        // AJOUTER DES PRODUITS !
        productList.add(new Product("iPhone", "Téléphone Apple", 999, R.drawable.ic_launcher_foreground));
        productList.add(new Product("Samsung", "Téléphone Android", 899, R.drawable.ic_launcher_background));

//        Etape 03
        // Configure le LayoutManager
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);

        adapter = new  ProductAdapter(productList, new ProductAdapter.OnProductClickListener() {

            @Override
            public void onProductClick(Product product) {
                Intent intent = new Intent(MainActivity.this, DetailProduct.class);
                intent.putExtra("PRODUCT", (Parcelable) product);
                startActivity(intent);
            }
        });
        recyclerView.setAdapter(adapter);

//     Pattern "Create-Configure-Use"
        // TOUJOURS dans cet ordre :
//        1. Créer : new ArrayList<>(), new Adapter()
//        2. Configurer : setLayoutManager(), ajouter des données
//        3. Utiliser : setAdapter()

//        ✅ Checklist Avant d'Exécuter
//        Tous les types sont corrects (RecyclerView pas recyclerView)
//
//        La liste contient des données (pas vide)
//
//        new est utilisé pour créer des objets
//
//        Les noms des interfaces/méthodes correspondent
//
//        setAdapter() est appelé
//
//        Les conversions de type sont faites (int → String)
//
//        Les méthodes Android existent vraiment
//
//        Avec cette checklist, vous éviterez 90% des erreurs ! 🎯


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}