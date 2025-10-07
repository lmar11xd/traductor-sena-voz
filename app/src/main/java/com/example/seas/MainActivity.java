package com.example.seas;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.ui.AppBarConfiguration;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    private AppBarConfiguration mAppBarConfiguration;
    DrawerLayout drawer;

    @SuppressLint("InflateParams")
    @Override
    public void setContentView(View view) {
        drawer = (DrawerLayout) getLayoutInflater().inflate(R.layout.activity_main, null);
        FrameLayout container = drawer.findViewById(R.id.activityContainer);
        container.addView(view);
        super.setContentView(drawer);
//        setupBottomNavigation();
        // Configura el NavController para HomeActivity
//        NavController navController = Navigation.findNavController(this, R.id.activityContainer);

        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        /*mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_text_sign, R.id.nav_basic_sign)
                .setOpenableLayout(drawer)
                .build();*/
        //NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        //NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        //NavigationUI.setupWithNavController(navigationView, navController);

        Toolbar toolbar = drawer.findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        NavigationView navigationView = drawer.findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar, R.string.menu_drawer_open, R.string.menu_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
//        setupBottomNavigation();
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        drawer.closeDrawer(GravityCompat.START);

        int itemId = item.getItemId();
        if (itemId == R.id.nav_home) {
            startActivity(new Intent(this, HomeActivity.class));
            overridePendingTransition(0, 0);
        } else if (itemId == R.id.nav_text_sign) {
            startActivity(new Intent(this, TextSignActivity.class));
            overridePendingTransition(0, 0);
        } else if (itemId == R.id.nav_sign_text) {
            startActivity(new Intent(this, SignTextActivity.class));
            overridePendingTransition(0, 0);
        } else if (itemId == R.id.nav_basic_sign) {
            startActivity(new Intent(this, Menu_activity.class));
            overridePendingTransition(0, 0);
        }

        return false;
    }

    protected void allocateActivityTitle (String titleString) {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(titleString);
        }
    }

//    private void setupBottomNavigation() {
//        // Configurar Navigation Bottom
//        NavController bottomNavController = Navigation.findNavController(this, R.id.activityContainer);
//        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
//
//        // Vincula automáticamente el controlador de navegación con la vista del BottomNavigationView,
//        // estableciendo la navegación y la selección de elementos de manera coherente.
//        NavigationUI.setupWithNavController(bottomNavigationView, bottomNavController);
//    }



}