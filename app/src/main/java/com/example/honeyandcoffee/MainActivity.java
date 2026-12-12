package com.example.honeyandcoffee;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private View activeTabIndicator;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        activeTabIndicator = findViewById(R.id.active_tab_indicator);

        bottomNavigationView.post(() -> {
            int tabWidth = bottomNavigationView.getWidth() / 4;
            ViewGroup.LayoutParams params = activeTabIndicator.getLayoutParams();
            params.width = tabWidth;
            activeTabIndicator.setLayoutParams(params);
            moveIndicatorToIndex(0);
        });

        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                loadFragment(new HomeFragment());
                moveIndicatorToIndex(0);
                return true;
            } else if (id == R.id.nav_menu) {
                loadFragment(new MenuFragment());
                moveIndicatorToIndex(1);
                return true;
            } else if (id == R.id.nav_cart) {
                loadFragment(new CartFragment());
                moveIndicatorToIndex(2);
                return true;
            } else if (id == R.id.nav_profile) {
                loadFragment(new ProfileFragment());
                moveIndicatorToIndex(3);
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void moveIndicatorToIndex(int index) {
        int tabWidth = bottomNavigationView.getWidth() / 4;
        activeTabIndicator.animate()
                .translationX(index * tabWidth)
                .setDuration(180)
                .start();
    }
}