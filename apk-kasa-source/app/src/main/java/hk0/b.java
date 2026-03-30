package hk0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f77451a = 4096;

    public static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        int i11 = f77451a;
        byte[] bArr = new byte[i11];
        while (true) {
            int i12 = inputStream.read(bArr, 0, i11);
            if (i12 < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i12);
            }
        }
    }

    public static byte[] b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static int c(InputStream inputStream, byte[] bArr) throws IOException {
        return d(inputStream, bArr, 0, bArr.length);
    }

    public static int d(InputStream inputStream, byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        while (i13 < i12) {
            int i14 = inputStream.read(bArr, i11 + i13, i12 - i13);
            if (i14 < 0) {
                break;
            }
            i13 += i14;
        }
        return i13;
    }
}
