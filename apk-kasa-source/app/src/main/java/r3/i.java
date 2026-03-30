package r3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: TrackSelectorResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o1[] f87627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.exoplayer2.trackselection.b[] f87628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Object f87629d;

    public i(o1[] rendererConfigurations, com.google.android.exoplayer2.trackselection.b[] selections, @Nullable Object info) {
        this.f87627b = rendererConfigurations;
        this.f87628c = (com.google.android.exoplayer2.trackselection.b[]) selections.clone();
        this.f87629d = info;
        this.f87626a = rendererConfigurations.length;
    }

    public boolean a(@Nullable i other) {
        if (other == null || other.f87628c.length != this.f87628c.length) {
            return false;
        }
        for (int i11 = 0; i11 < this.f87628c.length; i11++) {
            if (!b(other, i11)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(@Nullable i other, int index) {
        return other != null && s0.c(this.f87627b[index], other.f87627b[index]) && s0.c(this.f87628c[index], other.f87628c[index]);
    }

    public boolean c(int index) {
        return this.f87627b[index] != null;
    }
}
