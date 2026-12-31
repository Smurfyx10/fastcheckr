package com.smurfy.fastcheckr;

import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.widget.TextView;

import java.io.File;

public class MainActivity extends Activity {

    private static final String[] SU_PATHS = {
            "/sbin/su",
            "/system/bin/su",
            "/system/xbin/su",
            "/system/bin/failsafe/su",
            "/system/sd/xbin/su",
            "/system/bin/.ext/su",
            "/data/local/su",
            "/data/local/bin/su",
            "/data/local/xbin/su",
            "/su/bin/su",
            "/vendor/bin/su",
            "/system/xbin/daemonsu",
            "/system/xbin/busybox"
    };

    private static final String[] ROOT_PATHS = {
            "/system/app/Superuser.apk",
            "/system/app/SuperSU.apk",
            "/system/bin/.ext/.su",
            "/sbin/.magisk",
            "/data/adb/magisk",
            "/data/adb/modules",
            "/cache/.disable_magisk",
            "/init.magisk.rc",
            "/system/bin/magisk"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView lineModel = (TextView) findViewById(R.id.lineModel);
        final TextView lineRoot = (TextView) findViewById(R.id.lineRoot);
        TextView lineAndroid = (TextView) findViewById(R.id.lineAndroid);
        TextView lineKernel = (TextView) findViewById(R.id.lineKernel);

        lineModel.setText(getDeviceInfo());
        lineAndroid.setText("Android: " + getAndroidVersion());
        lineKernel.setText("Kernel: " + getKernelVersion());

        new Thread(new Runnable() {
            @Override
            public void run() {
                final boolean rooted = isRooted();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (rooted) {
                            lineRoot.setText("Root status: Rooted!");
                            lineRoot.setTextColor(Color.parseColor("#C62828"));
                        } else {
                            lineRoot.setText("Root status: No Root");
                            lineRoot.setTextColor(Color.parseColor("#2E7D32"));
                        }
                    }
                });
            }
        }).start();
    }

    private String getDeviceInfo() {
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        if (manufacturer == null || manufacturer.length() == 0) {
            manufacturer = "";
        } else {
            manufacturer = Character.toUpperCase(manufacturer.charAt(0)) + manufacturer.substring(1);
        }
        if (model == null) {
            model = "";
        }
        String name = model.startsWith(manufacturer) ? model : manufacturer + " " + model;
        name = name.trim();
        if (Build.DEVICE != null && Build.DEVICE.length() > 0) {
            name = name + " (" + Build.DEVICE + ")";
        }
        return name;
    }

    private String getAndroidVersion() {
        String release = Build.VERSION.RELEASE;
        if (release == null || release.length() == 0) {
            release = "unknown";
        }
        return release + " (API " + Build.VERSION.SDK_INT + ")";
    }

    private String getKernelVersion() {
        String version = System.getProperty("os.version");
        return (version == null || version.length() == 0) ? "unknown" : version;
    }

    private boolean isRooted() {
        if (Build.TAGS != null && Build.TAGS.contains("test-keys")) {
            return true;
        }
        String path = System.getenv("PATH");
        if (path != null) {
            String[] dirs = path.split(":");
            for (String dir : dirs) {
                if (dir.length() > 0 && new File(dir, "su").exists()) {
                    return true;
                }
            }
        }
        for (String su : SU_PATHS) {
            if (new File(su).exists()) {
                return true;
            }
        }
        for (String p : ROOT_PATHS) {
            if (new File(p).exists()) {
                return true;
            }
        }
        return false;
    }
}
