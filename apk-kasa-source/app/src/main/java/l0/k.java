package l0;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: TargetTracker.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<o0.k<?>> f81668a = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.f81668a.clear();
    }

    @NonNull
    public List<o0.k<?>> c() {
        return r0.j.j(this.f81668a);
    }

    public void f(@NonNull o0.k<?> kVar) {
        this.f81668a.add(kVar);
    }

    public void j(@NonNull o0.k<?> kVar) {
        this.f81668a.remove(kVar);
    }

    @Override // l0.f
    public void onDestroy() {
        Iterator it = r0.j.j(this.f81668a).iterator();
        while (it.hasNext()) {
            ((o0.k) it.next()).onDestroy();
        }
    }

    @Override // l0.f
    public void onStart() {
        Iterator it = r0.j.j(this.f81668a).iterator();
        while (it.hasNext()) {
            ((o0.k) it.next()).onStart();
        }
    }

    @Override // l0.f
    public void onStop() {
        Iterator it = r0.j.j(this.f81668a).iterator();
        while (it.hasNext()) {
            ((o0.k) it.next()).onStop();
        }
    }
}
