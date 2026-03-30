package vo;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: GlideClearUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static void a(Context context) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.bumptech.glide.c.c(context).b();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
