package j40;

import android.util.Base64;
import android.util.Log;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.util.ArrayList;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: RsaEncrypter.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements g40.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f79862i = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f79863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f79864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f79865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PrivateKey f79866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PublicKey f79867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f79868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Cipher f79869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Cipher f79870h;

    /* JADX INFO: compiled from: RsaEncrypter.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PublicKey f79871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PrivateKey f79872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f79873c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f79874d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f79875e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f79876f;

        private int b(PrivateKey privateKey) {
            int iBitLength = 1024;
            try {
                iBitLength = ((RSAPrivateKey) privateKey).getModulus().bitLength();
                Log.d(c.f79862i, "From private keylength is:" + iBitLength);
                return iBitLength;
            } catch (Exception e11) {
                e11.printStackTrace();
                return iBitLength;
            }
        }

        private int c(PublicKey publicKey) {
            int iBitLength = 1024;
            try {
                iBitLength = ((RSAPublicKey) publicKey).getModulus().bitLength();
                Log.d(c.f79862i, "keylength is:" + iBitLength);
                return iBitLength;
            } catch (Exception e11) {
                e11.printStackTrace();
                return iBitLength;
            }
        }

        private void d(c cVar) {
            PublicKey publicKey = this.f79871a;
            if (publicKey != null) {
                this.f79874d = c(publicKey);
            } else {
                this.f79874d = b(this.f79872b);
            }
            String str = this.f79873c;
            if (str == null || str.equals("")) {
                this.f79873c = "RSA/ECB/PKCS1Padding";
                this.f79875e = (this.f79874d / 8) - 11;
            } else {
                g(this.f79873c);
            }
            this.f79876f = this.f79874d / 8;
            cVar.f79867e = this.f79871a;
            cVar.f79866d = this.f79872b;
            cVar.f79863a = this.f79874d;
            cVar.f79864b = this.f79875e;
            cVar.f79865c = this.f79876f;
            cVar.f79868f = this.f79873c;
            try {
                PublicKey publicKey2 = this.f79871a;
                if (publicKey2 != null && !publicKey2.equals("")) {
                    cVar.f79869g = Cipher.getInstance(this.f79873c);
                    f(cVar.f79869g, this.f79871a);
                }
                PrivateKey privateKey = this.f79872b;
                if (privateKey != null && !privateKey.equals("")) {
                    if (!this.f79873c.equals("RSA/ECB/NoPadding") && !this.f79873c.equals("RSA/NONE/NoPadding")) {
                        cVar.f79870h = Cipher.getInstance(this.f79873c);
                        e(cVar.f79870h, this.f79872b);
                        return;
                    }
                    cVar.f79870h = Cipher.getInstance("RSA");
                    e(cVar.f79870h, this.f79872b);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        private void e(Cipher cipher, PrivateKey privateKey) throws Exception {
            if (this.f79873c.equals("RSA/ECB/PKCS1Padding") || this.f79873c.equals("RSA/ECB/OAEPPadding") || this.f79873c.equals("RSA/ECB/NoPadding") || this.f79873c.equals("RSA/NONE/PKCS1Padding") || this.f79873c.equals("RSA/NONE/OAEPPadding") || this.f79873c.equals("RSA/NONE/NoPadding")) {
                cipher.init(2, privateKey);
                return;
            }
            if (this.f79873c.equals("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") || this.f79873c.equals("RSA/NONE/OAEPWithSHA-256AndMGF1Padding")) {
                cipher.init(2, privateKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
            } else if (this.f79873c.equals("RSA/ECB/OAEPWithSHA-1AndMGF1Padding") || this.f79873c.equals("RSA/NONE/OAEPWithSHA-1AndMGF1Padding")) {
                cipher.init(2, privateKey);
            }
        }

        private void f(Cipher cipher, PublicKey publicKey) throws Exception {
            if (this.f79873c.equals("RSA/ECB/PKCS1Padding") || this.f79873c.equals("RSA/ECB/OAEPPadding") || this.f79873c.equals("RSA/ECB/NoPadding") || this.f79873c.equals("RSA/NONE/PKCS1Padding") || this.f79873c.equals("RSA/NONE/OAEPPadding") || this.f79873c.equals("RSA/NONE/NoPadding")) {
                cipher.init(1, publicKey);
                return;
            }
            if (this.f79873c.equals("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") || this.f79873c.equals("RSA/NONE/OAEPWithSHA-256AndMGF1Padding")) {
                cipher.init(1, publicKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
            } else if (this.f79873c.equals("RSA/ECB/OAEPWithSHA-1AndMGF1Padding") || this.f79873c.equals("RSA/NONE/OAEPWithSHA-1AndMGF1Padding")) {
                cipher.init(1, publicKey);
            }
        }

        private void g(String str) {
            String[] strArrSplit = str.split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
            if (strArrSplit.length == 3) {
                if (strArrSplit[2].equals("PKCS1Padding")) {
                    this.f79875e = (this.f79874d / 8) - 11;
                    return;
                }
                if (strArrSplit[2].equals("OAEPPadding") || strArrSplit[2].equals("OAEPWithSHA-1AndMGF1Padding")) {
                    this.f79875e = (this.f79874d / 8) - 42;
                } else if (strArrSplit[2].equals("OAEPWithSHA-256AndMGF1Padding")) {
                    this.f79875e = (this.f79874d / 8) - 66;
                } else if (strArrSplit[2].equals("NoPadding")) {
                    this.f79875e = (this.f79874d / 8) - 11;
                }
            }
        }

        public c a() {
            c cVar = new c();
            d(cVar);
            return cVar;
        }

        public b h(PrivateKey privateKey) {
            this.f79872b = privateKey;
            return this;
        }

        public b i(PublicKey publicKey) {
            this.f79871a = publicKey;
            return this;
        }
    }

    private byte[] m(byte[] bArr, Cipher cipher) throws Exception {
        return cipher.doFinal(bArr);
    }

    @Override // g40.c
    public String a(String str) {
        try {
            return o(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public synchronized byte[] n(byte[] bArr) throws Exception {
        int length = bArr.length;
        if (length <= this.f79864b) {
            return m(bArr, this.f79869g);
        }
        ArrayList arrayList = new ArrayList(2048);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - i12;
            if (i13 <= 0) {
                break;
            }
            int i14 = this.f79864b;
            if (i13 > i14) {
                byte[] bArr2 = new byte[i14];
                System.arraycopy(bArr, i12, bArr2, 0, i14);
                for (byte b11 : m(bArr2, this.f79869g)) {
                    arrayList.add(Byte.valueOf(b11));
                }
            } else {
                byte[] bArr3 = new byte[i13];
                System.arraycopy(bArr, i12, bArr3, 0, i13);
                for (byte b12 : m(bArr3, this.f79869g)) {
                    arrayList.add(Byte.valueOf(b12));
                }
            }
            i12 += this.f79864b;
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

    public synchronized String o(String str) throws Exception {
        byte[] bytes = str.getBytes("UTF8");
        int length = bytes.length;
        if (length <= this.f79864b) {
            return Base64.encodeToString(m(bytes, this.f79869g), 2);
        }
        ArrayList arrayList = new ArrayList(2048);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - i12;
            if (i13 <= 0) {
                break;
            }
            int i14 = this.f79864b;
            if (i13 > i14) {
                byte[] bArr = new byte[i14];
                System.arraycopy(bytes, i12, bArr, 0, i14);
                for (byte b11 : m(bArr, this.f79869g)) {
                    arrayList.add(Byte.valueOf(b11));
                }
            } else {
                byte[] bArr2 = new byte[i13];
                System.arraycopy(bytes, i12, bArr2, 0, i13);
                for (byte b12 : m(bArr2, this.f79869g)) {
                    arrayList.add(Byte.valueOf(b12));
                }
            }
            i12 += this.f79864b;
        }
        byte[] bArr3 = new byte[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            bArr3[i11] = ((Byte) it.next()).byteValue();
            i11++;
        }
        return Base64.encodeToString(bArr3, 2);
    }

    private c() {
    }
}
