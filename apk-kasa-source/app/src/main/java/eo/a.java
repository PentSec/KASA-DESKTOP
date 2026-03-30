package eo;

import com.tplink.hellotp.util.r;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CacheStorage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\n\u000bJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH&J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u000b\u001a\u00020\u0005H&¨\u0006\f"}, d2 = {"Leo/a;", "Lfo/a;", "", "key", "item", "Lpf0/j;", "c", "get", "", "getAll", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends fo.a<String> {

    /* JADX INFO: renamed from: eo.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheStorage.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Leo/a$a;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface InterfaceC0472a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = Companion.f75291a;

        /* JADX INFO: renamed from: eo.a$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: CacheStorage.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Leo/a$a$a;", "", "Leo/a$b;", "cacheStorageType", "Leo/a;", "a", "", "b", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ Companion f75291a = new Companion();

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private static final String TAG;

            static {
                String simpleName = InterfaceC0472a.class.getSimpleName();
                j.g(simpleName, "Factory::class.java.simpleName");
                TAG = simpleName;
            }

            private Companion() {
            }

            public final a a(b cacheStorageType) {
                j.h(cacheStorageType, "cacheStorageType");
                if (cacheStorageType instanceof b.InMemoryLRU) {
                    return new go.b(((b.InMemoryLRU) cacheStorageType).getMaxSize());
                }
                if (!(cacheStorageType instanceof b.DiskLRU)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i11 = 1;
                try {
                    v4.a diskLruCache = v4.a.A(((b.DiskLRU) cacheStorageType).getDirectory(), ((b.DiskLRU) cacheStorageType).getAppVersion(), 1, ((b.DiskLRU) cacheStorageType).getMaxSize());
                    j.g(diskLruCache, "diskLruCache");
                    return new go.a(diskLruCache);
                } catch (IOException e11) {
                    r.b(TAG, r.d(e11));
                    return new go.b(new b.InMemoryLRU(0, i11, null).getMaxSize());
                }
            }
        }
    }

    /* JADX INFO: compiled from: CacheStorage.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Leo/a$b;", "", "<init>", "()V", "a", "b", "Leo/a$b$a;", "Leo/a$b$b;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static abstract class b {

        /* JADX INFO: renamed from: eo.a$b$a, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: CacheStorage.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u000b\u0010\u0016¨\u0006\u001a"}, d2 = {"Leo/a$b$a;", "Leo/a$b;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "a", "J", "c", "()J", "maxSize", "Ljava/io/File;", "b", "Ljava/io/File;", "()Ljava/io/File;", "directory", "I", "()I", "appVersion", "<init>", "(JLjava/io/File;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final /* data */ class DiskLRU extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final long maxSize;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            private final File directory;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
            private final int appVersion;

            public /* synthetic */ DiskLRU(long j11, File file, int i11, int i12, f fVar) {
                this((i12 & 1) != 0 ? 20000L : j11, file, (i12 & 4) != 0 ? 1 : i11);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getAppVersion() {
                return this.appVersion;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final File getDirectory() {
                return this.directory;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final long getMaxSize() {
                return this.maxSize;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DiskLRU)) {
                    return false;
                }
                DiskLRU diskLRU = (DiskLRU) other;
                return this.maxSize == diskLRU.maxSize && j.c(this.directory, diskLRU.directory) && this.appVersion == diskLRU.appVersion;
            }

            public int hashCode() {
                return (((Long.hashCode(this.maxSize) * 31) + this.directory.hashCode()) * 31) + Integer.hashCode(this.appVersion);
            }

            public String toString() {
                return "DiskLRU(maxSize=" + this.maxSize + ", directory=" + this.directory + ", appVersion=" + this.appVersion + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiskLRU(long j11, File directory, int i11) {
                super(null);
                j.h(directory, "directory");
                this.maxSize = j11;
                this.directory = directory;
                this.appVersion = i11;
            }
        }

        /* JADX INFO: renamed from: eo.a$b$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: CacheStorage.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Leo/a$b$b;", "Leo/a$b;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "I", "()I", "maxSize", "<init>", "(I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final /* data */ class InMemoryLRU extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final int maxSize;

            public InMemoryLRU() {
                this(0, 1, null);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getMaxSize() {
                return this.maxSize;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InMemoryLRU) && this.maxSize == ((InMemoryLRU) other).maxSize;
            }

            public int hashCode() {
                return Integer.hashCode(this.maxSize);
            }

            public String toString() {
                return "InMemoryLRU(maxSize=" + this.maxSize + ')';
            }

            public InMemoryLRU(int i11) {
                super(null);
                this.maxSize = i11;
            }

            public /* synthetic */ InMemoryLRU(int i11, int i12, f fVar) {
                this((i12 & 1) != 0 ? 128 : i11);
            }
        }

        public /* synthetic */ b(f fVar) {
            this();
        }

        private b() {
        }
    }

    @Override // fo.a
    void a(String str);

    void b();

    /* JADX INFO: renamed from: c */
    void d(String str, String str2);

    @Override // fo.a
    String get(String key);

    @Override // fo.a
    List<String> getAll();
}
