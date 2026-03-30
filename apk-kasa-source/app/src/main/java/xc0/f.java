package xc0;

import android.util.Base64;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: Rsa.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile f f92718e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PublicKey f92719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Cipher f92720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Cipher f92721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f92722d = new Object();

    private f() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            KeyPair keyPairGenKeyPair = keyPairGenerator.genKeyPair();
            this.f92719a = keyPairGenKeyPair.getPublic();
            PrivateKey privateKey = keyPairGenKeyPair.getPrivate();
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
            this.f92720b = cipher;
            cipher.init(1, this.f92719a);
            Cipher cipher2 = Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
            this.f92721c = cipher2;
            cipher2.init(2, privateKey);
        } catch (InvalidKeyException e11) {
            e11.printStackTrace();
        } catch (NoSuchAlgorithmException e12) {
            e12.printStackTrace();
        } catch (NoSuchPaddingException e13) {
            e13.printStackTrace();
        }
    }

    public static f b() {
        if (f92718e == null) {
            synchronized (f.class) {
                if (f92718e == null) {
                    f92718e = new f();
                }
            }
        }
        return f92718e;
    }

    public byte[] a(byte[] bArr) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrDoFinal;
        synchronized (this.f92722d) {
            bArrDoFinal = this.f92721c.doFinal(bArr);
        }
        return bArrDoFinal;
    }

    public String c() throws IOException {
        String string;
        synchronized (this.f92722d) {
            char[] cArr = new char[64];
            StringWriter stringWriter = new StringWriter();
            BufferedWriter bufferedWriter = new BufferedWriter(stringWriter);
            bufferedWriter.write("-----BEGIN PUBLIC KEY-----");
            bufferedWriter.newLine();
            byte[] bArrEncode = Base64.encode(this.f92719a.getEncoded(), 2);
            for (int i11 = 0; i11 < bArrEncode.length; i11 += 64) {
                int i12 = 0;
                while (i12 != 64) {
                    int i13 = i11 + i12;
                    if (i13 >= bArrEncode.length) {
                        break;
                    }
                    cArr[i12] = (char) bArrEncode[i13];
                    i12++;
                }
                bufferedWriter.write(cArr, 0, i12);
                bufferedWriter.newLine();
            }
            bufferedWriter.write("-----END PUBLIC KEY-----");
            bufferedWriter.newLine();
            bufferedWriter.flush();
            string = stringWriter.toString();
        }
        return string;
    }
}
