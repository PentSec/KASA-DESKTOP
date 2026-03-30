package of0;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static Drawable a(Context context, int i11) {
        Drawable drawable = context.getDrawable(i11);
        if (drawable != null) {
            return drawable;
        }
        throw new IllegalArgumentException("maskId is invalid");
    }
}
