# MC – Practical 10

**Aim:** Android program to work with locations.

## Step 1: Connect BlueStacks 5 to ADB

Open BlueStacks 5 and a command prompt, then run:

```cmd
cd %LOCALAPPDATA%\Android\Sdk\platform-tools
adb connect 127.0.0.1:5555
```

## Step 2: Create the project

Start Android Studio and click **New project**.

1. Select **Empty Views Activity** and click **Next**.
2. Project Name: `Locations`
3. Language: **Java**
4. Build configuration language: **Groovy DSL**
5. Click **Finish**.

## Step 3: Configure dependencies and permissions

### `build.gradle` (Module: app)

Add this to the end of the `dependencies` block:

```groovy
dependencies {
    implementation 'com.google.android.gms:play-services-location:21.3.0'
}
```

### `AndroidManifest.xml`

```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
```

## Step 4: Code

### `activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:gravity="center"
    android:orientation="vertical"
    android:padding="30dp"
    tools:context=".MainActivity">
    <TextView
        android:id="@+id/textView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Current Location"
        android:textSize="24sp"
        android:textStyle="bold"
        android:layout_marginBottom="30dp"/>
    <Button
        android:id="@+id/btnLocation"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Get Location" />
    <TextView
        android:id="@+id/txtLatitude"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Latitude: "
        android:textStyle="italic"
        android:textSize="18sp"
        android:layout_marginTop="30dp"/>
    <TextView
        android:id="@+id/txtLongitude"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Longitude: "
        android:textStyle="italic"
        android:textSize="18sp"
        android:layout_marginTop="15dp"/>
    <TextView
        android:id="@+id/txtLocation"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Location: "
        android:textStyle="italic"
        android:textSize="18sp"
        android:layout_marginTop="15dp"/>
</LinearLayout>
```

### `MainActivity.java`

```java
package com.example.locations;
import static
        androidx.constraintlayout.motion.widget.Debug.getLocation;
import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
public class MainActivity extends AppCompatActivity {
    Button btnLocation;
    TextView txtLatitude, txtLongitude, txtLocation;
    FusedLocationProviderClient fusedLocationClient;
    private static final int LOCATION_PERMISSION_REQUEST = 100;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnLocation = findViewById(R.id.btnLocation);
        txtLatitude = findViewById(R.id.txtLatitude);
        txtLongitude = findViewById(R.id.txtLongitude);
        txtLocation = findViewById(R.id.txtLocation);
        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(this);
        btnLocation.setOnClickListener(v -> getLocation());
    }
    private void getLocation() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    LOCATION_PERMISSION_REQUEST
            );
            return;
        }
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        txtLatitude.setText(
                                "Latitude: " + latitude);
                        txtLongitude.setText(
                                "Longitude: " + longitude);
                        getAddress(latitude, longitude);
                    } else {
                        Toast.makeText(
                                MainActivity.this,
                                "Unable to get location",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }
    private void getAddress(double latitude, double longitude) {
        Geocoder geocoder = new Geocoder(
                this,
                Locale.getDefault()
        );
        try {
            List<Address> addresses =
                    geocoder.getFromLocation(
                            latitude,
                            longitude,
                            1
                    );
            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);
                String locationName =
                        address.getLocality() + ", "
                                + address.getAdminArea();
                txtLocation.setText(
                        "Location: " + locationName
                );
            }
        } catch (IOException e) {
            txtLocation.setText(
                    "Location: Address not available"
            );
        }
    }
    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if (grantResults.length > 0 &&
                    grantResults[0] ==
                            PackageManager.PERMISSION_GRANTED) {
                getLocation();
            } else {
                Toast.makeText(
                        this,
                        "Location permission denied",
                        Toast.LENGTH_SHORT
                ).show();
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v,
                                                                            insets) -> {
            Insets systemBars =
                    insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
```
