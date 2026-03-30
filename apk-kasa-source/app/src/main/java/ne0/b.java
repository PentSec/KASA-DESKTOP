package ne0;

import com.google.gson.j;
import je0.c;

/* JADX INFO: compiled from: TPNetworkGeneralResult.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f83309b;

    public b() {
        this.f83308a = 0;
        this.f83309b = c.f79985g.get(0);
    }

    public int a() {
        return this.f83308a;
    }

    public String b() {
        return this.f83309b;
    }

    public void c(int i11) {
        this.f83308a = i11;
    }

    public void d(String str) {
        this.f83309b = str;
    }

    public String toString() {
        j jVar = new j();
        jVar.q("errCode", Integer.valueOf(this.f83308a));
        jVar.r("errMsg", this.f83309b);
        return jVar.toString();
    }

    public b(int i11) {
        this.f83308a = i11;
        this.f83309b = c.f79985g.get(Integer.valueOf(i11));
    }

    public b(int i11, String str) {
        this.f83308a = i11;
        this.f83309b = str;
    }
}
