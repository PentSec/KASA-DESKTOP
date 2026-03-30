package com.tplink.hellotp.util.cache;

import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: CachePolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/util/cache/CachePolicy;", "", "<init>", "()V", "a", "b", "Type", "Lcom/tplink/hellotp/util/cache/CachePolicy$a;", "Lcom/tplink/hellotp/util/cache/CachePolicy$b;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class CachePolicy {

    /* JADX INFO: compiled from: CachePolicy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "", "(Ljava/lang/String;I)V", "toPolicy", "Lcom/tplink/hellotp/util/cache/CachePolicy;", "NETWORK_ONLY", "NETWORK_FIRST", "CACHE_ONLY", "CACHE_FIRST", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Type {
        NETWORK_ONLY,
        NETWORK_FIRST,
        CACHE_ONLY,
        CACHE_FIRST;

        /* JADX INFO: compiled from: CachePolicy.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22980a;

            static {
                int[] iArr = new int[Type.values().length];
                try {
                    iArr[Type.NETWORK_ONLY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Type.NETWORK_FIRST.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Type.CACHE_ONLY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Type.CACHE_FIRST.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f22980a = iArr;
            }
        }

        public final CachePolicy toPolicy() {
            int i11 = a.f22980a[ordinal()];
            if (i11 == 1) {
                return new EvictProvider(true, false);
            }
            if (i11 == 2) {
                return new EvictProvider(true, true);
            }
            if (i11 == 3) {
                return new EvictProvider(false, false);
            }
            if (i11 == 4) {
                return new EvictProvider(false, true);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.util.cache.CachePolicy$a, reason: from toString */
    /* JADX INFO: compiled from: CachePolicy.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/util/cache/CachePolicy$a;", "Lcom/tplink/hellotp/util/cache/CachePolicy;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "fromSource", "b", "useFallback", "<init>", "(ZZ)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class EvictProvider extends CachePolicy {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean fromSource;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean useFallback;

        /* JADX WARN: Illegal instructions before constructor call */
        public EvictProvider() {
            boolean z11 = false;
            this(z11, z11, 3, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getFromSource() {
            return this.fromSource;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getUseFallback() {
            return this.useFallback;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EvictProvider)) {
                return false;
            }
            EvictProvider evictProvider = (EvictProvider) other;
            return this.fromSource == evictProvider.fromSource && this.useFallback == evictProvider.useFallback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean z11 = this.fromSource;
            ?? r02 = z11;
            if (z11) {
                r02 = 1;
            }
            int i11 = r02 * 31;
            boolean z12 = this.useFallback;
            return i11 + (z12 ? 1 : z12);
        }

        public String toString() {
            return "EvictProvider(fromSource=" + this.fromSource + ", useFallback=" + this.useFallback + ')';
        }

        public EvictProvider(boolean z11, boolean z12) {
            super(null);
            this.fromSource = z11;
            this.useFallback = z12;
        }

        public /* synthetic */ EvictProvider(boolean z11, boolean z12, int i11, f fVar) {
            this((i11 & 1) != 0 ? true : z11, (i11 & 2) != 0 ? false : z12);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.util.cache.CachePolicy$b, reason: from toString */
    /* JADX INFO: compiled from: CachePolicy.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/util/cache/CachePolicy$b;", "Lcom/tplink/hellotp/util/cache/CachePolicy;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "I", "()I", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Ljava/util/concurrent/TimeUnit;", "b", "Ljava/util/concurrent/TimeUnit;", "()Ljava/util/concurrent/TimeUnit;", "timeUnit", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class TimeCache extends CachePolicy {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int duration;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final TimeUnit timeUnit;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TimeUnit getTimeUnit() {
            return this.timeUnit;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeCache)) {
                return false;
            }
            TimeCache timeCache = (TimeCache) other;
            return this.duration == timeCache.duration && this.timeUnit == timeCache.timeUnit;
        }

        public int hashCode() {
            return (Integer.hashCode(this.duration) * 31) + this.timeUnit.hashCode();
        }

        public String toString() {
            return "TimeCache(duration=" + this.duration + ", timeUnit=" + this.timeUnit + ')';
        }
    }

    public /* synthetic */ CachePolicy(f fVar) {
        this();
    }

    private CachePolicy() {
    }
}
