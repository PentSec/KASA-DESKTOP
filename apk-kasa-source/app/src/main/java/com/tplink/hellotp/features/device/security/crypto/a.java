package com.tplink.hellotp.features.device.security.crypto;

import androidx.annotation.Nullable;
import com.tplinkra.common.crypto.Crypto;
import x7.i;

/* JADX INFO: compiled from: CryptoResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static b a(zd0.a aVar) {
        return new b(aVar.K());
    }

    @Nullable
    public static Crypto b(int i11, i iVar) {
        if (i11 == 2 || i11 == 3) {
            return a(zd0.a.t(iVar));
        }
        return null;
    }
}
