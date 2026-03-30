package l0;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RequestTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.bumptech.glide.request.d> f81665a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.bumptech.glide.request.d> f81666b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f81667c;

    public boolean a(@Nullable com.bumptech.glide.request.d dVar) {
        boolean z11 = true;
        if (dVar == null) {
            return true;
        }
        boolean zRemove = this.f81665a.remove(dVar);
        if (!this.f81666b.remove(dVar) && !zRemove) {
            z11 = false;
        }
        if (z11) {
            dVar.clear();
        }
        return z11;
    }

    public void b() {
        Iterator it = r0.j.j(this.f81665a).iterator();
        while (it.hasNext()) {
            a((com.bumptech.glide.request.d) it.next());
        }
        this.f81666b.clear();
    }

    public void c() {
        this.f81667c = true;
        for (com.bumptech.glide.request.d dVar : r0.j.j(this.f81665a)) {
            if (dVar.isRunning() || dVar.isComplete()) {
                dVar.clear();
                this.f81666b.add(dVar);
            }
        }
    }

    public void d() {
        this.f81667c = true;
        for (com.bumptech.glide.request.d dVar : r0.j.j(this.f81665a)) {
            if (dVar.isRunning()) {
                dVar.pause();
                this.f81666b.add(dVar);
            }
        }
    }

    public void e() {
        for (com.bumptech.glide.request.d dVar : r0.j.j(this.f81665a)) {
            if (!dVar.isComplete() && !dVar.e()) {
                dVar.clear();
                if (this.f81667c) {
                    this.f81666b.add(dVar);
                } else {
                    dVar.h();
                }
            }
        }
    }

    public void f() {
        this.f81667c = false;
        for (com.bumptech.glide.request.d dVar : r0.j.j(this.f81665a)) {
            if (!dVar.isComplete() && !dVar.isRunning()) {
                dVar.h();
            }
        }
        this.f81666b.clear();
    }

    public void g(@NonNull com.bumptech.glide.request.d dVar) {
        this.f81665a.add(dVar);
        if (!this.f81667c) {
            dVar.h();
            return;
        }
        dVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f81666b.add(dVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f81665a.size() + ", isPaused=" + this.f81667c + "}";
    }
}
