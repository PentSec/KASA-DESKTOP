package r3;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackSelectionArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f[] f87622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f87623c;

    public g(f... trackSelections) {
        this.f87622b = trackSelections;
        this.f87621a = trackSelections.length;
    }

    @Nullable
    public f a(int index) {
        return this.f87622b[index];
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f87622b, ((g) obj).f87622b);
    }

    public int hashCode() {
        if (this.f87623c == 0) {
            this.f87623c = 527 + Arrays.hashCode(this.f87622b);
        }
        return this.f87623c;
    }
}
