package com.tplink.hellotp.util.cache;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.v0;
import kotlinx.coroutines.y;
import pf0.f;
import yf0.l;

/* JADX INFO: compiled from: CoroutinesCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J%\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003J'\u0010\f\u001a\u00020\u0006\"\b\b\u0000\u0010\u0002*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\bJV\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000f\"\u0004\b\u0000\u0010\u00022\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\n0\r2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010&\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b$\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, d2 = {"Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "Lkotlinx/coroutines/j0;", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "result", "Lpf0/j;", "i", "(Ljava/lang/String;Ljava/lang/Object;)V", "c", "", "data", "d", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlinx/coroutines/o0;", "source", "", "useFallback", "g", "(Lyf0/l;Ljava/lang/String;Z)Lkotlinx/coroutines/o0;", "Lcom/tplink/hellotp/util/cache/a;", "a", "Lcom/tplink/hellotp/util/cache/a;", "e", "()Lcom/tplink/hellotp/util/cache/a;", "cacheIOHandler", "b", "Z", "enableLog", "Lkotlinx/coroutines/o1;", "Lpf0/f;", "f", "()Lkotlinx/coroutines/o1;", "executionJob", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lcom/tplink/hellotp/util/cache/a;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class CoroutinesCache implements j0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f22986f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a cacheIOHandler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean enableLog;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f executionJob;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f coroutineContext;

    static {
        String simpleName = CoroutinesCache.class.getSimpleName();
        j.g(simpleName, "CoroutinesCache::class.java.simpleName");
        f22986f = simpleName;
    }

    public CoroutinesCache(a cacheIOHandler, boolean z11) {
        j.h(cacheIOHandler, "cacheIOHandler");
        this.cacheIOHandler = cacheIOHandler;
        this.enableLog = z11;
        this.executionJob = kotlin.b.b(new yf0.a<y>() { // from class: com.tplink.hellotp.util.cache.CoroutinesCache$executionJob$2
            @Override // yf0.a
            public final y invoke() {
                return t1.b(null, 1, null);
            }
        });
        this.coroutineContext = kotlin.b.b(new yf0.a<CoroutineContext>() { // from class: com.tplink.hellotp.util.cache.CoroutinesCache$coroutineContext$2
            {
                super(0);
            }

            @Override // yf0.a
            public final CoroutineContext invoke() {
                return v0.b().plus(this.this$0.f());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o1 f() {
        return (o1) this.executionJob.getValue();
    }

    public static /* synthetic */ o0 h(CoroutinesCache coroutinesCache, l lVar, String str, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFromSource");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return coroutinesCache.g(lVar, str, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void i(String key, T result) {
        this.cacheIOHandler.c(key, result);
    }

    public final void c(String key) {
        j.h(key, "key");
        kotlinx.coroutines.l.b(this, null, null, new CoroutinesCache$asyncCacheEvict$1(this, key, null), 3, null);
    }

    public final <T> void d(String key, T data) {
        j.h(key, "key");
        j.h(data, "data");
        kotlinx.coroutines.l.b(this, null, null, new CoroutinesCache$asyncCacheWrite$1(this, key, data, null), 3, null);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final a getCacheIOHandler() {
        return this.cacheIOHandler;
    }

    public final <T> o0<T> g(l<? super kotlin.coroutines.c<? super o0<? extends T>>, ? extends Object> source, String key, boolean useFallback) {
        j.h(source, "source");
        j.h(key, "key");
        return kotlinx.coroutines.l.b(this, null, null, new CoroutinesCache$getFromSource$1(useFallback, source, this, key, null), 3, null);
    }

    @Override // kotlinx.coroutines.j0
    public CoroutineContext getCoroutineContext() {
        return (CoroutineContext) this.coroutineContext.getValue();
    }

    public /* synthetic */ CoroutinesCache(a aVar, boolean z11, int i11, kotlin.jvm.internal.f fVar) {
        this(aVar, (i11 & 2) != 0 ? true : z11);
    }
}
