package com.tplink.libtputility.security;

import ac0.b;
import android.content.Context;
import androidx.annotation.RequiresPermission;
import ii0.w;
import java.io.IOException;
import java.io.StringReader;
import java.security.PublicKey;
import java.util.UUID;
import org.bouncycastle.openssl.c;
import org.bouncycastle.openssl.e;
import zb0.a;

/* JADX INFO: loaded from: classes6.dex */
public class PlainEncryptKeyDelegate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile PlainEncryptKeyDelegate f71375b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f71376a;

    static {
        System.loadLibrary("tpcommontool");
    }

    private PlainEncryptKeyDelegate(Context context) {
        this.f71376a = new a(context, "aria_sp");
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    @Deprecated
    public static String a(Context context) {
        String strD = c(context).d();
        if (b.d(strD)) {
            strD = wb0.b.a(context);
        }
        if (b.d(strD)) {
            strD = UUID.randomUUID().toString();
        }
        if (!b.d(strD)) {
            c(context).g(strD);
        }
        return generateAccountKey(strD);
    }

    @Deprecated
    public static String b() {
        return generateEncryptKey();
    }

    private static PlainEncryptKeyDelegate c(Context context) {
        if (f71375b == null) {
            synchronized (PlainEncryptKeyDelegate.class) {
                if (f71375b == null) {
                    f71375b = new PlainEncryptKeyDelegate(context);
                }
            }
        }
        return f71375b;
    }

    private String d() {
        return this.f71376a.f("ENCRYPT_UUID_KEY", null);
    }

    public static PublicKey e() {
        return f("-----BEGIN PUBLIC KEY-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAviMEj2Kss5OZzWS1Qyfz\nErRbg9wjDRvLem1enx/cr8CvSETdMtEctRSQdwvdpOWVFEhGQXeNSbs5me55u8ZI\neE3ph2JOW5PU++PsnvUIqqf8AJB1h+j0DcE+7tlsLRquskpNK9p6L/ziB8s/MaeA\nr//Nkhvdo32ax16UyzpeaOuReaLspDEHPN6+C7q6GFRZ8v0ILkQAFfGAEy94DI6Q\nCeXwBA90zLDDwKnyFwfp6r1Yi/1pUWzyXQLKmxzZJoiYO/J16fvyR4ILqzt40fyY\ncPsg+hpZUeGotBEt3AqTToeWPHbHKPCTgjMmYYGI0eqwbnMKKYMdZ34fViEDHhUy\newIDAQAB\n-----END PUBLIC KEY-----\n");
    }

    public static PublicKey f(String str) {
        try {
            Object object = new e(new StringReader(str)).readObject();
            if (object instanceof w) {
                return new qj0.a().d((w) object);
            }
            if (object instanceof c) {
                return new qj0.a().b((c) object).getPublic();
            }
            return null;
        } catch (IOException e11) {
            qb0.a.g(PlainEncryptKeyDelegate.class.getSimpleName(), e11, "readPublicKey", new Object[0]);
            return null;
        }
    }

    private void g(String str) {
        this.f71376a.k("ENCRYPT_UUID_KEY", str);
    }

    private static native String generateAccountKey(String str);

    private static native String generateEncryptKey();
}
