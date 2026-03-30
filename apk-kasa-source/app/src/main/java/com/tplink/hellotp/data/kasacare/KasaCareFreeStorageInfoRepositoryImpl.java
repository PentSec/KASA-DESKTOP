package com.tplink.hellotp.data.kasacare;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import androidx.work.WorkRequest;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplinkra.camera.impl.IsFreeCloudStorageSupportedResponse;
import com.tplinkra.iotclient.CloudClient;
import eo.a;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.f;
import yf0.l;

/* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 32\u00020\u00012\u00020\u0002:\u0001\u0019B'\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010'\u001a\u00020$\u0012\u0006\u0010*\u001a\u00020(¢\u0006\u0004\b1\u00102J9\u0010\n\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00100\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J%\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00132\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0013\u0010\u0019\u001a\u00020\u0018H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/KasaCareFreeStorageInfoRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/kasacare/b;", "", "id", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlinx/coroutines/o0;", "Lcom/tplinkra/camera/impl/IsFreeCloudStorageSupportedResponse;", "", "X0", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "deviceId", "Y0", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "", "m0", "(Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "h0", "o", "(Ljava/lang/String;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", ExifInterface.LATITUDE_SOUTH, "Lpf0/j;", "a", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "x0", "Leo/a;", "l", "Leo/a;", "cacheStorage", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/model/AppManager;", "n", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "Lcom/tplinkra/iotclient/CloudClient;", "Lcom/tplinkra/iotclient/CloudClient;", "cameraStorageClient", "Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "p", "Lpf0/f;", "W0", "()Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "cache", "<init>", "(Leo/a;Lzd0/a;Lcom/tplink/hellotp/model/AppManager;Lcom/tplinkra/iotclient/CloudClient;)V", "q", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeStorageInfoRepositoryImpl extends l8.a implements b {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f10759r;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final eo.a cacheStorage;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final CloudClient cameraStorageClient;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f cache;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/KasaCareFreeStorageInfoRepositoryImpl$a;", "", "Landroid/content/Context;", "context", "Leo/a;", "a", "", "CACHE_DIRECTORY", "Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final eo.a a(Context context) {
            j.h(context, "context");
            File file = new File(context.getCacheDir(), "kasa_care_free_storage_info");
            if (!file.exists()) {
                file.mkdir();
            }
            return a.InterfaceC0472a.INSTANCE.a(new a.b.DiskLRU(WorkRequest.MIN_BACKOFF_MILLIS, file, 1));
        }

        private Companion() {
        }
    }

    static {
        String simpleName = KasaCareFreeStorageInfoRepositoryImpl.class.getSimpleName();
        j.g(simpleName, "KasaCareFreeStorageInfoR…pl::class.java.simpleName");
        f10759r = simpleName;
    }

    public KasaCareFreeStorageInfoRepositoryImpl(eo.a cacheStorage, zd0.a appConfig, AppManager appManager, CloudClient cameraStorageClient) {
        j.h(cacheStorage, "cacheStorage");
        j.h(appConfig, "appConfig");
        j.h(appManager, "appManager");
        j.h(cameraStorageClient, "cameraStorageClient");
        this.cacheStorage = cacheStorage;
        this.appConfig = appConfig;
        this.appManager = appManager;
        this.cameraStorageClient = cameraStorageClient;
        this.cache = kotlin.b.b(new yf0.a<CoroutinesCache>() { // from class: com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl$cache$2

            /* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
            @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/tplink/hellotp/data/kasacare/KasaCareFreeStorageInfoRepositoryImpl$cache$2$a", "Lcom/tplink/hellotp/util/cache/c;", "", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "Ljava/lang/Class;", "returnDataType", "d", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "result", "Lpf0/j;", "c", "(Ljava/lang/String;Ljava/lang/Object;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a extends com.tplink.hellotp.util.cache.c {
                a(eo.a aVar) {
                    super(aVar);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> void c(String key, T result) {
                    j.h(key, "key");
                    if (result instanceof IsFreeCloudStorageSupportedResponse) {
                        super.c(key, (IsFreeCloudStorageSupportedResponse) result);
                    }
                }

                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> T d(String key, Class<T> returnDataType) {
                    j.h(key, "key");
                    j.h(returnDataType, "returnDataType");
                    T t11 = (T) ((IsFreeCloudStorageSupportedResponse) super.d(key, IsFreeCloudStorageSupportedResponse.class));
                    if (t11 != null) {
                        return t11;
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
                return new CoroutinesCache(new a(this.this$0.cacheStorage), false, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutinesCache W0() {
        return (CoroutinesCache) this.cache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object X0(String str, kotlin.coroutines.c<? super l<? super kotlin.coroutines.c<? super o0<? extends IsFreeCloudStorageSupportedResponse>>, ? extends Object>> cVar) {
        return new KasaCareFreeStorageInfoRepositoryImpl$getFromSource$2(this, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Y0(String str, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new KasaCareFreeStorageInfoRepositoryImpl$invoke$2(str, this, null), cVar);
    }

    @Override // com.tplink.hellotp.data.kasacare.b
    public p000do.b<IsFreeCloudStorageSupportedResponse> S(String deviceId, CachePolicy.Type cachePolicyType) {
        j.h(deviceId, "deviceId");
        j.h(cachePolicyType, "cachePolicyType");
        return io.b.b(L0(), null, null, new KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfoCompat$1(this, deviceId, cachePolicyType, null), 3, null);
    }

    @Override // com.tplink.hellotp.data.kasacare.b
    public Object a(kotlin.coroutines.c<? super pf0.j> cVar) {
        Object objG = kotlinx.coroutines.j.g(v0.b(), new KasaCareFreeStorageInfoRepositoryImpl$clearLocalStorage$2(this, null), cVar);
        return objG == kotlin.coroutines.intrinsics.b.d() ? objG : pf0.j.f86523a;
    }

    @Override // com.tplink.hellotp.data.kasacare.b
    public p000do.b<List<IsFreeCloudStorageSupportedResponse>> h0(CachePolicy.Type cachePolicyType) {
        j.h(cachePolicyType, "cachePolicyType");
        return io.b.b(L0(), null, null, new KasaCareFreeStorageInfoRepositoryImpl$listFreeCloudStorageInfoCompat$1(this, cachePolicyType, null), 3, null);
    }

    @Override // com.tplink.hellotp.data.kasacare.b
    public Object m0(CachePolicy.Type type, kotlin.coroutines.c<? super List<? extends IsFreeCloudStorageSupportedResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new KasaCareFreeStorageInfoRepositoryImpl$listFreeCloudStorageInfo$2(this, type, null), cVar);
    }

    @Override // com.tplink.hellotp.data.kasacare.b
    public Object o(String str, CachePolicy.Type type, kotlin.coroutines.c<? super IsFreeCloudStorageSupportedResponse> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new KasaCareFreeStorageInfoRepositoryImpl$getDeviceFreeCloudStorageInfo$2(this, str, type, null), cVar);
    }

    @Override // com.tplink.hellotp.data.kasacare.b
    public IsFreeCloudStorageSupportedResponse x0(String deviceId) {
        j.h(deviceId, "deviceId");
        return (IsFreeCloudStorageSupportedResponse) W0().getCacheIOHandler().d(deviceId, IsFreeCloudStorageSupportedResponse.class);
    }
}
