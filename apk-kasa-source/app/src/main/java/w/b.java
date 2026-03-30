package w;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.messagebroker.model.OperationCategories;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f91871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f91872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f91873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f91874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f91875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f91876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f91877g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Writer f91879k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f91881p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f91878i = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final LinkedHashMap<String, d> f91880o = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f91882q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final ThreadPoolExecutor f91883r = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0777b(null));

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Callable<Void> f91884s = new a();

    /* JADX INFO: compiled from: DiskLruCache.java */
    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (b.this) {
                if (b.this.f91879k == null) {
                    return null;
                }
                b.this.G();
                if (b.this.t()) {
                    b.this.C();
                    b.this.f91881p = 0;
                }
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: w.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    private static final class ThreadFactoryC0777b implements ThreadFactory {
        private ThreadFactoryC0777b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ ThreadFactoryC0777b(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f91886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f91887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f91888c;

        /* synthetic */ c(b bVar, d dVar, a aVar) {
            this(dVar);
        }

        public void a() throws IOException {
            b.this.m(this, false);
        }

        public void b() {
            if (this.f91888c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            b.this.m(this, true);
            this.f91888c = true;
        }

        public File f(int i11) throws IOException {
            File fileK;
            synchronized (b.this) {
                if (this.f91886a.f91895f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f91886a.f91894e) {
                    this.f91887b[i11] = true;
                }
                fileK = this.f91886a.k(i11);
                b.this.f91871a.mkdirs();
            }
            return fileK;
        }

        private c(d dVar) {
            this.f91886a = dVar;
            this.f91887b = dVar.f91894e ? null : new boolean[b.this.f91877g];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f91890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f91891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f91892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f91893d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f91894e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f91895f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f91896g;

        /* synthetic */ d(b bVar, String str, a aVar) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != b.this.f91877g) {
                throw m(strArr);
            }
            for (int i11 = 0; i11 < strArr.length; i11++) {
                try {
                    this.f91891b[i11] = Long.parseLong(strArr[i11]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i11) {
            return this.f91892c[i11];
        }

        public File k(int i11) {
            return this.f91893d[i11];
        }

        public String l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j11 : this.f91891b) {
                sb2.append(' ');
                sb2.append(j11);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f91890a = str;
            this.f91891b = new long[b.this.f91877g];
            this.f91892c = new File[b.this.f91877g];
            this.f91893d = new File[b.this.f91877g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i11 = 0; i11 < b.this.f91877g; i11++) {
                sb2.append(i11);
                this.f91892c[i11] = new File(b.this.f91871a, sb2.toString());
                sb2.append(DiskFileUpload.postfix);
                this.f91893d[i11] = new File(b.this.f91871a, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f91898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f91899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f91900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f91901d;

        /* synthetic */ e(b bVar, String str, long j11, File[] fileArr, long[] jArr, a aVar) {
            this(str, j11, fileArr, jArr);
        }

        public File a(int i11) {
            return this.f91901d[i11];
        }

        private e(String str, long j11, File[] fileArr, long[] jArr) {
            this.f91898a = str;
            this.f91899b = j11;
            this.f91901d = fileArr;
            this.f91900c = jArr;
        }
    }

    private b(File file, int i11, int i12, long j11) {
        this.f91871a = file;
        this.f91875e = i11;
        this.f91872b = new File(file, "journal");
        this.f91873c = new File(file, "journal.tmp");
        this.f91874d = new File(file, "journal.bkp");
        this.f91877g = i12;
        this.f91876f = j11;
    }

    private void A(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i11 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i11);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i11);
            if (iIndexOf == 6 && str.startsWith(OperationCategories.REMOVE)) {
                this.f91880o.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i11, iIndexOf2);
        }
        d dVar = this.f91880o.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f91880o.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(SSLClient.WHITE_SPACE);
            dVar.f91894e = true;
            dVar.f91895f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f91895f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void C() throws IOException {
        Writer writer = this.f91879k;
        if (writer != null) {
            l(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91873c), w.d.f91909a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f91875e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f91877g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.f91880o.values()) {
                if (dVar.f91895f != null) {
                    bufferedWriter.write("DIRTY " + dVar.f91890a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + dVar.f91890a + dVar.l() + '\n');
                }
            }
            l(bufferedWriter);
            if (this.f91872b.exists()) {
                E(this.f91872b, this.f91874d, true);
            }
            E(this.f91873c, this.f91872b, false);
            this.f91874d.delete();
            this.f91879k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91872b, true), w.d.f91909a));
        } catch (Throwable th2) {
            l(bufferedWriter);
            throw th2;
        }
    }

    private static void E(File file, File file2, boolean z11) throws IOException {
        if (z11) {
            o(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() throws IOException {
        while (this.f91878i > this.f91876f) {
            D(this.f91880o.entrySet().iterator().next().getKey());
        }
    }

    private void k() {
        if (this.f91879k == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @TargetApi(26)
    private static void l(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m(c cVar, boolean z11) throws IOException {
        d dVar = cVar.f91886a;
        if (dVar.f91895f != cVar) {
            throw new IllegalStateException();
        }
        if (z11 && !dVar.f91894e) {
            for (int i11 = 0; i11 < this.f91877g; i11++) {
                if (!cVar.f91887b[i11]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!dVar.k(i11).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i12 = 0; i12 < this.f91877g; i12++) {
            File fileK = dVar.k(i12);
            if (!z11) {
                o(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i12);
                fileK.renameTo(fileJ);
                long j11 = dVar.f91891b[i12];
                long length = fileJ.length();
                dVar.f91891b[i12] = length;
                this.f91878i = (this.f91878i - j11) + length;
            }
        }
        this.f91881p++;
        dVar.f91895f = null;
        if (dVar.f91894e || z11) {
            dVar.f91894e = true;
            this.f91879k.append((CharSequence) "CLEAN");
            this.f91879k.append(' ');
            this.f91879k.append((CharSequence) dVar.f91890a);
            this.f91879k.append((CharSequence) dVar.l());
            this.f91879k.append('\n');
            if (z11) {
                long j12 = this.f91882q;
                this.f91882q = 1 + j12;
                dVar.f91896g = j12;
            }
        } else {
            this.f91880o.remove(dVar.f91890a);
            this.f91879k.append((CharSequence) OperationCategories.REMOVE);
            this.f91879k.append(' ');
            this.f91879k.append((CharSequence) dVar.f91890a);
            this.f91879k.append('\n');
        }
        r(this.f91879k);
        if (this.f91878i > this.f91876f || t()) {
            this.f91883r.submit(this.f91884s);
        }
    }

    private static void o(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c q(String str, long j11) throws IOException {
        k();
        d dVar = this.f91880o.get(str);
        a aVar = null;
        if (j11 != -1 && (dVar == null || dVar.f91896g != j11)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f91880o.put(str, dVar);
        } else if (dVar.f91895f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f91895f = cVar;
        this.f91879k.append((CharSequence) "DIRTY");
        this.f91879k.append(' ');
        this.f91879k.append((CharSequence) str);
        this.f91879k.append('\n');
        r(this.f91879k);
        return cVar;
    }

    @TargetApi(26)
    private static void r(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean t() {
        int i11 = this.f91881p;
        return i11 >= 2000 && i11 >= this.f91880o.size();
    }

    public static b w(File file, int i11, int i12, long j11) throws IOException {
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                E(file2, file3, false);
            }
        }
        b bVar = new b(file, i11, i12, j11);
        if (bVar.f91872b.exists()) {
            try {
                bVar.z();
                bVar.y();
                return bVar;
            } catch (IOException e11) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e11.getMessage() + ", removing");
                bVar.n();
            }
        }
        file.mkdirs();
        b bVar2 = new b(file, i11, i12, j11);
        bVar2.C();
        return bVar2;
    }

    private void y() throws IOException {
        o(this.f91873c);
        Iterator<d> it = this.f91880o.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i11 = 0;
            if (next.f91895f == null) {
                while (i11 < this.f91877g) {
                    this.f91878i += next.f91891b[i11];
                    i11++;
                }
            } else {
                next.f91895f = null;
                while (i11 < this.f91877g) {
                    o(next.j(i11));
                    o(next.k(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    private void z() throws IOException {
        w.c cVar = new w.c(new FileInputStream(this.f91872b), w.d.f91909a);
        try {
            String strD = cVar.d();
            String strD2 = cVar.d();
            String strD3 = cVar.d();
            String strD4 = cVar.d();
            String strD5 = cVar.d();
            if (!"libcore.io.DiskLruCache".equals(strD) || !"1".equals(strD2) || !Integer.toString(this.f91875e).equals(strD3) || !Integer.toString(this.f91877g).equals(strD4) || !"".equals(strD5)) {
                throw new IOException("unexpected journal header: [" + strD + ", " + strD2 + ", " + strD4 + ", " + strD5 + "]");
            }
            int i11 = 0;
            while (true) {
                try {
                    A(cVar.d());
                    i11++;
                } catch (EOFException unused) {
                    this.f91881p = i11 - this.f91880o.size();
                    if (cVar.c()) {
                        C();
                    } else {
                        this.f91879k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91872b, true), w.d.f91909a));
                    }
                    w.d.a(cVar);
                    return;
                }
            }
        } catch (Throwable th2) {
            w.d.a(cVar);
            throw th2;
        }
    }

    public synchronized boolean D(String str) throws IOException {
        k();
        d dVar = this.f91880o.get(str);
        if (dVar != null && dVar.f91895f == null) {
            for (int i11 = 0; i11 < this.f91877g; i11++) {
                File fileJ = dVar.j(i11);
                if (fileJ.exists() && !fileJ.delete()) {
                    throw new IOException("failed to delete " + fileJ);
                }
                this.f91878i -= dVar.f91891b[i11];
                dVar.f91891b[i11] = 0;
            }
            this.f91881p++;
            this.f91879k.append((CharSequence) OperationCategories.REMOVE);
            this.f91879k.append(' ');
            this.f91879k.append((CharSequence) str);
            this.f91879k.append('\n');
            this.f91880o.remove(str);
            if (t()) {
                this.f91883r.submit(this.f91884s);
            }
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f91879k == null) {
            return;
        }
        for (d dVar : new ArrayList(this.f91880o.values())) {
            if (dVar.f91895f != null) {
                dVar.f91895f.a();
            }
        }
        G();
        l(this.f91879k);
        this.f91879k = null;
    }

    public void n() throws IOException {
        close();
        w.d.b(this.f91871a);
    }

    public c p(String str) throws IOException {
        return q(str, -1L);
    }

    public synchronized e s(String str) throws IOException {
        k();
        d dVar = this.f91880o.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f91894e) {
            return null;
        }
        for (File file : dVar.f91892c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f91881p++;
        this.f91879k.append((CharSequence) "READ");
        this.f91879k.append(' ');
        this.f91879k.append((CharSequence) str);
        this.f91879k.append('\n');
        if (t()) {
            this.f91883r.submit(this.f91884s);
        }
        return new e(this, str, dVar.f91896g, dVar.f91892c, dVar.f91891b, null);
    }
}
