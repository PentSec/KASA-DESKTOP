package t3;

import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: compiled from: CacheSpan.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Comparable<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f89879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f89880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f89881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f89882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final File f89883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f89884f;

    public c(String key, long position, long length, long lastTouchTimestamp, @Nullable File file) {
        this.f89879a = key;
        this.f89880b = position;
        this.f89881c = length;
        this.f89882d = file != null;
        this.f89883e = file;
        this.f89884f = lastTouchTimestamp;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c another) {
        if (!this.f89879a.equals(another.f89879a)) {
            return this.f89879a.compareTo(another.f89879a);
        }
        long j11 = this.f89880b - another.f89880b;
        if (j11 == 0) {
            return 0;
        }
        return j11 < 0 ? -1 : 1;
    }

    public boolean b() {
        return !this.f89882d;
    }

    public boolean c() {
        return this.f89881c == -1;
    }

    public String toString() {
        long j11 = this.f89880b;
        long j12 = this.f89881c;
        StringBuilder sb2 = new StringBuilder(44);
        sb2.append("[");
        sb2.append(j11);
        sb2.append(", ");
        sb2.append(j12);
        sb2.append("]");
        return sb2.toString();
    }
}
