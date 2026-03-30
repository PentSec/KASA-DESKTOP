package org.json;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: compiled from: JSONTokener.java */
/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f85801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f85802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f85803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private char f85804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Reader f85805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f85806g;

    public d(Reader reader) {
        this.f85805f = reader.markSupported() ? reader : new BufferedReader(reader);
        this.f85801b = false;
        this.f85806g = false;
        this.f85804e = (char) 0;
        this.f85802c = 0;
        this.f85800a = 1;
        this.f85803d = 1;
    }

    public void a() throws JSONException {
        int i11;
        if (this.f85806g || (i11 = this.f85802c) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f85802c = i11 - 1;
        this.f85800a--;
        this.f85806g = true;
        this.f85801b = false;
    }

    public boolean b() {
        return this.f85801b && !this.f85806g;
    }

    public boolean c() throws JSONException {
        d();
        if (b()) {
            return false;
        }
        a();
        return true;
    }

    public char d() throws JSONException {
        int i11;
        if (this.f85806g) {
            this.f85806g = false;
            i11 = this.f85804e;
        } else {
            try {
                i11 = this.f85805f.read();
                if (i11 <= 0) {
                    this.f85801b = true;
                    i11 = 0;
                }
            } catch (IOException e11) {
                throw new JSONException(e11);
            }
        }
        this.f85802c++;
        if (this.f85804e == '\r') {
            this.f85803d++;
            this.f85800a = i11 != 10 ? 1 : 0;
        } else if (i11 == 10) {
            this.f85803d++;
            this.f85800a = 0;
        } else {
            this.f85800a++;
        }
        char c11 = (char) i11;
        this.f85804e = c11;
        return c11;
    }

    public String e(int i11) throws JSONException {
        if (i11 == 0) {
            return "";
        }
        char[] cArr = new char[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = d();
            if (b()) {
                throw i("Substring bounds error");
            }
        }
        return new String(cArr);
    }

    public char f() throws JSONException {
        char cD;
        do {
            cD = d();
            if (cD == 0) {
                break;
            }
        } while (cD <= ' ');
        return cD;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0087, code lost:
    
        throw i("Unterminated string");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String g(char r7) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
        L5:
            char r1 = r6.d()
            if (r1 == 0) goto L81
            r2 = 10
            if (r1 == r2) goto L81
            r3 = 13
            if (r1 == r3) goto L81
            r4 = 92
            if (r1 == r4) goto L22
            if (r1 != r7) goto L1e
            java.lang.String r7 = r0.toString()
            return r7
        L1e:
            r0.append(r1)
            goto L5
        L22:
            char r1 = r6.d()
            r5 = 34
            if (r1 == r5) goto L7d
            r5 = 39
            if (r1 == r5) goto L7d
            r5 = 47
            if (r1 == r5) goto L7d
            if (r1 == r4) goto L7d
            r4 = 98
            if (r1 == r4) goto L77
            r4 = 102(0x66, float:1.43E-43)
            if (r1 == r4) goto L71
            r4 = 110(0x6e, float:1.54E-43)
            if (r1 == r4) goto L6d
            r2 = 114(0x72, float:1.6E-43)
            if (r1 == r2) goto L69
            r2 = 116(0x74, float:1.63E-43)
            if (r1 == r2) goto L63
            r2 = 117(0x75, float:1.64E-43)
            if (r1 != r2) goto L5c
            r1 = 4
            java.lang.String r1 = r6.e(r1)
            r2 = 16
            int r1 = java.lang.Integer.parseInt(r1, r2)
            char r1 = (char) r1
            r0.append(r1)
            goto L5
        L5c:
            java.lang.String r7 = "Illegal escape."
            org.json.JSONException r7 = r6.i(r7)
            throw r7
        L63:
            r1 = 9
            r0.append(r1)
            goto L5
        L69:
            r0.append(r3)
            goto L5
        L6d:
            r0.append(r2)
            goto L5
        L71:
            r1 = 12
            r0.append(r1)
            goto L5
        L77:
            r1 = 8
            r0.append(r1)
            goto L5
        L7d:
            r0.append(r1)
            goto L5
        L81:
            java.lang.String r7 = "Unterminated string"
            org.json.JSONException r7 = r6.i(r7)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.d.g(char):java.lang.String");
    }

    public Object h() throws JSONException {
        char cF = f();
        if (cF == '\"' || cF == '\'') {
            return g(cF);
        }
        if (cF == '[') {
            a();
            return new a(this);
        }
        if (cF == '{') {
            a();
            return new b(this);
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (cF >= ' ' && ",:]}/\\\"[{;=#".indexOf(cF) < 0) {
            stringBuffer.append(cF);
            cF = d();
        }
        a();
        String strTrim = stringBuffer.toString().trim();
        if (strTrim.equals("")) {
            throw i("Missing value");
        }
        return b.stringToValue(strTrim);
    }

    public JSONException i(String str) {
        return new JSONException(str + toString());
    }

    public String toString() {
        return " at " + this.f85802c + " [character " + this.f85800a + " line " + this.f85803d + "]";
    }

    public d(String str) {
        this(new StringReader(str));
    }
}
