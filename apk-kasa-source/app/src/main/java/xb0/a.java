package xb0;

import android.util.Base64;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AESEncrypter.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f92680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f92681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Cipher f92682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Cipher f92683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SecretKey f92684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f92685f;

    public a() {
        this(null, new SecureRandom().generateSeed(16), "AES/CBC/PKCS7Padding");
    }

    public String a(String str) throws Exception {
        byte[] bArrDoFinal;
        if (ac0.b.d(str)) {
            return "";
        }
        synchronized (this.f92681b) {
            bArrDoFinal = this.f92683d.doFinal(Base64.decode(str.getBytes("utf-8"), 0));
        }
        return new String(bArrDoFinal);
    }

    public byte[] b(byte[] bArr) throws Exception {
        byte[] bArrDoFinal;
        synchronized (this.f92681b) {
            bArrDoFinal = this.f92683d.doFinal(bArr);
        }
        return bArrDoFinal;
    }

    public String c(String str) throws Exception {
        byte[] bArrDoFinal;
        if (ac0.b.d(str)) {
            return "";
        }
        synchronized (this.f92680a) {
            bArrDoFinal = this.f92682c.doFinal(str.getBytes());
        }
        return Base64.encodeToString(bArrDoFinal, 0);
    }

    public byte[] d(byte[] bArr) throws Exception {
        byte[] bArrDoFinal;
        synchronized (this.f92680a) {
            bArrDoFinal = this.f92682c.doFinal(bArr);
        }
        return bArrDoFinal;
    }

    public SecretKey e() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);
        return keyGenerator.generateKey();
    }

    public byte[] f() {
        return this.f92684e.getEncoded();
    }

    public String g() {
        return Base64.encodeToString(this.f92685f, 0);
    }

    public String h() {
        return Base64.encodeToString(this.f92684e.getEncoded(), 0);
    }

    public void i(SecretKey secretKey) throws InvalidKeyException {
        this.f92684e = secretKey;
        this.f92682c.init(1, secretKey);
        this.f92683d.init(2, secretKey);
    }

    public a(String str) {
        this(null, null, str);
    }

    public a(String str, String str2) {
        this(Base64.decode(str, 0), Base64.decode(str2, 0));
    }

    public a(byte[] bArr, byte[] bArr2) {
        this(bArr, bArr2, "AES/CBC/PKCS7Padding");
    }

    public a(byte[] bArr, byte[] bArr2, String str) {
        this.f92680a = new Object();
        this.f92681b = new Object();
        this.f92682c = null;
        this.f92683d = null;
        this.f92684e = null;
        this.f92685f = null;
        try {
            if (bArr == null) {
                this.f92684e = e();
            } else {
                this.f92684e = new SecretKeySpec(bArr, "AES");
            }
            this.f92682c = Cipher.getInstance(str);
            this.f92683d = Cipher.getInstance(str);
            if (bArr2 == null) {
                this.f92682c.init(1, this.f92684e);
                this.f92683d.init(2, this.f92684e);
            } else {
                this.f92685f = bArr2;
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
                this.f92682c.init(1, this.f92684e, ivParameterSpec);
                this.f92683d.init(2, this.f92684e, ivParameterSpec);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e11) {
            qb0.a.h(e11, a.class.getSimpleName(), new Object[0]);
        }
    }
}
