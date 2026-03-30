package nk0;

/* JADX INFO: compiled from: ConverterSet.java */
/* JADX INFO: loaded from: classes8.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c[] f83579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a[] f83580b = new a[16];

    /* JADX INFO: compiled from: ConverterSet.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<?> f83581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f83582b;

        a(Class<?> cls, c cVar) {
            this.f83581a = cls;
            this.f83582b = cVar;
        }
    }

    e(c[] cVarArr) {
        this.f83579a = cVarArr;
    }

    private static c c(e eVar, Class<?> cls) {
        c[] cVarArr = eVar.f83579a;
        int length = cVarArr.length;
        int length2 = length;
        while (true) {
            length--;
            if (length < 0) {
                if (cls == null || length2 == 0) {
                    return null;
                }
                if (length2 == 1) {
                    return cVarArr[0];
                }
                int i11 = length2;
                while (true) {
                    length2--;
                    if (length2 < 0) {
                        break;
                    }
                    Class<?> clsE = cVarArr[length2].e();
                    int length3 = i11;
                    while (true) {
                        i11--;
                        if (i11 >= 0) {
                            if (i11 != length2 && cVarArr[i11].e().isAssignableFrom(clsE)) {
                                eVar = eVar.a(i11, null);
                                cVarArr = eVar.f83579a;
                                length3 = cVarArr.length;
                                length2 = length3 - 1;
                            }
                        }
                    }
                    i11 = length3;
                }
                if (i11 == 1) {
                    return cVarArr[0];
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unable to find best converter for type \"");
                sb2.append(cls.getName());
                sb2.append("\" from remaining set: ");
                for (int i12 = 0; i12 < i11; i12++) {
                    c cVar = cVarArr[i12];
                    Class<?> clsE2 = cVar.e();
                    sb2.append(cVar.getClass().getName());
                    sb2.append('[');
                    sb2.append(clsE2 == null ? null : clsE2.getName());
                    sb2.append("], ");
                }
                throw new IllegalStateException(sb2.toString());
            }
            c cVar2 = cVarArr[length];
            Class<?> clsE3 = cVar2.e();
            if (clsE3 == cls) {
                return cVar2;
            }
            if (clsE3 == null || (cls != null && !clsE3.isAssignableFrom(cls))) {
                eVar = eVar.a(length, null);
                cVarArr = eVar.f83579a;
                length2 = cVarArr.length;
            }
        }
    }

    e a(int i11, c[] cVarArr) {
        c[] cVarArr2 = this.f83579a;
        int length = cVarArr2.length;
        if (i11 >= length) {
            throw new IndexOutOfBoundsException();
        }
        if (cVarArr != null) {
            cVarArr[0] = cVarArr2[i11];
        }
        c[] cVarArr3 = new c[length - 1];
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            if (i13 != i11) {
                cVarArr3[i12] = cVarArr2[i13];
                i12++;
            }
        }
        return new e(cVarArr3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x000e, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0052, code lost:
    
        r7 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    nk0.c b(java.lang.Class<?> r10) throws java.lang.IllegalStateException {
        /*
            r9 = this;
            nk0.e$a[] r0 = r9.f83580b
            int r1 = r0.length
            r2 = 0
            if (r10 != 0) goto L7
            goto L1d
        L7:
            int r3 = r10.hashCode()
            int r4 = r1 + (-1)
            r3 = r3 & r4
        Le:
            r4 = r0[r3]
            if (r4 == 0) goto L1f
            java.lang.Class<?> r5 = r4.f83581a
            if (r5 != r10) goto L19
            nk0.c r10 = r4.f83582b
            return r10
        L19:
            int r3 = r3 + 1
            if (r3 < r1) goto Le
        L1d:
            r3 = r2
            goto Le
        L1f:
            nk0.c r4 = c(r9, r10)
            nk0.e$a r5 = new nk0.e$a
            r5.<init>(r10, r4)
            java.lang.Object r10 = r0.clone()
            nk0.e$a[] r10 = (nk0.e.a[]) r10
            r10[r3] = r5
            r0 = r2
        L31:
            if (r0 >= r1) goto L3d
            r3 = r10[r0]
            if (r3 != 0) goto L3a
            r9.f83580b = r10
            return r4
        L3a:
            int r0 = r0 + 1
            goto L31
        L3d:
            int r0 = r1 << 1
            nk0.e$a[] r3 = new nk0.e.a[r0]
            r5 = r2
        L42:
            if (r5 >= r1) goto L61
            r6 = r10[r5]
            java.lang.Class<?> r7 = r6.f83581a
            if (r7 != 0) goto L4b
            goto L5a
        L4b:
            int r7 = r7.hashCode()
            int r8 = r0 + (-1)
            r7 = r7 & r8
        L52:
            r8 = r3[r7]
            if (r8 == 0) goto L5c
            int r7 = r7 + 1
            if (r7 < r0) goto L52
        L5a:
            r7 = r2
            goto L52
        L5c:
            r3[r7] = r6
            int r5 = r5 + 1
            goto L42
        L61:
            r9.f83580b = r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: nk0.e.b(java.lang.Class):nk0.c");
    }

    int d() {
        return this.f83579a.length;
    }
}
