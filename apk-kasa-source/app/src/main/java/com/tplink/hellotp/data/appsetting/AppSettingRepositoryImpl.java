package com.tplink.hellotp.data.appsetting;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.cache.CoroutinesCache;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.appsetting.android.LocalAppSetting;
import com.tplinkra.appsetting.impl.CreateAppSettingResponse;
import com.tplinkra.appsetting.impl.ListAppSettingsResponse;
import com.tplinkra.appsetting.impl.RetrieveAppSettingResponse;
import com.tplinkra.appsetting.impl.UpdateAppSettingResponse;
import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.util.IOTUtils;
import eo.a;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import pf0.f;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: AppSettingRepositoryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00017B\u001f\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010)\u001a\u00020&\u0012\u0006\u0010-\u001a\u00020*¢\u0006\u0004\b4\u00105J)\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\"\b\b\u0000\u0010\u0004*\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJE\u0010\r\u001a\"\b\u0001\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\"\b\b\u0000\u0010\u0004*\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\bJ\u0014\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002J\u0014\u0010\u0011\u001a\u00020\u000f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0012\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002J\u001a\u0010\u0019\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00182\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\"\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\"\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u001a\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00182\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u001a\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00182\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010!\u001a\u00020\u000fH\u0016R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, d2 = {"Lcom/tplink/hellotp/data/appsetting/AppSettingRepositoryImpl;", "Ll8/a;", "Lcom/tplink/hellotp/data/appsetting/a;", "Lcom/tplinkra/iot/common/Request;", ExifInterface.GPS_DIRECTION_TRUE, StreamControlType.REQUEST, "Lcom/tplinkra/iot/IOTResponse;", "Z0", "(Lcom/tplinkra/iot/common/Request;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "Lkotlinx/coroutines/o0;", "", "a1", "iotResponse", "Lpf0/j;", "c1", "e1", "Lcom/tplinkra/appsetting/model/AppSetting;", "appSetting", "d1", "", "key", "b1", "Ldo/b;", "F", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "Lcom/tplink/hellotp/util/cache/CachePolicy;", "cachePolicy", "X0", "get", "y0", "D", "Lzd0/a;", "l", "Lzd0/a;", "appConfig", "Lcom/tplinkra/appsetting/android/LocalAppSetting;", "m", "Lcom/tplinkra/appsetting/android/LocalAppSetting;", "appSettingClient", "Leo/a;", "n", "Leo/a;", "cacheStorage", "Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "o", "Lpf0/f;", "Y0", "()Lcom/tplink/hellotp/util/cache/CoroutinesCache;", "cache", "<init>", "(Lzd0/a;Lcom/tplinkra/appsetting/android/LocalAppSetting;Leo/a;)V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AppSettingRepositoryImpl extends l8.a implements a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LocalAppSetting appSettingClient;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final eo.a cacheStorage;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final f cache;

    /* JADX INFO: renamed from: com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AppSettingRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/data/appsetting/AppSettingRepositoryImpl$a;", "", "Landroid/content/Context;", "context", "Leo/a;", "a", "", "CACHE_DIRECTORY", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final eo.a a(Context context) {
            j.h(context, "context");
            File file = new File(context.getCacheDir(), "app_setting");
            if (!file.exists()) {
                file.mkdir();
            }
            return a.InterfaceC0472a.INSTANCE.a(new a.b.DiskLRU(0L, file, 1, 1, null));
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$get$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppSettingRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lcom/tplinkra/iot/IOTResponse;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @d(c = "com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$get$1", f = "AppSettingRepositoryImpl.kt", l = {112, 114}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements p<j0, c<? super IOTResponse<?>>, Object> {
        final /* synthetic */ CachePolicy $cachePolicy;
        final /* synthetic */ String $key;
        int label;
        final /* synthetic */ AppSettingRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, AppSettingRepositoryImpl appSettingRepositoryImpl, CachePolicy cachePolicy, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$key = str;
            this.this$0 = appSettingRepositoryImpl;
            this.$cachePolicy = cachePolicy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final c<pf0.j> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.$key, this.this$0, this.$cachePolicy, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x0107  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 332
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // yf0.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo6invoke(j0 j0Var, c<? super IOTResponse<?>> cVar) {
            return ((AnonymousClass1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
        }
    }

    public AppSettingRepositoryImpl(zd0.a appConfig, LocalAppSetting appSettingClient, eo.a cacheStorage) {
        j.h(appConfig, "appConfig");
        j.h(appSettingClient, "appSettingClient");
        j.h(cacheStorage, "cacheStorage");
        this.appConfig = appConfig;
        this.appSettingClient = appSettingClient;
        this.cacheStorage = cacheStorage;
        this.cache = kotlin.b.b(new yf0.a<CoroutinesCache>() { // from class: com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$cache$2

            /* JADX INFO: compiled from: AppSettingRepositoryImpl.kt */
            @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/tplink/hellotp/data/appsetting/AppSettingRepositoryImpl$cache$2$a", "Lcom/tplink/hellotp/util/cache/c;", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "result", "Lpf0/j;", "c", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "Ljava/lang/Class;", "returnDataType", "d", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
            public static final class a extends com.tplink.hellotp.util.cache.c {
                a(eo.a aVar) {
                    super(aVar);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> void c(String key, T result) {
                    j.h(key, "key");
                    boolean z11 = result instanceof IOTResponse;
                    if (!z11) {
                        super.c(key, result);
                        return;
                    }
                    IOTResponse iOTResponse = (IOTResponse) result;
                    if (IOTUtils.Q(iOTResponse)) {
                        if (!z11) {
                            iOTResponse = null;
                        }
                        Object data = iOTResponse != null ? iOTResponse.getData() : null;
                        RetrieveAppSettingResponse retrieveAppSettingResponse = data instanceof RetrieveAppSettingResponse ? (RetrieveAppSettingResponse) data : null;
                        if (retrieveAppSettingResponse != null) {
                            super.c(key, retrieveAppSettingResponse.getAppSetting());
                        }
                    }
                }

                @Override // com.tplink.hellotp.util.cache.c, com.tplink.hellotp.util.cache.a
                public <T> T d(String key, Class<T> returnDataType) {
                    j.h(key, "key");
                    j.h(returnDataType, "returnDataType");
                    AppSetting appSetting = (AppSetting) super.d(key, AppSetting.class);
                    if (appSetting == null) {
                        return null;
                    }
                    RetrieveAppSettingResponse retrieveAppSettingResponse = new RetrieveAppSettingResponse();
                    retrieveAppSettingResponse.setAppSetting(appSetting);
                    T t11 = (T) IOTResponse.builder().errorCode(0).status(IOTResponseStatus.SUCCESS).data(retrieveAppSettingResponse).build();
                    if (t11 instanceof Object) {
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
    public final CoroutinesCache Y0() {
        return (CoroutinesCache) this.cache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T extends com.tplinkra.iot.common.Request> java.lang.Object Z0(T r6, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<?>> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invoke$1
            if (r0 == 0) goto L13
            r0 = r7
            com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invoke$1 r0 = (com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invoke$1 r0 = new com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invoke$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            pf0.g.b(r7)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            pf0.g.b(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.v0.b()
            com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invoke$2 r2 = new com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl$invoke$2
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.j.g(r7, r2, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            java.lang.String r6 = "private suspend fun <T :…        iotResponse\n    }"
            kotlin.jvm.internal.j.g(r7, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.data.appsetting.AppSettingRepositoryImpl.Z0(com.tplinkra.iot.common.Request, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T extends Request> Object a1(T t11, c<? super l<? super c<? super o0<? extends IOTResponse<?>>>, ? extends Object>> cVar) {
        return new AppSettingRepositoryImpl$invokeAsync$2(this, t11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b1(String str) {
        if (str != null) {
            Y0().c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c1(IOTResponse<?> iOTResponse) {
        if (IOTUtils.Q(iOTResponse)) {
            Object data = iOTResponse.getData();
            if (data instanceof RetrieveAppSettingResponse) {
                ((RetrieveAppSettingResponse) data).getAppSetting().setAccountId(0L);
            }
        }
    }

    private final void d1(AppSetting appSetting) {
        CoroutinesCache coroutinesCacheY0 = Y0();
        String key = appSetting.getKey();
        j.g(key, "appSetting.key");
        coroutinesCacheY0.d(key, appSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e1(IOTResponse<?> iOTResponse) {
        if (IOTUtils.Q(iOTResponse)) {
            Object data = iOTResponse.getData();
            if (data instanceof CreateAppSettingResponse) {
                AppSetting appSetting = ((CreateAppSettingResponse) data).getAppSetting();
                j.g(appSetting, "response.appSetting");
                d1(appSetting);
            } else if (data instanceof UpdateAppSettingResponse) {
                AppSetting appSetting2 = ((UpdateAppSettingResponse) data).getAppSetting();
                j.g(appSetting2, "response.appSetting");
                d1(appSetting2);
            } else if (data instanceof ListAppSettingsResponse) {
                this.cacheStorage.b();
                for (AppSetting setting : ((ListAppSettingsResponse) data).getListing()) {
                    j.g(setting, "setting");
                    d1(setting);
                }
            }
        }
    }

    @Override // com.tplink.hellotp.data.appsetting.a
    public void D() {
        this.cacheStorage.b();
    }

    @Override // com.tplink.hellotp.data.appsetting.a
    public p000do.b<IOTResponse<?>> F(AppSetting appSetting) {
        j.h(appSetting, "appSetting");
        return io.b.b(L0(), null, null, new AppSettingRepositoryImpl$create$1(appSetting, this, null), 3, null);
    }

    @Override // com.tplink.hellotp.data.appsetting.a
    public p000do.b<IOTResponse<?>> T(String key, CachePolicy.Type cachePolicyType) {
        j.h(key, "key");
        j.h(cachePolicyType, "cachePolicyType");
        return X0(key, cachePolicyType.toPolicy());
    }

    public p000do.b<IOTResponse<?>> X0(String key, CachePolicy cachePolicy) {
        j.h(key, "key");
        j.h(cachePolicy, "cachePolicy");
        return io.b.b(L0(), null, null, new AnonymousClass1(key, this, cachePolicy, null), 3, null);
    }

    @Override // com.tplink.hellotp.data.appsetting.a
    public p000do.b<IOTResponse<?>> get(String key) {
        j.h(key, "key");
        return T(key, CachePolicy.Type.NETWORK_ONLY);
    }

    @Override // com.tplink.hellotp.data.appsetting.a
    public p000do.b<IOTResponse<?>> y0(AppSetting appSetting) {
        j.h(appSetting, "appSetting");
        return io.b.b(L0(), null, null, new AppSettingRepositoryImpl$update$1(appSetting, this, null), 3, null);
    }
}
