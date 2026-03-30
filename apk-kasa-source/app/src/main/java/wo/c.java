package wo;

import androidx.annotation.NonNull;
import d0.g;

/* JADX INFO: compiled from: AesThumbnailUrl.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f92241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f92242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f92243k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f92244l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f92245m;

    public c(@NonNull String str, String str2) {
        this(str, str2, null, null, -1);
    }

    @Override // d0.g
    public String c() {
        return this.f92241i;
    }

    public c(@NonNull String str, String str2, byte[] bArr, byte[] bArr2, int i11) {
        super(str2);
        this.f92242j = str2;
        this.f92241i = str;
        this.f92243k = bArr;
        this.f92244l = bArr2;
        this.f92245m = i11;
    }
}
