package j;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: BaseAnimatableValue.java */
/* JADX INFO: loaded from: classes.dex */
abstract class n<V, O> implements m<V, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<o.a<V>> f79690a;

    n(V v11) {
        this(Collections.singletonList(new o.a(v11)));
    }

    @Override // j.m
    public List<o.a<V>> b() {
        return this.f79690a;
    }

    @Override // j.m
    public boolean c() {
        if (this.f79690a.isEmpty()) {
            return true;
        }
        return this.f79690a.size() == 1 && this.f79690a.get(0).h();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f79690a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f79690a.toArray()));
        }
        return sb2.toString();
    }

    n(List<o.a<V>> list) {
        this.f79690a = list;
    }
}
