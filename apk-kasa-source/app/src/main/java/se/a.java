package se;

import android.annotation.TargetApi;
import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import android.text.TextUtils;
import android.util.Base64;
import com.tplink.hellotp.util.r;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Calendar;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: CryptoManager.java */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(18)
@Deprecated
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KeyStore f88904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88905b = a.class.getSimpleName();

    public a(Context context) {
        c(context);
    }

    private void a(Context context) {
        try {
            if (this.f88904a.containsAlias("KASA_CRYPTO_ALIAS_RSA")) {
                return;
            }
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 20);
            KeyPairGeneratorSpec keyPairGeneratorSpecBuild = new KeyPairGeneratorSpec.Builder(context).setAlias("KASA_CRYPTO_ALIAS_RSA").setSubject(new X500Principal("CN=Kasa for Android, O=TP-LINK")).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            keyPairGenerator.initialize(keyPairGeneratorSpecBuild);
            keyPairGenerator.generateKeyPair();
        } catch (Exception e11) {
            r.c(this.f88905b, "Failed to create new key", e11);
        }
    }

    private void c(Context context) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f88904a = keyStore;
            keyStore.load(null);
            a(context);
        } catch (Exception e11) {
            r.c(this.f88905b, "Failed to initialize", e11);
        }
    }

    private KeyStore.PrivateKeyEntry d(Context context) throws Exception {
        if (this.f88904a.containsAlias("KASA_CRYPTO_ALIAS_RSA")) {
            this.f88904a.deleteEntry("KASA_CRYPTO_ALIAS_RSA");
        }
        a(context);
        return (KeyStore.PrivateKeyEntry) this.f88904a.getEntry("KASA_CRYPTO_ALIAS_RSA", null);
    }

    public String b(String str, Context context) throws Exception {
        KeyStore.PrivateKeyEntry privateKeyEntryD;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            privateKeyEntryD = (KeyStore.PrivateKeyEntry) this.f88904a.getEntry("KASA_CRYPTO_ALIAS_RSA", null);
        } catch (Exception unused) {
            privateKeyEntryD = d(context);
        }
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, privateKeyEntryD.getPrivateKey());
        CipherInputStream cipherInputStream = new CipherInputStream(new ByteArrayInputStream(Base64.decode(str, 0)), cipher);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i11 = cipherInputStream.read();
            if (i11 == -1) {
                break;
            }
            arrayList.add(Byte.valueOf((byte) i11));
        }
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i12 = 0; i12 < size; i12++) {
            bArr[i12] = ((Byte) arrayList.get(i12)).byteValue();
        }
        return new String(bArr, 0, size, "UTF-8");
    }
}
