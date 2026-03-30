package li;

import android.content.Context;

/* JADX INFO: compiled from: CameraSnapshotDependencyInjector.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f81914c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f81915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f81916b;

    public b(Context context) {
        this.f81915a = context;
    }

    public c a() {
        if (this.f81916b == null) {
            synchronized (f81914c) {
                this.f81916b = new c(this.f81915a);
            }
        }
        return this.f81916b;
    }
}
