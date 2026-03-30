package dc0;

import androidx.annotation.NonNull;
import ec0.l;
import ec0.m;

/* JADX INFO: compiled from: VideoDownloadInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private m f74608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f74609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f74610c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Exception f74611d;

    public b(@NonNull m videoInfo, l callback) {
        this.f74608a = videoInfo;
        this.f74609b = callback;
    }

    public void a() {
        this.f74610c++;
    }

    public l b() {
        return this.f74609b;
    }

    public int c() {
        return this.f74610c;
    }

    public Exception d() {
        return this.f74611d;
    }

    @NonNull
    public m e() {
        return this.f74608a;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 instanceof b) {
            return e().equals(((b) o11).e());
        }
        return false;
    }

    public void f(Exception exception) {
        this.f74611d = exception;
    }

    public void g(int newClientID) {
        this.f74608a.h(newClientID);
    }

    public int hashCode() {
        return this.f74608a.hashCode();
    }
}
