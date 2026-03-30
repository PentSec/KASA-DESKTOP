package com.tplink.hellotp.data.cvr.cvrstatus;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import androidx.work.WorkRequest;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.hellotp.util.cache.c;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.iot.devices.DeviceContext;
import eo.a;
import java.io.File;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v0;
import pf0.f;
import yf0.l;

/* JADX INFO: compiled from: CameraCVRStatusRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001*B\u001f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010 \u001a\u00020\u001b¢\u0006\u0004\b'\u0010(J9\u0010\n\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJ%\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00112\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lcom/tplink/hellotp/data/cvr/cvrstatus/CameraCVRStatusRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlinx/coroutines/o0;", "Lcom/tplink/hellotp/data/cvr/cvrstatus/CVRStatus;", "", "T0", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "W0", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "s", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplink/hellotp/util/cache/CachePolicy$Type;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "G", "Leo/a;", "l", "Leo/a;", "cacheStorage", "Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;", "m", "Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;", "querySDCardStatusInteractor", "Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;", "n", "Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;", "V0", "()Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;", "cvrSwitchInteractor", "Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "o", "Lpf0/f;", "U0", "()Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "cache", "<init>", "(Leo/a;Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;)V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraCVRStatusRepositoryImpl extends l8.a implements a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final eo.a cacheStorage;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a querySDCardStatusInteractor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.cvr.onoffswitch.a cvrSwitchInteractor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f cache;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraCVRStatusRepository.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/data/cvr/cvrstatus/CameraCVRStatusRepositoryImpl$a;", "", "Landroid/content/Context;", "context", "Leo/a;", "a", "", "CACHE_DIRECTORY", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final eo.a a(Context context) {
            j.h(context, "context");
            File file = new File(context.getCacheDir(), "device_cvr_status");
            if (!file.exists()) {
                file.mkdir();
            }
            return a.InterfaceC0472a.INSTANCE.a(new a.b.DiskLRU(WorkRequest.MIN_BACKOFF_MILLIS, file, 1));
        }

        private Companion() {
        }
    }

    public CameraCVRStatusRepositoryImpl(eo.a cacheStorage, com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a querySDCardStatusInteractor, com.tplink.hellotp.domain.cvr.onoffswitch.a cvrSwitchInteractor) {
        j.h(cacheStorage, "cacheStorage");
        j.h(querySDCardStatusInteractor, "querySDCardStatusInteractor");
        j.h(cvrSwitchInteractor, "cvrSwitchInteractor");
        this.cacheStorage = cacheStorage;
        this.querySDCardStatusInteractor = querySDCardStatusInteractor;
        this.cvrSwitchInteractor = cvrSwitchInteractor;
        this.cache = b.b(new yf0.a<CoroutinesCache>() { // from class: com.tplink.hellotp.data.cvr.cvrstatus.CameraCVRStatusRepositoryImpl$cache$2

            /* JADX INFO: compiled from: CameraCVRStatusRepository.kt */
            @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/tplink/hellotp/data/cvr/cvrstatus/CameraCVRStatusRepositoryImpl$cache$2$a", "Lcom/tplink/hellotp/util/cache/c;", "", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "Ljava/lang/Class;", "returnDataType", "d", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "result", "Lpf0/j;", "c", "(Ljava/lang/String;Ljava/lang/Object;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a extends c {
                a(eo.a aVar) {
                    super(aVar);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> void c(String key, T result) {
                    j.h(key, "key");
                    if (result instanceof CVRStatus) {
                        CVRStatus cVRStatus = (CVRStatus) result;
                        super.c(cVRStatus.getDeviceId(), cVRStatus);
                    }
                }

                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> T d(String key, Class<T> returnDataType) {
                    j.h(key, "key");
                    j.h(returnDataType, "returnDataType");
                    T t11 = (T) ((CVRStatus) super.d(key, CVRStatus.class));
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
    public final Object T0(DeviceContext deviceContext, kotlin.coroutines.c<? super l<? super kotlin.coroutines.c<? super o0<CVRStatus>>, ? extends Object>> cVar) throws IOTRuntimeException {
        return new CameraCVRStatusRepositoryImpl$fromSource$2(this, deviceContext, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutinesCache U0() {
        return (CoroutinesCache) this.cache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object W0(DeviceContext deviceContext, kotlin.coroutines.c<? super CVRStatus> cVar) throws IOTRuntimeException {
        return kotlinx.coroutines.j.g(v0.b(), new CameraCVRStatusRepositoryImpl$invoke$2(this, deviceContext, null), cVar);
    }

    @Override // com.tplink.hellotp.data.cvr.cvrstatus.a
    public p000do.b<CVRStatus> G(DeviceContext deviceContext, CachePolicy.Type cachePolicyType) {
        j.h(deviceContext, "deviceContext");
        j.h(cachePolicyType, "cachePolicyType");
        return io.b.b(L0(), null, null, new CameraCVRStatusRepositoryImpl$getCVRStatusCompat$1(this, deviceContext, cachePolicyType, null), 3, null);
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final com.tplink.hellotp.domain.cvr.onoffswitch.a getCvrSwitchInteractor() {
        return this.cvrSwitchInteractor;
    }

    @Override // com.tplink.hellotp.data.cvr.cvrstatus.a
    public Object s(DeviceContext deviceContext, CachePolicy.Type type, kotlin.coroutines.c<? super CVRStatus> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new CameraCVRStatusRepositoryImpl$getCVRStatus$2(this, deviceContext, type, null), cVar);
    }
}
