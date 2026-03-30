package sm;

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
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f89347i = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f89349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PrivateKey f89351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PublicKey f89352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f89353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Cipher f89354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Cipher f89355h;

    /* JADX INFO: compiled from: RsaEncrypter.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PublicKey f89356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PrivateKey f89357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f89358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f89359d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f89360e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f89361f;

        private int b(PrivateKey privateKey) {
            int iBitLength = 1024;
            try {
                iBitLength = ((RSAPrivateKey) privateKey).getModulus().bitLength();
                Log.d(a.f89347i, "From private keylength is:" + iBitLength);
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
                Log.d(a.f89347i, "keylength is:" + iBitLength);
                return iBitLength;
            } catch (Exception e11) {
                e11.printStackTrace();
                return iBitLength;
            }
        }

        private void d(a aVar) {
            PublicKey publicKey = this.f89356a;
            if (publicKey != null) {
                this.f89359d = c(publicKey);
            } else {
                this.f89359d = b(this.f89357b);
            }
            String str = this.f89358c;
            if (str == null || str.equals("")) {
                this.f89358c = "RSA/ECB/PKCS1Padding";
                this.f89360e = (this.f89359d / 8) - 11;
            } else {
                g(this.f89358c);
            }
            this.f89361f = this.f89359d / 8;
            aVar.f89352e = this.f89356a;
            aVar.f89351d = this.f89357b;
            aVar.f89348a = this.f89359d;
            aVar.f89349b = this.f89360e;
            aVar.f89350c = this.f89361f;
            aVar.f89353f = this.f89358c;
            try {
                PublicKey publicKey2 = this.f89356a;
                if (publicKey2 != null && !publicKey2.equals("")) {
                    aVar.f89354g = Cipher.getInstance(this.f89358c);
                    f(aVar.f89354g, this.f89356a);
                }
                PrivateKey privateKey = this.f89357b;
                if (privateKey != null && !privateKey.equals("")) {
                    if (!this.f89358c.equals("RSA/ECB/NoPadding") && !this.f89358c.equals("RSA/NONE/NoPadding")) {
                        aVar.f89355h = Cipher.getInstance(this.f89358c);
                        e(aVar.f89355h, this.f89357b);
                        return;
                    }
                    aVar.f89355h = Cipher.getInstance("RSA");
                    e(aVar.f89355h, this.f89357b);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        private void e(Cipher cipher, PrivateKey privateKey) throws Exception {
            if (this.f89358c.equals("RSA/ECB/PKCS1Padding") || this.f89358c.equals("RSA/ECB/OAEPPadding") || this.f89358c.equals("RSA/ECB/NoPadding") || this.f89358c.equals("RSA/NONE/PKCS1Padding") || this.f89358c.equals("RSA/NONE/OAEPPadding") || this.f89358c.equals("RSA/NONE/NoPadding")) {
                cipher.init(2, privateKey);
                return;
            }
            if (this.f89358c.equals("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") || this.f89358c.equals("RSA/NONE/OAEPWithSHA-256AndMGF1Padding")) {
                cipher.init(2, privateKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
            } else if (this.f89358c.equals("RSA/ECB/OAEPWithSHA-1AndMGF1Padding") || this.f89358c.equals("RSA/NONE/OAEPWithSHA-1AndMGF1Padding")) {
                cipher.init(2, privateKey);
            }
        }

        private void f(Cipher cipher, PublicKey publicKey) throws Exception {
            if (this.f89358c.equals("RSA/ECB/PKCS1Padding") || this.f89358c.equals("RSA/ECB/OAEPPadding") || this.f89358c.equals("RSA/ECB/NoPadding") || this.f89358c.equals("RSA/NONE/PKCS1Padding") || this.f89358c.equals("RSA/NONE/OAEPPadding") || this.f89358c.equals("RSA/NONE/NoPadding")) {
                cipher.init(1, publicKey);
                return;
            }
            if (this.f89358c.equals("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") || this.f89358c.equals("RSA/NONE/OAEPWithSHA-256AndMGF1Padding")) {
                cipher.init(1, publicKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
            } else if (this.f89358c.equals("RSA/ECB/OAEPWithSHA-1AndMGF1Padding") || this.f89358c.equals("RSA/NONE/OAEPWithSHA-1AndMGF1Padding")) {
                cipher.init(1, publicKey);
            }
        }

        private void g(String str) {
            String[] strArrSplit = str.split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
            if (strArrSplit.length == 3) {
                if (strArrSplit[2].equals("PKCS1Padding")) {
                    this.f89360e = (this.f89359d / 8) - 11;
                    return;
                }
                if (strArrSplit[2].equals("OAEPPadding") || strArrSplit[2].equals("OAEPWithSHA-1AndMGF1Padding")) {
                    this.f89360e = (this.f89359d / 8) - 42;
                } else if (strArrSplit[2].equals("OAEPWithSHA-256AndMGF1Padding")) {
                    this.f89360e = (this.f89359d / 8) - 66;
                } else if (strArrSplit[2].equals("NoPadding")) {
                    this.f89360e = (this.f89359d / 8) - 11;
                }
            }
        }

        public a a() {
            a aVar = new a();
            d(aVar);
            return aVar;
        }

        public b h(PublicKey publicKey) {
            this.f89356a = publicKey;
            return this;
        }
    }

    private byte[] l(byte[] bArr, Cipher cipher) throws Exception {
        return cipher.doFinal(bArr);
    }

    public synchronized byte[] m(String str) throws Exception {
        byte[] bytes = str.getBytes("UTF8");
        int length = bytes.length;
        if (length <= this.f89349b) {
            return l(bytes, this.f89354g);
        }
        ArrayList arrayList = new ArrayList(2048);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = length - i12;
            if (i13 <= 0) {
                break;
            }
            int i14 = this.f89349b;
            if (i13 > i14) {
                byte[] bArr = new byte[i14];
                System.arraycopy(bytes, i12, bArr, 0, i14);
                for (byte b11 : l(bArr, this.f89354g)) {
                    arrayList.add(Byte.valueOf(b11));
                }
            } else {
                byte[] bArr2 = new byte[i13];
                System.arraycopy(bytes, i12, bArr2, 0, i13);
                for (byte b12 : l(bArr2, this.f89354g)) {
                    arrayList.add(Byte.valueOf(b12));
                }
            }
            i12 += this.f89349b;
        }
        byte[] bArr3 = new byte[arrayList.size()];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i15 = i11 + 1;
            bArr3[i11] = ((Byte) it.next()).byteValue();
            i11 = i15;
        }
        return bArr3;
    }

    private a() {
    }
}
