# MC – Practical 3

**Aim:** Android Program for Notification and Alert Box.

## Step 1: Connect BlueStacks 5 to ADB

Open BlueStacks 5 and a command prompt, then run:

```cmd
cd %LOCALAPPDATA%\Android\Sdk\platform-tools
adb connect 127.0.0.1:5555
```

## Step 2: Create the project

Start Android Studio and click **New project**.

1. Select **Empty Views Activity** and click **Next**.
2. Project Name: `NotificationAlert`
3. Language: **Java**
4. Build configuration language: **Groovy DSL**
5. Click **Finish**.

## Step 3: Code

### `activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
    android:padding="20dp"
    tools:context=".MainActivity">
    <Button
        android:id="@+id/btnAlert"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Show Alert Box" />
    <Button
        android:id="@+id/btnNotification"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Show Notification"
        android:layout_marginTop="20dp" />
</LinearLayout>
```

### `MainActivity.java`

```java
package com.example.notificationalert;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {
    Button btnAlert, btnNotification;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnAlert = findViewById(R.id.btnAlert);
        btnNotification = findViewById(R.id.btnNotification);
        btnAlert.setOnClickListener(v -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Alert")
                    .setMessage("This is a Alert box.")
                    .setPositiveButton("Ok", null)
                    .setNegativeButton("No", null)
                    .show();
        });
        btnNotification.setOnClickListener(v -> showNotification());
    }
    private void showNotification() {
        String channelId = "My Channel";
        NotificationManager manager = getSystemService(NotificationManager.class);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    channelId,
                    "My Notification",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            manager.createNotificationChannel(channel);
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, channelId)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Simple Notification")
                .setContentText("Helo Everyone!!! This is a Notification for you.")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);
        manager.notify(1, builder.build());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
```

## Step 4: Run

Click **Run app** or press `Shift + F10`.

> **Note:** If `manager.notify(1, builder.build());` shows an error, hover over it and click **Add permission POST_NOTIFICATIONS**.
