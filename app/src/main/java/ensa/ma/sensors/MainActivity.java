package ensa.ma.sensors;

import android.hardware.Sensor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;

import ensa.ma.sensors.fragments.ActivityRecognitionFragment;
import ensa.ma.sensors.fragments.CompassFragment;
import ensa.ma.sensors.fragments.MotionSensorFragment;
import ensa.ma.sensors.fragments.SensorGraphFragment;
import ensa.ma.sensors.fragments.StepCounterFragment;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(view -> Snackbar.make(view, "Sensor Information", Snackbar.LENGTH_LONG)
                .setAction("Action", null).show());
                
        drawer = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            boolean handled = handleSensorSelection(item.getItemId());
            if (handled) {
                drawer.closeDrawers();
            }
            return handled;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (handleSensorSelection(item.getItemId())) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private boolean handleSensorSelection(int id) {
        if (id == R.id.menu_temperature || id == R.id.nav_temp) {
            openFragment(SensorGraphFragment.newInstance(Sensor.TYPE_AMBIENT_TEMPERATURE, "Température ambiante", "FIRST_VALUE"));
            return true;
        } else if (id == R.id.menu_humidity || id == R.id.nav_humd) {
            openFragment(SensorGraphFragment.newInstance(Sensor.TYPE_RELATIVE_HUMIDITY, "Humidité relative", "FIRST_VALUE"));
            return true;
        } else if (id == R.id.menu_proximity || id == R.id.nav_proximity) {
            openFragment(SensorGraphFragment.newInstance(Sensor.TYPE_PROXIMITY, "Capteur de proximité", "FIRST_VALUE"));
            return true;
        } else if (id == R.id.menu_magnetic || id == R.id.nav_magnetic) {
            openFragment(SensorGraphFragment.newInstance(Sensor.TYPE_MAGNETIC_FIELD, "Champ magnétique", "MAGNITUDE"));
            return true;
        } else if (id == R.id.menu_accelerometer) {
            openFragment(MotionSensorFragment.newInstance(Sensor.TYPE_ACCELEROMETER, "Accéléromètre : x, y, z"));
            return true;
        } else if (id == R.id.menu_gravity) {
            openFragment(MotionSensorFragment.newInstance(Sensor.TYPE_GRAVITY, "Gravité : x, y, z"));
            return true;
        } else if (id == R.id.menu_gyroscope) {
            openFragment(MotionSensorFragment.newInstance(Sensor.TYPE_GYROSCOPE, "Gyroscope : rad/s"));
            return true;
        } else if (id == R.id.menu_steps) {
            openFragment(new StepCounterFragment());
            return true;
        } else if (id == R.id.menu_compass || id == R.id.nav_compass) {
            openFragment(new CompassFragment());
            return true;
        } else if (id == R.id.menu_activity) {
            openFragment(new ActivityRecognitionFragment());
            return true;
        }
        return false;
    }

    private void openFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
