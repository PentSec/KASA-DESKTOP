package w60;

import androidx.annotation.NonNull;
import x60.c;
import x60.d;

/* JADX INFO: compiled from: ImageDownloadInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private d f92029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f92030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f92031c = 0;

    public b(@NonNull d imageInfo, c callback) {
        this.f92029a = imageInfo;
        this.f92030b = callback;
    }

    public void a() {
        this.f92031c++;
    }

    public c b() {
        return this.f92030b;
    }

    public int c() {
        return this.f92031c;
    }

    @NonNull
    public d d() {
        return this.f92029a;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 instanceof b) {
            return d().equals(((b) o11).d());
        }
        return false;
    }

    public int hashCode() {
        return this.f92029a.hashCode();
    }
}
