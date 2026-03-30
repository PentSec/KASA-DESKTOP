package com.google.android.exoplayer2.upstream.cache;

import android.annotation.SuppressLint;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.util.g0;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.g1;
import com.tplinkra.camera.impl.RetrieveActivityRequest;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: compiled from: CachedContentIndex.java */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, e> f6485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<String> f6486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f6487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f6488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f6489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private c f6490f;

    /* JADX INFO: compiled from: CachedContentIndex.java */
    private static final class a implements c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String[] f6491d = {"id", "key", RetrieveActivityRequest.DATA_TYPE_METADATA};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<e> f6492a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f6494c;

        public a(i2.a databaseProvider) {
        }

        private static void h(i2.a databaseProvider, String hexUid) throws DatabaseIOException {
            try {
                String strJ = j(hexUid);
                SQLiteDatabase writableDatabase = databaseProvider.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    i2.b.b(writableDatabase, 1, hexUid);
                    i(writableDatabase, strJ);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e11) {
                throw new DatabaseIOException(e11);
            }
        }

        private static void i(SQLiteDatabase writableDatabase, String tableName) {
            String strValueOf = String.valueOf(tableName);
            writableDatabase.execSQL(strValueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(strValueOf) : new String("DROP TABLE IF EXISTS "));
        }

        private static String j(String hexUid) {
            String strValueOf = String.valueOf(hexUid);
            return strValueOf.length() != 0 ? "ExoPlayerCacheIndex".concat(strValueOf) : new String("ExoPlayerCacheIndex");
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void a(long uid) {
            String hexString = Long.toHexString(uid);
            this.f6493b = hexString;
            this.f6494c = j(hexString);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void b(HashMap<String, e> content) throws IOException {
            throw null;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void c(e cachedContent, boolean neverStored) {
            if (neverStored) {
                this.f6492a.delete(cachedContent.f6478a);
            } else {
                this.f6492a.put(cachedContent.f6478a, null);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public boolean d() throws DatabaseIOException {
            throw null;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void delete() throws DatabaseIOException {
            h(null, (String) com.google.android.exoplayer2.util.a.e(this.f6493b));
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void e(HashMap<String, e> content) throws IOException {
            if (this.f6492a.size() != 0) {
                throw null;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void f(e cachedContent) {
            this.f6492a.put(cachedContent.f6478a, cachedContent);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void g(HashMap<String, e> content, SparseArray<String> idToKey) throws IOException {
            com.google.android.exoplayer2.util.a.g(this.f6492a.size() == 0);
            throw null;
        }
    }

    /* JADX INFO: compiled from: CachedContentIndex.java */
    private interface c {
        void a(long uid);

        void b(HashMap<String, e> content) throws IOException;

        void c(e cachedContent, boolean neverStored);

        boolean d() throws IOException;

        void delete() throws IOException;

        void e(HashMap<String, e> content) throws IOException;

        void f(e cachedContent);

        void g(HashMap<String, e> content, SparseArray<String> idToKey) throws IOException;
    }

    public f(@Nullable i2.a databaseProvider, @Nullable File legacyStorageDir, @Nullable byte[] legacyStorageSecretKey, boolean legacyStorageEncrypt, boolean preferLegacyStorage) {
        com.google.android.exoplayer2.util.a.g((databaseProvider == null && legacyStorageDir == null) ? false : true);
        this.f6485a = new HashMap<>();
        this.f6486b = new SparseArray<>();
        this.f6487c = new SparseBooleanArray();
        this.f6488d = new SparseBooleanArray();
        a aVar = databaseProvider != null ? new a(databaseProvider) : null;
        b bVar = legacyStorageDir != null ? new b(new File(legacyStorageDir, "cached_content_index.exi"), legacyStorageSecretKey, legacyStorageEncrypt) : null;
        if (aVar == null || (bVar != null && preferLegacyStorage)) {
            this.f6489e = (c) s0.j(bVar);
            this.f6490f = aVar;
        } else {
            this.f6489e = aVar;
            this.f6490f = bVar;
        }
    }

    private e d(String key) {
        int iL = l(this.f6486b);
        e eVar = new e(iL, key);
        this.f6485a.put(key, eVar);
        this.f6486b.put(iL, key);
        this.f6488d.put(iL, true);
        this.f6489e.f(eVar);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"GetInstance"})
    public static Cipher i() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (s0.f6669a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", BouncyCastleProvider.PROVIDER_NAME);
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    @VisibleForTesting
    static int l(SparseArray<String> idToKey) {
        int size = idToKey.size();
        int i11 = 0;
        int iKeyAt = size == 0 ? 0 : idToKey.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i11 < size && i11 == idToKey.keyAt(i11)) {
            i11++;
        }
        return i11;
    }

    public static boolean o(String fileName) {
        return fileName.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static t3.f q(DataInputStream input) throws IOException {
        int i11 = input.readInt();
        HashMap map = new HashMap();
        for (int i12 = 0; i12 < i11; i12++) {
            String utf = input.readUTF();
            int i13 = input.readInt();
            if (i13 < 0) {
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("Invalid value size: ");
                sb2.append(i13);
                throw new IOException(sb2.toString());
            }
            int iMin = Math.min(i13, 10485760);
            byte[] bArrCopyOf = s0.f6674f;
            int i14 = 0;
            while (i14 != i13) {
                int i15 = i14 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i15);
                input.readFully(bArrCopyOf, i14, iMin);
                iMin = Math.min(i13 - i15, 10485760);
                i14 = i15;
            }
            map.put(utf, bArrCopyOf);
        }
        return new t3.f(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(t3.f metadata, DataOutputStream output) throws IOException {
        Set<Map.Entry<String, byte[]>> setH = metadata.h();
        output.writeInt(setH.size());
        for (Map.Entry<String, byte[]> entry : setH) {
            output.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            output.writeInt(value.length);
            output.write(value);
        }
    }

    public void e(String key, t3.e mutations) {
        e eVarM = m(key);
        if (eVarM.b(mutations)) {
            this.f6489e.f(eVarM);
        }
    }

    public int f(String key) {
        return m(key).f6478a;
    }

    @Nullable
    public e g(String key) {
        return this.f6485a.get(key);
    }

    public Collection<e> h() {
        return Collections.unmodifiableCollection(this.f6485a.values());
    }

    public t3.d j(String key) {
        e eVarG = g(key);
        return eVarG != null ? eVarG.c() : t3.f.f89887c;
    }

    @Nullable
    public String k(int id2) {
        return this.f6486b.get(id2);
    }

    public e m(String key) {
        e eVar = this.f6485a.get(key);
        return eVar == null ? d(key) : eVar;
    }

    @WorkerThread
    public void n(long uid) throws IOException {
        c cVar;
        this.f6489e.a(uid);
        c cVar2 = this.f6490f;
        if (cVar2 != null) {
            cVar2.a(uid);
        }
        if (this.f6489e.d() || (cVar = this.f6490f) == null || !cVar.d()) {
            this.f6489e.g(this.f6485a, this.f6486b);
        } else {
            this.f6490f.g(this.f6485a, this.f6486b);
            this.f6489e.b(this.f6485a);
        }
        c cVar3 = this.f6490f;
        if (cVar3 != null) {
            cVar3.delete();
            this.f6490f = null;
        }
    }

    public void p(String key) {
        e eVar = this.f6485a.get(key);
        if (eVar != null && eVar.f() && eVar.h()) {
            this.f6485a.remove(key);
            int i11 = eVar.f6478a;
            boolean z11 = this.f6488d.get(i11);
            this.f6489e.c(eVar, z11);
            if (z11) {
                this.f6486b.remove(i11);
                this.f6488d.delete(i11);
            } else {
                this.f6486b.put(i11, null);
                this.f6487c.put(i11, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r() {
        g1 it = ImmutableSet.copyOf((Collection) this.f6485a.keySet()).iterator();
        while (it.hasNext()) {
            p((String) it.next());
        }
    }

    @WorkerThread
    public void s() throws IOException {
        this.f6489e.e(this.f6485a);
        int size = this.f6487c.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f6486b.remove(this.f6487c.keyAt(i11));
        }
        this.f6487c.clear();
        this.f6488d.clear();
    }

    /* JADX INFO: compiled from: CachedContentIndex.java */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f6495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final Cipher f6496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final SecretKeySpec f6497c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private final SecureRandom f6498d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.b f6499e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f6500f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        private g0 f6501g;

        public b(File file, @Nullable byte[] secretKey, boolean encrypt) {
            Cipher cipherI;
            SecretKeySpec secretKeySpec;
            com.google.android.exoplayer2.util.a.g((secretKey == null && encrypt) ? false : true);
            if (secretKey != null) {
                com.google.android.exoplayer2.util.a.a(secretKey.length == 16);
                try {
                    cipherI = f.i();
                    secretKeySpec = new SecretKeySpec(secretKey, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
                    throw new IllegalStateException(e11);
                }
            } else {
                com.google.android.exoplayer2.util.a.a(!encrypt);
                cipherI = null;
                secretKeySpec = null;
            }
            this.f6495a = encrypt;
            this.f6496b = cipherI;
            this.f6497c = secretKeySpec;
            this.f6498d = encrypt ? new SecureRandom() : null;
            this.f6499e = new com.google.android.exoplayer2.util.b(file);
        }

        private int h(e cachedContent, int version) {
            int i11;
            int iHashCode;
            int iHashCode2 = (cachedContent.f6478a * 31) + cachedContent.f6479b.hashCode();
            if (version < 2) {
                long jD = t3.d.d(cachedContent.c());
                i11 = iHashCode2 * 31;
                iHashCode = (int) (jD ^ (jD >>> 32));
            } else {
                i11 = iHashCode2 * 31;
                iHashCode = cachedContent.c().hashCode();
            }
            return i11 + iHashCode;
        }

        private e i(int version, DataInputStream input) throws IOException {
            t3.f fVarQ;
            int i11 = input.readInt();
            String utf = input.readUTF();
            if (version < 2) {
                long j11 = input.readLong();
                t3.e eVar = new t3.e();
                t3.e.g(eVar, j11);
                fVarQ = t3.f.f89887c.g(eVar);
            } else {
                fVarQ = f.q(input);
            }
            return new e(i11, utf, fVarQ);
        }

        private boolean j(HashMap<String, e> content, SparseArray<String> idToKey) throws Throwable {
            if (!this.f6499e.c()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f6499e.d());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i11 = dataInputStream2.readInt();
                    if (i11 >= 0 && i11 <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.f6496b == null) {
                                s0.n(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.f6496b.init(2, (Key) s0.j(this.f6497c), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f6496b));
                            } catch (InvalidAlgorithmParameterException e11) {
                                e = e11;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e12) {
                                e = e12;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.f6495a) {
                            this.f6500f = true;
                        }
                        int i12 = dataInputStream2.readInt();
                        int iH = 0;
                        for (int i13 = 0; i13 < i12; i13++) {
                            e eVarI = i(i11, dataInputStream2);
                            content.put(eVarI.f6479b, eVarI);
                            idToKey.put(eVarI.f6478a, eVarI.f6479b);
                            iH += h(eVarI, i11);
                        }
                        int i14 = dataInputStream2.readInt();
                        boolean z11 = dataInputStream2.read() == -1;
                        if (i14 == iH && z11) {
                            s0.n(dataInputStream2);
                            return true;
                        }
                        s0.n(dataInputStream2);
                        return false;
                    }
                    s0.n(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        s0.n(dataInputStream);
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        s0.n(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
        }

        private void k(e cachedContent, DataOutputStream output) throws IOException {
            output.writeInt(cachedContent.f6478a);
            output.writeUTF(cachedContent.f6479b);
            f.t(cachedContent.c(), output);
        }

        private void l(HashMap<String, e> content) throws Throwable {
            g0 g0Var;
            DataOutputStream dataOutputStream;
            DataOutputStream dataOutputStream2 = null;
            try {
                OutputStream outputStreamF = this.f6499e.f();
                g0 g0Var2 = this.f6501g;
                if (g0Var2 == null) {
                    this.f6501g = new g0(outputStreamF);
                } else {
                    g0Var2.a(outputStreamF);
                }
                g0Var = this.f6501g;
                dataOutputStream = new DataOutputStream(g0Var);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                dataOutputStream.writeInt(2);
                int iH = 0;
                dataOutputStream.writeInt(this.f6495a ? 1 : 0);
                if (this.f6495a) {
                    byte[] bArr = new byte[16];
                    ((SecureRandom) s0.j(this.f6498d)).nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        ((Cipher) s0.j(this.f6496b)).init(1, (Key) s0.j(this.f6497c), new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(g0Var, this.f6496b));
                    } catch (InvalidAlgorithmParameterException e11) {
                        e = e11;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e12) {
                        e = e12;
                        throw new IllegalStateException(e);
                    }
                }
                dataOutputStream.writeInt(content.size());
                for (e eVar : content.values()) {
                    k(eVar, dataOutputStream);
                    iH += h(eVar, 2);
                }
                dataOutputStream.writeInt(iH);
                this.f6499e.b(dataOutputStream);
                s0.n(null);
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream2 = dataOutputStream;
                s0.n(dataOutputStream2);
                throw th;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void b(HashMap<String, e> content) throws Throwable {
            l(content);
            this.f6500f = false;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void c(e cachedContent, boolean neverStored) {
            this.f6500f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public boolean d() {
            return this.f6499e.c();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void delete() {
            this.f6499e.a();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void e(HashMap<String, e> content) throws Throwable {
            if (this.f6500f) {
                b(content);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void f(e cachedContent) {
            this.f6500f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void g(HashMap<String, e> content, SparseArray<String> idToKey) {
            com.google.android.exoplayer2.util.a.g(!this.f6500f);
            if (j(content, idToKey)) {
                return;
            }
            content.clear();
            idToKey.clear();
            this.f6499e.a();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.f.c
        public void a(long uid) {
        }
    }
}
