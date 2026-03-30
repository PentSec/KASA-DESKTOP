package com.tplink.iot.devices.lightstrip.viewmodel.effects;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.tplink.iot.devices.lightstrip.adapter.NormalColorsAdapter;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: LightStripLightingEffectViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;B\u0019\b\u0016\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b:\u0010>J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u001f\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u0015R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0006\u0012\u0002\b\u00030'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0011\u0010,\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b+\u0010\u0015R\u001f\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020/\u0018\u00010.0-8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u001f\u00105\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000203\u0018\u00010.0-8F¢\u0006\u0006\u001a\u0004\b4\u00101¨\u0006?"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/viewmodel/effects/LightStripLightingEffectViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "y", "z", "", "Lkotlin/Pair;", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "", "q", "()[Lkotlin/Pair;", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "a", "Lbg0/d;", "r", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "", "b", "Z", "u", "()Z", "isSupportColorPainting", "c", "v", "isSupportColorTemp", "", "d", "[I", "o", "()[I", "colorTempRange", "e", "t", "isKasaDevice", "Lcom/tplinkra/iot/devices/DeviceContext;", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "mKasaDeviceContext", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "g", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "mBaseDeviceContext", "w", "isSupportLightingEffectV2", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "p", "()Landroidx/lifecycle/LiveData;", "customizedEffectListLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "s", "predefinedEffectListLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Lcom/tplink/libkasanetwork/bean/KasaDeviceContext;", "kasaDeviceContext", "(Landroid/app/Application;Lcom/tplink/libkasanetwork/bean/KasaDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripLightingEffectViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40547i = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(LightStripLightingEffectViewModel.class, "mLightingEffectRepository", "getMLightingEffectRepository()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLightingEffectRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportColorPainting;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportColorTemp;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int[] colorTempRange;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isKasaDevice;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DeviceContext mKasaDeviceContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final TPBaseDeviceContext<?> mBaseDeviceContext;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/effects/LightStripLightingEffectViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, LightingEffectRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightingEffectRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository, java.lang.Object, s7.a] */
        public a(n7.b bVar) {
            ?? A = s7.b.a(bVar, LightingEffectRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightingEffectRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/viewmodel/effects/LightStripLightingEffectViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, LightingEffectRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightingEffectRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository, java.lang.Object, s7.a] */
        public b(n7.b bVar) {
            ?? A = s7.b.a(bVar, LightingEffectRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightingEffectRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripLightingEffectViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mLightingEffectRepository = new a(aVarG);
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.isSupportColorPainting = ioTDevice != null ? ioTDevice.isSupportIoTComponent(EnumIoTComponent.SEGMENT) : false;
        ALIoTDevice ioTDevice2 = iotDeviceContext.getIoTDevice();
        this.isSupportColorTemp = ioTDevice2 != null ? ioTDevice2.isSupportIoTComponent(EnumIoTComponent.COLOR_TEMPERATURE) : false;
        ALIoTDevice ioTDevice3 = iotDeviceContext.getIoTDevice();
        LocalIoTBaseDevice localIoTDevice = ioTDevice3 != null ? ioTDevice3.getLocalIoTDevice() : null;
        IoTLightStripDevice ioTLightStripDevice = localIoTDevice instanceof IoTLightStripDevice ? (IoTLightStripDevice) localIoTDevice : null;
        this.colorTempRange = ioTLightStripDevice != null ? ioTLightStripDevice.getColorTempRange() : null;
        this.isKasaDevice = false;
        this.mBaseDeviceContext = iotDeviceContext;
    }

    private final LightingEffectRepository r() {
        return (LightingEffectRepository) this.mLightingEffectRepository.getValue(this, f40547i[0]);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int[] getColorTempRange() {
        return this.colorTempRange;
    }

    public final LiveData<List<CustomizedEffect>> p() {
        return r().q0();
    }

    public final Pair<LightStateBean, Integer>[] q() {
        DeviceContext deviceContext = this.mKasaDeviceContext;
        return deviceContext == null ? new Pair[0] : td0.b.O(deviceContext) ? NormalColorsAdapter.INSTANCE.c() : kotlin.jvm.internal.j.c(DeviceRegistry.Light.KL420L5, deviceContext.getModel()) ? NormalColorsAdapter.INSTANCE.d() : NormalColorsAdapter.INSTANCE.e();
    }

    public final LiveData<List<PredefinedEffect>> s() {
        return r().z0();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getIsKasaDevice() {
        return this.isKasaDevice;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsSupportColorPainting() {
        return this.isSupportColorPainting;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getIsSupportColorTemp() {
        return this.isSupportColorTemp;
    }

    public final boolean w() {
        TPBaseDeviceContext<?> tPBaseDeviceContext = this.mBaseDeviceContext;
        return (tPBaseDeviceContext instanceof ThingContext) && so.a.a(((ThingContext) tPBaseDeviceContext).getDeviceIdMD5(), EnumIoTComponent.LIGHT_STRIP_LIGHTING_EFFECT) >= 2;
    }

    public final void y() {
        r().o0().L0();
    }

    public final void z() {
        r().x0().L0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripLightingEffectViewModel(Application application, KasaDeviceContext kasaDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(kasaDeviceContext, "kasaDeviceContext");
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mLightingEffectRepository = new b(aVarG);
        ALKasaDevice ioTDevice = kasaDeviceContext.getIoTDevice();
        DeviceContextImpl deviceContext = ioTDevice != null ? ioTDevice.getDeviceContext() : null;
        this.isSupportColorPainting = td0.b.m(deviceContext, "traits.devices.LightStripLightingEffects") && !td0.b.O(deviceContext);
        this.isSupportColorTemp = true;
        this.colorTempRange = null;
        this.isKasaDevice = true;
        ALKasaDevice ioTDevice2 = kasaDeviceContext.getIoTDevice();
        this.mKasaDeviceContext = ioTDevice2 != null ? ioTDevice2.getDeviceContext() : null;
        this.mBaseDeviceContext = kasaDeviceContext;
    }
}
