package pg0;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;

/* JADX INFO: compiled from: CommonNavigatorAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataSetObservable f86529a = new DataSetObservable();

    public abstract int a();

    public abstract c b(Context context);

    public abstract d c(Context context, int i11);

    public float d(Context context, int i11) {
        return 1.0f;
    }

    public final void e() {
        this.f86529a.notifyChanged();
    }

    public final void f(DataSetObserver dataSetObserver) {
        this.f86529a.registerObserver(dataSetObserver);
    }

    public final void g(DataSetObserver dataSetObserver) {
        this.f86529a.unregisterObserver(dataSetObserver);
    }
}
