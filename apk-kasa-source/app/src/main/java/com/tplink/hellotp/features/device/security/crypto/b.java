package com.tplink.hellotp.features.device.security.crypto;

import android.text.TextUtils;
import com.tplink.hellotp.features.device.security.crypto.AesCbcWithIntegrity;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.crypto.Crypto;

/* JADX INFO: compiled from: TPAESCrypto.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements Crypto {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f15751c = "b";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f15752d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AesCbcWithIntegrity.b f15753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15754b = false;

    public b(String str) {
        try {
            this.f15753a = AesCbcWithIntegrity.k(str, "SALT_TP_AES_CRYPTOR");
        } catch (Exception e11) {
            r.c(f15751c, "Failed to create new key", e11);
        }
    }

    @Override // com.tplinkra.common.crypto.Crypto
    public String a(String str) throws Exception {
        synchronized (f15752d) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strD = AesCbcWithIntegrity.d(new AesCbcWithIntegrity.a(str), this.f15753a);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (this.f15754b) {
                r.e(f15751c, "Decryption took " + jCurrentTimeMillis2 + " mill secs");
            }
            return strD;
        }
    }

    @Override // com.tplinkra.common.crypto.Crypto
    public String b(String str) throws Exception {
        synchronized (f15752d) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            AesCbcWithIntegrity.a aVarF = AesCbcWithIntegrity.f(str, this.f15753a);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (this.f15754b) {
                r.e(f15751c, "Encryption took " + jCurrentTimeMillis2 + " mill secs");
            }
            return aVarF.toString();
        }
    }
}
