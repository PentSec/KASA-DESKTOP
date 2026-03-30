package t6;

import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ViewPropertyAnimator.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final WeakHashMap<View, b> f89924a = new WeakHashMap<>(0);

    public static b a(View view) {
        WeakHashMap<View, b> weakHashMap = f89924a;
        b dVar = weakHashMap.get(view);
        if (dVar == null) {
            int iIntValue = Integer.valueOf(Build.VERSION.SDK).intValue();
            dVar = iIntValue >= 14 ? new d(view) : iIntValue >= 11 ? new c(view) : new e(view);
            weakHashMap.put(view, dVar);
        }
        return dVar;
    }

    public abstract b b(long j11);

    public abstract b c(float f11);
}
