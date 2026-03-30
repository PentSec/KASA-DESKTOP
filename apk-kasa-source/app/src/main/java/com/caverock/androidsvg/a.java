package com.caverock.androidsvg;

import android.graphics.Canvas;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: CanvasLegacy.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f3454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Method f3455b;

    static {
        try {
            f3454a = ((Integer) Canvas.class.getField("MATRIX_SAVE_FLAG").get(null)).intValue();
            f3455b = Canvas.class.getMethod("save", Integer.TYPE);
        } catch (Throwable th2) {
            throw b(th2);
        }
    }

    static void a(Canvas canvas, int i11) {
        try {
            f3455b.invoke(canvas, Integer.valueOf(i11));
        } catch (Throwable th2) {
            throw b(th2);
        }
    }

    private static RuntimeException b(Throwable th2) {
        if (th2 != null) {
            return (RuntimeException) c(th2);
        }
        throw new NullPointerException("t");
    }

    private static <T extends Throwable> T c(Throwable th2) throws Throwable {
        throw th2;
    }
}
