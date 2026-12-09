# MC – Practical 9

**Aim:** Android program to work with images, audio and video.

## Step 1: Connect BlueStacks 5 to ADB

Open BlueStacks 5 and a command prompt, then run:

```cmd
cd %LOCALAPPDATA%\Android\Sdk\platform-tools
adb connect 127.0.0.1:5555
```

## Step 2: Create the project

Start Android Studio and click **New project**.

1. Select **Empty Views Activity** and click **Next**.
2. Project Name: `ImgVidAud`
3. Language: **Java**
4. Build configuration language: **Groovy DSL**
5. Click **Finish**.

## Step 3: Add the media files

- Image: `app/src/main/res/drawable`
- Video / audio: `app/src/main/res/raw` (create the `raw` folder if it does not exist)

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
    android:orientation="vertical"
    android:gravity="center"
    android:padding="20dp"
    tools:context=".MainActivity">
    <TextView
        android:id="@+id/textView"
        android:layout_width="wrap_content"
        android:layout_height="match_parent"
        android:layout_weight="1"
        android:textSize="20dp"
        android:layout_marginBottom="20dp"
        android:text="View Image file , Audio file, Video
file" />
    <ImageView
        android:id="@+id/imageView"
        android:layout_width="match_parent"
        android:layout_height="200dp"
        android:src="@drawable/image"
        android:layout_marginTop="30dp"
        android:scaleType="centerCrop" />
    <Button
        android:id="@+id/btnAudio"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Play Audio" />
    <Button
        android:id="@+id/btnStop"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginBottom="30dp"
        android:text="Stop Audio" />
    <VideoView
        android:id="@+id/videoView"
        android:layout_width="match_parent"
        android:layout_height="250dp"
        android:layout_marginBottom="30dp"/>
</LinearLayout>
```

### `MainActivity.java`

```java
package com.example.imgvidaud;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.VideoView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {
    Button btnAudio, btnStop;
    MediaPlayer mediaPlayer;
    VideoView videoView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnAudio = findViewById(R.id.btnAudio);
        btnStop = findViewById(R.id.btnStop);
        videoView = findViewById(R.id.videoView);
// Audio
        mediaPlayer = MediaPlayer.create(this,
                R.raw.song);
        btnAudio.setOnClickListener(v -> {
            mediaPlayer.start();
        });
        btnStop.setOnClickListener(v -> {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });
// Video
        String videoPath = "android.resource://" +
                getPackageName()
                + "/" + R.raw.video;
        Uri uri = Uri.parse(videoPath);
        videoView.setVideoURI(uri);
        videoView.setOnPreparedListener(mp -> {
            mp.setLooping(true);
            videoView.start();
        });
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars =
                    insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
```
