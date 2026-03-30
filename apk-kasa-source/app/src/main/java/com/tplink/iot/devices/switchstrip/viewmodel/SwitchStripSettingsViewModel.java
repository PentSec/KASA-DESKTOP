package com.tplink.iot.devices.switchstrip.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository;
import com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository;
import com.tplink.libtapoiotapi.repository.parent.WiFiSwitchRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.params.CalibrateBrightnessParams;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.result.OnOffGraduallyInfoResult;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: SwitchStripSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010}\u001a\u00020|\u0012\u0006\u0010\u007f\u001a\u00020~¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010J\b\u0010\u0013\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0006J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\tJ\u0006\u0010\u001b\u001a\u00020\tJ\u0006\u0010\u001c\u001a\u00020\tR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010&\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010+R\u0016\u0010.\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R#\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020/0\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001f\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u00068\u0006¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00103R\u0016\u0010:\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010-R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160;8\u0006¢\u0006\f\n\u0004\b(\u0010<\u001a\u0004\b=\u0010>R\u001f\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0;8\u0006¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>R\u001f\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0;8\u0006¢\u0006\f\n\u0004\bE\u0010<\u001a\u0004\bF\u0010>R\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020H0;8\u0006¢\u0006\f\n\u0004\bI\u0010<\u001a\u0004\bJ\u0010>R\"\u0010Q\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\u001e\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0017\u0010W\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010Z\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bX\u0010T\u001a\u0004\bY\u0010VR\u0017\u0010]\u001a\u00020R8\u0006¢\u0006\f\n\u0004\b[\u0010T\u001a\u0004\b\\\u0010VR\u0017\u0010`\u001a\u00020R8\u0006¢\u0006\f\n\u0004\b^\u0010T\u001a\u0004\b_\u0010VR\u0017\u0010c\u001a\u00020R8\u0006¢\u0006\f\n\u0004\ba\u0010T\u001a\u0004\bb\u0010VR\u0017\u0010f\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bd\u0010T\u001a\u0004\be\u0010VR\u0017\u0010i\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bg\u0010T\u001a\u0004\bh\u0010VR\u0017\u0010k\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bj\u0010T\u001a\u0004\bE\u0010VR!\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00140;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010>R \u0010r\u001a\b\u0012\u0004\u0012\u00020\u00140\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u00101\u001a\u0004\bq\u00103R!\u0010u\u001a\b\u0012\u0004\u0012\u00020\f0;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010m\u001a\u0004\bt\u0010>R \u0010x\u001a\b\u0012\u0004\u0012\u00020\f0\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\bv\u00101\u001a\u0004\bw\u00103R\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\by\u00103R\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\f0\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u00103¨\u0006\u0082\u0001"}, d2 = {"Lcom/tplink/iot/devices/switchstrip/viewmodel/SwitchStripSettingsViewModel;", "Lcom/tplink/iot/devicecommon/viewmodel/IoTSettingsBaseViewModel;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "L", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "Q", "Lpf0/j;", "P", "O", "", "deviceIdMD5", "B", "n0", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumIoTComponent;", "enumIoTComponent", "V0", "L0", "", "W0", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "K0", "Lze0/a;", "S0", "I0", "O0", "M0", "Lcom/tplink/libtapoiotapi/repository/parent/SwitchStripRepository;", "I", "Lbg0/d;", "R0", "()Lcom/tplink/libtapoiotapi/repository/parent/SwitchStripRepository;", "mParentSwitchStripRepository", "Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", "P0", "()Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", "mFeatureRepository", "M", "Z", "isSupportDeviceLocalTime", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "localIoTBaseDevice", "Ljava/lang/String;", "deviceRegion", "", ExifInterface.LONGITUDE_WEST, "Landroidx/lifecycle/LiveData;", "H0", "()Landroidx/lifecycle/LiveData;", "childDeviceListLiveData", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "X", "getDeviceInfoLiveData", "deviceInfoLiveData", "Y", "mSpecs", "Landroidx/lifecycle/MediatorLiveData;", "Landroidx/lifecycle/MediatorLiveData;", "J0", "()Landroidx/lifecycle/MediatorLiveData;", "delayOffInfoLiveData", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/params/CalibrateBrightnessParams;", "p0", "G0", "calibrateBrightnessParamsLiveData", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/result/OnOffGraduallyInfoResult;", "b1", "T0", "onOffGraduallyInfoResult", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/LedInfoBean;", "i1", "Q0", "mLedInfoLiveData", "p1", "U0", "()I", "j1", "(I)V", "startPosition", "Landroidx/databinding/ObservableBoolean;", "v1", "Landroidx/databinding/ObservableBoolean;", "X0", "()Landroidx/databinding/ObservableBoolean;", "isSupportBrightness", "x1", "f1", "isSupportPreset", "y1", "Y0", "isSupportDefaultState", "M1", "e1", "isSupportOnOffGradually", "V1", "d1", "isSupportLedControl", "b2", "a1", "isSupportDimmerCalibration", "i2", "Z0", "isSupportDelayAction", "p2", "isSupportFanControl", "v2", "Lpf0/f;", "c1", "isSupportFirmwareMediatorLiveData", "x2", "j0", "isSupportFirmware", "y2", "N0", "fwVersionMediatorLiveData", "V2", "R", "fwVersion", "K", "avatar", "nickname", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchStripSettingsViewModel extends IoTSettingsBaseViewModel {

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f41247p3 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(SwitchStripSettingsViewModel.class, "mParentSwitchStripRepository", "getMParentSwitchStripRepository()Lcom/tplink/libtapoiotapi/repository/parent/SwitchStripRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(SwitchStripSettingsViewModel.class, "mFeatureRepository", "getMFeatureRepository()Lcom/tplink/libtapoiotapi/repository/base/IoTCommonFeatureRepository;", 0))};

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final bg0.d mParentSwitchStripRepository;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final bg0.d mFeatureRepository;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final boolean isSupportDeviceLocalTime;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final ObservableBoolean isSupportOnOffGradually;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private LocalIoTBaseDevice localIoTBaseDevice;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final String deviceRegion;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final ObservableBoolean isSupportLedControl;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private final LiveData<String> fwVersion;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final LiveData<List<BaseALIoTDevice>> childDeviceListLiveData;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final LiveData<IoTWiFiSwitchDevice> deviceInfoLiveData;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final String mSpecs;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final MediatorLiveData<DelayActionInfoBean> delayOffInfoLiveData;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<OnOffGraduallyInfoResult> onOffGraduallyInfoResult;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDimmerCalibration;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<LedInfoBean> mLedInfoLiveData;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDelayAction;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<CalibrateBrightnessParams> calibrateBrightnessParamsLiveData;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private int startPosition;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportFanControl;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportBrightness;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f isSupportFirmwareMediatorLiveData;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportPreset;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSupportFirmware;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDefaultState;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f fwVersionMediatorLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/switchstrip/viewmodel/SwitchStripSettingsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, SwitchStripRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SwitchStripRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.SwitchStripRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, SwitchStripRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SwitchStripRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/switchstrip/viewmodel/SwitchStripSettingsViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, IoTCommonFeatureRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final IoTCommonFeatureRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.base.IoTCommonFeatureRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, IoTCommonFeatureRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public IoTCommonFeatureRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchStripSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mParentSwitchStripRepository = new a(iotDeviceContext);
        this.mFeatureRepository = new b(iotDeviceContext);
        this.isSupportDeviceLocalTime = iotDeviceContext.getIoTDevice().isSupportDeviceLocalTime();
        LocalIoTBaseDevice localIoTDevice = iotDeviceContext.getIoTDevice().getLocalIoTDevice();
        this.localIoTBaseDevice = localIoTDevice;
        this.deviceRegion = localIoTDevice != null ? localIoTDevice.getRegion() : null;
        this.childDeviceListLiveData = R0().O1();
        this.deviceInfoLiveData = R0().P1();
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.mSpecs = ioTDevice != null ? ioTDevice.getSpecs() : null;
        MediatorLiveData<DelayActionInfoBean> mediatorLiveData = new MediatorLiveData<>();
        this.delayOffInfoLiveData = mediatorLiveData;
        MediatorLiveData<CalibrateBrightnessParams> mediatorLiveData2 = new MediatorLiveData<>();
        this.calibrateBrightnessParamsLiveData = mediatorLiveData2;
        MediatorLiveData<OnOffGraduallyInfoResult> mediatorLiveData3 = new MediatorLiveData<>();
        this.onOffGraduallyInfoResult = mediatorLiveData3;
        MediatorLiveData<LedInfoBean> mediatorLiveData4 = new MediatorLiveData<>();
        this.mLedInfoLiveData = mediatorLiveData4;
        EnumIoTComponent enumIoTComponent = EnumIoTComponent.DIMMER_CALIBRATION;
        String strV0 = V0(enumIoTComponent);
        if (strV0 != null) {
            LiveData liveDataA = ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(strV0, WiFiSwitchRepository.class)).a();
            final yf0.l<DelayActionInfoBean, pf0.j> lVar = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel$1$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(DelayActionInfoBean delayActionInfoBean) {
                    invoke2(delayActionInfoBean);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DelayActionInfoBean delayActionInfoBean) {
                    this.this$0.J0().postValue(delayActionInfoBean);
                }
            };
            mediatorLiveData.addSource(liveDataA, new Observer() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.i
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SwitchStripSettingsViewModel.g1(lVar, obj);
                }
            });
        }
        String strV02 = V0(enumIoTComponent);
        if (strV02 != null) {
            LiveData liveDataX2 = ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(strV02, WiFiSwitchRepository.class)).X2();
            final yf0.l<CalibrateBrightnessParams, pf0.j> lVar2 = new yf0.l<CalibrateBrightnessParams, pf0.j>() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel$2$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(CalibrateBrightnessParams calibrateBrightnessParams) {
                    invoke2(calibrateBrightnessParams);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(CalibrateBrightnessParams calibrateBrightnessParams) {
                    this.this$0.G0().postValue(calibrateBrightnessParams);
                }
            };
            mediatorLiveData2.addSource(liveDataX2, new Observer() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.j
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SwitchStripSettingsViewModel.h1(lVar2, obj);
                }
            });
        }
        String strV03 = V0(EnumIoTComponent.ON_OFF_GRADUALLY);
        if (strV03 != null) {
            LiveData liveDataU3 = ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(strV03, WiFiSwitchRepository.class)).u3();
            final yf0.l<OnOffGraduallyInfoResult, pf0.j> lVar3 = new yf0.l<OnOffGraduallyInfoResult, pf0.j>() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel$3$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                    invoke2(onOffGraduallyInfoResult);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(OnOffGraduallyInfoResult onOffGraduallyInfoResult) {
                    this.this$0.T0().postValue(onOffGraduallyInfoResult);
                }
            };
            mediatorLiveData3.addSource(liveDataU3, new Observer() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.k
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SwitchStripSettingsViewModel.i1(lVar3, obj);
                }
            });
        }
        LiveData<LedInfoBean> liveDataO0 = P0().O0();
        final yf0.l<LedInfoBean, pf0.j> lVar4 = new yf0.l<LedInfoBean, pf0.j>() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LedInfoBean ledInfoBean) {
                invoke2(ledInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LedInfoBean ledInfoBean) {
                SwitchStripSettingsViewModel.this.Q0().postValue(ledInfoBean);
            }
        };
        mediatorLiveData4.addSource(liveDataO0, new Observer() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripSettingsViewModel.C0(lVar4, obj);
            }
        });
        this.startPosition = -1;
        this.isSupportBrightness = new ObservableBoolean(false);
        this.isSupportPreset = new ObservableBoolean(false);
        this.isSupportDefaultState = new ObservableBoolean(false);
        this.isSupportOnOffGradually = new ObservableBoolean(false);
        this.isSupportLedControl = new ObservableBoolean(false);
        this.isSupportDimmerCalibration = new ObservableBoolean(false);
        this.isSupportDelayAction = new ObservableBoolean(false);
        this.isSupportFanControl = new ObservableBoolean(false);
        this.isSupportFirmwareMediatorLiveData = kotlin.b.b(new SwitchStripSettingsViewModel$isSupportFirmwareMediatorLiveData$2(this));
        this.isSupportFirmware = c1();
        this.fwVersionMediatorLiveData = kotlin.b.b(new SwitchStripSettingsViewModel$fwVersionMediatorLiveData$2(this));
        this.fwVersion = N0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer A0(SwitchStripSettingsViewModel this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.startPosition != -1) {
            List list2 = list;
            if (!(list2 == null || list2.isEmpty())) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
                    if (z.k(baseALIoTDevice, this$0.startPosition)) {
                        return Integer.valueOf(z.e(baseALIoTDevice));
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String B0(SwitchStripSettingsViewModel this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String string = this$0.getApplication().getString(R.string.plug);
        kotlin.jvm.internal.j.g(string, "getApplication<Applicati….getString(R.string.plug)");
        if (this$0.startPosition == -1) {
            return string;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return string;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
            if (z.k(baseALIoTDevice, this$0.startPosition)) {
                String strF = com.tplink.iot.Utils.iot.q.f(this$0.getApplication(), baseALIoTDevice);
                kotlin.jvm.internal.j.g(strF, "getDeviceName(getApplication(), device)");
                return strF;
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(SwitchStripSettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.V().setValue(new zy.n<>(0, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final MediatorLiveData<String> N0() {
        return (MediatorLiveData) this.fwVersionMediatorLiveData.getValue();
    }

    private final IoTCommonFeatureRepository P0() {
        return (IoTCommonFeatureRepository) this.mFeatureRepository.getValue(this, f41247p3[1]);
    }

    private final SwitchStripRepository R0() {
        return (SwitchStripRepository) this.mParentSwitchStripRepository.getValue(this, f41247p3[0]);
    }

    private final MediatorLiveData<Boolean> c1() {
        return (MediatorLiveData) this.isSupportFirmwareMediatorLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void B(String deviceIdMD5) {
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ArrayList arrayList = new ArrayList();
        List<BaseALIoTDevice> value = this.childDeviceListLiveData.getValue();
        if (value != null) {
            if (this.startPosition != -1) {
                Iterator<BaseALIoTDevice> it = value.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BaseALIoTDevice next = it.next();
                    if (z.k(next, this.startPosition)) {
                        arrayList.add(next.getDeviceIdMD5());
                        break;
                    }
                }
            } else {
                Iterator<BaseALIoTDevice> it2 = value.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().getDeviceIdMD5());
                }
            }
        }
        ze0.a aVarL = U().f(arrayList).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.g
            @Override // df0.a
            public final void run() {
                SwitchStripSettingsViewModel.D0(this.f41266a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel$abandonDeviceUserRole$3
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
                if (th2 instanceof CloudException) {
                    this.this$0.V().setValue(new zy.n(((CloudException) th2).getErrCode(), null));
                } else {
                    this.this$0.V().setValue(new zy.n(1, null));
                }
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.h
            @Override // df0.g
            public final void accept(Object obj) {
                SwitchStripSettingsViewModel.E0(lVar, obj);
            }
        }).C();
    }

    public final MediatorLiveData<CalibrateBrightnessParams> G0() {
        return this.calibrateBrightnessParamsLiveData;
    }

    public final LiveData<List<BaseALIoTDevice>> H0() {
        return this.childDeviceListLiveData;
    }

    public final void I0() {
        String strV0;
        if (!this.isSupportDelayAction.get() || (strV0 = V0(EnumIoTComponent.DIMMER_CALIBRATION)) == null) {
            return;
        }
        ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(strV0, WiFiSwitchRepository.class)).r3();
    }

    public final MediatorLiveData<DelayActionInfoBean> J0() {
        return this.delayOffInfoLiveData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<Integer> K() {
        LiveData<Integer> map = Transformations.map(this.childDeviceListLiveData, new Function() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.m
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SwitchStripSettingsViewModel.A0(this.f41272a, (List) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(childDeviceListLiveD…   return@map 0\n        }");
        return map;
    }

    public final LiveData<DelayActionInfoBean> K0() {
        LiveData<DelayActionInfoBean> liveDataA;
        String strV0 = V0(EnumIoTComponent.DELAY_ACTION);
        return (strV0 == null || (liveDataA = ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(strV0, WiFiSwitchRepository.class)).a()) == null) ? new MutableLiveData() : liveDataA;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public int L(BaseALIoTDevice baseALIoTDevice) {
        return y.o(EnumIoTAvatarType.fromString(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null), baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null, this.mSpecs);
    }

    public final String L0() {
        List<BaseALIoTDevice> value = this.childDeviceListLiveData.getValue();
        if (value == null) {
            return null;
        }
        for (BaseALIoTDevice baseALIoTDevice : value) {
            if (baseALIoTDevice.isTapoRemodelKasaDimmer()) {
                return baseALIoTDevice.getDeviceIdMD5();
            }
        }
        return null;
    }

    public final void M0() {
        String strV0 = V0(EnumIoTComponent.FAN_CONTROL);
        if (strV0 != null) {
            ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(strV0, WiFiSwitchRepository.class)).m3().C();
        }
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void O() {
        Object next;
        if (!getIsDeviceUser()) {
            R0().getDeviceRunningInfo().L0();
            List<BaseALIoTDevice> value = R0().O1().getValue();
            if (value != null) {
                int size = value.size();
                for (int i11 = 1; i11 < size; i11++) {
                    ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(value.get(i11).getDeviceIdMD5(), SwitchStripRepository.class)).getDeviceRunningInfo().L0();
                }
                BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) CollectionsKt___CollectionsKt.N(value);
                if (baseALIoTDevice != null) {
                    ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(baseALIoTDevice.getDeviceIdMD5(), SwitchStripRepository.class)).getDeviceRunningInfoWithRealTimeInfo().L0();
                    return;
                }
                return;
            }
            return;
        }
        List<BaseALIoTDevice> value2 = this.childDeviceListLiveData.getValue();
        String deviceIdMD5 = null;
        if (value2 != null) {
            Iterator<T> it = value2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (z.k((BaseALIoTDevice) next, this.startPosition)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BaseALIoTDevice baseALIoTDevice2 = (BaseALIoTDevice) next;
            if (baseALIoTDevice2 != null) {
                deviceIdMD5 = baseALIoTDevice2.getDeviceIdMD5();
            }
        }
        if (deviceIdMD5 != null) {
            ((SwitchStripRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, SwitchStripRepository.class)).getDeviceRunningInfoWithRealTimeInfo().L0();
        }
    }

    public final void O0() {
        P0().M0().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void P() {
        R0().getFirmwareLatestInfo().L0();
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<ThingFirmware> Q() {
        LiveData<ThingFirmware> firmwareLatestInfoData = R0().getFirmwareLatestInfoData();
        kotlin.jvm.internal.j.g(firmwareLatestInfoData, "mParentSwitchStripReposi…ry.firmwareLatestInfoData");
        return firmwareLatestInfoData;
    }

    public final MediatorLiveData<LedInfoBean> Q0() {
        return this.mLedInfoLiveData;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<String> R() {
        return this.fwVersion;
    }

    public final ze0.a S0() {
        ze0.a aVarR3;
        String strV0 = V0(EnumIoTComponent.DIMMER_CALIBRATION);
        if (strV0 != null && (aVarR3 = ((WiFiSwitchRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(strV0, WiFiSwitchRepository.class)).r3()) != null) {
            return aVarR3;
        }
        ze0.a aVarE = ze0.a.e();
        kotlin.jvm.internal.j.g(aVarE, "complete()");
        return aVarE;
    }

    public final MediatorLiveData<OnOffGraduallyInfoResult> T0() {
        return this.onOffGraduallyInfoResult;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public final int getStartPosition() {
        return this.startPosition;
    }

    public final String V0(EnumIoTComponent enumIoTComponent) {
        kotlin.jvm.internal.j.h(enumIoTComponent, "enumIoTComponent");
        List<BaseALIoTDevice> value = this.childDeviceListLiveData.getValue();
        if (value == null) {
            return null;
        }
        for (BaseALIoTDevice baseALIoTDevice : value) {
            if (so.b.a(baseALIoTDevice, enumIoTComponent)) {
                return baseALIoTDevice.getDeviceIdMD5();
            }
        }
        return null;
    }

    public final boolean W0() {
        List<BaseALIoTDevice> value = this.childDeviceListLiveData.getValue();
        if (value == null) {
            return false;
        }
        for (BaseALIoTDevice baseALIoTDevice : value) {
            if (so.b.a(baseALIoTDevice, EnumIoTComponent.FAN_CONTROL)) {
                return so.b.a(baseALIoTDevice, EnumIoTComponent.DEFAULT_STATES);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final ObservableBoolean getIsSupportBrightness() {
        return this.isSupportBrightness;
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final ObservableBoolean getIsSupportDefaultState() {
        return this.isSupportDefaultState;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<String> Z() {
        LiveData<String> map = Transformations.map(this.childDeviceListLiveData, new Function() { // from class: com.tplink.iot.devices.switchstrip.viewmodel.n
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return SwitchStripSettingsViewModel.B0(this.f41273a, (List) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(childDeviceListLiveD…       nickname\n        }");
        return map;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final ObservableBoolean getIsSupportDelayAction() {
        return this.isSupportDelayAction;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final ObservableBoolean getIsSupportDimmerCalibration() {
        return this.isSupportDimmerCalibration;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final ObservableBoolean getIsSupportFanControl() {
        return this.isSupportFanControl;
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public final ObservableBoolean getIsSupportLedControl() {
        return this.isSupportLedControl;
    }

    /* JADX INFO: renamed from: e1, reason: from getter */
    public final ObservableBoolean getIsSupportOnOffGradually() {
        return this.isSupportOnOffGradually;
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public final ObservableBoolean getIsSupportPreset() {
        return this.isSupportPreset;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public LiveData<Boolean> j0() {
        return this.isSupportFirmware;
    }

    public final void j1(int i11) {
        this.startPosition = i11;
    }

    @Override // com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel
    public void n0(BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
        ObservableBoolean observableBoolean = this.isSupportBrightness;
        EnumIoTComponent enumIoTComponent = EnumIoTComponent.BRIGHTNESS;
        observableBoolean.set(so.b.a(baseALIoTDevice, enumIoTComponent));
        this.isSupportPreset.set(so.b.a(baseALIoTDevice, EnumIoTComponent.PRESET));
        this.isSupportDefaultState.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DEFAULT_STATES));
        this.isSupportOnOffGradually.set(so.b.a(baseALIoTDevice, enumIoTComponent));
        this.isSupportLedControl.set(so.b.a(baseALIoTDevice, EnumIoTComponent.LED));
        this.isSupportDimmerCalibration.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DIMMER_CALIBRATION));
        this.isSupportDelayAction.set(so.b.a(baseALIoTDevice, EnumIoTComponent.DELAY_ACTION));
        this.isSupportFanControl.set(so.b.a(baseALIoTDevice, EnumIoTComponent.FAN_CONTROL));
    }
}
