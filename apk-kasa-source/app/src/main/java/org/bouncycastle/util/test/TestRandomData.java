package org.bouncycastle.util.test;

import org.bouncycastle.util.encoders.d;
import org.bouncycastle.util.test.FixedSecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public class TestRandomData extends FixedSecureRandom {
    public TestRandomData(String str) {
        super(new FixedSecureRandom.c[]{new FixedSecureRandom.b(d.a(str))});
    }

    public TestRandomData(byte[] bArr) {
        super(new FixedSecureRandom.c[]{new FixedSecureRandom.b(bArr)});
    }
}
