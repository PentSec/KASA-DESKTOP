package com.tplink.hellotp.features.device.detail.light.preset;

import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeletePresetRequest;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: LightPresetSelectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001AB?\u0012\u0006\u0010#\u001a\u00020\u001e\u0012\u0006\u0010)\u001a\u00020$\u0012\u0006\u0010-\u001a\u00020*\u0012\u0006\u00101\u001a\u00020.\u0012\u0006\u00105\u001a\u000202\u0012\u0006\u00109\u001a\u000206\u0012\u0006\u0010=\u001a\u00020:¢\u0006\u0004\b>\u0010?J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u0011\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fH\u0002J1\u0010\u0014\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u0017\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J,\u0010\u001d\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016R\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006B"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/device/detail/light/preset/c;", "Lcom/tplink/hellotp/features/device/detail/light/preset/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "fromStorage", "Lpf0/j;", "M8", "(Lcom/tplinkra/iot/devices/DeviceContext;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "L8", "(Lcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/common/LightState;", "newPresetLightState", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "O8", "", FirebaseAnalytics.Param.INDEX, "N8", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;Lcom/tplinkra/iot/IOTResponse;)V", "l", "B", "y", "lightState", "", "context", "needResponse", "g8", "Lzd0/a;", "c", "Lzd0/a;", "getAppConfig", "()Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/model/AppManager;", "d", "Lcom/tplink/hellotp/model/AppManager;", "K8", "()Lcom/tplink/hellotp/model/AppManager;", "appManager", "Lcom/tplink/hellotp/domain/device/light/preset/b;", "e", "Lcom/tplink/hellotp/domain/device/light/preset/b;", "getLightPresetsInteractor", "Lcom/tplink/hellotp/domain/device/light/preset/a;", "f", "Lcom/tplink/hellotp/domain/device/light/preset/a;", "applyLightPresetInteractor", "Lcom/tplink/hellotp/domain/device/light/preset/c;", "g", "Lcom/tplink/hellotp/domain/device/light/preset/c;", "saveLightPresetInteractor", "Lcom/tplink/hellotp/domain/device/light/b;", "i", "Lcom/tplink/hellotp/domain/device/light/b;", "getLightStateInteractor", "Lbd/c;", "k", "Lbd/c;", "viewModelFactory", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/model/AppManager;Lcom/tplink/hellotp/domain/device/light/preset/b;Lcom/tplink/hellotp/domain/device/light/preset/a;Lcom/tplink/hellotp/domain/device/light/preset/c;Lcom/tplink/hellotp/domain/device/light/b;Lbd/c;)V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightPresetSelectionPresenter extends com.tplink.hellotp.ui.mvp.e<c> implements com.tplink.hellotp.features.device.detail.light.preset.b<c> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f14310p = LightPresetSelectionPresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.preset.b getLightPresetsInteractor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.preset.a applyLightPresetInteractor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.preset.c saveLightPresetInteractor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.b getLightStateInteractor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final bd.c viewModelFactory;

    /* JADX INFO: compiled from: LightPresetSelectionPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionPresenter$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14318d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f14319e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ LightPresetSelectionPresenter f14320f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, int i11, LightPresetSelectionPresenter lightPresetSelectionPresenter) {
            super(bVar);
            this.f14318d = deviceContext;
            this.f14319e = i11;
            this.f14320f = lightPresetSelectionPresenter;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            ae.f.b(this.f14318d, this.f14319e);
            this.f14320f.getAppManager().i0(this.f14318d);
            c cVar = (c) this.f14320f.B8();
            if (cVar != null) {
                cVar.ha(this.f14319e, null);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.b(LightPresetSelectionPresenter.f14310p, Log.getStackTraceString(iotResponse.getException()));
            c cVar = (c) this.f14320f.B8();
            if (cVar != null) {
                cVar.n(iotResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            r.b(LightPresetSelectionPresenter.f14310p, "onFailed change presetStates");
            c cVar = (c) this.f14320f.B8();
            if (cVar != null) {
                cVar.n(iotResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
            this.f14320f.N8(this.f14318d, Integer.valueOf(this.f14319e), iOTResponse);
            c cVar = (c) this.f14320f.B8();
            if (cVar != null) {
                cVar.o0(false, this.f14319e);
            }
        }
    }

    public LightPresetSelectionPresenter(zd0.a appConfig, AppManager appManager, com.tplink.hellotp.domain.device.light.preset.b getLightPresetsInteractor, com.tplink.hellotp.domain.device.light.preset.a applyLightPresetInteractor, com.tplink.hellotp.domain.device.light.preset.c saveLightPresetInteractor, com.tplink.hellotp.domain.device.light.b getLightStateInteractor, bd.c viewModelFactory) {
        j.h(appConfig, "appConfig");
        j.h(appManager, "appManager");
        j.h(getLightPresetsInteractor, "getLightPresetsInteractor");
        j.h(applyLightPresetInteractor, "applyLightPresetInteractor");
        j.h(saveLightPresetInteractor, "saveLightPresetInteractor");
        j.h(getLightStateInteractor, "getLightStateInteractor");
        j.h(viewModelFactory, "viewModelFactory");
        this.appConfig = appConfig;
        this.appManager = appManager;
        this.getLightPresetsInteractor = getLightPresetsInteractor;
        this.applyLightPresetInteractor = applyLightPresetInteractor;
        this.saveLightPresetInteractor = saveLightPresetInteractor;
        this.getLightStateInteractor = getLightStateInteractor;
        this.viewModelFactory = viewModelFactory;
        getLightPresetsInteractor.c(this);
        applyLightPresetInteractor.c(this);
        saveLightPresetInteractor.c(this);
        getLightStateInteractor.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object L8(com.tplinkra.iot.devices.DeviceContext r7, kotlin.coroutines.c<? super java.lang.Boolean> r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$isDevicePoweredOn$1
            if (r0 == 0) goto L13
            r0 = r8
            com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$isDevicePoweredOn$1 r0 = (com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$isDevicePoweredOn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$isDevicePoweredOn$1 r0 = new com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$isDevicePoweredOn$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L35
            if (r2 != r3) goto L2d
            pf0.g.b(r8)
            goto L68
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$1
            com.tplinkra.iot.devices.DeviceContext r7 = (com.tplinkra.iot.devices.DeviceContext) r7
            java.lang.Object r2 = r0.L$0
            com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter r2 = (com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter) r2
            pf0.g.b(r8)
            goto L54
        L41:
            pf0.g.b(r8)
            com.tplink.hellotp.domain.device.light.b r8 = r6.getLightStateInteractor
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r8 = r8.e(r7, r4, r0)
            if (r8 != r1) goto L53
            return r1
        L53:
            r2 = r6
        L54:
            com.tplinkra.iot.devices.common.LightState r8 = (com.tplinkra.iot.devices.common.LightState) r8
            if (r8 != 0) goto L6a
            com.tplink.hellotp.domain.device.light.b r8 = r2.getLightStateInteractor
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r8 = r8.e(r7, r5, r0)
            if (r8 != r1) goto L68
            return r1
        L68:
            com.tplinkra.iot.devices.common.LightState r8 = (com.tplinkra.iot.devices.common.LightState) r8
        L6a:
            if (r8 == 0) goto L7a
            java.lang.Integer r7 = r8.getRelayState()
            if (r7 != 0) goto L73
            goto L7a
        L73:
            int r7 = r7.intValue()
            if (r7 != r5) goto L7a
            r4 = r5
        L7a:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.a.a(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter.L8(com.tplinkra.iot.devices.DeviceContext, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object M8(com.tplinkra.iot.devices.DeviceContext r5, boolean r6, kotlin.coroutines.c<? super pf0.j> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$loadPresetsInternal$1
            if (r0 == 0) goto L13
            r0 = r7
            com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$loadPresetsInternal$1 r0 = (com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$loadPresetsInternal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$loadPresetsInternal$1 r0 = new com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter$loadPresetsInternal$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            com.tplinkra.iot.devices.DeviceContext r5 = (com.tplinkra.iot.devices.DeviceContext) r5
            java.lang.Object r6 = r0.L$0
            com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter r6 = (com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter) r6
            pf0.g.b(r7)
            goto L4c
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            pf0.g.b(r7)
            com.tplink.hellotp.domain.device.light.preset.b r7 = r4.getLightPresetsInteractor
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = r7.e(r5, r6, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            r6 = r4
        L4c:
            java.util.List r7 = (java.util.List) r7
            bd.c r0 = r6.viewModelFactory
            java.util.List r5 = r0.c(r5, r7)
            com.tplink.hellotp.ui.mvp.c r6 = r6.B8()
            com.tplink.hellotp.features.device.detail.light.preset.c r6 = (com.tplink.hellotp.features.device.detail.light.preset.c) r6
            if (r6 == 0) goto L5f
            r6.u6(r5)
        L5f:
            pf0.j r5 = pf0.j.f86523a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter.M8(com.tplinkra.iot.devices.DeviceContext, boolean, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N8(DeviceContext deviceContext, Integer index, IOTResponse<?> iotResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, "deletePreset").c("error_code", AnalyticsUtil.e(iotResponse)).d("value", index).g(AnalyticsUtil.a(deviceContext)).h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O8(DeviceContext deviceContext, LightState lightState, IOTResponse<?> iOTResponse) {
        LightingEffectStateMeta lightingEffectState;
        String type = null;
        Integer index = lightState != null ? lightState.getIndex() : null;
        String str = lightState != null && ae.d.e(lightState) ? "lighting_effect" : "light_state";
        if ((lightState != null && ae.d.e(lightState)) && (lightingEffectState = lightState.getLightingEffectState()) != null) {
            type = lightingEffectState.getType();
        }
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, "setPreferredState").c("error_code", AnalyticsUtil.e(iOTResponse)).d("value", index).e("value_2", str).e("value_3", type).g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.b
    public void B(DeviceContext deviceContext, LightState lightState) {
        if (deviceContext != null && lightState != null) {
            l.d(this, null, null, new LightPresetSelectionPresenter$setPresetLightState$1(this, deviceContext, lightState, null), 3, null);
            return;
        }
        c cVar = (c) B8();
        if (cVar != null) {
            Integer index = lightState != null ? lightState.getIndex() : null;
            cVar.o0(false, index == null ? 0 : index.intValue());
        }
    }

    /* JADX INFO: renamed from: K8, reason: from getter */
    public final AppManager getAppManager() {
        return this.appManager;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.b
    public void g8(DeviceContext deviceContext, LightState lightState, String str, boolean z11) {
        j.h(lightState, "lightState");
        if (deviceContext != null) {
            l.d(this, null, null, new LightPresetSelectionPresenter$applyPreset$1$1(this, deviceContext, lightState, str, null), 3, null);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.b
    public void l(DeviceContext deviceContext) {
        if (deviceContext != null) {
            l.d(this, null, null, new LightPresetSelectionPresenter$loadPresets$1$1(this, deviceContext, null), 3, null);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.b
    public void y(DeviceContext deviceContext, int i11) {
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        DeletePresetRequest deletePresetRequest = new DeletePresetRequest();
        deletePresetRequest.setIndex(Integer.valueOf(i11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(deletePresetRequest).iotContext(iOTContextI).build();
        try {
            DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new b(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext, i11, this));
        } catch (Exception e11) {
            r.b(f14310p, Log.getStackTraceString(e11));
        }
    }
}
