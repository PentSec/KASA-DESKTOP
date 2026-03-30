package nn;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: StateListDrawableResIds.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseIntArray f83595a = new SparseIntArray();

    public boolean a(int i11) {
        return this.f83595a.indexOfKey(i11) >= 0;
    }

    public int b(int i11) {
        return this.f83595a.get(i11, 0);
    }

    public void c(int i11, int i12) {
        this.f83595a.put(i11, i12);
    }
}
