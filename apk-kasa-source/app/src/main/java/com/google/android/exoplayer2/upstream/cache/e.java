package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: compiled from: CachedContent.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TreeSet<h> f6480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<a> f6481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t3.f f6482e;

    /* JADX INFO: compiled from: CachedContent.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6484b;

        public a(long position, long length) {
            this.f6483a = position;
            this.f6484b = length;
        }

        public boolean a(long otherPosition, long otherLength) {
            long j11 = this.f6484b;
            if (j11 == -1) {
                return otherPosition >= this.f6483a;
            }
            if (otherLength == -1) {
                return false;
            }
            long j12 = this.f6483a;
            return j12 <= otherPosition && otherPosition + otherLength <= j12 + j11;
        }

        public boolean b(long otherPosition, long otherLength) {
            long j11 = this.f6483a;
            if (j11 > otherPosition) {
                return otherLength == -1 || otherPosition + otherLength > j11;
            }
            long j12 = this.f6484b;
            return j12 == -1 || j11 + j12 > otherPosition;
        }
    }

    public e(int id2, String key) {
        this(id2, key, t3.f.f89887c);
    }

    public void a(h span) {
        this.f6480c.add(span);
    }

    public boolean b(t3.e mutations) {
        this.f6482e = this.f6482e.g(mutations);
        return !r2.equals(r0);
    }

    public t3.f c() {
        return this.f6482e;
    }

    public h d(long position, long length) {
        h hVarI = h.i(this.f6479b, position);
        h hVarFloor = this.f6480c.floor(hVarI);
        if (hVarFloor != null && hVarFloor.f89880b + hVarFloor.f89881c > position) {
            return hVarFloor;
        }
        h hVarCeiling = this.f6480c.ceiling(hVarI);
        if (hVarCeiling != null) {
            long j11 = hVarCeiling.f89880b - position;
            length = length == -1 ? j11 : Math.min(j11, length);
        }
        return h.h(this.f6479b, position, length);
    }

    public TreeSet<h> e() {
        return this.f6480c;
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || e.class != o11.getClass()) {
            return false;
        }
        e eVar = (e) o11;
        return this.f6478a == eVar.f6478a && this.f6479b.equals(eVar.f6479b) && this.f6480c.equals(eVar.f6480c) && this.f6482e.equals(eVar.f6482e);
    }

    public boolean f() {
        return this.f6480c.isEmpty();
    }

    public boolean g(long position, long length) {
        for (int i11 = 0; i11 < this.f6481d.size(); i11++) {
            if (this.f6481d.get(i11).a(position, length)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.f6481d.isEmpty();
    }

    public int hashCode() {
        return (((this.f6478a * 31) + this.f6479b.hashCode()) * 31) + this.f6482e.hashCode();
    }

    public boolean i(long position, long length) {
        for (int i11 = 0; i11 < this.f6481d.size(); i11++) {
            if (this.f6481d.get(i11).b(position, length)) {
                return false;
            }
        }
        this.f6481d.add(new a(position, length));
        return true;
    }

    public boolean j(t3.c span) {
        if (!this.f6480c.remove(span)) {
            return false;
        }
        File file = span.f89883e;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public h k(h cacheSpan, long lastTouchTimestamp, boolean updateFile) {
        com.google.android.exoplayer2.util.a.g(this.f6480c.remove(cacheSpan));
        File file = (File) com.google.android.exoplayer2.util.a.e(cacheSpan.f89883e);
        if (updateFile) {
            File fileK = h.k((File) com.google.android.exoplayer2.util.a.e(file.getParentFile()), this.f6478a, cacheSpan.f89880b, lastTouchTimestamp);
            if (file.renameTo(fileK)) {
                file = fileK;
            } else {
                String strValueOf = String.valueOf(file);
                String strValueOf2 = String.valueOf(fileK);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21 + strValueOf2.length());
                sb2.append("Failed to rename ");
                sb2.append(strValueOf);
                sb2.append(" to ");
                sb2.append(strValueOf2);
                s.h("CachedContent", sb2.toString());
            }
        }
        h hVarD = cacheSpan.d(file, lastTouchTimestamp);
        this.f6480c.add(hVarD);
        return hVarD;
    }

    public void l(long position) {
        for (int i11 = 0; i11 < this.f6481d.size(); i11++) {
            if (this.f6481d.get(i11).f6483a == position) {
                this.f6481d.remove(i11);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public e(int id2, String key, t3.f metadata) {
        this.f6478a = id2;
        this.f6479b = key;
        this.f6482e = metadata;
        this.f6480c = new TreeSet<>();
        this.f6481d = new ArrayList<>();
    }
}
