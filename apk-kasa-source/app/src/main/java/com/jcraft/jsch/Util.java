package com.jcraft.jsch;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.Socket;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
class Util {
    private static final byte[] b64 = str2byte("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=");
    private static String[] chars = {"0", "1", ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"};
    static final byte[] empty = str2byte("");

    Util() {
    }

    static boolean array_equals(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length != bArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    static String byte2str(byte[] bArr, String str) {
        return byte2str(bArr, 0, bArr.length, str);
    }

    static void bzero(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr[i11] = 0;
        }
    }

    static String checkTilde(String str) {
        try {
            return str.startsWith("~") ? str.replace("~", System.getProperty("user.home")) : str;
        } catch (SecurityException unused) {
            return str;
        }
    }

    static Socket createSocket(final String str, final int i11, int i12) throws JSchException {
        String str2;
        if (i12 == 0) {
            try {
                return new Socket(str, i11);
            } catch (Exception e11) {
                throw new JSchException(e11.toString(), e11);
            }
        }
        final Socket[] socketArr = new Socket[1];
        final Exception[] excArr = new Exception[1];
        Thread thread = new Thread(new Runnable() { // from class: com.jcraft.jsch.Util.1
            @Override // java.lang.Runnable
            public void run() {
                Socket[] socketArr2 = socketArr;
                socketArr2[0] = null;
                try {
                    socketArr2[0] = new Socket(str, i11);
                } catch (Exception e12) {
                    excArr[0] = e12;
                    Socket socket = socketArr[0];
                    if (socket != null && socket.isConnected()) {
                        try {
                            socketArr[0].close();
                        } catch (Exception unused) {
                        }
                    }
                    socketArr[0] = null;
                }
            }
        });
        thread.setName("Opening Socket " + str);
        thread.start();
        try {
            thread.join(i12);
            str2 = "timeout: ";
        } catch (InterruptedException unused) {
            str2 = "";
        }
        Socket socket = socketArr[0];
        if (socket != null && socket.isConnected()) {
            return socketArr[0];
        }
        String string = str2 + "socket is not established";
        Exception exc = excArr[0];
        if (exc != null) {
            string = exc.toString();
        }
        thread.interrupt();
        throw new JSchException(string, excArr[0]);
    }

    static String diffString(String str, String[] strArr) {
        String[] strArrSplit = split(str, SSLClient.COMMA);
        String str2 = null;
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            int i12 = 0;
            while (true) {
                if (i12 < strArr.length) {
                    if (strArrSplit[i11].equals(strArr[i12])) {
                        break;
                    }
                    i12++;
                } else if (str2 == null) {
                    str2 = strArrSplit[i11];
                } else {
                    str2 = str2 + SSLClient.COMMA + strArrSplit[i11];
                }
            }
        }
        return str2;
    }

    static byte[] fromBase64(byte[] bArr, int i11, int i12) throws JSchException {
        try {
            byte[] bArr2 = new byte[i12];
            int i13 = i11;
            int i14 = 0;
            while (true) {
                if (i13 >= i11 + i12) {
                    break;
                }
                int i15 = i13 + 1;
                bArr2[i14] = (byte) ((val(bArr[i13]) << 2) | ((val(bArr[i15]) & 48) >>> 4));
                int i16 = i13 + 2;
                if (bArr[i16] == 61) {
                    i14++;
                    break;
                }
                bArr2[i14 + 1] = (byte) (((val(bArr[i15]) & BinaryMemcacheOpcodes.PREPEND) << 4) | ((val(bArr[i16]) & 60) >>> 2));
                int i17 = i13 + 3;
                if (bArr[i17] == 61) {
                    i14 += 2;
                    break;
                }
                bArr2[i14 + 2] = (byte) (((val(bArr[i16]) & 3) << 6) | (val(bArr[i17]) & 63));
                i14 += 3;
                i13 += 4;
            }
            byte[] bArr3 = new byte[i14];
            System.arraycopy(bArr2, 0, bArr3, 0, i14);
            return bArr3;
        } catch (ArrayIndexOutOfBoundsException e11) {
            throw new JSchException("fromBase64: invalid base64 data", e11);
        }
    }

    static byte[] fromFile(String str) throws IOException {
        String strCheckTilde = checkTilde(str);
        File file = new File(strCheckTilde);
        FileInputStream fileInputStream = new FileInputStream(strCheckTilde);
        try {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            int i11 = 0;
            while (true) {
                int i12 = fileInputStream.read(bArr, i11, length - i11);
                if (i12 <= 0) {
                    fileInputStream.close();
                    return bArr;
                }
                i11 += i12;
            }
        } finally {
            fileInputStream.close();
        }
    }

    static String getFingerPrint(HASH hash, byte[] bArr) {
        try {
            hash.init();
            int i11 = 0;
            hash.update(bArr, 0, bArr.length);
            byte[] bArrDigest = hash.digest();
            StringBuffer stringBuffer = new StringBuffer();
            while (i11 < bArrDigest.length) {
                int i12 = bArrDigest[i11] & 255;
                stringBuffer.append(chars[(i12 >>> 4) & 15]);
                stringBuffer.append(chars[i12 & 15]);
                i11++;
                if (i11 < bArrDigest.length) {
                    stringBuffer.append(SSLClient.COLON);
                }
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return "???";
        }
    }

    static boolean glob(byte[] bArr, byte[] bArr2) {
        return glob0(bArr, 0, bArr2, 0);
    }

    private static boolean glob0(byte[] bArr, int i11, byte[] bArr2, int i12) {
        if (bArr2.length <= 0 || bArr2[0] != 46) {
            return glob(bArr, i11, bArr2, i12);
        }
        if (bArr.length <= 0 || bArr[0] != 46) {
            return false;
        }
        if (bArr.length == 2 && bArr[1] == 42) {
            return true;
        }
        return glob(bArr, i11 + 1, bArr2, i12 + 1);
    }

    static String quote(String str) {
        byte[] bArrStr2byte = str2byte(str);
        int i11 = 0;
        int i12 = 0;
        for (byte b11 : bArrStr2byte) {
            if (b11 == 92 || b11 == 63 || b11 == 42) {
                i12++;
            }
        }
        if (i12 == 0) {
            return str;
        }
        byte[] bArr = new byte[bArrStr2byte.length + i12];
        int i13 = 0;
        while (i11 < bArrStr2byte.length) {
            byte b12 = bArrStr2byte[i11];
            if (b12 == 92 || b12 == 63 || b12 == 42) {
                bArr[i13] = 92;
                i13++;
            }
            bArr[i13] = b12;
            i11++;
            i13++;
        }
        return byte2str(bArr);
    }

    private static int skipUTF8Char(byte b11) {
        if (((byte) (b11 & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE)) == 0) {
            return 1;
        }
        if (((byte) (b11 & 224)) == -64) {
            return 2;
        }
        return ((byte) (b11 & 240)) == -32 ? 3 : 1;
    }

    static String[] split(String str, String str2) {
        if (str == null) {
            return null;
        }
        byte[] bArrStr2byte = str2byte(str);
        Vector vector = new Vector();
        int i11 = 0;
        while (true) {
            int iIndexOf = str.indexOf(str2, i11);
            if (iIndexOf < 0) {
                break;
            }
            vector.addElement(byte2str(bArrStr2byte, i11, iIndexOf - i11));
            i11 = iIndexOf + 1;
        }
        vector.addElement(byte2str(bArrStr2byte, i11, bArrStr2byte.length - i11));
        int size = vector.size();
        String[] strArr = new String[size];
        for (int i12 = 0; i12 < size; i12++) {
            strArr[i12] = (String) vector.elementAt(i12);
        }
        return strArr;
    }

    static byte[] str2byte(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    static byte[] toBase64(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12 * 2];
        int i13 = ((i12 / 3) * 3) + i11;
        int i14 = i11;
        int i15 = 0;
        while (i14 < i13) {
            int i16 = (bArr[i14] >>> 2) & 63;
            int i17 = i15 + 1;
            byte[] bArr3 = b64;
            bArr2[i15] = bArr3[i16];
            int i18 = i14 + 1;
            int i19 = i17 + 1;
            bArr2[i17] = bArr3[((bArr[i14] & 3) << 4) | ((bArr[i18] >>> 4) & 15)];
            int i21 = i14 + 2;
            int i22 = ((bArr[i18] & BinaryMemcacheOpcodes.PREPEND) << 2) | ((bArr[i21] >>> 6) & 3);
            int i23 = i19 + 1;
            bArr2[i19] = bArr3[i22];
            bArr2[i23] = bArr3[bArr[i21] & 63];
            i14 += 3;
            i15 = i23 + 1;
        }
        int i24 = (i11 + i12) - i13;
        if (i24 == 1) {
            int i25 = (bArr[i14] >>> 2) & 63;
            int i26 = i15 + 1;
            byte[] bArr4 = b64;
            bArr2[i15] = bArr4[i25];
            int i27 = i26 + 1;
            bArr2[i26] = bArr4[((bArr[i14] & 3) << 4) & 63];
            int i28 = i27 + 1;
            bArr2[i27] = HttpConstants.EQUALS;
            i15 = i28 + 1;
            bArr2[i28] = HttpConstants.EQUALS;
        } else if (i24 == 2) {
            int i29 = (bArr[i14] >>> 2) & 63;
            int i31 = i15 + 1;
            byte[] bArr5 = b64;
            bArr2[i15] = bArr5[i29];
            int i32 = (bArr[i14] & 3) << 4;
            int i33 = i14 + 1;
            int i34 = i31 + 1;
            bArr2[i31] = bArr5[i32 | ((bArr[i33] >>> 4) & 15)];
            int i35 = i34 + 1;
            bArr2[i34] = bArr5[((bArr[i33] & BinaryMemcacheOpcodes.PREPEND) << 2) & 63];
            i15 = i35 + 1;
            bArr2[i35] = HttpConstants.EQUALS;
        }
        byte[] bArr6 = new byte[i15];
        System.arraycopy(bArr2, 0, bArr6, 0, i15);
        return bArr6;
    }

    static String toHex(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = 0;
        while (i11 < bArr.length) {
            String hexString = Integer.toHexString(bArr[i11] & 255);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("0x");
            sb2.append(hexString.length() == 1 ? "0" : "");
            sb2.append(hexString);
            stringBuffer.append(sb2.toString());
            i11++;
            if (i11 < bArr.length) {
                stringBuffer.append(SSLClient.COLON);
            }
        }
        return stringBuffer.toString();
    }

    static String unquote(String str) {
        byte[] bArrStr2byte = str2byte(str);
        byte[] bArrUnquote = unquote(bArrStr2byte);
        return bArrStr2byte.length == bArrUnquote.length ? str : byte2str(bArrUnquote);
    }

    private static byte val(byte b11) {
        if (b11 == 61) {
            return (byte) 0;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr = b64;
            if (i11 >= bArr.length) {
                return (byte) 0;
            }
            if (b11 == bArr[i11]) {
                return (byte) i11;
            }
            i11++;
        }
    }

    static String byte2str(byte[] bArr, int i11, int i12, String str) {
        try {
            return new String(bArr, i11, i12, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr, i11, i12);
        }
    }

    private static boolean glob(byte[] bArr, int i11, byte[] bArr2, int i12) {
        byte b11;
        int iSkipUTF8Char;
        int length = bArr.length;
        if (length == 0) {
            return false;
        }
        int length2 = bArr2.length;
        while (i11 < length && i12 < length2) {
            byte b12 = bArr[i11];
            if (b12 == 92) {
                int i13 = i11 + 1;
                if (i13 == length || (b11 = bArr[i13]) != bArr2[i12]) {
                    return false;
                }
                i11 = i13 + skipUTF8Char(b11);
                iSkipUTF8Char = skipUTF8Char(bArr2[i12]);
            } else {
                if (b12 == 42) {
                    while (i11 < length && bArr[i11] == 42) {
                        i11++;
                    }
                    if (length == i11) {
                        return true;
                    }
                    byte b13 = bArr[i11];
                    if (b13 == 63) {
                        while (i12 < length2) {
                            if (glob(bArr, i11, bArr2, i12)) {
                                return true;
                            }
                            i12 += skipUTF8Char(bArr2[i12]);
                        }
                        return false;
                    }
                    if (b13 != 92) {
                        while (i12 < length2) {
                            if (b13 == bArr2[i12] && glob(bArr, i11, bArr2, i12)) {
                                return true;
                            }
                            i12 += skipUTF8Char(bArr2[i12]);
                        }
                        return false;
                    }
                    int i14 = i11 + 1;
                    if (i14 == length) {
                        return false;
                    }
                    byte b14 = bArr[i14];
                    while (i12 < length2) {
                        if (b14 == bArr2[i12] && glob(bArr, skipUTF8Char(b14) + i14, bArr2, skipUTF8Char(bArr2[i12]) + i12)) {
                            return true;
                        }
                        i12 += skipUTF8Char(bArr2[i12]);
                    }
                    return false;
                }
                if (b12 == 63) {
                    i11++;
                    iSkipUTF8Char = skipUTF8Char(bArr2[i12]);
                } else {
                    if (b12 != bArr2[i12]) {
                        return false;
                    }
                    i11 += skipUTF8Char(b12);
                    i12 += skipUTF8Char(bArr2[i12]);
                    if (i12 < length2) {
                        continue;
                    } else {
                        if (i11 >= length) {
                            return true;
                        }
                        if (bArr[i11] == 42) {
                            break;
                        }
                    }
                }
            }
            i12 += iSkipUTF8Char;
        }
        if (i11 == length && i12 == length2) {
            return true;
        }
        if (i12 < length2 || bArr[i11] != 42) {
            return false;
        }
        while (i11 < length) {
            int i15 = i11 + 1;
            if (bArr[i11] != 42) {
                return false;
            }
            i11 = i15;
        }
        return true;
    }

    static byte[] str2byte(String str) {
        return str2byte(str, "UTF-8");
    }

    static String byte2str(byte[] bArr) {
        return byte2str(bArr, 0, bArr.length, "UTF-8");
    }

    static String byte2str(byte[] bArr, int i11, int i12) {
        return byte2str(bArr, i11, i12, "UTF-8");
    }

    static byte[] unquote(byte[] bArr) {
        int length = bArr.length;
        int i11 = 0;
        while (i11 < length) {
            if (bArr[i11] == 92) {
                int i12 = i11 + 1;
                if (i12 == length) {
                    break;
                }
                System.arraycopy(bArr, i12, bArr, i11, bArr.length - i12);
                length--;
                i11 = i12;
            } else {
                i11++;
            }
        }
        if (length == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }
}
