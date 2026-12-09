# MC – Practical 8

**Aim:** Android program for simple animation.

## Step 1: Connect BlueStacks 5 to ADB

Open BlueStacks 5 and a command prompt, then run:

```cmd
cd %LOCALAPPDATA%\Android\Sdk\platform-tools
adb connect 127.0.0.1:5555
```

## Step 2: Create the project

Start Android Studio and click **New project**.

1. Select **Empty Views Activity** and click **Next**.
2. Project Name: `SimpleAnimation`
3. Language: **Java**
4. Build configuration language: **Groovy DSL**
5. Click **Finish**.

## Step 3: Create the animation resources

Right-click `res` → **New → Android Resource Directory**, set **Resource type** to `anim`, and click **OK**. Then right-click the new `anim` folder → **New → Animation Resource File** and create these four files.

### `fade.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<alpha xmlns:android="http://schemas.android.com/apk/res/android"
    android:duration="1500"
    android:fromAlpha="1.0"
    android:toAlpha="0.1" />
```

### `rotate.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<rotate xmlns:android="http://schemas.android.com/apk/res/android"
    android:duration="1500"
    android:fromDegrees="0"
    android:pivotX="50%"
    android:pivotY="50%"
    android:toDegrees="360" />
```

### `zoom.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<scale xmlns:android="http://schemas.android.com/apk/res/android"
    android:duration="1500"
    android:fromXScale="1.0"
    android:fromYScale="1.0"
    android:pivotX="50%"
    android:pivotY="50%"
    android:toXScale="2.0"
    android:toYScale="2.0" />
```

### `move.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<translate xmlns:android="http://schemas.android.com/apk/res/android"
    android:duration="1500"
    android:fromXDelta="0"
    android:toXDelta="300" />
```

## Step 4: Code

### `activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:gravity="center_horizontal"
    android:orientation="vertical"
    android:padding="25dp"
    tools:context=".MainActivity">

    <ImageView
        android:id="@+id/imgView"
        android:layout_width="120dp"
        android:layout_height="120dp"
        android:layout_marginTop="80dp"
        android:layout_marginBottom="120dp"
        android:src="@mipmap/ic_launcher" />

    <Button
        android:id="@+id/btnFade"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Fade" />

    <Button
        android:id="@+id/btnRotate"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Rotate" />

    <Button
        android:id="@+id/btnZoom"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Zoom" />

    <Button
        android:id="@+id/btnMove"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Move" />

</LinearLayout>
```

### `MainActivity.java`

```java
package com.example.simpleanimation;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView imgView;
    Button btnFade, btnRotate, btnZoom, btnMove;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imgView = findViewById(R.id.imgView);
        btnFade = findViewById(R.id.btnFade);
        btnRotate = findViewById(R.id.btnRotate);
        btnZoom = findViewById(R.id.btnZoom);
        btnMove = findViewById(R.id.btnMove);

        btnFade.setOnClickListener(v -> {
            Animation anim = AnimationUtils.loadAnimation(this, R.anim.fade);
            imgView.startAnimation(anim);
        });

        btnRotate.setOnClickListener(v -> {
            Animation anim = AnimationUtils.loadAnimation(this, R.anim.rotate);
            imgView.startAnimation(anim);
        });

        btnZoom.setOnClickListener(v -> {
            Animation anim = AnimationUtils.loadAnimation(this, R.anim.zoom);
            imgView.startAnimation(anim);
        });

        btnMove.setOnClickListener(v -> {
            Animation anim = AnimationUtils.loadAnimation(this, R.anim.move);
            imgView.startAnimation(anim);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
```

## Step 5: Run

Click **Run app** or press `Shift + F10`, then tap each button to play its animation on the image.
