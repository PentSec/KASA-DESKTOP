package ch0;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import org.apache.commons.io.output.StringBuilderWriter;

/* JADX INFO: compiled from: IOUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char f1978a = File.separatorChar;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f1979b;

    static {
        StringBuilderWriter stringBuilderWriter = new StringBuilderWriter(4);
        try {
            PrintWriter printWriter = new PrintWriter(stringBuilderWriter);
            try {
                printWriter.println();
                f1979b = stringBuilderWriter.toString();
                printWriter.close();
                stringBuilderWriter.close();
            } finally {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    stringBuilderWriter.close();
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    public static int a(InputStream inputStream, OutputStream outputStream) throws IOException {
        long jE = e(inputStream, outputStream);
        if (jE > 2147483647L) {
            return -1;
        }
        return (int) jE;
    }

    public static int b(Reader reader, Writer writer) throws IOException {
        long jG = g(reader, writer);
        if (jG > 2147483647L) {
            return -1;
        }
        return (int) jG;
    }

    public static long c(InputStream inputStream, OutputStream outputStream, int i11) throws IOException {
        return f(inputStream, outputStream, new byte[i11]);
    }

    public static void d(InputStream inputStream, Writer writer, Charset charset) throws IOException {
        b(new InputStreamReader(inputStream, a.b(charset)), writer);
    }

    public static long e(InputStream inputStream, OutputStream outputStream) throws IOException {
        return c(inputStream, outputStream, 4096);
    }

    public static long f(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (-1 == i11) {
                return j11;
            }
            outputStream.write(bArr, 0, i11);
            j11 += (long) i11;
        }
    }

    public static long g(Reader reader, Writer writer) throws IOException {
        return h(reader, writer, new char[4096]);
    }

    public static long h(Reader reader, Writer writer, char[] cArr) throws IOException {
        long j11 = 0;
        while (true) {
            int i11 = reader.read(cArr);
            if (-1 == i11) {
                return j11;
            }
            writer.write(cArr, 0, i11);
            j11 += (long) i11;
        }
    }

    public static byte[] i(InputStream inputStream) throws IOException {
        dh0.a aVar = new dh0.a();
        try {
            a(inputStream, aVar);
            byte[] bArrB = aVar.b();
            aVar.close();
            return bArrB;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    aVar.close();
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    @Deprecated
    public static String j(InputStream inputStream) throws IOException {
        return k(inputStream, Charset.defaultCharset());
    }

    public static String k(InputStream inputStream, Charset charset) throws IOException {
        StringBuilderWriter stringBuilderWriter = new StringBuilderWriter();
        try {
            d(inputStream, stringBuilderWriter, charset);
            String string = stringBuilderWriter.toString();
            stringBuilderWriter.close();
            return string;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    stringBuilderWriter.close();
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    @Deprecated
    public static String l(URL url) throws IOException {
        return m(url, Charset.defaultCharset());
    }

    public static String m(URL url, Charset charset) throws IOException {
        InputStream inputStreamOpenStream = url.openStream();
        try {
            String strK = k(inputStreamOpenStream, charset);
            if (inputStreamOpenStream != null) {
                inputStreamOpenStream.close();
            }
            return strK;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (inputStreamOpenStream != null) {
                    try {
                        inputStreamOpenStream.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    public static String n(byte[] bArr, String str) throws IOException {
        return new String(bArr, a.a(str));
    }
}
