package xc0;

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
    private Cipher f92701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Cipher f92702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f92703c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f92704d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SecretKey f92705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f92706f;

    public a() {
        this.f92701a = null;
        this.f92702b = null;
        this.f92705e = null;
        this.f92706f = null;
        try {
            this.f92701a = Cipher.getInstance("AES/CBC/PKCS7Padding");
            this.f92702b = Cipher.getInstance("AES/CBC/PKCS7Padding");
            this.f92705e = b();
            this.f92706f = new SecureRandom().generateSeed(16);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f92706f);
            this.f92701a.init(1, this.f92705e, ivParameterSpec);
            this.f92702b.init(2, this.f92705e, ivParameterSpec);
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        } catch (NoSuchPaddingException e12) {
            e12.printStackTrace();
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }

    private SecretKey b() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        return keyGenerator.generateKey();
    }

    public int a(byte[] bArr, byte[] bArr2, int i11) throws Exception {
        int iDoFinal;
        synchronized (this.f92704d) {
            iDoFinal = this.f92702b.doFinal(bArr, 0, i11, bArr2);
        }
        return iDoFinal;
    }

    public void c(byte[] bArr, byte[] bArr2) throws InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        this.f92701a.init(1, secretKeySpec, ivParameterSpec);
        this.f92702b.init(2, secretKeySpec, ivParameterSpec);
    }
}
