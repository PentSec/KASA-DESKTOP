package jk0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import jk0.b;
import org.extra.relinker.MissingLibraryException;

/* JADX INFO: compiled from: ApkLibraryInstaller.java */
/* JADX INFO: loaded from: classes8.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: jk0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApkLibraryInstaller.java */
    private static class C0568a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ZipFile f80186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ZipEntry f80187b;

        public C0568a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f80186a = zipFile;
            this.f80187b = zipEntry;
        }
    }

    private void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private long c(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                outputStream.flush();
                return j11;
            }
            outputStream.write(bArr, 0, i11);
            j11 += (long) i11;
        }
    }

    private C0568a d(Context context, String[] strArr, String str, c cVar) {
        int i11;
        String[] strArrE = e(context);
        int length = strArrE.length;
        int i12 = 0;
        ZipFile zipFile = null;
        int i13 = 0;
        while (i13 < length) {
            String str2 = strArrE[i13];
            int i14 = i12;
            while (true) {
                int i15 = i14 + 1;
                i11 = 5;
                if (i14 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i14 = i15;
                }
            }
            if (zipFile != null) {
                int i16 = i12;
                while (true) {
                    int i17 = i16 + 1;
                    if (i16 < i11) {
                        int length2 = strArr.length;
                        int i18 = i12;
                        while (i18 < length2) {
                            String str3 = "lib" + File.separatorChar + strArr[i18] + File.separatorChar + str;
                            Object[] objArr = new Object[2];
                            objArr[i12] = str3;
                            objArr[1] = str2;
                            cVar.i("Looking for %s in APK %s...", objArr);
                            ZipEntry entry = zipFile.getEntry(str3);
                            if (entry != null) {
                                return new C0568a(zipFile, entry);
                            }
                            i18++;
                            i12 = 0;
                        }
                        i16 = i17;
                        i11 = 5;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i13++;
            i12 = 0;
        }
        return null;
    }

    private String[] e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // jk0.b.a
    public void a(Context context, String[] strArr, String str, File file, c cVar) throws Throwable {
        C0568a c0568aD;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        long jC;
        C0568a c0568a = null;
        Closeable closeable = null;
        try {
            c0568aD = d(context, strArr, str, cVar);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (c0568aD == null) {
                throw new MissingLibraryException(str);
            }
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= 5) {
                    cVar.h("FATAL! Couldn't extract the library from the APK!");
                    try {
                        ZipFile zipFile = c0568aD.f80186a;
                        if (zipFile != null) {
                            zipFile.close();
                            return;
                        }
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
                cVar.i("Found %s! Extracting...", str);
                try {
                    if (file.exists() || file.createNewFile()) {
                        try {
                            inputStream = c0568aD.f80186a.getInputStream(c0568aD.f80187b);
                            try {
                                fileOutputStream = new FileOutputStream(file);
                            } catch (FileNotFoundException unused2) {
                                fileOutputStream = null;
                            } catch (IOException unused3) {
                                fileOutputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream = null;
                            }
                        } catch (FileNotFoundException unused4) {
                            inputStream = null;
                            fileOutputStream = null;
                        } catch (IOException unused5) {
                            inputStream = null;
                            fileOutputStream = null;
                        } catch (Throwable th4) {
                            th = th4;
                            fileOutputStream = null;
                        }
                        try {
                            jC = c(inputStream, fileOutputStream);
                            fileOutputStream.getFD().sync();
                        } catch (FileNotFoundException unused6) {
                            b(inputStream);
                        } catch (IOException unused7) {
                            b(inputStream);
                        } catch (Throwable th5) {
                            th = th5;
                            closeable = inputStream;
                            b(closeable);
                            b(fileOutputStream);
                            throw th;
                        }
                        if (jC == file.length()) {
                            b(inputStream);
                            b(fileOutputStream);
                            file.setReadable(true, false);
                            file.setExecutable(true, false);
                            file.setWritable(true);
                            try {
                                ZipFile zipFile2 = c0568aD.f80186a;
                                if (zipFile2 != null) {
                                    zipFile2.close();
                                    return;
                                }
                                return;
                            } catch (IOException unused8) {
                                return;
                            }
                        }
                        b(inputStream);
                        b(fileOutputStream);
                    }
                } catch (IOException unused9) {
                }
                i11 = i12;
            }
        } catch (Throwable th6) {
            th = th6;
            c0568a = c0568aD;
            if (c0568a != null) {
                try {
                    ZipFile zipFile3 = c0568a.f80186a;
                    if (zipFile3 != null) {
                        zipFile3.close();
                    }
                } catch (IOException unused10) {
                }
            }
            throw th;
        }
    }
}
