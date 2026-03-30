package sk0;

/* JADX INFO: loaded from: classes8.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f89204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f89205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f89206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f89207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f89208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f89209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f89210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f89211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    o f89212i;

    o() {
    }

    o(int i11) {
        this.f89204a = i11;
    }

    void a(double d11) {
        this.f89205b = 6;
        this.f89207d = Double.doubleToRawLongBits(d11);
        this.f89211h = Integer.MAX_VALUE & (this.f89205b + ((int) d11));
    }

    void b(float f11) {
        this.f89205b = 4;
        this.f89206c = Float.floatToRawIntBits(f11);
        this.f89211h = Integer.MAX_VALUE & (this.f89205b + ((int) f11));
    }

    void c(int i11) {
        this.f89205b = 3;
        this.f89206c = i11;
        this.f89211h = (3 + i11) & Integer.MAX_VALUE;
    }

    void d(int i11, int i12) {
        this.f89205b = 33;
        this.f89206c = i11;
        this.f89211h = i12;
    }

    void e(int i11, String str, String str2, String str3) {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        this.f89205b = i11;
        this.f89208e = str;
        this.f89209f = str2;
        this.f89210g = str3;
        if (i11 == 1) {
            iHashCode = str.hashCode();
        } else {
            if (i11 != 12) {
                if (i11 != 16 && i11 != 30) {
                    if (i11 == 7) {
                        this.f89206c = 0;
                    } else if (i11 != 8) {
                        iHashCode2 = str.hashCode() * str2.hashCode();
                        iHashCode3 = str3.hashCode();
                    }
                }
                iHashCode = str.hashCode();
            } else {
                iHashCode2 = str.hashCode();
                iHashCode3 = str2.hashCode();
            }
            iHashCode = iHashCode2 * iHashCode3;
        }
        this.f89211h = (i11 + iHashCode) & Integer.MAX_VALUE;
    }

    void f(long j11) {
        this.f89205b = 5;
        this.f89207d = j11;
        this.f89211h = Integer.MAX_VALUE & (5 + ((int) j11));
    }

    void g(String str, String str2, int i11) {
        this.f89205b = 18;
        this.f89207d = i11;
        this.f89208e = str;
        this.f89209f = str2;
        this.f89211h = Integer.MAX_VALUE & ((i11 * str.hashCode() * this.f89209f.hashCode()) + 18);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean h(sk0.o r9) {
        /*
            r8 = this;
            int r0 = r8.f89205b
            r1 = 1
            if (r0 == r1) goto L96
            r2 = 12
            r3 = 0
            if (r0 == r2) goto L7f
            r2 = 16
            if (r0 == r2) goto L96
            r2 = 18
            if (r0 == r2) goto L60
            switch(r0) {
                case 3: goto L57;
                case 4: goto L57;
                case 5: goto L4c;
                case 6: goto L4c;
                case 7: goto L96;
                case 8: goto L96;
                default: goto L15;
            }
        L15:
            switch(r0) {
                case 30: goto L96;
                case 31: goto L39;
                case 32: goto L4c;
                default: goto L18;
            }
        L18:
            java.lang.String r0 = r9.f89208e
            java.lang.String r2 = r8.f89208e
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L37
            java.lang.String r0 = r9.f89209f
            java.lang.String r2 = r8.f89209f
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L37
            java.lang.String r9 = r9.f89210g
            java.lang.String r0 = r8.f89210g
            boolean r9 = r9.equals(r0)
            if (r9 == 0) goto L37
            goto L38
        L37:
            r1 = r3
        L38:
            return r1
        L39:
            int r0 = r9.f89206c
            int r2 = r8.f89206c
            if (r0 != r2) goto L4a
            java.lang.String r9 = r9.f89208e
            java.lang.String r0 = r8.f89208e
            boolean r9 = r9.equals(r0)
            if (r9 == 0) goto L4a
            goto L4b
        L4a:
            r1 = r3
        L4b:
            return r1
        L4c:
            long r4 = r9.f89207d
            long r6 = r8.f89207d
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 != 0) goto L55
            goto L56
        L55:
            r1 = r3
        L56:
            return r1
        L57:
            int r9 = r9.f89206c
            int r0 = r8.f89206c
            if (r9 != r0) goto L5e
            goto L5f
        L5e:
            r1 = r3
        L5f:
            return r1
        L60:
            long r4 = r9.f89207d
            long r6 = r8.f89207d
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L7d
            java.lang.String r0 = r9.f89208e
            java.lang.String r2 = r8.f89208e
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L7d
            java.lang.String r9 = r9.f89209f
            java.lang.String r0 = r8.f89209f
            boolean r9 = r9.equals(r0)
            if (r9 == 0) goto L7d
            goto L7e
        L7d:
            r1 = r3
        L7e:
            return r1
        L7f:
            java.lang.String r0 = r9.f89208e
            java.lang.String r2 = r8.f89208e
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L94
            java.lang.String r9 = r9.f89209f
            java.lang.String r0 = r8.f89209f
            boolean r9 = r9.equals(r0)
            if (r9 == 0) goto L94
            goto L95
        L94:
            r1 = r3
        L95:
            return r1
        L96:
            java.lang.String r9 = r9.f89208e
            java.lang.String r0 = r8.f89208e
            boolean r9 = r9.equals(r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: sk0.o.h(sk0.o):boolean");
    }

    o(int i11, o oVar) {
        this.f89204a = i11;
        this.f89205b = oVar.f89205b;
        this.f89206c = oVar.f89206c;
        this.f89207d = oVar.f89207d;
        this.f89208e = oVar.f89208e;
        this.f89209f = oVar.f89209f;
        this.f89210g = oVar.f89210g;
        this.f89211h = oVar.f89211h;
    }
}
