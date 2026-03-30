package j2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h;
import com.google.android.exoplayer2.p;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f79728d = new a(0, 0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h<a> f79729e = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f79731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f79732c;

    public a(int playbackType, int minVolume, int maxVolume) {
        this.f79730a = playbackType;
        this.f79731b = minVolume;
        this.f79732c = maxVolume;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f79730a == aVar.f79730a && this.f79731b == aVar.f79731b && this.f79732c == aVar.f79732c;
    }

    public int hashCode() {
        return ((((527 + this.f79730a) * 31) + this.f79731b) * 31) + this.f79732c;
    }
}
