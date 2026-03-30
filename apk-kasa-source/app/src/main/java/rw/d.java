package rw;

import android.content.Context;
import android.content.res.TypedArray;
import com.tplink.kasa_android.R;

/* JADX INFO: compiled from: ThemeUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f88489a = {R.attr.colorPrimary};

    public static void a(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f88489a);
        boolean z11 = !typedArrayObtainStyledAttributes.hasValue(0);
        typedArrayObtainStyledAttributes.recycle();
        if (z11) {
            throw new IllegalArgumentException("You need to use a Theme.AppCompat theme (or descendant) with the design library.");
        }
    }
}
