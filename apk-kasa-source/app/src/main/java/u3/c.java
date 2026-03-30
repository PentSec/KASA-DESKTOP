package u3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.d0;

/* JADX INFO: compiled from: DolbyVisionConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f90491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f90492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f90493c;

    private c(int profile, int level, String codecs) {
        this.f90491a = profile;
        this.f90492b = level;
        this.f90493c = codecs;
    }

    @Nullable
    public static c a(d0 data) {
        String str;
        data.Q(2);
        int iD = data.D();
        int i11 = iD >> 1;
        int iD2 = ((data.D() >> 3) & 31) | ((iD & 1) << 5);
        if (i11 == 4 || i11 == 5 || i11 == 7) {
            str = "dvhe";
        } else if (i11 == 8) {
            str = "hev1";
        } else {
            if (i11 != 9) {
                return null;
            }
            str = "avc3";
        }
        String str2 = iD2 < 10 ? ".0" : ".";
        StringBuilder sb2 = new StringBuilder(str.length() + 24 + str2.length());
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i11);
        sb2.append(str2);
        sb2.append(iD2);
        return new c(i11, iD2, sb2.toString());
    }
}
