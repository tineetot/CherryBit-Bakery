package com.example.borres_simulation2;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavbar = findViewById(R.id.bottomNavigationView);
        bottomNavbar.setOnItemSelectedListener(item->{
            int id = item.getItemId();
            if(id == R.id.home){
                loadFragments(HomeFragment.class);
                return true;
            } else if (id == R.id.create){
                loadFragments(CreateFragment.class);
                return true;
            } else if (id == R.id.mycakes) {
                loadFragments(SavedFragment.class);
                return true;
            }
            return false;
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bottomNavigationView), (view,insets)-> insets);
    }

    private void loadFragments(
            Class<? extends Fragment> fragmentClass)
    {
        getSupportFragmentManager()
            .beginTransaction()
            .setReorderingAllowed(true)
            .replace(
                    R.id.fragmentContainerView2,
                    fragmentClass,
                    null
            )
            .commit();
    }
}