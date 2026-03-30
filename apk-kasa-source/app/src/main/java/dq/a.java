package dq;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import f00.f;

/* JADX INFO: compiled from: RealFirebase.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f74842b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FirebaseAnalytics f74843a;

    private a(Context context) {
        this.f74843a = FirebaseAnalytics.getInstance(context);
    }

    public static a a(Context context) {
        if (f74842b == null) {
            f74842b = new a(context);
        }
        return f74842b;
    }
}
