package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: HardwareConfigState.java */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f3057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f3058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final File f3059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile w f3060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile int f3061k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("this")
    private int f3065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    private boolean f3066e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f3067f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3062a = f();

    static {
        int i11 = Build.VERSION.SDK_INT;
        f3057g = i11 < 29;
        f3058h = i11 >= 26;
        f3059i = new File("/proc/self/fd");
        f3061k = -1;
    }

    @VisibleForTesting
    w() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3063b = 20000;
            this.f3064c = 0;
        } else {
            this.f3063b = 700;
            this.f3064c = 128;
        }
    }

    private boolean a() {
        return f3057g && !this.f3067f.get();
    }

    public static w b() {
        if (f3060j == null) {
            synchronized (w.class) {
                if (f3060j == null) {
                    f3060j = new w();
                }
            }
        }
        return f3060j;
    }

    private int c() {
        return f3061k != -1 ? f3061k : this.f3063b;
    }

    private synchronized boolean d() {
        boolean z11 = true;
        int i11 = this.f3065d + 1;
        this.f3065d = i11;
        if (i11 >= 50) {
            this.f3065d = 0;
            int length = f3059i.list().length;
            long jC = c();
            if (length >= jC) {
                z11 = false;
            }
            this.f3066e = z11;
            if (!z11 && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jC);
            }
        }
        return this.f3066e;
    }

    private static boolean f() {
        return (g() || h()) ? false : true;
    }

    private static boolean g() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private static boolean h() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    public boolean e(int i11, int i12, boolean z11, boolean z12) {
        if (!z11) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.f3062a) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!f3058h) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z12) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i13 = this.f3064c;
        if (i11 < i13) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i12 < i13) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }
            return false;
        }
        if (d()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    @TargetApi(26)
    boolean i(int i11, int i12, BitmapFactory.Options options, boolean z11, boolean z12) {
        boolean zE = e(i11, i12, z11, z12);
        if (zE) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zE;
    }
}
