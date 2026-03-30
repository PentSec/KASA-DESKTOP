package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f85137b = new h(new ii0.h[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ii0.h[] f85138a;

    public h(ii0.h[] hVarArr) {
        if (hVarArr == null) {
            throw new IllegalArgumentException("'certificateList' cannot be null");
        }
        this.f85138a = hVarArr;
    }

    public static h c(InputStream inputStream) throws IOException {
        int iE0 = i1.e0(inputStream);
        if (iE0 == 0) {
            return f85137b;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(i1.X(iE0, inputStream));
        Vector vector = new Vector();
        while (byteArrayInputStream.available() > 0) {
            vector.addElement(ii0.h.h(i1.U(i1.Z(byteArrayInputStream))));
        }
        ii0.h[] hVarArr = new ii0.h[vector.size()];
        for (int i11 = 0; i11 < vector.size(); i11++) {
            hVarArr[i11] = (ii0.h) vector.elementAt(i11);
        }
        return new h(hVarArr);
    }

    public ii0.h a(int i11) {
        return this.f85138a[i11];
    }

    public boolean b() {
        return this.f85138a.length == 0;
    }
}
