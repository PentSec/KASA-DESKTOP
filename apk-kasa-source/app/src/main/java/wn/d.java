package wn;

import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WeakHolderTracker.java */
/* JADX INFO: loaded from: classes3.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseArray<WeakReference<b>> f92230a = new SparseArray<>();

    d() {
    }

    public void a(b bVar, int i11) {
        this.f92230a.put(i11, new WeakReference<>(bVar));
    }

    public b b(int i11) {
        WeakReference<b> weakReference = this.f92230a.get(i11);
        if (weakReference == null) {
            return null;
        }
        b bVar = weakReference.get();
        if (bVar != null && bVar.getAdapterPosition() == i11) {
            return bVar;
        }
        this.f92230a.remove(i11);
        return null;
    }

    public List<b> c() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f92230a.size(); i11++) {
            b bVarB = b(this.f92230a.keyAt(i11));
            if (bVarB != null) {
                arrayList.add(bVarB);
            }
        }
        return arrayList;
    }
}
