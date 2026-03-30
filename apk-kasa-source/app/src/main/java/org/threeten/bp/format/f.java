package org.threeten.bp.format;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: DecimalStyle.java */
/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f86024e = new f('0', '+', '-', '.');

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentMap<Locale, f> f86025f = new ConcurrentHashMap(16, 0.75f, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f86026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f86027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char f86028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final char f86029d;

    private f(char c11, char c12, char c13, char c14) {
        this.f86026a = c11;
        this.f86027b = c12;
        this.f86028c = c13;
        this.f86029d = c14;
    }

    String a(String str) {
        char c11 = this.f86026a;
        if (c11 == '0') {
            return str;
        }
        int i11 = c11 - '0';
        char[] charArray = str.toCharArray();
        for (int i12 = 0; i12 < charArray.length; i12++) {
            charArray[i12] = (char) (charArray[i12] + i11);
        }
        return new String(charArray);
    }

    int b(char c11) {
        int i11 = c11 - this.f86026a;
        if (i11 < 0 || i11 > 9) {
            return -1;
        }
        return i11;
    }

    public char c() {
        return this.f86029d;
    }

    public char d() {
        return this.f86028c;
    }

    public char e() {
        return this.f86027b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f86026a == fVar.f86026a && this.f86027b == fVar.f86027b && this.f86028c == fVar.f86028c && this.f86029d == fVar.f86029d;
    }

    public char f() {
        return this.f86026a;
    }

    public int hashCode() {
        return this.f86026a + this.f86027b + this.f86028c + this.f86029d;
    }

    public String toString() {
        return "DecimalStyle[" + this.f86026a + this.f86027b + this.f86028c + this.f86029d + "]";
    }
}
