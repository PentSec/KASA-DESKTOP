package v70;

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

/* JADX INFO: compiled from: Aes.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Cipher f91247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Cipher f91248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f91249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f91250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SecretKey f91251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f91252f;

    public a() {
        this.f91247a = null;
        this.f91248b = null;
        this.f91249c = new Object();
        this.f91250d = new Object();
        this.f91251e = null;
        this.f91252f = null;
        try {
            this.f91247a = Cipher.getInstance("AES/CBC/PKCS7Padding");
            this.f91248b = Cipher.getInstance("AES/CBC/PKCS7Padding");
            this.f91251e = c();
            this.f91252f = new SecureRandom().generateSeed(16);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f91252f);
            this.f91247a.init(1, this.f91251e, ivParameterSpec);
            this.f91248b.init(2, this.f91251e, ivParameterSpec);
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        } catch (NoSuchPaddingException e12) {
            e12.printStackTrace();
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    private SecretKey c() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        return keyGenerator.generateKey();
    }

    public byte[] a(byte[] encrypted) throws Exception {
        byte[] bArrDoFinal;
        synchronized (this.f91250d) {
            bArrDoFinal = this.f91248b.doFinal(encrypted, 0, encrypted.length);
        }
        return bArrDoFinal;
    }

    public byte[] b(byte[] data) throws Exception {
        byte[] bArrDoFinal;
        synchronized (this.f91249c) {
            bArrDoFinal = this.f91247a.doFinal(data, 0, data.length);
        }
        return bArrDoFinal;
    }

    public a(byte[] key, byte[] iv2) {
        this.f91247a = null;
        this.f91248b = null;
        this.f91249c = new Object();
        this.f91250d = new Object();
        this.f91251e = null;
        this.f91252f = null;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(key, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(iv2);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            this.f91247a = cipher;
            cipher.init(1, secretKeySpec, ivParameterSpec);
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
            this.f91248b = cipher2;
            cipher2.init(2, secretKeySpec, ivParameterSpec);
        } catch (InvalidAlgorithmParameterException e11) {
            e11.printStackTrace();
        } catch (InvalidKeyException e12) {
            e12.printStackTrace();
        } catch (NoSuchAlgorithmException e13) {
            e13.printStackTrace();
        } catch (NoSuchPaddingException e14) {
            e14.printStackTrace();
        }
    }
}
