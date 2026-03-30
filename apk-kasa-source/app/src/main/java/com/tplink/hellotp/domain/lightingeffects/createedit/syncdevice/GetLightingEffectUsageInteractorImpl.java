package com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice;

import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.c;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: GetLightingEffectUsageInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/GetLightingEffectUsageInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "R0", "deviceContext", "", "targetId", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/lightingeffects/impl/GetLightingEffectUsageResponse;", "S0", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lvd0/c;", "L", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "effectId", "", "e0", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/model/AppManager;", "n", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/model/AppManager;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GetLightingEffectUsageInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: compiled from: GetLightingEffectUsageInteractor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/GetLightingEffectUsageInteractorImpl$a", "Lcom/tplink/hellotp/util/c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetLightingEffectUsageInteractorImpl(zd0.a appConfig, AppManager appManager) {
        super(null, 1, 0 == true ? 1 : 0);
        j.h(appConfig, "appConfig");
        j.h(appManager, "appManager");
        this.appConfig = appConfig;
        this.appManager = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DeviceContext> R0() {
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
    public final java.lang.Object S0(com.tplinkra.iot.devices.DeviceContext r6, java.lang.String r7, kotlin.coroutines.c<? super com.tplinkra.iot.IOTResponse<com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse>> r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$getLightingEffectUsage$1
            if (r0 == 0) goto L13
            r0 = r8
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$getLightingEffectUsage$1 r0 = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$getLightingEffectUsage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$getLightingEffectUsage$1 r0 = new com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$getLightingEffectUsage$1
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
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$a r7 = new com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$a     // Catch: java.lang.Exception -> L94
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl.S0(com.tplinkra.iot.devices.DeviceContext, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a
    public Object L(String str, kotlin.coroutines.c<? super IOTResponse<vd0.c>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new GetLightingEffectUsageInteractorImpl$execute$2(this, str, null), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0076 -> B:25:0x0079). Please report as a decompilation issue!!! */
    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e0(java.lang.String r8, kotlin.coroutines.c<? super java.lang.Boolean> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$findIfEffectUsedByNoColorPaintingDevice$1
            if (r0 == 0) goto L13
            r0 = r9
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$findIfEffectUsedByNoColorPaintingDevice$1 r0 = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$findIfEffectUsedByNoColorPaintingDevice$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$findIfEffectUsedByNoColorPaintingDevice$1 r0 = new com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl$findIfEffectUsedByNoColorPaintingDevice$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r8 = r0.L$2
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.L$0
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl r4 = (com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl) r4
            pf0.g.b(r9)
            goto L79
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            pf0.g.b(r9)
            java.util.List r9 = r7.R0()
            java.util.Iterator r9 = r9.iterator()
            r4 = r7
            r6 = r9
            r9 = r8
            r8 = r6
        L4c:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L9b
            java.lang.Object r2 = r8.next()
            com.tplinkra.iot.devices.DeviceContext r2 = (com.tplinkra.iot.devices.DeviceContext) r2
            java.lang.String r5 = "traits.devices.LightStripLightingEffects"
            boolean r5 = td0.b.m(r2, r5)
            if (r5 == 0) goto L67
            boolean r5 = td0.b.O(r2)
            if (r5 == 0) goto L4c
        L67:
            r0.L$0 = r4
            r0.L$1 = r9
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r2 = r4.S0(r2, r9, r0)
            if (r2 != r1) goto L76
            return r1
        L76:
            r6 = r2
            r2 = r9
            r9 = r6
        L79:
            com.tplinkra.iot.IOTResponse r9 = (com.tplinkra.iot.IOTResponse) r9
            boolean r5 = com.tplinkra.iot.util.IOTUtils.Q(r9)
            if (r5 == 0) goto L99
            java.lang.Object r9 = r9.getData()
            com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse r9 = (com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse) r9
            java.lang.Integer r9 = r9.getUsed()
            if (r9 != 0) goto L8e
            goto L99
        L8e:
            int r9 = r9.intValue()
            if (r9 != r3) goto L99
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.a.a(r3)
            return r8
        L99:
            r9 = r2
            goto L4c
        L9b:
            r8 = 0
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.a.a(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.GetLightingEffectUsageInteractorImpl.e0(java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }
}
