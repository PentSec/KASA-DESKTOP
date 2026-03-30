package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.s;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: SimpleCache.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Cache {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashSet<File> f6502l = new HashSet<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f6503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f6505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final d f6506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, ArrayList<Cache.a>> f6507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Random f6508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f6509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f6510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f6511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Cache.CacheException f6513k;

    /* JADX INFO: compiled from: SimpleCache.java */
    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ConditionVariable f6514a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String name, final ConditionVariable val$conditionVariable) {
            super(name);
            this.f6514a = val$conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (g.this) {
                this.f6514a.open();
                g.this.p();
                g.this.f6504b.e();
            }
        }
    }

    @Deprecated
    public g(File cacheDir, b evictor) {
        this(cacheDir, evictor, (byte[]) null, false);
    }

    private void k(h span) {
        this.f6505c.m(span.f89879a).a(span);
        this.f6511i += span.f89881c;
        t(span);
    }

    private static void m(File cacheDir) throws Cache.CacheException {
        if (cacheDir.mkdirs() || cacheDir.isDirectory()) {
            return;
        }
        String strValueOf = String.valueOf(cacheDir);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 34);
        sb2.append("Failed to create cache directory: ");
        sb2.append(strValueOf);
        String string = sb2.toString();
        s.c("SimpleCache", string);
        throw new Cache.CacheException(string);
    }

    private static long n(File directory) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        String strValueOf = String.valueOf(Long.toString(jAbs, 16));
        File file = new File(directory, ".uid".length() != 0 ? strValueOf.concat(".uid") : new String(strValueOf));
        if (file.createNewFile()) {
            return jAbs;
        }
        String strValueOf2 = String.valueOf(file);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 27);
        sb2.append("Failed to create UID file: ");
        sb2.append(strValueOf2);
        throw new IOException(sb2.toString());
    }

    private h o(String key, long position, long length) {
        h hVarD;
        e eVarG = this.f6505c.g(key);
        if (eVarG == null) {
            return h.h(key, position, length);
        }
        while (true) {
            hVarD = eVarG.d(position, length);
            if (!hVarD.f89882d || hVarD.f89883e.length() == hVarD.f89881c) {
                break;
            }
            y();
        }
        return hVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        if (!this.f6503a.exists()) {
            try {
                m(this.f6503a);
            } catch (Cache.CacheException e11) {
                this.f6513k = e11;
                return;
            }
        }
        File[] fileArrListFiles = this.f6503a.listFiles();
        if (fileArrListFiles == null) {
            String strValueOf = String.valueOf(this.f6503a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 38);
            sb2.append("Failed to list cache directory files: ");
            sb2.append(strValueOf);
            String string = sb2.toString();
            s.c("SimpleCache", string);
            this.f6513k = new Cache.CacheException(string);
            return;
        }
        long jR = r(fileArrListFiles);
        this.f6510h = jR;
        if (jR == -1) {
            try {
                this.f6510h = n(this.f6503a);
            } catch (IOException e12) {
                String strValueOf2 = String.valueOf(this.f6503a);
                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 28);
                sb3.append("Failed to create cache UID: ");
                sb3.append(strValueOf2);
                String string2 = sb3.toString();
                s.d("SimpleCache", string2, e12);
                this.f6513k = new Cache.CacheException(string2, e12);
                return;
            }
        }
        try {
            this.f6505c.n(this.f6510h);
            d dVar = this.f6506d;
            if (dVar != null) {
                dVar.d(this.f6510h);
                Map<String, c> mapA = this.f6506d.a();
                q(this.f6503a, true, fileArrListFiles, mapA);
                this.f6506d.f(mapA.keySet());
            } else {
                q(this.f6503a, true, fileArrListFiles, null);
            }
            this.f6505c.r();
            try {
                this.f6505c.s();
            } catch (IOException e13) {
                s.d("SimpleCache", "Storing index file failed", e13);
            }
        } catch (IOException e14) {
            String strValueOf3 = String.valueOf(this.f6503a);
            StringBuilder sb4 = new StringBuilder(strValueOf3.length() + 36);
            sb4.append("Failed to initialize cache indices: ");
            sb4.append(strValueOf3);
            String string3 = sb4.toString();
            s.d("SimpleCache", string3, e14);
            this.f6513k = new Cache.CacheException(string3, e14);
        }
    }

    private void q(File directory, boolean isRoot, @Nullable File[] files, @Nullable Map<String, c> fileMetadata) {
        long j11;
        long j12;
        if (files == null || files.length == 0) {
            if (isRoot) {
                return;
            }
            directory.delete();
            return;
        }
        for (File file : files) {
            String name = file.getName();
            if (isRoot && name.indexOf(46) == -1) {
                q(file, false, file.listFiles(), fileMetadata);
            } else if (!isRoot || (!f.o(name) && !name.endsWith(".uid"))) {
                c cVarRemove = fileMetadata != null ? fileMetadata.remove(name) : null;
                if (cVarRemove != null) {
                    j12 = cVarRemove.f6474a;
                    j11 = cVarRemove.f6475b;
                } else {
                    j11 = -9223372036854775807L;
                    j12 = -1;
                }
                h hVarF = h.f(file, j12, j11, this.f6505c);
                if (hVarF != null) {
                    k(hVarF);
                } else {
                    file.delete();
                }
            }
        }
    }

    private static long r(File[] files) {
        int length = files.length;
        for (int i11 = 0; i11 < length; i11++) {
            File file = files[i11];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return w(name);
                } catch (NumberFormatException unused) {
                    String strValueOf = String.valueOf(file);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 20);
                    sb2.append("Malformed UID file: ");
                    sb2.append(strValueOf);
                    s.c("SimpleCache", sb2.toString());
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static synchronized boolean s(File cacheDir) {
        return f6502l.add(cacheDir.getAbsoluteFile());
    }

    private void t(h span) {
        ArrayList<Cache.a> arrayList = this.f6507e.get(span.f89879a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).f(this, span);
            }
        }
        this.f6504b.f(this, span);
    }

    private void u(t3.c span) {
        ArrayList<Cache.a> arrayList = this.f6507e.get(span.f89879a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).a(this, span);
            }
        }
        this.f6504b.a(this, span);
    }

    private void v(h oldSpan, t3.c newSpan) {
        ArrayList<Cache.a> arrayList = this.f6507e.get(oldSpan.f89879a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).b(this, oldSpan, newSpan);
            }
        }
        this.f6504b.b(this, oldSpan, newSpan);
    }

    private static long w(String fileName) {
        return Long.parseLong(fileName.substring(0, fileName.indexOf(46)), 16);
    }

    private void x(t3.c span) {
        e eVarG = this.f6505c.g(span.f89879a);
        if (eVarG == null || !eVarG.j(span)) {
            return;
        }
        this.f6511i -= span.f89881c;
        if (this.f6506d != null) {
            String name = span.f89883e.getName();
            try {
                this.f6506d.e(name);
            } catch (IOException unused) {
                String strValueOf = String.valueOf(name);
                s.h("SimpleCache", strValueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(strValueOf) : new String("Failed to remove file index entry for: "));
            }
        }
        this.f6505c.p(eVarG.f6479b);
        u(span);
    }

    private void y() {
        ArrayList arrayList = new ArrayList();
        Iterator<e> it = this.f6505c.h().iterator();
        while (it.hasNext()) {
            for (h hVar : it.next().e()) {
                if (hVar.f89883e.length() != hVar.f89881c) {
                    arrayList.add(hVar);
                }
            }
        }
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            x((t3.c) arrayList.get(i11));
        }
    }

    private h z(String key, h span) {
        boolean z11;
        if (!this.f6509g) {
            return span;
        }
        String name = ((File) com.google.android.exoplayer2.util.a.e(span.f89883e)).getName();
        long j11 = span.f89881c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVar = this.f6506d;
        if (dVar != null) {
            try {
                dVar.g(name, j11, jCurrentTimeMillis);
            } catch (IOException unused) {
                s.h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z11 = false;
        } else {
            z11 = true;
        }
        h hVarK = this.f6505c.g(key).k(span, jCurrentTimeMillis, z11);
        v(span, hVarK);
        return hVarK;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized t3.d a(String key) {
        com.google.android.exoplayer2.util.a.g(!this.f6512j);
        return this.f6505c.j(key);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void b(String key, t3.e mutations) throws Cache.CacheException {
        com.google.android.exoplayer2.util.a.g(!this.f6512j);
        l();
        this.f6505c.e(key, mutations);
        try {
            this.f6505c.s();
        } catch (IOException e11) {
            throw new Cache.CacheException(e11);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void c(t3.c holeSpan) {
        com.google.android.exoplayer2.util.a.g(!this.f6512j);
        e eVar = (e) com.google.android.exoplayer2.util.a.e(this.f6505c.g(holeSpan.f89879a));
        eVar.l(holeSpan.f89880b);
        this.f6505c.p(eVar.f6479b);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized t3.c d(String key, long position, long length) throws InterruptedException, Cache.CacheException {
        t3.c cVarG;
        com.google.android.exoplayer2.util.a.g(!this.f6512j);
        l();
        while (true) {
            cVarG = g(key, position, length);
            if (cVarG == null) {
                wait();
            }
        }
        return cVarG;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void e(t3.c span) {
        com.google.android.exoplayer2.util.a.g(!this.f6512j);
        x(span);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized File f(String key, long position, long length) throws Cache.CacheException {
        e eVarG;
        File file;
        com.google.android.exoplayer2.util.a.g(!this.f6512j);
        l();
        eVarG = this.f6505c.g(key);
        com.google.android.exoplayer2.util.a.e(eVarG);
        com.google.android.exoplayer2.util.a.g(eVarG.g(position, length));
        if (!this.f6503a.exists()) {
            m(this.f6503a);
            y();
        }
        this.f6504b.d(this, key, position, length);
        file = new File(this.f6503a, Integer.toString(this.f6508f.nextInt(10)));
        if (!file.exists()) {
            m(file);
        }
        return h.k(file, eVarG.f6478a, position, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    @Nullable
    public synchronized t3.c g(String key, long position, long length) throws Cache.CacheException {
        com.google.android.exoplayer2.util.a.g(!this.f6512j);
        l();
        h hVarO = o(key, position, length);
        if (hVarO.f89882d) {
            return z(key, hVarO);
        }
        if (this.f6505c.m(key).i(position, hVarO.f89881c)) {
            return hVarO;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized void h(File file, long length) throws Cache.CacheException {
        boolean z11 = true;
        com.google.android.exoplayer2.util.a.g(!this.f6512j);
        if (file.exists()) {
            if (length == 0) {
                file.delete();
                return;
            }
            h hVar = (h) com.google.android.exoplayer2.util.a.e(h.g(file, length, this.f6505c));
            e eVar = (e) com.google.android.exoplayer2.util.a.e(this.f6505c.g(hVar.f89879a));
            com.google.android.exoplayer2.util.a.g(eVar.g(hVar.f89880b, hVar.f89881c));
            long jD = t3.d.d(eVar.c());
            if (jD != -1) {
                if (hVar.f89880b + hVar.f89881c > jD) {
                    z11 = false;
                }
                com.google.android.exoplayer2.util.a.g(z11);
            }
            if (this.f6506d == null) {
                k(hVar);
                this.f6505c.s();
                notifyAll();
                return;
            }
            try {
                this.f6506d.g(file.getName(), hVar.f89881c, hVar.f89884f);
                k(hVar);
                try {
                    this.f6505c.s();
                    notifyAll();
                    return;
                } catch (IOException e11) {
                    throw new Cache.CacheException(e11);
                }
            } catch (IOException e12) {
                throw new Cache.CacheException(e12);
            }
        }
    }

    public synchronized void l() throws Cache.CacheException {
        Cache.CacheException cacheException = this.f6513k;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    @Deprecated
    public g(File cacheDir, b evictor, @Nullable byte[] secretKey, boolean encrypt) {
        this(cacheDir, evictor, null, secretKey, encrypt, true);
    }

    public g(File cacheDir, b evictor, @Nullable i2.a databaseProvider, @Nullable byte[] legacyIndexSecretKey, boolean legacyIndexEncrypt, boolean preferLegacyIndex) {
        this(cacheDir, evictor, new f(databaseProvider, cacheDir, legacyIndexSecretKey, legacyIndexEncrypt, preferLegacyIndex), (databaseProvider == null || preferLegacyIndex) ? null : new d(databaseProvider));
    }

    g(File cacheDir, b evictor, f contentIndex, @Nullable d fileIndex) {
        if (s(cacheDir)) {
            this.f6503a = cacheDir;
            this.f6504b = evictor;
            this.f6505c = contentIndex;
            this.f6506d = fileIndex;
            this.f6507e = new HashMap<>();
            this.f6508f = new Random();
            this.f6509g = evictor.c();
            this.f6510h = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
            conditionVariable.block();
            return;
        }
        String strValueOf = String.valueOf(cacheDir);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 46);
        sb2.append("Another SimpleCache instance uses the folder: ");
        sb2.append(strValueOf);
        throw new IllegalStateException(sb2.toString());
    }
}
