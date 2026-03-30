package com.google.android.exoplayer2.offline;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.scheduler.Requirements;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: DownloadManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Requirements f5061k = new Requirements(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArraySet<InterfaceC0077a> f5063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<b3.a> f5070i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c3.a f5071j;

    private void g() {
        Iterator<InterfaceC0077a> it = this.f5063b.iterator();
        while (it.hasNext()) {
            it.next().b(this, this.f5069h);
        }
    }

    private void h(c3.a requirementsWatcher, int notMetRequirements) {
        Requirements requirementsF = requirementsWatcher.f();
        if (this.f5068g != notMetRequirements) {
            this.f5068g = notMetRequirements;
            this.f5064c++;
            throw null;
        }
        boolean zP = p();
        Iterator<InterfaceC0077a> it = this.f5063b.iterator();
        while (it.hasNext()) {
            it.next().a(this, requirementsF, notMetRequirements);
        }
        if (zP) {
            g();
        }
    }

    private void m(boolean downloadsPaused) {
        if (this.f5067f == downloadsPaused) {
            return;
        }
        this.f5067f = downloadsPaused;
        this.f5064c++;
        throw null;
    }

    private boolean p() {
        boolean z11;
        if (this.f5067f || this.f5068g == 0) {
            z11 = false;
        } else {
            for (int i11 = 0; i11 < this.f5070i.size(); i11++) {
                if (this.f5070i.get(i11).f997a == 0) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        boolean z12 = this.f5069h != z11;
        this.f5069h = z11;
        return z12;
    }

    public void a(DownloadRequest request, int stopReason) {
        this.f5064c++;
        throw null;
    }

    public void b(InterfaceC0077a listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f5063b.add(listener);
    }

    public List<b3.a> c() {
        return this.f5070i;
    }

    public boolean d() {
        return this.f5067f;
    }

    public boolean e() {
        return this.f5065d == 0 && this.f5064c == 0;
    }

    public boolean f() {
        return this.f5066e;
    }

    public void i() {
        m(true);
    }

    public void j() {
        this.f5064c++;
        throw null;
    }

    public void k(String id2) {
        this.f5064c++;
        throw null;
    }

    public void l() {
        m(false);
    }

    public void n(Requirements requirements) {
        if (requirements.equals(this.f5071j.f())) {
            return;
        }
        this.f5071j.j();
        c3.a aVar = new c3.a(this.f5062a, null, requirements);
        this.f5071j = aVar;
        h(this.f5071j, aVar.i());
    }

    public void o(@Nullable String id2, int stopReason) {
        this.f5064c++;
        throw null;
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DownloadManager.java */
    public interface InterfaceC0077a {
        default void b(a downloadManager, boolean waitingForRequirements) {
        }

        default void a(a downloadManager, Requirements requirements, int notMetRequirements) {
        }
    }
}
