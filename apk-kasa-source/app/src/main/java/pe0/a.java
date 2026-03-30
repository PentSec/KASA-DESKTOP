package pe0;

import android.content.Context;

/* JADX INFO: compiled from: DisplayUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f86501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f86502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static float f86503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f86504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static float f86505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static float f86506f;

    public static int a(Context context, float f11) {
        return (int) ((f11 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
