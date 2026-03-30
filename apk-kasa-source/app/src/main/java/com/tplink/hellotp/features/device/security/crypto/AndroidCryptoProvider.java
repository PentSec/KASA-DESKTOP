package com.tplink.hellotp.features.device.security.crypto;

import android.content.Context;
import com.tplinkra.common.crypto.Crypto;
import com.tplinkra.common.crypto.CryptoProvider;
import n8.f;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AndroidCryptoProvider implements CryptoProvider {
    private static volatile AndroidCryptoProvider INSTANCE;
    protected static final Object LOCK = new Object();
    private i tpApplication = i.u();

    public AndroidCryptoProvider(Context context) {
    }

    public static AndroidCryptoProvider getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (LOCK) {
                INSTANCE = new AndroidCryptoProvider(context);
            }
        }
        return INSTANCE;
    }

    @Override // com.tplinkra.common.crypto.CryptoProvider
    public Crypto getCrypto() {
        return a.b(f.b(), this.tpApplication);
    }
}
