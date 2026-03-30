package org.bouncycastle.jce.interfaces;

import gj0.d;
import java.math.BigInteger;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes8.dex */
public interface ECPrivateKey extends PrivateKey {
    BigInteger getD();

    /* synthetic */ d getParameters();
}
