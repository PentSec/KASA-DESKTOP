package w50;

import android.graphics.Color;

/* JADX INFO: compiled from: Colors.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static boolean a(int i11) {
        return Math.sqrt(((((double) (Color.red(i11) * Color.red(i11))) * 0.241d) + (((double) (Color.green(i11) * Color.green(i11))) * 0.691d)) + (((double) (Color.blue(i11) * Color.blue(i11))) * 0.068d)) > 130.0d;
    }
}
