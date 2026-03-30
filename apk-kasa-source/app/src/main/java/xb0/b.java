package xb0;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.ProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: AndroidKeyStoreDelegate.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile b f92686b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KeyStore f92687a;

    private b() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f92687a = keyStore;
            keyStore.load(null);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e11) {
            qb0.a.g("AndroidKeyStoreDelegate", e11, "AndroidKeyStoreDelegate", new Object[0]);
        }
    }

    public static b c() {
        if (f92686b == null) {
            synchronized (b.class) {
                if (f92686b == null) {
                    f92686b = new b();
                }
            }
        }
        return f92686b;
    }

    private KeyStore.PrivateKeyEntry d(@NonNull String str) {
        try {
            this.f92687a.load(null);
            KeyStore.Entry entry = this.f92687a.getEntry(str, null);
            if (entry != null) {
                if (entry instanceof KeyStore.PrivateKeyEntry) {
                    return (KeyStore.PrivateKeyEntry) entry;
                }
                qb0.a.q("AndroidKeyStoreDelegate", "Not an instance of a PrivateKeyEntry");
                return null;
            }
            qb0.a.q("AndroidKeyStoreDelegate", "No key found under alias: " + str);
            return null;
        } catch (IOException | NullPointerException | KeyStoreException | NoSuchAlgorithmException | UnrecoverableEntryException | CertificateException e11) {
            qb0.a.g("AndroidKeyStoreDelegate", e11, "getPrivateKey", new Object[0]);
            return null;
        }
    }

    private void g(Context context) {
        h(context, Locale.ENGLISH);
    }

    private void h(Context context, Locale locale) {
        Locale.setDefault(locale);
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    public String a(@NonNull String str, @NonNull String str2) {
        KeyStore.PrivateKeyEntry privateKeyEntryD;
        if (str.isEmpty() || str2.isEmpty() || (privateKeyEntryD = d(str2)) == null) {
            return "";
        }
        try {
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
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e11) {
            qb0.a.g("AndroidKeyStoreDelegate", e11, "decryptString", new Object[0]);
            return "";
        }
    }

    public String b(@NonNull String str, @NonNull String str2) {
        KeyStore.PrivateKeyEntry privateKeyEntryD;
        byte[] byteArray;
        if (str.isEmpty() || str2.isEmpty() || (privateKeyEntryD = d(str2)) == null) {
            return "";
        }
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, privateKeyEntryD.getCertificate().getPublicKey());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, cipher);
            cipherOutputStream.write(str.getBytes("UTF-8"));
            cipherOutputStream.close();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e11) {
            qb0.a.g("AndroidKeyStoreDelegate", e11, "encryptString", new Object[0]);
            byteArray = null;
        }
        return Base64.encodeToString(byteArray, 0);
    }

    public void e(Context context, String str) {
        if (str.isEmpty() || f(str)) {
            return;
        }
        Locale locale = null;
        try {
            try {
                locale = Locale.getDefault();
                g(context);
                Calendar calendar = Calendar.getInstance(Locale.getDefault());
                Calendar calendar2 = Calendar.getInstance(Locale.getDefault());
                calendar2.add(1, 100);
                KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal("CN=Sample Name, O=Android Authority")).setDigests("SHA-256").setEncryptionPaddings("PKCS1Padding").setCertificateSerialNumber(BigInteger.ONE).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator.initialize(keyGenParameterSpecBuild);
                keyPairGenerator.generateKeyPair();
            } catch (InvalidAlgorithmParameterException e11) {
                e = e11;
                qb0.a.g("AndroidKeyStoreDelegate", e, "initKeyStore", new Object[0]);
                if (locale != null) {
                }
            } catch (NoSuchAlgorithmException e12) {
                e = e12;
                qb0.a.g("AndroidKeyStoreDelegate", e, "initKeyStore", new Object[0]);
                if (locale != null) {
                }
            } catch (NoSuchProviderException e13) {
                e = e13;
                qb0.a.g("AndroidKeyStoreDelegate", e, "initKeyStore", new Object[0]);
                if (locale != null) {
                }
            } catch (ProviderException e14) {
                e = e14;
                qb0.a.g("AndroidKeyStoreDelegate", e, "initKeyStore", new Object[0]);
                if (locale != null) {
                }
            } catch (Exception e15) {
                qb0.a.g("AndroidKeyStoreDelegate", e15, "initKeyStore", new Object[0]);
                if (locale != null) {
                }
            }
        } finally {
            if (locale != null) {
                h(context, locale);
            }
        }
    }

    public boolean f(@NonNull String str) {
        KeyStore keyStore = this.f92687a;
        if (keyStore == null) {
            return false;
        }
        try {
            if (keyStore.containsAlias(str)) {
                return this.f92687a.getCertificateChain(str) != null;
            }
            return false;
        } catch (NullPointerException | KeyStoreException e11) {
            qb0.a.g("AndroidKeyStoreDelegate", e11, "isKeyStorePrepared", new Object[0]);
            return false;
        }
    }
}
