package wn;

import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MultiSelector.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseBooleanArray f92227a = new SparseBooleanArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f92228b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f92229c;

    private void g(b bVar) {
        if (bVar == null) {
            return;
        }
        bVar.e(this.f92229c);
        bVar.j(this.f92227a.get(bVar.getAdapterPosition()));
    }

    public void a(b bVar, int i11) {
        b(bVar, i11, 0L);
    }

    public void b(b bVar, int i11, long j11) {
        this.f92228b.a(bVar, i11);
        g(bVar);
    }

    public void c() {
        this.f92227a.clear();
        f();
    }

    public List<Integer> d() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < this.f92227a.size(); i11++) {
            if (this.f92227a.valueAt(i11)) {
                arrayList.add(Integer.valueOf(this.f92227a.keyAt(i11)));
            }
        }
        return arrayList;
    }

    public boolean e() {
        return this.f92229c;
    }

    public void f() {
        Iterator<b> it = this.f92228b.c().iterator();
        while (it.hasNext()) {
            g(it.next());
        }
    }

    public void h(boolean z11) {
        this.f92229c = z11;
        f();
    }

    public void i(int i11, long j11, boolean z11) {
        this.f92227a.put(i11, z11);
        g(this.f92228b.b(i11));
    }

    public void j(b bVar, boolean z11) {
        i(bVar.getAdapterPosition(), bVar.getItemId(), z11);
    }
}
