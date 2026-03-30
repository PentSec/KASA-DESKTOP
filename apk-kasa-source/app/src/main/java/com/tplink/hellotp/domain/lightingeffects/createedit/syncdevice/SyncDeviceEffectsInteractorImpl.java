package com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice;

import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.c;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: SyncDeviceEffectsInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u0019\u0012\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0011J3\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/SyncDeviceEffectsInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "T0", "deviceContext", "", "targetId", "Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;", "effect", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/lightingeffects/impl/SyncLightingEffectResponse;", "W0", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/String;Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "V0", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/lightingeffects/impl/GetLightingEffectUsageResponse;", "U0", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "checkUsage", "Lvd0/c;", "w", "(Ljava/lang/String;Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/model/AppManager;", "n", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/model/AppManager;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SyncDeviceEffectsInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: compiled from: SyncDeviceEffectsInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/SyncDeviceEffectsInteractorImpl$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: SyncDeviceEffectsInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/SyncDeviceEffectsInteractorImpl$b", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncDeviceEffectsInteractorImpl(zd0.a appConfig, AppManager appManager) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(appConfig, "appConfig");
        j.h(appManager, "appManager");
        this.appConfig = appConfig;
        this.appManager = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DeviceContext> T0() {
        List<DeviceContext> savedDevices = this.appManager.getSavedDevices();
        ArrayList arrayList = new ArrayList();
        for (DeviceContext userDevices : savedDevices) {
            j.g(userDevices, "userDevices");
            DeviceContext deviceContext = userDevices;
            if (td0.b.X(deviceContext)) {
                arrayList.add(deviceContext);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object U0(com.tplinkra.iot.devices.DeviceContext r6, java.lang.String r7, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse>> r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$getLightingEffectUsage$1
            if (r0 == 0) goto L13
            r0 = r8
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$getLightingEffectUsage$1 r0 = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$getLightingEffectUsage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$getLightingEffectUsage$1 r0 = new com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$getLightingEffectUsage$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.L$0
            com.tplinkra.iot.IOTRequest r6 = (com.tplinkra.iot.IOTRequest) r6
            pf0.g.b(r8)     // Catch: java.lang.Exception -> L2d
            goto L8e
        L2d:
            r7 = move-exception
            goto L96
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            pf0.g.b(r8)
            com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageRequest r8 = new com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageRequest
            r8.<init>()
            r8.setId(r7)
            zd0.a r7 = r5.appConfig
            com.tplinkra.iot.IOTContext r7 = td0.c.i(r7, r6)
            com.tplinkra.iot.IOTRequest$RequestBuilder r2 = com.tplinkra.iot.IOTRequest.builder()
            com.tplinkra.iot.IOTRequest$RequestBuilder r8 = r2.request(r8)
            com.tplinkra.iot.IOTRequest$RequestBuilder r8 = r8.iotContext(r7)
            com.tplinkra.iot.IOTRequest r8 = r8.build()
            com.tplink.hellotp.util.b$b r2 = new com.tplink.hellotp.util.b$b     // Catch: java.lang.Exception -> L94
            r2.<init>()     // Catch: java.lang.Exception -> L94
            com.tplink.hellotp.util.b$b r6 = r2.g(r6)     // Catch: java.lang.Exception -> L94
            com.tplinkra.iot.UserContext r7 = r7.getUserContext()     // Catch: java.lang.Exception -> L94
            com.tplink.hellotp.util.b$b r6 = r6.j(r7)     // Catch: java.lang.Exception -> L94
            r7 = 0
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.a.a(r7)     // Catch: java.lang.Exception -> L94
            com.tplink.hellotp.util.b$b r6 = r6.i(r7)     // Catch: java.lang.Exception -> L94
            com.tplink.hellotp.util.b r6 = r6.f()     // Catch: java.lang.Exception -> L94
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$a r7 = new com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$a     // Catch: java.lang.Exception -> L94
            r7.<init>(r6)     // Catch: java.lang.Exception -> L94
            java.lang.String r6 = "iotRequest"
            kotlin.jvm.internal.j.g(r8, r6)     // Catch: java.lang.Exception -> L94
            r0.L$0 = r8     // Catch: java.lang.Exception -> L94
            r0.label = r3     // Catch: java.lang.Exception -> L94
            java.lang.Object r6 = r5.p(r8, r7, r0)     // Catch: java.lang.Exception -> L94
            if (r6 != r1) goto L8b
            return r1
        L8b:
            r4 = r8
            r8 = r6
            r6 = r4
        L8e:
            com.tplinkra.iot.IOTResponse r8 = (com.tplinkra.iot.IOTResponse) r8     // Catch: java.lang.Exception -> L2d
            r8.setRequest(r6)     // Catch: java.lang.Exception -> L2d
            return r8
        L94:
            r7 = move-exception
            r6 = r8
        L96:
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a$a r8 = com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a.INSTANCE
            java.lang.String r8 = r8.a()
            java.lang.String r0 = android.util.Log.getStackTraceString(r7)
            com.tplink.hellotp.util.r.b(r8, r0)
            com.tplinkra.iot.IOTResponse r7 = com.tplinkra.iot.util.IOTUtils.I(r6, r7)
            r7.setRequest(r6)
            java.lang.String r6 = "iotResponse"
            kotlin.jvm.internal.j.g(r7, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl.U0(com.tplinkra.iot.devices.DeviceContext, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object V0(com.tplinkra.iot.devices.DeviceContext r6, java.lang.String r7, kotlin.coroutines.c<? super java.lang.Boolean> r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$isUsed$1
            if (r0 == 0) goto L13
            r0 = r8
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$isUsed$1 r0 = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$isUsed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$isUsed$1 r0 = new com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$isUsed$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            pf0.g.b(r8)     // Catch: java.lang.Exception -> L2a
            goto L40
        L2a:
            r6 = move-exception
            goto L5a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            pf0.g.b(r8)
            r0.label = r4     // Catch: java.lang.Exception -> L2a
            java.lang.Object r8 = r5.U0(r6, r7, r0)     // Catch: java.lang.Exception -> L2a
            if (r8 != r1) goto L40
            return r1
        L40:
            com.tplinkra.iot.IOTResponse r8 = (com.tplinkra.iot.IOTResponse) r8     // Catch: java.lang.Exception -> L2a
            td0.c.b(r8)     // Catch: java.lang.Exception -> L2a
            java.lang.Object r6 = r8.getData()     // Catch: java.lang.Exception -> L2a
            com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse r6 = (com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse) r6     // Catch: java.lang.Exception -> L2a
            java.lang.Integer r6 = r6.getUsed()     // Catch: java.lang.Exception -> L2a
            if (r6 != 0) goto L52
            goto L67
        L52:
            int r6 = r6.intValue()     // Catch: java.lang.Exception -> L2a
            if (r6 != r4) goto L67
            r3 = r4
            goto L67
        L5a:
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b$a r7 = com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b.INSTANCE
            java.lang.String r7 = r7.a()
            java.lang.String r6 = com.tplink.hellotp.util.r.d(r6)
            com.tplink.hellotp.util.r.g(r7, r6)
        L67:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.a.a(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl.V0(com.tplinkra.iot.devices.DeviceContext, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object W0(com.tplinkra.iot.devices.DeviceContext r5, java.lang.String r6, com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect r7, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<com.tplinkra.iot.devices.lightingeffects.impl.SyncLightingEffectResponse>> r8) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$syncEffect$1
            if (r0 == 0) goto L13
            r0 = r8
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$syncEffect$1 r0 = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$syncEffect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$syncEffect$1 r0 = new com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$syncEffect$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$0
            com.tplinkra.iot.IOTRequest r5 = (com.tplinkra.iot.IOTRequest) r5
            pf0.g.b(r8)     // Catch: java.lang.Exception -> L2d
            goto L8f
        L2d:
            r6 = move-exception
            goto L97
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            pf0.g.b(r8)
            com.tplinkra.iot.devices.lightingeffects.impl.SyncLightingEffectRequest r8 = new com.tplinkra.iot.devices.lightingeffects.impl.SyncLightingEffectRequest
            r8.<init>()
            r8.setTargetEffectId(r6)
            r8.setLightingEffect(r7)
            zd0.a r6 = r4.appConfig
            com.tplinkra.iot.IOTContext r6 = td0.c.i(r6, r5)
            com.tplinkra.iot.IOTRequest$RequestBuilder r7 = com.tplinkra.iot.IOTRequest.builder()
            com.tplinkra.iot.IOTRequest$RequestBuilder r7 = r7.request(r8)
            com.tplinkra.iot.IOTRequest$RequestBuilder r7 = r7.iotContext(r6)
            com.tplinkra.iot.IOTRequest r7 = r7.build()
            com.tplink.hellotp.util.b$b r8 = new com.tplink.hellotp.util.b$b     // Catch: java.lang.Exception -> L95
            r8.<init>()     // Catch: java.lang.Exception -> L95
            com.tplink.hellotp.util.b$b r5 = r8.g(r5)     // Catch: java.lang.Exception -> L95
            com.tplinkra.iot.UserContext r6 = r6.getUserContext()     // Catch: java.lang.Exception -> L95
            com.tplink.hellotp.util.b$b r5 = r5.j(r6)     // Catch: java.lang.Exception -> L95
            r6 = 0
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.a.a(r6)     // Catch: java.lang.Exception -> L95
            com.tplink.hellotp.util.b$b r5 = r5.i(r6)     // Catch: java.lang.Exception -> L95
            com.tplink.hellotp.util.b r5 = r5.f()     // Catch: java.lang.Exception -> L95
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$b r6 = new com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl$b     // Catch: java.lang.Exception -> L95
            r6.<init>(r5)     // Catch: java.lang.Exception -> L95
            java.lang.String r5 = "iotRequest"
            kotlin.jvm.internal.j.g(r7, r5)     // Catch: java.lang.Exception -> L95
            r0.L$0 = r7     // Catch: java.lang.Exception -> L95
            r0.label = r3     // Catch: java.lang.Exception -> L95
            java.lang.Object r8 = r4.p(r7, r6, r0)     // Catch: java.lang.Exception -> L95
            if (r8 != r1) goto L8e
            return r1
        L8e:
            r5 = r7
        L8f:
            com.tplinkra.iot.IOTResponse r8 = (com.tplinkra.iot.IOTResponse) r8     // Catch: java.lang.Exception -> L2d
            r8.setRequest(r5)     // Catch: java.lang.Exception -> L2d
            return r8
        L95:
            r6 = move-exception
            r5 = r7
        L97:
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b$a r7 = com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b.INSTANCE
            java.lang.String r7 = r7.a()
            java.lang.String r8 = android.util.Log.getStackTraceString(r6)
            com.tplink.hellotp.util.r.b(r7, r8)
            com.tplinkra.iot.IOTResponse r6 = com.tplinkra.iot.util.IOTUtils.I(r5, r6)
            r6.setRequest(r5)
            java.lang.String r5 = "iotResponse"
            kotlin.jvm.internal.j.g(r6, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.SyncDeviceEffectsInteractorImpl.W0(com.tplinkra.iot.devices.DeviceContext, java.lang.String, com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b
    public Object w(String str, AbstractLightingEffect abstractLightingEffect, boolean z11, kotlin.coroutines.c<? super IOTResponse<vd0.c>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SyncDeviceEffectsInteractorImpl$execute$2(abstractLightingEffect, this, z11, str, null), cVar);
    }
}
