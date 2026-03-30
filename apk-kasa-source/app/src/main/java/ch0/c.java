package ch0;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.Collection;
import java.util.LinkedList;
import org.apache.commons.io.FileExistsException;
import org.apache.commons.io.filefilter.DirectoryFileFilter;
import org.apache.commons.io.filefilter.FalseFileFilter;
import org.apache.commons.io.filefilter.SuffixFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f1969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f1970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f1971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f1972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f1973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f1974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f1975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f1976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final File[] f1977i;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
        f1969a = bigIntegerValueOf;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf);
        f1970b = bigIntegerMultiply;
        BigInteger bigIntegerMultiply2 = bigIntegerValueOf.multiply(bigIntegerMultiply);
        f1971c = bigIntegerMultiply2;
        BigInteger bigIntegerMultiply3 = bigIntegerValueOf.multiply(bigIntegerMultiply2);
        f1972d = bigIntegerMultiply3;
        BigInteger bigIntegerMultiply4 = bigIntegerValueOf.multiply(bigIntegerMultiply3);
        f1973e = bigIntegerMultiply4;
        f1974f = bigIntegerValueOf.multiply(bigIntegerMultiply4);
        BigInteger bigIntegerMultiply5 = BigInteger.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID).multiply(BigInteger.valueOf(1152921504606846976L));
        f1975g = bigIntegerMultiply5;
        f1976h = bigIntegerValueOf.multiply(bigIntegerMultiply5);
        f1977i = new File[0];
    }

    private static File[] A(File file) throws IOException {
        if (!file.exists()) {
            throw new IllegalArgumentException(file + " does not exist");
        }
        if (!file.isDirectory()) {
            throw new IllegalArgumentException(file + " is not a directory");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            return fileArrListFiles;
        }
        throw new IOException("Failed to list contents of " + file);
    }

    public static void B(File file, byte[] bArr) throws IOException {
        D(file, bArr, false);
    }

    public static void C(File file, byte[] bArr, int i11, int i12, boolean z11) throws IOException {
        FileOutputStream fileOutputStreamQ = q(file, z11);
        try {
            fileOutputStreamQ.write(bArr, i11, i12);
            fileOutputStreamQ.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (fileOutputStreamQ != null) {
                    try {
                        fileOutputStreamQ.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    public static void D(File file, byte[] bArr, boolean z11) throws IOException {
        C(file, bArr, 0, bArr.length, z11);
    }

    private static void a(File file) {
        if (!file.exists()) {
            throw new IllegalArgumentException(file + " does not exist");
        }
        if (file.isDirectory()) {
            return;
        }
        throw new IllegalArgumentException(file + " is not a directory");
    }

    private static void b(File file, File file2) throws FileNotFoundException {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (file.exists()) {
            return;
        }
        throw new FileNotFoundException("Source '" + file + "' does not exist");
    }

    public static void c(File file) throws IOException {
        IOException e11 = null;
        for (File file2 : A(file)) {
            try {
                i(file2);
            } catch (IOException e12) {
                e11 = e12;
            }
        }
        if (e11 != null) {
            throw e11;
        }
    }

    public static void d(File file, File file2) throws IOException {
        e(file, file2, true);
    }

    public static void e(File file, File file2, boolean z11) throws IOException {
        b(file, file2);
        if (file.isDirectory()) {
            throw new IOException("Source '" + file + "' exists but is a directory");
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
            throw new IOException("Destination '" + parentFile + "' directory cannot be created");
        }
        if (!file2.exists() || file2.canWrite()) {
            h(file, file2, z11);
            return;
        }
        throw new IOException("Destination '" + file2 + "' exists but is read-only");
    }

    public static void f(File file) throws IOException {
        if (file.exists()) {
            if (!l(file)) {
                c(file);
            }
            if (file.delete()) {
                return;
            }
            throw new IOException("Unable to delete directory " + file + ".");
        }
    }

    public static boolean g(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.isDirectory()) {
                c(file);
            }
        } catch (Exception unused) {
        }
        try {
            return file.delete();
        } catch (Exception unused2) {
            return false;
        }
    }

    private static void h(File file, File file2, boolean z11) throws IOException {
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel2 = fileOutputStream.getChannel();
                    try {
                        long size = channel.size();
                        long j11 = 0;
                        while (j11 < size) {
                            long j12 = size - j11;
                            long jTransferFrom = channel2.transferFrom(channel, j11, j12 > 31457280 ? 31457280L : j12);
                            if (jTransferFrom == 0) {
                                break;
                            } else {
                                j11 += jTransferFrom;
                            }
                        }
                        if (channel2 != null) {
                            channel2.close();
                        }
                        fileOutputStream.close();
                        channel.close();
                        fileInputStream.close();
                        long length = file.length();
                        long length2 = file2.length();
                        if (length == length2) {
                            if (z11) {
                                file2.setLastModified(file.lastModified());
                                return;
                            }
                            return;
                        }
                        throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "' Expected length: " + length + " Actual: " + length2);
                    } finally {
                        try {
                        } finally {
                        }
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static void i(File file) throws IOException {
        if (file.isDirectory()) {
            f(file);
            return;
        }
        boolean zExists = file.exists();
        if (file.delete()) {
            return;
        }
        if (zExists) {
            throw new IOException("Unable to delete file: " + file);
        }
        throw new FileNotFoundException("File does not exist: " + file);
    }

    private static void j(Collection<File> collection, File file, org.apache.commons.io.filefilter.c cVar, boolean z11) {
        File[] fileArrListFiles = file.listFiles((FileFilter) cVar);
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    if (z11) {
                        collection.add(file2);
                    }
                    j(collection, file2, cVar, z11);
                } else {
                    collection.add(file2);
                }
            }
        }
    }

    public static boolean k(File file, long j11) {
        if (file != null) {
            return file.exists() && file.lastModified() > j11;
        }
        throw new IllegalArgumentException("No specified file");
    }

    public static boolean l(File file) throws IOException {
        if (file != null) {
            return Files.isSymbolicLink(file.toPath());
        }
        throw new NullPointerException("File must not be null");
    }

    public static Collection<File> m(File file, org.apache.commons.io.filefilter.c cVar, org.apache.commons.io.filefilter.c cVar2) {
        z(file, cVar);
        org.apache.commons.io.filefilter.c cVarU = u(cVar);
        org.apache.commons.io.filefilter.c cVarT = t(cVar2);
        LinkedList linkedList = new LinkedList();
        j(linkedList, file, org.apache.commons.io.filefilter.b.e(cVarU, cVarT), false);
        return linkedList;
    }

    public static Collection<File> n(File file, String[] strArr, boolean z11) {
        return m(file, strArr == null ? TrueFileFilter.INSTANCE : new SuffixFileFilter(y(strArr)), z11 ? TrueFileFilter.INSTANCE : FalseFileFilter.INSTANCE);
    }

    public static void o(File file, File file2) throws IOException {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("Source '" + file + "' is a directory");
        }
        if (file2.exists()) {
            throw new FileExistsException("Destination '" + file2 + "' already exists");
        }
        if (file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' is a directory");
        }
        if (file.renameTo(file2)) {
            return;
        }
        d(file, file2);
        if (file.delete()) {
            return;
        }
        g(file2);
        throw new IOException("Failed to delete original file '" + file + "' after copy to '" + file2 + "'");
    }

    public static FileInputStream p(File file) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException("File '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("File '" + file + "' exists but is a directory");
        }
        if (file.canRead()) {
            return new FileInputStream(file);
        }
        throw new IOException("File '" + file + "' cannot be read");
    }

    public static FileOutputStream q(File file, boolean z11) throws IOException {
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                throw new IOException("Directory '" + parentFile + "' could not be created");
            }
        } else {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canWrite()) {
                throw new IOException("File '" + file + "' cannot be written to");
            }
        }
        return new FileOutputStream(file, z11);
    }

    @Deprecated
    public static String r(File file) throws IOException {
        return s(file, Charset.defaultCharset());
    }

    public static String s(File file, Charset charset) throws IOException {
        FileInputStream fileInputStreamP = p(file);
        try {
            String strK = d.k(fileInputStreamP, a.b(charset));
            if (fileInputStreamP != null) {
                fileInputStreamP.close();
            }
            return strK;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (fileInputStreamP != null) {
                    try {
                        fileInputStreamP.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    private static org.apache.commons.io.filefilter.c t(org.apache.commons.io.filefilter.c cVar) {
        return cVar == null ? FalseFileFilter.INSTANCE : org.apache.commons.io.filefilter.b.a(cVar, DirectoryFileFilter.INSTANCE);
    }

    private static org.apache.commons.io.filefilter.c u(org.apache.commons.io.filefilter.c cVar) {
        return org.apache.commons.io.filefilter.b.a(cVar, org.apache.commons.io.filefilter.b.d(DirectoryFileFilter.INSTANCE));
    }

    private static long v(File file) {
        return file.isDirectory() ? x(file) : file.length();
    }

    public static long w(File file) {
        a(file);
        return x(file);
    }

    private static long x(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        long jV = 0;
        for (File file2 : fileArrListFiles) {
            try {
                if (!l(file2)) {
                    jV += v(file2);
                    if (jV < 0) {
                        break;
                    }
                } else {
                    continue;
                }
            } catch (IOException unused) {
            }
        }
        return jV;
    }

    private static String[] y(String[] strArr) {
        String[] strArr2 = new String[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            strArr2[i11] = "." + strArr[i11];
        }
        return strArr2;
    }

    private static void z(File file, org.apache.commons.io.filefilter.c cVar) {
        if (file.isDirectory()) {
            if (cVar == null) {
                throw new NullPointerException("Parameter 'fileFilter' is null");
            }
        } else {
            throw new IllegalArgumentException("Parameter 'directory' is not a directory: " + file);
        }
    }
}
