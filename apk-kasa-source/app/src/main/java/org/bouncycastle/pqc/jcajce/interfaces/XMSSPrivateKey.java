package org.bouncycastle.pqc.jcajce.interfaces;

import java.security.PrivateKey;

/* JADX INFO: loaded from: classes8.dex */
public interface XMSSPrivateKey extends PrivateKey {
    /* synthetic */ int getHeight();

    /* synthetic */ String getTreeDigest();

    long getUsagesRemaining();
}
