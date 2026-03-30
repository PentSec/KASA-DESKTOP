package com.tplink.hellotp.data.cvr;

import android.content.Context;
import android.graphics.BitmapFactory;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.domain.cvr.snapshot.snapshotdownloader.SnapshotDownloader;
import com.tplink.hellotp.util.LifoBlockingDeque;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.hellotp.util.cache.c;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import eo.a;
import java.io.File;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.o0;
import pf0.f;
import r8.SnapshotDownloadRequest;
import yf0.l;

/* JADX INFO: compiled from: CVRSnapshotRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001-B\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b*\u0010+J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002JB\u0010\u0011\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000fJ\"\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00162\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Lcom/tplink/hellotp/data/cvr/CVRSnapshotRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/cvr/a;", "", "deviceId", "", "timestamp", "V0", "Lcom/tplinkra/iot/IOTRequest;", "Lr8/a;", StreamControlType.REQUEST, "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlinx/coroutines/o0;", "Lcom/tplinkra/iot/IOTResponse;", "Lr8/b;", "", "W0", "(Lcom/tplinkra/iot/IOTRequest;)Lyf0/l;", StreamControlType.RESPONSE, "", "X0", "Ldo/b;", "N", "Lcom/tplink/hellotp/domain/cvr/snapshot/snapshotdownloader/SnapshotDownloader;", "l", "Lcom/tplink/hellotp/domain/cvr/snapshot/snapshotdownloader/SnapshotDownloader;", "snapshotDownloader", "Leo/a;", "m", "Leo/a;", "cacheStorage", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "n", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "downloadImageThreadPool", "Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "o", "Lpf0/f;", "U0", "()Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "cache", "<init>", "(Lcom/tplink/hellotp/domain/cvr/snapshot/snapshotdownloader/SnapshotDownloader;Leo/a;)V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVRSnapshotRepositoryImpl extends l8.a implements a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final SnapshotDownloader snapshotDownloader;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final eo.a cacheStorage;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private ExecutorCoroutineDispatcher downloadImageThreadPool;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f cache;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.cvr.CVRSnapshotRepositoryImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CVRSnapshotRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/data/cvr/CVRSnapshotRepositoryImpl$a;", "", "Landroid/content/Context;", "context", "Leo/a;", "a", "", "CACHE_DIRECTORY", "Ljava/lang/String;", "", "DISC_CACHE_SIZE_IN_BYTES", "J", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final eo.a a(Context context) {
            j.h(context, "context");
            File file = new File(context.getCacheDir(), "cvr_snapshot");
            if (!file.exists()) {
                file.mkdir();
            }
            return a.InterfaceC0472a.INSTANCE.a(new a.b.DiskLRU(5242880L, file, 1));
        }

        private Companion() {
        }
    }

    public CVRSnapshotRepositoryImpl(SnapshotDownloader snapshotDownloader, eo.a cacheStorage) {
        j.h(snapshotDownloader, "snapshotDownloader");
        j.h(cacheStorage, "cacheStorage");
        this.snapshotDownloader = snapshotDownloader;
        this.cacheStorage = cacheStorage;
        this.downloadImageThreadPool = g1.a(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LifoBlockingDeque()));
        this.cache = b.b(new yf0.a<CoroutinesCache>() { // from class: com.tplink.hellotp.data.cvr.CVRSnapshotRepositoryImpl$cache$2

            /* JADX INFO: compiled from: CVRSnapshotRepositoryImpl.kt */
            @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/tplink/hellotp/data/cvr/CVRSnapshotRepositoryImpl$cache$2$a", "Lcom/tplink/hellotp/util/cache/c;", "", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "Ljava/lang/Class;", "returnDataType", "d", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "result", "Lpf0/j;", "c", "(Ljava/lang/String;Ljava/lang/Object;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a extends c {

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ CVRSnapshotRepositoryImpl f10748c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(CVRSnapshotRepositoryImpl cVRSnapshotRepositoryImpl, eo.a aVar) {
                    super(aVar);
                    this.f10748c = cVRSnapshotRepositoryImpl;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> void c(String key, T result) {
                    j.h(key, "key");
                    if (result instanceof IOTResponse) {
                        IOTResponse iOTResponse = (IOTResponse) result;
                        if (iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) {
                            Object data = iOTResponse.getData();
                            r8.b bVar = data instanceof r8.b ? (r8.b) data : null;
                            if (bVar == null || !this.f10748c.X0(bVar)) {
                                return;
                            }
                            super.c(bVar.getDeviceId() + '_' + bVar.getTimestamp(), bVar);
                        }
                    }
                }

                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> T d(String key, Class<T> returnDataType) {
                    j.h(key, "key");
                    j.h(returnDataType, "returnDataType");
                    r8.b bVar = (r8.b) super.d(key, r8.b.class);
                    if (bVar != null) {
                        return (T) new IOTResponse(IOTResponseStatus.SUCCESS, bVar);
                    }
                    return null;
                }
            }

            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CoroutinesCache invoke() {
                return new CoroutinesCache(new a(this.this$0, this.this$0.cacheStorage), false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutinesCache U0() {
        return (CoroutinesCache) this.cache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String V0(String deviceId, long timestamp) {
        return deviceId + '_' + timestamp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l<kotlin.coroutines.c<? super o0<? extends IOTResponse<r8.b>>>, Object> W0(IOTRequest<SnapshotDownloadRequest> request) {
        return new CVRSnapshotRepositoryImpl$invokeAsync$1(this, request, null);
    }

    @Override // com.tplink.hellotp.data.cvr.a
    public p000do.b<IOTResponse<r8.b>> N(IOTRequest<SnapshotDownloadRequest> request) {
        j.h(request, "request");
        return io.b.b(L0(), null, null, new CVRSnapshotRepositoryImpl$get$1(request, this, null), 3, null);
    }

    public final boolean X0(r8.b response) {
        j.h(response, "response");
        byte[] bArr = response.getCom.tplink.libtpcommonstream.stream.control.common.ClientType.IMAGE java.lang.String();
        return (bArr == null || BitmapFactory.decodeByteArray(bArr, 0, bArr.length) == null) ? false : true;
    }
}
