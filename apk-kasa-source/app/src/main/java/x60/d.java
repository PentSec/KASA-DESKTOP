package x60;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ImageInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private String f92504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f92505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f92506c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f92508e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92507d = 2;

    public d(String deviceIdMD5, int userId, String fileId) {
        this.f92504a = deviceIdMD5;
        this.f92506c = userId;
        this.f92505b = fileId;
    }

    public int a() {
        return this.f92506c;
    }

    public String b() {
        return this.f92504a;
    }

    public String c() {
        return this.f92505b;
    }

    public int d() {
        return this.f92507d;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (!(o11 instanceof d)) {
            return false;
        }
        d dVar = (d) o11;
        return b().equals(dVar.b()) && c().equals(dVar.c()) && d() == dVar.d();
    }

    public int hashCode() {
        return (c().hashCode() * 31) + b().hashCode();
    }
}
