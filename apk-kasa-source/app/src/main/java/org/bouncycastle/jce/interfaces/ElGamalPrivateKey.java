package org.bouncycastle.jce.interfaces;

import gj0.h;
import java.math.BigInteger;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;

/* JADX INFO: loaded from: classes8.dex */
public interface ElGamalPrivateKey extends DHKey, DHPrivateKey {
    /* synthetic */ h getParameters();

    BigInteger getX();
}
