package com.mchange.lang;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;

/* JADX INFO: compiled from: ByteUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    static void a(byte b11, StringWriter stringWriter) {
        int iF = f(b11);
        stringWriter.write(e(iF / 16));
        stringWriter.write(e(iF % 16));
    }

    public static byte[] b(String str) throws NumberFormatException {
        try {
            int length = str.length();
            if (length % 2 != 0) {
                throw new NumberFormatException("Hex ascii must be exactly two digits per byte.");
            }
            int i11 = length / 2;
            byte[] bArr = new byte[i11];
            StringReader stringReader = new StringReader(str);
            for (int i12 = 0; i12 < i11; i12++) {
                bArr[i12] = (byte) ((c(stringReader.read()) * 16) + c(stringReader.read()));
            }
            return bArr;
        } catch (IOException unused) {
            throw new InternalError("IOException reading from StringReader?!?!");
        }
    }

    private static int c(int i11) throws NumberFormatException {
        if (i11 >= 48 && i11 < 58) {
            return i11 - 48;
        }
        if (i11 >= 65 && i11 < 71) {
            return i11 - 55;
        }
        if (i11 >= 97 && i11 < 103) {
            return i11 - 87;
        }
        throw new NumberFormatException((i11 + 39) + "' is not a valid hexadecimal digit.");
    }

    public static String d(byte[] bArr) {
        StringWriter stringWriter = new StringWriter(bArr.length * 2);
        for (byte b11 : bArr) {
            a(b11, stringWriter);
        }
        return stringWriter.toString();
    }

    private static char e(int i11) {
        return (char) (i11 <= 9 ? i11 + 48 : i11 + 55);
    }

    public static int f(byte b11) {
        return b11 & 255;
    }
}
