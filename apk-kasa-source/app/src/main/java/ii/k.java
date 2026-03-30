package ii;

import android.net.Uri;

/* JADX INFO: compiled from: RecordResponse.java */
/* JADX INFO: loaded from: classes3.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f78357a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f78358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f78359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f78360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f78361e;

    public k(Uri uri, String str) {
        this.f78358b = uri;
        this.f78359c = str;
    }

    public long a() {
        return this.f78361e;
    }

    public int b() {
        return this.f78360d;
    }

    public Uri c() {
        return this.f78358b;
    }

    public int d() {
        return this.f78357a;
    }

    public String e() {
        return this.f78359c;
    }

    public k(int i11) {
        this.f78360d = i11;
    }

    public k(Uri uri, String str, int i11) {
        this.f78358b = uri;
        this.f78359c = str;
        this.f78360d = i11;
    }

    public k(Uri uri, String str, int i11, long j11) {
        this.f78358b = uri;
        this.f78359c = str;
        this.f78360d = i11;
        this.f78361e = j11;
    }

    public k(long j11) {
        this.f78361e = j11;
    }
}
