package com.tplink.iot.view.ipcamera.preview.mode;

import android.util.Log;
import com.tplink.iot.view.ipcamera.preview.mode.kasa.KasaDeviceHomeAwayModeManager;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.HomeAwayModeRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtpmediaother.database.model.e;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: HomeAwayModeManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010!J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002JT\u0010\u0015\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000e2\"\u0010\u0013\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\u0011j\b\u0012\u0004\u0012\u00020\u0005`\u0012\u0012\u0004\u0012\u00020\t0\u000eR\u0017\u0010\u001a\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/mode/HomeAwayModeManager;", "", "Lcom/tplink/libtpmediaother/database/model/e$e;", "Ln20/e;", "l", "", "deviceIdMD5", "", "notificationEnable", "Lpf0/j;", "n", "", "deviceIdMD5List", "inHomeModel", "Lkotlin/Function1;", "", "progressCallback", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "connectionErrorCallback", "Lio/reactivex/disposables/a;", "o", "b", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "tag", "c", "Lio/reactivex/disposables/a;", "getCompositeDisposable", "()Lio/reactivex/disposables/a;", "compositeDisposable", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HomeAwayModeManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HomeAwayModeManager f52942a = new HomeAwayModeManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final String tag;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final io.reactivex.disposables.a compositeDisposable;

    static {
        String simpleName = HomeAwayModeManager.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "HomeAwayModeManager::class.java.simpleName");
        tag = simpleName;
        compositeDisposable = new io.reactivex.disposables.a();
    }

    private HomeAwayModeManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n20.e l(e.C0418e c0418e) {
        return new n20.e(c0418e.e(), c0418e.f(), c0418e.d(), c0418e.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(HashSet sendingSet, String deviceIdMD5, yf0.l connectionErrorCallback, HashSet connectionErrorSet) {
        kotlin.jvm.internal.j.h(sendingSet, "$sendingSet");
        kotlin.jvm.internal.j.h(deviceIdMD5, "$deviceIdMD5");
        kotlin.jvm.internal.j.h(connectionErrorCallback, "$connectionErrorCallback");
        kotlin.jvm.internal.j.h(connectionErrorSet, "$connectionErrorSet");
        sendingSet.remove(deviceIdMD5);
        if (sendingSet.isEmpty()) {
            connectionErrorCallback.invoke(connectionErrorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(final String deviceIdMD5, final HashSet sendingSet, final yf0.l connectionErrorCallback, final HashSet connectionErrorSet, final HashSet sentSet, final yf0.l progressCallback, com.tplink.libtpmediaother.database.model.e eVar) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "$deviceIdMD5");
        kotlin.jvm.internal.j.h(sendingSet, "$sendingSet");
        kotlin.jvm.internal.j.h(connectionErrorCallback, "$connectionErrorCallback");
        kotlin.jvm.internal.j.h(connectionErrorSet, "$connectionErrorSet");
        kotlin.jvm.internal.j.h(sentSet, "$sentSet");
        kotlin.jvm.internal.j.h(progressCallback, "$progressCallback");
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(deviceIdMD5).getCameraDevice();
        HomeAwayModeRepository homeAwayModeRepository = (HomeAwayModeRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, HomeAwayModeRepository.class);
        final CommonCameraRepository commonCameraRepository = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CommonCameraRepository.class);
        Boolean bool = Boolean.FALSE;
        final h80.a aVar = new h80.a(bool);
        ze0.q<Boolean> qVarT0 = com.tplink.iot.Utils.iot.m.h(deviceIdMD5, null).t0(bool);
        final yf0.l<Boolean, ze0.t<? extends CameraComponent>> lVar = new yf0.l<Boolean, ze0.t<? extends CameraComponent>>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.HomeAwayModeManager$sendCommand$4$detectDisposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Boolean] */
            @Override // yf0.l
            public final ze0.t<? extends CameraComponent> invoke(Boolean t11) {
                kotlin.jvm.internal.j.h(t11, "t");
                aVar.f77100a = Boolean.valueOf(kotlin.jvm.internal.j.c(t11, Boolean.TRUE));
                return commonCameraRepository.V1();
            }
        };
        ze0.q<R> qVarP = qVarT0.P(new df0.l() { // from class: com.tplink.iot.view.ipcamera.preview.mode.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return HomeAwayModeManager.t(lVar, obj);
            }
        });
        final HomeAwayModeManager$sendCommand$4$detectDisposable$2 homeAwayModeManager$sendCommand$4$detectDisposable$2 = new HomeAwayModeManager$sendCommand$4$detectDisposable$2(aVar, deviceIdMD5, eVar, homeAwayModeRepository, cameraDevice);
        ze0.q qVarA = qVarP.P(new df0.l() { // from class: com.tplink.iot.view.ipcamera.preview.mode.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return HomeAwayModeManager.u(homeAwayModeManager$sendCommand$4$detectDisposable$2, obj);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).d1(30L, TimeUnit.SECONDS, ze0.q.h0(bool)).A(new df0.a() { // from class: com.tplink.iot.view.ipcamera.preview.mode.h
            @Override // df0.a
            public final void run() {
                HomeAwayModeManager.v(sendingSet, deviceIdMD5, connectionErrorCallback, connectionErrorSet);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.HomeAwayModeManager$sendCommand$4$detectDisposable$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool2) {
                invoke2(bool2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue()) {
                    connectionErrorSet.add(deviceIdMD5);
                } else {
                    sentSet.add(deviceIdMD5);
                    progressCallback.invoke(Integer.valueOf(sentSet.size()));
                }
            }
        };
        df0.g gVar = new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.mode.i
            @Override // df0.g
            public final void accept(Object obj) {
                HomeAwayModeManager.w(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.HomeAwayModeManager$sendCommand$4$detectDisposable$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.f(HomeAwayModeManager.f52942a.m(), Log.getStackTraceString(th2));
                connectionErrorSet.add(deviceIdMD5);
            }
        };
        compositeDisposable.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.mode.j
            @Override // df0.g
            public final void accept(Object obj) {
                HomeAwayModeManager.x(lVar3, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t t(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t u(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(HashSet sendingSet, String deviceIdMD5, yf0.l connectionErrorCallback, HashSet connectionErrorSet) {
        kotlin.jvm.internal.j.h(sendingSet, "$sendingSet");
        kotlin.jvm.internal.j.h(deviceIdMD5, "$deviceIdMD5");
        kotlin.jvm.internal.j.h(connectionErrorCallback, "$connectionErrorCallback");
        kotlin.jvm.internal.j.h(connectionErrorSet, "$connectionErrorSet");
        sendingSet.remove(deviceIdMD5);
        if (sendingSet.isEmpty()) {
            connectionErrorCallback.invoke(connectionErrorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final String m() {
        return tag;
    }

    public final io.reactivex.disposables.a o(List<String> deviceIdMD5List, boolean z11, final yf0.l<? super Integer, pf0.j> progressCallback, final yf0.l<? super HashSet<String>, pf0.j> connectionErrorCallback) {
        kotlin.jvm.internal.j.h(deviceIdMD5List, "deviceIdMD5List");
        kotlin.jvm.internal.j.h(progressCallback, "progressCallback");
        kotlin.jvm.internal.j.h(connectionErrorCallback, "connectionErrorCallback");
        final HashSet hashSet = new HashSet();
        hashSet.addAll(deviceIdMD5List);
        final HashSet hashSet2 = new HashSet();
        final HashSet hashSet3 = new HashSet();
        compositeDisposable.e();
        if (deviceIdMD5List.isEmpty()) {
            connectionErrorCallback.invoke(hashSet3);
        }
        for (final String str : deviceIdMD5List) {
            if (com.tplink.iot.Utils.iot.x.a(str)) {
                io.reactivex.disposables.a aVar = compositeDisposable;
                ze0.q<Boolean> qVarA = KasaDeviceHomeAwayModeManager.f52991a.n(str, z11).R0(jf0.a.c()).o0(bf0.a.a()).d1(30L, TimeUnit.SECONDS, ze0.q.h0(Boolean.FALSE)).A(new df0.a() { // from class: com.tplink.iot.view.ipcamera.preview.mode.b
                    @Override // df0.a
                    public final void run() {
                        HomeAwayModeManager.p(hashSet, str, connectionErrorCallback, hashSet3);
                    }
                });
                final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.HomeAwayModeManager$sendCommand$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                        invoke2(bool);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Boolean it) {
                        kotlin.jvm.internal.j.g(it, "it");
                        if (!it.booleanValue()) {
                            hashSet3.add(str);
                        } else {
                            hashSet2.add(str);
                            progressCallback.invoke(Integer.valueOf(hashSet2.size()));
                        }
                    }
                };
                df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.mode.c
                    @Override // df0.g
                    public final void accept(Object obj) {
                        HomeAwayModeManager.q(lVar, obj);
                    }
                };
                final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.mode.HomeAwayModeManager$sendCommand$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                        invoke2(th2);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable th2) {
                        qb0.a.f(HomeAwayModeManager.f52942a.m(), Log.getStackTraceString(th2));
                        hashSet3.add(str);
                    }
                };
                aVar.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.mode.d
                    @Override // df0.g
                    public final void accept(Object obj) {
                        HomeAwayModeManager.r(lVar2, obj);
                    }
                }));
            } else {
                z70.o.s(str, z11, new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.mode.e
                    @Override // h80.b
                    public final void a(Object obj) {
                        HomeAwayModeManager.s(str, hashSet, connectionErrorCallback, hashSet3, hashSet2, progressCallback, (com.tplink.libtpmediaother.database.model.e) obj);
                    }
                });
            }
        }
        return compositeDisposable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(String str, boolean z11) {
    }
}
