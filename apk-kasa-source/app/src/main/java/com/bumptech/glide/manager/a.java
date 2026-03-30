package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import r0.j;

/* JADX INFO: compiled from: ActivityFragmentLifecycle.java */
/* JADX INFO: loaded from: classes.dex */
class a implements l0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<l0.f> f3119a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3121c;

    a() {
    }

    @Override // l0.e
    public void a(@NonNull l0.f fVar) {
        this.f3119a.add(fVar);
        if (this.f3121c) {
            fVar.onDestroy();
        } else if (this.f3120b) {
            fVar.onStart();
        } else {
            fVar.onStop();
        }
    }

    @Override // l0.e
    public void b(@NonNull l0.f fVar) {
        this.f3119a.remove(fVar);
    }

    void c() {
        this.f3121c = true;
        Iterator it = j.j(this.f3119a).iterator();
        while (it.hasNext()) {
            ((l0.f) it.next()).onDestroy();
        }
    }

    void d() {
        this.f3120b = true;
        Iterator it = j.j(this.f3119a).iterator();
        while (it.hasNext()) {
            ((l0.f) it.next()).onStart();
        }
    }

    void e() {
        this.f3120b = false;
        Iterator it = j.j(this.f3119a).iterator();
        while (it.hasNext()) {
            ((l0.f) it.next()).onStop();
        }
    }
}
