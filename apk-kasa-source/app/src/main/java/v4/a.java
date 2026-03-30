package v4;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.messagebroker.model.OperationCategories;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final Pattern f91174v = Pattern.compile("[a-z0-9_-]{1,64}");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final OutputStream f91175w = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f91176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f91177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f91178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f91179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f91180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f91181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f91182g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Writer f91184k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f91186p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f91183i = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final LinkedHashMap<String, e> f91185o = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f91187q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final ThreadPoolExecutor f91188r = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Callable<Void> f91189s = new CallableC0761a();

    /* JADX INFO: renamed from: v4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    class CallableC0761a implements Callable<Void> {
        CallableC0761a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (a.this) {
                if (a.this.f91184k == null) {
                    return null;
                }
                a.this.L();
                if (a.this.z()) {
                    a.this.G();
                    a.this.f91186p = 0;
                }
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    class b implements Iterator<f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<e> f91191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        f f91192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        f f91193c;

        b() {
            this.f91191a = new ArrayList(a.this.f91185o.values()).iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            f fVar = this.f91192b;
            this.f91193c = fVar;
            this.f91192b = null;
            return fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            InputStream inputStream;
            if (this.f91192b != null) {
                return true;
            }
            synchronized (a.this) {
                if (a.this.isClosed()) {
                    return false;
                }
                while (this.f91191a.hasNext()) {
                    e next = this.f91191a.next();
                    if (next != null && next.f91203c) {
                        InputStream[] inputStreamArr = new InputStream[a.this.f91182g];
                        for (int i11 = 0; i11 < a.this.f91182g; i11++) {
                            try {
                                inputStreamArr[i11] = new FileInputStream(next.j(i11));
                            } catch (FileNotFoundException unused) {
                                for (int i12 = 0; i12 < a.this.f91182g && (inputStream = inputStreamArr[i12]) != null; i12++) {
                                    v4.c.a(inputStream);
                                }
                            }
                        }
                        this.f91192b = new f(a.this, next.f91201a, next.f91205e, inputStreamArr, next.f91202b, null);
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            f fVar = this.f91193c;
            if (fVar == null) {
                throw new IllegalStateException("remove() before next()");
            }
            try {
                a.this.H(fVar.f91207a);
            } catch (IOException unused) {
            } catch (Throwable th2) {
                this.f91193c = null;
                throw th2;
            }
            this.f91193c = null;
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f91195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f91196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f91197c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f91198d;

        /* JADX INFO: renamed from: v4.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DiskLruCache.java */
        private class C0762a extends FilterOutputStream {
            /* synthetic */ C0762a(d dVar, OutputStream outputStream, CallableC0761a callableC0761a) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    d.this.f91197c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    d.this.f91197c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i11) {
                try {
                    ((FilterOutputStream) this).out.write(i11);
                } catch (IOException unused) {
                    d.this.f91197c = true;
                }
            }

            private C0762a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i11, int i12) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i11, i12);
                } catch (IOException unused) {
                    d.this.f91197c = true;
                }
            }
        }

        /* synthetic */ d(a aVar, e eVar, CallableC0761a callableC0761a) {
            this(eVar);
        }

        public void a() throws IOException {
            a.this.o(this, false);
        }

        public void e() throws IOException {
            if (this.f91197c) {
                a.this.o(this, false);
                a.this.H(this.f91195a.f91201a);
            } else {
                a.this.o(this, true);
            }
            this.f91198d = true;
        }

        public OutputStream f(int i11) throws IOException {
            FileOutputStream fileOutputStream;
            C0762a c0762a;
            synchronized (a.this) {
                if (this.f91195a.f91204d != this) {
                    throw new IllegalStateException();
                }
                if (!this.f91195a.f91203c) {
                    this.f91196b[i11] = true;
                }
                File fileK = this.f91195a.k(i11);
                try {
                    fileOutputStream = new FileOutputStream(fileK);
                } catch (FileNotFoundException unused) {
                    a.this.f91176a.mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileK);
                    } catch (FileNotFoundException unused2) {
                        return a.f91175w;
                    }
                }
                c0762a = new C0762a(this, fileOutputStream, null);
            }
            return c0762a;
        }

        public void g(int i11, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter;
            OutputStreamWriter outputStreamWriter2 = null;
            try {
                outputStreamWriter = new OutputStreamWriter(f(i11), v4.c.f91219b);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                outputStreamWriter.write(str);
                v4.c.a(outputStreamWriter);
            } catch (Throwable th3) {
                th = th3;
                outputStreamWriter2 = outputStreamWriter;
                v4.c.a(outputStreamWriter2);
                throw th;
            }
        }

        private d(e eVar) {
            this.f91195a = eVar;
            this.f91196b = eVar.f91203c ? null : new boolean[a.this.f91182g];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f91201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f91202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f91203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f91204d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f91205e;

        /* synthetic */ e(a aVar, String str, CallableC0761a callableC0761a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f91182g) {
                throw m(strArr);
            }
            for (int i11 = 0; i11 < strArr.length; i11++) {
                try {
                    this.f91202b[i11] = Long.parseLong(strArr[i11]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i11) {
            return new File(a.this.f91176a, this.f91201a + "." + i11);
        }

        public File k(int i11) {
            return new File(a.this.f91176a, this.f91201a + "." + i11 + DiskFileUpload.postfix);
        }

        public String l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j11 : this.f91202b) {
                sb2.append(' ');
                sb2.append(j11);
            }
            return sb2.toString();
        }

        private e(String str) {
            this.f91201a = str;
            this.f91202b = new long[a.this.f91182g];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class f implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f91207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f91208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InputStream[] f91209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f91210d;

        /* synthetic */ f(a aVar, String str, long j11, InputStream[] inputStreamArr, long[] jArr, CallableC0761a callableC0761a) {
            this(str, j11, inputStreamArr, jArr);
        }

        public InputStream b(int i11) {
            return this.f91209c[i11];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f91209c) {
                v4.c.a(inputStream);
            }
        }

        public String getString(int i11) throws IOException {
            return a.y(b(i11));
        }

        private f(String str, long j11, InputStream[] inputStreamArr, long[] jArr) {
            this.f91207a = str;
            this.f91208b = j11;
            this.f91209c = inputStreamArr;
            this.f91210d = jArr;
        }
    }

    private a(File file, int i11, int i12, long j11) {
        this.f91176a = file;
        this.f91180e = i11;
        this.f91177b = new File(file, "journal");
        this.f91178c = new File(file, "journal.tmp");
        this.f91179d = new File(file, "journal.bkp");
        this.f91182g = i12;
        this.f91181f = j11;
    }

    public static a A(File file, int i11, int i12, long j11) throws IOException {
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
                I(file2, file3, false);
            }
        }
        a aVar = new a(file, i11, i12, j11);
        if (aVar.f91177b.exists()) {
            try {
                aVar.D();
                aVar.C();
                aVar.f91184k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(aVar.f91177b, true), v4.c.f91218a));
                return aVar;
            } catch (IOException e11) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e11.getMessage() + ", removing");
                aVar.p();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i11, i12, j11);
        aVar2.G();
        return aVar2;
    }

    private void C() throws IOException {
        q(this.f91178c);
        Iterator<e> it = this.f91185o.values().iterator();
        while (it.hasNext()) {
            e next = it.next();
            int i11 = 0;
            if (next.f91204d == null) {
                while (i11 < this.f91182g) {
                    this.f91183i += next.f91202b[i11];
                    i11++;
                }
            } else {
                next.f91204d = null;
                while (i11 < this.f91182g) {
                    q(next.j(i11));
                    q(next.k(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    private void D() throws IOException {
        v4.b bVar = new v4.b(new FileInputStream(this.f91177b), v4.c.f91218a);
        try {
            String strC = bVar.c();
            String strC2 = bVar.c();
            String strC3 = bVar.c();
            String strC4 = bVar.c();
            String strC5 = bVar.c();
            if (!"libcore.io.DiskLruCache".equals(strC) || !"1".equals(strC2) || !Integer.toString(this.f91180e).equals(strC3) || !Integer.toString(this.f91182g).equals(strC4) || !"".equals(strC5)) {
                throw new IOException("unexpected journal header: [" + strC + ", " + strC2 + ", " + strC4 + ", " + strC5 + "]");
            }
            int i11 = 0;
            while (true) {
                try {
                    E(bVar.c());
                    i11++;
                } catch (EOFException unused) {
                    this.f91186p = i11 - this.f91185o.size();
                    v4.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th2) {
            v4.c.a(bVar);
            throw th2;
        }
    }

    private void E(String str) throws IOException {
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
                this.f91185o.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i11, iIndexOf2);
        }
        e eVar = this.f91185o.get(strSubstring);
        CallableC0761a callableC0761a = null;
        if (eVar == null) {
            eVar = new e(this, strSubstring, callableC0761a);
            this.f91185o.put(strSubstring, eVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(SSLClient.WHITE_SPACE);
            eVar.f91203c = true;
            eVar.f91204d = null;
            eVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            eVar.f91204d = new d(this, eVar, callableC0761a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void G() throws IOException {
        Writer writer = this.f91184k;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91178c), v4.c.f91218a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f91180e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f91182g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (e eVar : this.f91185o.values()) {
                if (eVar.f91204d != null) {
                    bufferedWriter.write("DIRTY " + eVar.f91201a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + eVar.f91201a + eVar.l() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.f91177b.exists()) {
                I(this.f91177b, this.f91179d, true);
            }
            I(this.f91178c, this.f91177b, false);
            this.f91179d.delete();
            this.f91184k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f91177b, true), v4.c.f91218a));
        } catch (Throwable th2) {
            bufferedWriter.close();
            throw th2;
        }
    }

    private static void I(File file, File file2, boolean z11) throws IOException {
        if (z11) {
            q(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() throws IOException {
        while (this.f91183i > this.f91181f) {
            H(this.f91185o.entrySet().iterator().next().getKey());
        }
    }

    private void M(String str) {
        if (f91174v.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + SSLClient.DOUBLE_QUOTATION);
    }

    private void n() {
        if (this.f91184k == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o(d dVar, boolean z11) throws IOException {
        e eVar = dVar.f91195a;
        if (eVar.f91204d != dVar) {
            throw new IllegalStateException();
        }
        if (z11 && !eVar.f91203c) {
            for (int i11 = 0; i11 < this.f91182g; i11++) {
                if (!dVar.f91196b[i11]) {
                    dVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!eVar.k(i11).exists()) {
                    dVar.a();
                    return;
                }
            }
        }
        for (int i12 = 0; i12 < this.f91182g; i12++) {
            File fileK = eVar.k(i12);
            if (!z11) {
                q(fileK);
            } else if (fileK.exists()) {
                File fileJ = eVar.j(i12);
                fileK.renameTo(fileJ);
                long j11 = eVar.f91202b[i12];
                long length = fileJ.length();
                eVar.f91202b[i12] = length;
                this.f91183i = (this.f91183i - j11) + length;
            }
        }
        this.f91186p++;
        eVar.f91204d = null;
        if (eVar.f91203c || z11) {
            eVar.f91203c = true;
            this.f91184k.write("CLEAN " + eVar.f91201a + eVar.l() + '\n');
            if (z11) {
                long j12 = this.f91187q;
                this.f91187q = 1 + j12;
                eVar.f91205e = j12;
            }
        } else {
            this.f91185o.remove(eVar.f91201a);
            this.f91184k.write("REMOVE " + eVar.f91201a + '\n');
        }
        this.f91184k.flush();
        if (this.f91183i > this.f91181f || z()) {
            this.f91188r.submit(this.f91189s);
        }
    }

    private static void q(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized d s(String str, long j11) throws IOException {
        n();
        M(str);
        e eVar = this.f91185o.get(str);
        CallableC0761a callableC0761a = null;
        if (j11 != -1 && (eVar == null || eVar.f91205e != j11)) {
            return null;
        }
        if (eVar == null) {
            eVar = new e(this, str, callableC0761a);
            this.f91185o.put(str, eVar);
        } else if (eVar.f91204d != null) {
            return null;
        }
        d dVar = new d(this, eVar, callableC0761a);
        eVar.f91204d = dVar;
        this.f91184k.write("DIRTY " + str + '\n');
        this.f91184k.flush();
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String y(InputStream inputStream) throws IOException {
        return v4.c.c(new InputStreamReader(inputStream, v4.c.f91219b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z() {
        int i11 = this.f91186p;
        return i11 >= 2000 && i11 >= this.f91185o.size();
    }

    public synchronized boolean H(String str) throws IOException {
        n();
        M(str);
        e eVar = this.f91185o.get(str);
        if (eVar != null && eVar.f91204d == null) {
            for (int i11 = 0; i11 < this.f91182g; i11++) {
                File fileJ = eVar.j(i11);
                if (fileJ.exists() && !fileJ.delete()) {
                    throw new IOException("failed to delete " + fileJ);
                }
                this.f91183i -= eVar.f91202b[i11];
                eVar.f91202b[i11] = 0;
            }
            this.f91186p++;
            this.f91184k.append((CharSequence) ("REMOVE " + str + '\n'));
            this.f91185o.remove(str);
            if (z()) {
                this.f91188r.submit(this.f91189s);
            }
            return true;
        }
        return false;
    }

    public synchronized void J(long j11) {
        this.f91181f = j11;
        this.f91188r.submit(this.f91189s);
    }

    public synchronized Iterator<f> K() throws IOException {
        return new b();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f91184k == null) {
            return;
        }
        for (e eVar : new ArrayList(this.f91185o.values())) {
            if (eVar.f91204d != null) {
                eVar.f91204d.a();
            }
        }
        L();
        this.f91184k.close();
        this.f91184k = null;
    }

    public synchronized void flush() throws IOException {
        n();
        L();
        this.f91184k.flush();
    }

    public synchronized boolean isClosed() {
        return this.f91184k == null;
    }

    public void p() throws IOException {
        close();
        v4.c.b(this.f91176a);
    }

    public d r(String str) throws IOException {
        return s(str, -1L);
    }

    public synchronized f t(String str) throws IOException {
        InputStream inputStream;
        n();
        M(str);
        e eVar = this.f91185o.get(str);
        if (eVar == null) {
            return null;
        }
        if (!eVar.f91203c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f91182g];
        for (int i11 = 0; i11 < this.f91182g; i11++) {
            try {
                inputStreamArr[i11] = new FileInputStream(eVar.j(i11));
            } catch (FileNotFoundException unused) {
                for (int i12 = 0; i12 < this.f91182g && (inputStream = inputStreamArr[i12]) != null; i12++) {
                    v4.c.a(inputStream);
                }
                return null;
            }
        }
        this.f91186p++;
        this.f91184k.append((CharSequence) ("READ " + str + '\n'));
        if (z()) {
            this.f91188r.submit(this.f91189s);
        }
        return new f(this, str, eVar.f91205e, inputStreamArr, eVar.f91202b, null);
    }

    public synchronized long w() {
        return this.f91181f;
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    class c extends OutputStream {
        c() {
        }

        @Override // java.io.OutputStream
        public void write(int i11) throws IOException {
        }
    }
}
