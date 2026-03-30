package com.tplink.hellotp.features.lightingeffects.createedit.base;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.base.b;
import com.tplink.hellotp.features.lightingeffects.createedit.base.e;
import com.tplinkra.common.color.HSB;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.random.Random;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CreateEditCustomEffectCommonPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 .*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001/B'\u0012\u0006\u0010\u001f\u001a\u00020\u001c\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010'\u001a\u00020$\u0012\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b,\u0010-J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\tH\u0016J\"\u0010\u0012\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\tH\u0016J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J*\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\tH\u0016J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u001b\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0084@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u0004\n\u0002\b\u0019¨\u00060"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/CreateEditCustomEffectCommonPresenter;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "effectId", "", "G8", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "H8", "editMode", "Lpf0/j;", "a5", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "q0", "L0", "S6", "", "numColors", "P0", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "effect", "I8", "(Lcom/tplinkra/lightingeffects/model/CustomizedEffect;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "d", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "e", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "lightingEffectUsageInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "f", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "syncDeviceEffectsInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;)V", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class CreateEditCustomEffectCommonPresenter<V extends b> extends com.tplink.hellotp.ui.mvp.e<V> implements a<V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f17993i;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor;

    static {
        String simpleName = CreateEditCustomEffectCommonPresenter.class.getSimpleName();
        j.g(simpleName, "CreateEditCustomEffectCo…er::class.java.simpleName");
        f17993i = simpleName;
    }

    public CreateEditCustomEffectCommonPresenter(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor) {
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(lightingEffectUsageInteractor, "lightingEffectUsageInteractor");
        j.h(syncDeviceEffectsInteractor, "syncDeviceEffectsInteractor");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.lightingEffectUsageInteractor = lightingEffectUsageInteractor;
        this.syncDeviceEffectsInteractor = syncDeviceEffectsInteractor;
        lightingEffectsRepository.c(this);
        lightingEffectUsageInteractor.c(this);
        syncDeviceEffectsInteractor.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object G8(com.tplinkra.iot.devices.DeviceContext r5, java.lang.String r6, kotlin.coroutines.c<? super java.lang.Boolean> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter$isEffectUsed$1
            if (r0 == 0) goto L13
            r0 = r7
            com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter$isEffectUsed$1 r0 = (com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter$isEffectUsed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter$isEffectUsed$1 r0 = new com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter$isEffectUsed$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            boolean r5 = r0.Z$0
            pf0.g.b(r7)
            goto L47
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            pf0.g.b(r7)
            boolean r5 = r4.H8(r5, r6)
            com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a r7 = r4.lightingEffectUsageInteractor
            r0.Z$0 = r5
            r0.label = r3
            java.lang.Object r7 = r7.L(r6, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            com.tplinkra.iot.IOTResponse r7 = (com.tplinkra.iot.IOTResponse) r7
            if (r5 != 0) goto L5d
            java.lang.Object r5 = r7.getData()
            vd0.c r5 = (vd0.c) r5
            java.util.List r5 = r5.a()
            int r5 = r5.size()
            if (r5 <= 0) goto L5c
            goto L5d
        L5c:
            r3 = 0
        L5d:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.a.a(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter.G8(com.tplinkra.iot.devices.DeviceContext, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    private final boolean H8(DeviceContext deviceContext, String effectId) {
        LightState lightStateS = ae.f.s(deviceContext);
        String strB = lightStateS != null ? ae.d.b(lightStateS) : null;
        if (lightStateS == null || strB == null) {
            return false;
        }
        return j.c(effectId, ae.d.b(lightStateS));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final java.lang.Object I8(com.tplinkra.lightingeffects.model.CustomizedEffect r10, kotlin.coroutines.c<? super pf0.j> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter.I8(com.tplinkra.lightingeffects.model.CustomizedEffect, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void L0(DeviceContext deviceContext, String effectId) {
        j.h(deviceContext, "deviceContext");
        j.h(effectId, "effectId");
        V vB8 = B8();
        if (vB8 != null) {
            vB8.X3(new e.LoadingState(true));
        }
        l.d(this, null, null, new CreateEditCustomEffectCommonPresenter$deleteEffect$1(this, deviceContext, effectId, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void P0(CustomEffectViewModelData viewModelData, int i11) {
        j.h(viewModelData, "viewModelData");
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Integer.valueOf(Random.INSTANCE.nextInt(0, 360)));
        }
        ArrayList arrayList2 = new ArrayList(i11);
        for (int i13 = 0; i13 < i11; i13++) {
            arrayList2.add(Integer.valueOf(Random.INSTANCE.nextInt(0, 100)));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i14 = 0; i14 < i11; i14++) {
            arrayList3.add(new HSB(Double.valueOf(((Number) arrayList.get(i14)).intValue()), Double.valueOf(((Number) arrayList2.get(i14)).intValue()), null));
        }
        CustomEffectViewModelData customEffectViewModelDataG = com.tplink.hellotp.domain.lightingeffects.createedit.b.g(viewModelData, arrayList3);
        V vB8 = B8();
        if (vB8 != null) {
            vB8.X3(new e.DataState(customEffectViewModelDataG, false, 2, null));
        }
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void S6(DeviceContext deviceContext, String str, CustomEffectViewModelData viewModelData, boolean z11) {
        j.h(deviceContext, "deviceContext");
        j.h(viewModelData, "viewModelData");
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void q0(String str, CustomEffectViewModelData viewModelData, boolean z11) {
        j.h(viewModelData, "viewModelData");
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void a5(String str, boolean z11) {
    }
}
