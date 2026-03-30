package hv;

import kotlin.Metadata;

/* JADX INFO: compiled from: HomeAddRedPointController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \b2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004R\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lhv/e;", "", "", "bit", "", "shown", "Lpf0/j;", "c", "b", "d", "a", "I", "mShownBits", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mShownBits;

    private final void c(int i11, boolean z11) {
        if (z11) {
            this.mShownBits = i11 | this.mShownBits;
        } else {
            this.mShownBits = (~i11) & this.mShownBits;
        }
        qb0.a.f("HomeAddRedPointController", "mShownBits: " + this.mShownBits);
    }

    public final boolean a() {
        return this.mShownBits > 0;
    }

    public final void b(boolean z11) {
        c(1, z11);
    }

    public final void d(boolean z11) {
        c(2, z11);
    }
}
