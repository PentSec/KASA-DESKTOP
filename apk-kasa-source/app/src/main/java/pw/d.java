package pw;

import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: TimeSets.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f86790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f86791b;

    public d(boolean z11, int i11) {
        this.f86790a = z11;
        this.f86791b = i11;
    }

    public static String b(int i11) {
        StringBuilder sb2 = new StringBuilder();
        int i12 = i11 / 60;
        if (i12 < 10) {
            sb2.append(0);
            sb2.append(i12);
        } else {
            sb2.append(i12);
        }
        sb2.append(SSLClient.COLON);
        int i13 = i11 % 60;
        if (i13 < 10) {
            sb2.append(0);
            sb2.append(i13);
        } else {
            sb2.append(i13);
        }
        return sb2.toString();
    }

    public int a() {
        return this.f86791b;
    }

    public boolean c() {
        return this.f86790a;
    }
}
