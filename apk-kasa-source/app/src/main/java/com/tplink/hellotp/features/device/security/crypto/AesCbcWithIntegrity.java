package com.tplink.hellotp.features.device.security.crypto;

import android.os.Build;
import android.os.Process;
import android.util.Base64;
import android.util.Log;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public class AesCbcWithIntegrity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final AtomicBoolean f15744a = new AtomicBoolean(false);

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SecretKey f15749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretKey f15750b;

        public b(SecretKey secretKey, SecretKey secretKey2) {
            c(secretKey);
            d(secretKey2);
        }

        public SecretKey a() {
            return this.f15749a;
        }

        public SecretKey b() {
            return this.f15750b;
        }

        public void c(SecretKey secretKey) {
            this.f15749a = secretKey;
        }

        public void d(SecretKey secretKey) {
            this.f15750b = secretKey;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f15750b.equals(bVar.f15750b) && this.f15749a.equals(bVar.f15749a);
        }

        public int hashCode() {
            return ((this.f15749a.hashCode() + 31) * 31) + this.f15750b.hashCode();
        }

        public String toString() {
            return Base64.encodeToString(a().getEncoded(), 2) + SSLClient.COLON + Base64.encodeToString(b().getEncoded(), 2);
        }
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < bArr.length; i12++) {
            i11 |= bArr[i12] ^ bArr2[i12];
        }
        return i11 == 0;
    }

    private static byte[] b(byte[] bArr, int i11, int i12) {
        int i13 = i12 - i11;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i11, bArr2, 0, i13);
        return bArr2;
    }

    public static byte[] c(a aVar, b bVar) throws GeneralSecurityException {
        if (!a(m(a.d(aVar.b(), aVar.a()), bVar.b()), aVar.c())) {
            throw new GeneralSecurityException("MAC stored in civ does not match computed MAC.");
        }
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, bVar.a(), new IvParameterSpec(aVar.b()));
        return cipher.doFinal(aVar.a());
    }

    public static String d(a aVar, b bVar) throws GeneralSecurityException, UnsupportedEncodingException {
        return e(aVar, bVar, "UTF-8");
    }

    public static String e(a aVar, b bVar, String str) throws GeneralSecurityException, UnsupportedEncodingException {
        return new String(c(aVar, bVar), str);
    }

    public static a f(String str, b bVar) throws GeneralSecurityException, UnsupportedEncodingException {
        return g(str, bVar, "UTF-8");
    }

    public static a g(String str, b bVar, String str2) throws GeneralSecurityException, UnsupportedEncodingException {
        return h(str.getBytes(str2), bVar);
    }

    public static a h(byte[] bArr, b bVar) throws GeneralSecurityException {
        byte[] bArrJ = j();
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, bVar.a(), new IvParameterSpec(bArrJ));
        byte[] iv2 = cipher.getIV();
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        return new a(bArrDoFinal, iv2, m(a.d(iv2, bArrDoFinal), bVar.b()));
    }

    private static void i() {
        AtomicBoolean atomicBoolean = f15744a;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (PrngFixes.class) {
            if (!atomicBoolean.get()) {
                PrngFixes.b();
                atomicBoolean.set(true);
            }
        }
    }

    public static byte[] j() throws GeneralSecurityException {
        return n(16);
    }

    public static b k(String str, String str2) throws GeneralSecurityException {
        return l(str, Base64.decode(str2, 2));
    }

    public static b l(String str, byte[] bArr) throws GeneralSecurityException {
        i();
        byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(str.toCharArray(), bArr, 10000, 384)).getEncoded();
        return new b(new SecretKeySpec(b(encoded, 0, 16), "AES"), new SecretKeySpec(b(encoded, 16, 48), "HmacSHA256"));
    }

    public static byte[] m(byte[] bArr, SecretKey secretKey) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(secretKey);
        return mac.doFinal(bArr);
    }

    private static byte[] n(int i11) throws GeneralSecurityException {
        i();
        byte[] bArr = new byte[i11];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f15746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f15747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f15748c;

        public a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            byte[] bArr4 = new byte[bArr.length];
            this.f15746a = bArr4;
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
            byte[] bArr5 = new byte[bArr2.length];
            this.f15747b = bArr5;
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
            byte[] bArr6 = new byte[bArr3.length];
            this.f15748c = bArr6;
            System.arraycopy(bArr3, 0, bArr6, 0, bArr3.length);
        }

        public static byte[] d(byte[] bArr, byte[] bArr2) {
            byte[] bArr3 = new byte[bArr.length + bArr2.length];
            System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
            System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
            return bArr3;
        }

        public byte[] a() {
            return this.f15746a;
        }

        public byte[] b() {
            return this.f15747b;
        }

        public byte[] c() {
            return this.f15748c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return Arrays.equals(this.f15746a, aVar.f15746a) && Arrays.equals(this.f15747b, aVar.f15747b) && Arrays.equals(this.f15748c, aVar.f15748c);
        }

        public int hashCode() {
            return ((((Arrays.hashCode(this.f15746a) + 31) * 31) + Arrays.hashCode(this.f15747b)) * 31) + Arrays.hashCode(this.f15748c);
        }

        public String toString() {
            String strEncodeToString = Base64.encodeToString(this.f15747b, 2);
            String strEncodeToString2 = Base64.encodeToString(this.f15746a, 2);
            return String.format(strEncodeToString + SSLClient.COLON + Base64.encodeToString(this.f15748c, 2) + SSLClient.COLON + strEncodeToString2, new Object[0]);
        }

        public a(String str) {
            String[] strArrSplit = str.split(SSLClient.COLON);
            if (strArrSplit.length == 3) {
                this.f15747b = Base64.decode(strArrSplit[0], 2);
                this.f15748c = Base64.decode(strArrSplit[1], 2);
                this.f15746a = Base64.decode(strArrSplit[2], 2);
                return;
            }
            throw new IllegalArgumentException("Cannot parse iv:ciphertext:mac");
        }
    }

    public static final class PrngFixes {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f15745a = e();

        public static class LinuxPRNGSecureRandom extends SecureRandomSpi {
            private static final File URANDOM_FILE = new File("/dev/urandom");
            private static final Object sLock = new Object();
            private static DataInputStream sUrandomIn;
            private static OutputStream sUrandomOut;
            private boolean mSeeded;

            private DataInputStream getUrandomInputStream() {
                DataInputStream dataInputStream;
                synchronized (sLock) {
                    if (sUrandomIn == null) {
                        try {
                            sUrandomIn = new DataInputStream(new FileInputStream(URANDOM_FILE));
                        } catch (IOException e11) {
                            throw new SecurityException("Failed to open " + URANDOM_FILE + " for reading", e11);
                        }
                    }
                    dataInputStream = sUrandomIn;
                }
                return dataInputStream;
            }

            private OutputStream getUrandomOutputStream() throws IOException {
                OutputStream outputStream;
                synchronized (sLock) {
                    if (sUrandomOut == null) {
                        sUrandomOut = new FileOutputStream(URANDOM_FILE);
                    }
                    outputStream = sUrandomOut;
                }
                return outputStream;
            }

            @Override // java.security.SecureRandomSpi
            protected byte[] engineGenerateSeed(int i11) {
                byte[] bArr = new byte[i11];
                engineNextBytes(bArr);
                return bArr;
            }

            @Override // java.security.SecureRandomSpi
            protected void engineNextBytes(byte[] bArr) {
                DataInputStream urandomInputStream;
                if (!this.mSeeded) {
                    engineSetSeed(PrngFixes.d());
                }
                try {
                    synchronized (sLock) {
                        urandomInputStream = getUrandomInputStream();
                    }
                    synchronized (urandomInputStream) {
                        urandomInputStream.readFully(bArr);
                    }
                } catch (IOException e11) {
                    throw new SecurityException("Failed to read from " + URANDOM_FILE, e11);
                }
            }

            @Override // java.security.SecureRandomSpi
            protected void engineSetSeed(byte[] bArr) {
                OutputStream urandomOutputStream;
                try {
                    try {
                        synchronized (sLock) {
                            urandomOutputStream = getUrandomOutputStream();
                        }
                        urandomOutputStream.write(bArr);
                        urandomOutputStream.flush();
                    } catch (IOException unused) {
                        Log.w(PrngFixes.class.getSimpleName(), "Failed to mix seed into " + URANDOM_FILE);
                    }
                } finally {
                    this.mSeeded = true;
                }
            }
        }

        private PrngFixes() {
        }

        public static void b() {
            c();
            g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static byte[] d() {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                dataOutputStream.writeLong(System.currentTimeMillis());
                dataOutputStream.writeLong(System.nanoTime());
                dataOutputStream.writeInt(Process.myPid());
                dataOutputStream.writeInt(Process.myUid());
                dataOutputStream.write(f15745a);
                dataOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e11) {
                throw new SecurityException("Failed to generate seed", e11);
            }
        }

        private static byte[] e() {
            StringBuilder sb2 = new StringBuilder();
            String str = Build.FINGERPRINT;
            if (str != null) {
                sb2.append(str);
            }
            String strF = f();
            if (strF != null) {
                sb2.append(strF);
            }
            try {
                return sb2.toString().getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
                throw new RuntimeException("UTF-8 encoding not supported");
            }
        }

        private static String f() {
            try {
                return (String) Build.class.getField("SERIAL").get(null);
            } catch (Exception unused) {
                return null;
            }
        }

        private static void c() throws SecurityException {
        }

        private static void g() throws SecurityException {
        }
    }
}
