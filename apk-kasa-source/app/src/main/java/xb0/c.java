package xb0;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.util.ArrayList;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: RSAEncrypter.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f92688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f92689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f92690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PrivateKey f92691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PublicKey f92692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f92693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Cipher f92694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Cipher f92695h;

    /* JADX INFO: compiled from: RSAEncrypter.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f92696a = new c();

        public c a() {
            this.f92696a.c();
            return this.f92696a;
        }

        public b b(PublicKey publicKey) {
            this.f92696a.f92692e = publicKey;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        PublicKey publicKey = this.f92692e;
        if (publicKey != null) {
            this.f92688a = ((RSAPublicKey) publicKey).getModulus().bitLength();
        } else {
            this.f92688a = ((RSAPrivateKey) this.f92691d).getModulus().bitLength();
        }
        this.f92690c = this.f92688a / 8;
        String str = this.f92693f;
        if (str == null || str.equals("")) {
            this.f92693f = "RSA/ECB/PKCS1Padding";
            this.f92689b = (this.f92688a / 8) - 11;
        } else {
            String[] strArrSplit = this.f92693f.split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
            if (strArrSplit.length == 3) {
                if (strArrSplit[2].equals("PKCS1Padding")) {
                    this.f92689b = (this.f92688a / 8) - 11;
                } else if (strArrSplit[2].equals("OAEPPadding") || strArrSplit[2].equals("OAEPWithSHA-1AndMGF1Padding")) {
                    this.f92689b = (this.f92688a / 8) - 42;
                } else if (strArrSplit[2].equals("OAEPWithSHA-256AndMGF1Padding")) {
                    this.f92689b = (this.f92688a / 8) - 66;
                } else if (strArrSplit[2].equals("NoPadding")) {
                    this.f92689b = (this.f92688a / 8) - 11;
                }
            }
        }
        try {
            if (this.f92692e != null) {
                Cipher cipher = Cipher.getInstance(this.f92693f);
                this.f92694g = cipher;
                f(cipher, 1, this.f92693f, this.f92692e);
            }
            if (this.f92691d != null) {
                if (this.f92693f.equals("RSA/ECB/NoPadding") || this.f92693f.equals("RSA/NONE/NoPadding")) {
                    this.f92695h = Cipher.getInstance("RSA");
                } else {
                    this.f92695h = Cipher.getInstance(this.f92693f);
                }
                f(this.f92695h, 2, this.f92693f, this.f92691d);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e11) {
            qb0.a.h(e11, c.class.getSimpleName(), new Object[0]);
        }
    }

    private void f(Cipher cipher, int i11, String str, Key key) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (str.equals("RSA/ECB/PKCS1Padding") || str.equals("RSA/ECB/OAEPPadding") || str.equals("RSA/ECB/NoPadding") || str.equals("RSA/NONE/PKCS1Padding") || str.equals("RSA/NONE/OAEPPadding") || str.equals("RSA/NONE/NoPadding")) {
            cipher.init(i11, key);
            return;
        }
        if (str.equals("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") || str.equals("RSA/NONE/OAEPWithSHA-256AndMGF1Padding")) {
            cipher.init(i11, key, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
        } else if (str.equals("RSA/ECB/OAEPWithSHA-1AndMGF1Padding") || str.equals("RSA/NONE/OAEPWithSHA-1AndMGF1Padding")) {
            cipher.init(i11, key);
        }
    }

    public synchronized byte[] d(String str) throws Exception {
        return e(str.getBytes("UTF8"));
    }

    public synchronized byte[] e(byte[] bArr) throws Exception {
        byte[] bArr2;
        int length = bArr.length;
        if (length <= this.f92689b) {
            return this.f92694g.doFinal(bArr);
        }
        ArrayList arrayList = new ArrayList(2048);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - i12;
            if (i13 <= 0) {
                break;
            }
            int i14 = this.f92689b;
            if (i13 > i14) {
                bArr2 = new byte[i14];
                System.arraycopy(bArr, i12, bArr2, 0, i14);
            } else {
                byte[] bArr3 = new byte[i13];
                System.arraycopy(bArr, i12, bArr3, 0, i13);
                bArr2 = bArr3;
            }
            for (byte b11 : this.f92694g.doFinal(bArr2)) {
                arrayList.add(Byte.valueOf(b11));
            }
            i12 += this.f92689b;
        }
        byte[] bArr4 = new byte[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i15 = i11 + 1;
            bArr4[i11] = ((Byte) it.next()).byteValue();
            i11 = i15;
        }
        return bArr4;
    }

    private c() {
    }
}
