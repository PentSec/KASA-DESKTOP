package org.bouncycastle.util;

import androidx.databinding.library.baseAdapters.BR;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f85493a;

    static class a implements PrivilegedAction<String> {
        a() {
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String run() {
            return System.getProperty("line.separator");
        }
    }

    static {
        try {
            try {
                f85493a = (String) AccessController.doPrivileged(new a());
            } catch (Exception unused) {
                f85493a = "\n";
            }
        } catch (Exception unused2) {
            f85493a = String.format("%n", new Object[0]);
        }
    }

    public static char[] a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i11 = 0; i11 != length; i11++) {
            cArr[i11] = (char) (bArr[i11] & 255);
        }
        return cArr;
    }

    public static String b(byte[] bArr) {
        return new String(a(bArr));
    }

    public static String c(byte[] bArr) {
        char[] cArr = new char[bArr.length];
        int iB = org.bouncycastle.util.encoders.f.b(bArr, cArr);
        if (iB >= 0) {
            return new String(cArr, 0, iB);
        }
        throw new IllegalArgumentException("Invalid UTF-8 input");
    }

    public static String d() {
        return f85493a;
    }

    public static byte[] e(String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 != length; i11++) {
            bArr[i11] = (byte) str.charAt(i11);
        }
        return bArr;
    }

    public static String f(String str) {
        char[] charArray = str.toCharArray();
        boolean z11 = false;
        for (int i11 = 0; i11 != charArray.length; i11++) {
            char c11 = charArray[i11];
            if ('A' <= c11 && 'Z' >= c11) {
                charArray[i11] = (char) ((c11 - 'A') + 97);
                z11 = true;
            }
        }
        return z11 ? new String(charArray) : str;
    }

    public static void g(char[] cArr, OutputStream outputStream) throws IOException {
        int i11;
        int i12;
        int i13 = 0;
        while (i13 < cArr.length) {
            char c11 = cArr[i13];
            int i14 = c11;
            if (c11 >= 128) {
                if (c11 < 2048) {
                    i11 = (c11 >> 6) | BR.speedTagValue;
                } else if (c11 < 55296 || c11 > 57343) {
                    outputStream.write((c11 >> '\f') | BR.visible);
                    i11 = ((c11 >> 6) & 63) | 128;
                } else {
                    i13++;
                    if (i13 >= cArr.length) {
                        throw new IllegalStateException("invalid UTF-16 codepoint");
                    }
                    char c12 = cArr[i13];
                    if (c11 > 56319) {
                        throw new IllegalStateException("invalid UTF-16 codepoint");
                    }
                    int i15 = (((c11 & 1023) << 10) | (c12 & 1023)) + 65536;
                    outputStream.write((i15 >> 18) | 240);
                    outputStream.write(((i15 >> 12) & 63) | 128);
                    outputStream.write(((i15 >> 6) & 63) | 128);
                    i12 = i15;
                    i14 = (i12 & 63) | 128;
                }
                outputStream.write(i11);
                i12 = c11;
                i14 = (i12 & 63) | 128;
            }
            outputStream.write(i14);
            i13++;
        }
    }

    public static byte[] h(String str) {
        return i(str.toCharArray());
    }

    public static byte[] i(char[] cArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            g(cArr, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalStateException("cannot encode string to byte array!");
        }
    }

    public static String j(String str) {
        char[] charArray = str.toCharArray();
        boolean z11 = false;
        for (int i11 = 0; i11 != charArray.length; i11++) {
            char c11 = charArray[i11];
            if ('a' <= c11 && 'z' >= c11) {
                charArray[i11] = (char) ((c11 - 'a') + 65);
                z11 = true;
            }
        }
        return z11 ? new String(charArray) : str;
    }
}
