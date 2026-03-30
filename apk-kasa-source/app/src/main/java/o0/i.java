package o0;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: SimpleTarget.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class i<Z> extends a<Z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f83759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f83760c;

    public i() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // o0.k
    public final void g(@NonNull j jVar) {
        if (r0.j.u(this.f83759b, this.f83760c)) {
            jVar.d(this.f83759b, this.f83760c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f83759b + " and height: " + this.f83760c + ", either provide dimensions in the constructor or call override()");
    }

    public i(int i11, int i12) {
        this.f83759b = i11;
        this.f83760c = i12;
    }

    @Override // o0.k
    public void d(@NonNull j jVar) {
    }
}
