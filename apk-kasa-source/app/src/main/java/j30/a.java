package j30;

import android.text.TextUtils;
import android.util.Base64;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: EncryptManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f79793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Integer, String> f79794b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private xb0.a f79795c;

    public String a(String str) {
        try {
            xb0.a aVar = this.f79795c;
            if (aVar != null) {
                return aVar.a(str);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return str;
    }

    public void b(String str) throws Exception {
        String str2 = this.f79794b.get(1);
        byte[] bArrDecode = Base64.decode(str.getBytes("UTF-8"), 0);
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str2, 0)));
        Cipher cipher = Cipher.getInstance("RSA/NONE/PKCS1Padding");
        cipher.init(2, rSAPrivateKey);
        byte[] bArrDoFinal = cipher.doFinal(bArrDecode);
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArrDoFinal, 0, bArr, 0, 16);
        System.arraycopy(bArrDoFinal, 16, bArr2, 0, 16);
        String strEncodeToString = Base64.encodeToString(bArr, 0);
        String strEncodeToString2 = Base64.encodeToString(bArr2, 0);
        this.f79795c = new xb0.a(bArr, bArr2);
        h(strEncodeToString, strEncodeToString2);
    }

    public String c(String str) {
        try {
            xb0.a aVar = this.f79795c;
            if (aVar != null) {
                return aVar.c(str);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return str;
    }

    public void d() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(1024, new SecureRandom());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) keyPairGenerateKeyPair.getPrivate();
        String str = new String(Base64.encode(((RSAPublicKey) keyPairGenerateKeyPair.getPublic()).getEncoded(), 0));
        String str2 = new String(Base64.encode(rSAPrivateKey.getEncoded(), 0));
        this.f79794b.put(0, str);
        this.f79794b.put(1, str2);
    }

    public String e() throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(this.f79794b.get(0))) {
            d();
        }
        return "-----BEGIN PUBLIC KEY-----\n" + this.f79794b.get(0) + "-----END PUBLIC KEY-----\n";
    }

    public boolean f() {
        return !TextUtils.isEmpty(this.f79793a);
    }

    public void g() {
        this.f79793a = "";
        this.f79795c = null;
    }

    public void h(String str, String str2) {
        this.f79793a = str;
    }
}
