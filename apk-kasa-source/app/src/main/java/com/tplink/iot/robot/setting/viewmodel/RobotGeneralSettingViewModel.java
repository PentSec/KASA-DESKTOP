package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import android.util.Log;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.robot.setting.base.RobotSettingsBaseViewModel;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CurrentVoiceLanguage;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PlaySelectAudioParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SignedUrl;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoiceDownloadState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoicePackages;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VolumeResult;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotSettingsRepository;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotGeneralSettingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010u\u001a\u00020t\u0012\u0006\u0010'\u001a\u00020$¢\u0006\u0004\bv\u0010wJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\b\u0010\u000b\u001a\u00020\nH\u0014J\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\nJ\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\nJ\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\nJ\u001e\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0019J\u0016\u0010 \u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019J\u0006\u0010!\u001a\u00020\nJ\u0006\u0010\"\u001a\u00020\nJ\u0006\u0010#\u001a\u00020\nR\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010-\u001a\u00020(8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u0017\u0010=\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010@\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b?\u0010<R\u0017\u0010F\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER!\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00060G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u00100\u001a\u0004\bI\u0010JR!\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u00100\u001a\u0004\bM\u0010NR!\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00060G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u00100\u001a\u0004\bQ\u0010JR!\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bS\u00100\u001a\u0004\bT\u0010NR!\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00060G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u00100\u001a\u0004\bW\u0010JR!\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u00100\u001a\u0004\b:\u0010NR!\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00100\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u00100\u001a\u0004\b\\\u0010NR!\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00100\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u00100\u001a\u0004\b_\u0010NR!\u0010d\u001a\b\u0012\u0004\u0012\u00020a0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bb\u00100\u001a\u0004\bc\u0010NR)\u0010i\u001a\u0010\u0012\f\u0012\n f*\u0004\u0018\u00010e0e0\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u00100\u001a\u0004\bh\u0010NR!\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00190\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u00100\u001a\u0004\bk\u0010NR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00030G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010N¨\u0006x"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotGeneralSettingViewModel;", "Lcom/tplink/iot/robot/setting/base/RobotSettingsBaseViewModel;", "Lze0/q;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "r0", "Landroidx/lifecycle/LiveData;", "", "N", "c0", ExifInterface.GPS_DIRECTION_TRUE, "Lpf0/j;", "onCleared", "buttonLed", "statusLed", "B0", ExifInterface.LATITUDE_SOUTH, "", "unit", "y0", "L", "h0", "volume", "G0", "t0", "P", "", FFmpegMediaMetadataRetriever.METADATA_KEY_LANGUAGE, "url", "md5", "D0", "voicePackageId", AppMeasurementSdk.ConditionalUserProperty.NAME, "C0", "e0", "g0", "U", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "a", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "Lio/reactivex/disposables/a;", "b", "Lio/reactivex/disposables/a;", "O", "()Lio/reactivex/disposables/a;", "compositeDisposable", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotGeneralSettingsRepository;", "c", "Lpf0/f;", ExifInterface.LONGITUDE_WEST, "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotGeneralSettingsRepository;", "repository", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSettingsRepository;", "d", "b0", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotSettingsRepository;", "settingsRepository", "e", "Z", "p0", "()Z", "isOnlyDeviceUser", "f", "q0", "isSupportIoTCloud", "Landroidx/databinding/ObservableBoolean;", "g", "Landroidx/databinding/ObservableBoolean;", "o0", "()Landroidx/databinding/ObservableBoolean;", "isLoading", "Landroidx/lifecycle/MutableLiveData;", "i", "n0", "()Landroidx/lifecycle/MutableLiveData;", "_testVolumeResultLiveData", "k", "d0", "()Landroidx/lifecycle/LiveData;", "testVolumeResultLiveData", "o", "m0", "_saveVolumeResultLiveData", "p", "a0", "saveVolumeResultLiveData", "q", "l0", "_saveAreaUnitResultLiveData", "r", "saveAreaUnitResultLiveData", "s", "M", "areaUnitLiveData", "v", "k0", "volumeLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoicePackages;", "w", "Y", "robotVoicePackagesLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/VoiceDownloadState;", "kotlin.jvm.PlatformType", "x", "f0", "voiceDownloadStateLiveData", "y", "R", "currentLanguageLiveData", "z", "Landroidx/lifecycle/MutableLiveData;", "_robotComponentLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/lifecycle/LiveData;", "X", "robotComponentLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class RobotGeneralSettingViewModel extends RobotSettingsBaseViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<RobotComponent> robotComponentLiveData;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext iotDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f repository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f settingsRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isOnlyDeviceUser;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportIoTCloud;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f _testVolumeResultLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f testVolumeResultLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f _saveVolumeResultLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f saveVolumeResultLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f _saveAreaUnitResultLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f saveAreaUnitResultLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final pf0.f areaUnitLiveData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final pf0.f volumeLiveData;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotVoicePackagesLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f voiceDownloadStateLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f currentLanguageLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<RobotComponent> _robotComponentLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotGeneralSettingViewModel(Application application, TPRobotDeviceContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.iotDeviceContext = iotDeviceContext;
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        this.compositeDisposable = aVar;
        this.repository = kotlin.b.b(new yf0.a<RobotGeneralSettingsRepository>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$repository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotGeneralSettingsRepository invoke() {
                return (RobotGeneralSettingsRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.iotDeviceContext, RobotGeneralSettingsRepository.class);
            }
        });
        this.settingsRepository = kotlin.b.b(new yf0.a<RobotSettingsRepository>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$settingsRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotSettingsRepository invoke() {
                return (RobotSettingsRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.iotDeviceContext, RobotSettingsRepository.class);
            }
        });
        ALRobotDevice ioTDevice = iotDeviceContext.getIoTDevice();
        this.isOnlyDeviceUser = ioTDevice != null ? ioTDevice.isUserRoleTypeDevice() : false;
        ALRobotDevice ioTDevice2 = iotDeviceContext.getIoTDevice();
        this.isSupportIoTCloud = ioTDevice2 != null ? ioTDevice2.isSupportIoTCloud() : false;
        this.isLoading = new ObservableBoolean(false);
        this._testVolumeResultLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$_testVolumeResultLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.testVolumeResultLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$testVolumeResultLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.n0();
            }
        });
        this._saveVolumeResultLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$_saveVolumeResultLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.saveVolumeResultLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$saveVolumeResultLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.m0();
            }
        });
        this._saveAreaUnitResultLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$_saveAreaUnitResultLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.saveAreaUnitResultLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$saveAreaUnitResultLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.l0();
            }
        });
        this.areaUnitLiveData = kotlin.b.b(new RobotGeneralSettingViewModel$areaUnitLiveData$2(this));
        this.volumeLiveData = kotlin.b.b(new RobotGeneralSettingViewModel$volumeLiveData$2(this));
        this.robotVoicePackagesLiveData = kotlin.b.b(new yf0.a<LiveData<VoicePackages>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$robotVoicePackagesLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LiveData<VoicePackages> invoke() {
                return this.this$0.W().l3();
            }
        });
        this.voiceDownloadStateLiveData = kotlin.b.b(new RobotGeneralSettingViewModel$voiceDownloadStateLiveData$2(this));
        this.currentLanguageLiveData = kotlin.b.b(new yf0.a<LiveData<String>>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$currentLanguageLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LiveData<String> invoke() {
                return this.this$0.W().U2();
            }
        });
        MutableLiveData<RobotComponent> mutableLiveData = new MutableLiveData<>();
        this._robotComponentLiveData = mutableLiveData;
        this.robotComponentLiveData = mutableLiveData;
        io.reactivex.disposables.b bVarL0 = r0().L0();
        kotlin.jvm.internal.j.g(bVarL0, "loadRobotComponent().subscribe()");
        ku.a.a(bVarL0, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(RobotGeneralSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(RobotGeneralSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> l0() {
        return (MutableLiveData) this._saveAreaUnitResultLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> m0() {
        return (MutableLiveData) this._saveVolumeResultLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> n0() {
        return (MutableLiveData) this._testVolumeResultLiveData.getValue();
    }

    private final ze0.q<RobotComponent> r0() {
        ze0.q<RobotComponent> componentNegotiation;
        RobotComponent robotComponent = this.iotDeviceContext.getRobotComponent();
        if (robotComponent == null || (componentNegotiation = ze0.q.h0(robotComponent)) == null) {
            componentNegotiation = W().getComponentNegotiation();
        }
        final yf0.l<RobotComponent, pf0.j> lVar = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$loadRobotComponent$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent2) {
                invoke2(robotComponent2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent2) {
                this.this$0._robotComponentLiveData.postValue(robotComponent2);
            }
        };
        ze0.q<RobotComponent> qVarG = componentNegotiation.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.i0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.s0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "private fun loadRobotCom…Value(it)\n        }\n    }");
        return qVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(RobotGeneralSettingViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void B0(boolean z11, boolean z12) {
        io.reactivex.disposables.b bVarL0 = W().O3(z11, z12).L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.setLedInfo(bu…d, statusLed).subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final void C0(String voicePackageId, final String name) {
        kotlin.jvm.internal.j.h(voicePackageId, "voicePackageId");
        kotlin.jvm.internal.j.h(name, "name");
        ze0.q<SignedUrl> qVarE3 = W().e3(voicePackageId);
        final yf0.l<SignedUrl, pf0.j> lVar = new yf0.l<SignedUrl, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$setVoiceLanguage$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SignedUrl signedUrl) {
                invoke2(signedUrl);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SignedUrl signedUrl) {
                if (System.currentTimeMillis() <= signedUrl.getUrlExpiresAt()) {
                    RobotGeneralSettingViewModel robotGeneralSettingViewModel = this.this$0;
                    String str = name;
                    String url = signedUrl.getUrl();
                    String deviceIdMD5 = this.this$0.iotDeviceContext.getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD5, "iotDeviceContext.deviceIdMD5");
                    robotGeneralSettingViewModel.D0(str, url, deviceIdMD5);
                }
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarE3.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.c0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.F0(lVar, obj);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun setVoiceLanguage(voi…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final void D0(String language, String url, String md5) {
        kotlin.jvm.internal.j.h(language, "language");
        kotlin.jvm.internal.j.h(url, "url");
        kotlin.jvm.internal.j.h(md5, "md5");
        ze0.q<Boolean> qVarS3 = W().S3(language, url, md5);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$setVoiceLanguage$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.e0();
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarS3.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.f0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.E0(lVar, obj);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun setVoiceLanguage(lan…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final void G0(int i11) {
        ze0.q<Boolean> qVarV3 = W().V3(i11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$setVolume$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.q<Boolean> qVarA = qVarV3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.o0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.H0(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.z
            @Override // df0.a
            public final void run() {
                RobotGeneralSettingViewModel.I0(this.f48637a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$setVolume$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.m0().setValue(Boolean.TRUE);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.a0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.J0(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$setVolume$4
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
                this.this$0.m0().setValue(Boolean.FALSE);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.b0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.K0(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun setVolume(volume: In…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, this.compositeDisposable);
    }

    public final void L() {
        io.reactivex.disposables.b bVarL0 = W().Q2().L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.getAreaUnit().subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final LiveData<Integer> M() {
        Object value = this.areaUnitLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-areaUnitLiveData>(...)");
        return (LiveData) value;
    }

    public final LiveData<Boolean> N() {
        return W().T2();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    protected final io.reactivex.disposables.a getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final void P() {
        ze0.q<CurrentVoiceLanguage> qVarV2 = W().V2();
        final RobotGeneralSettingViewModel$getCurrentLanguage$1 robotGeneralSettingViewModel$getCurrentLanguage$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$getCurrentLanguage$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                Log.e("RobotGeneralSettingViewModel", "getCurrentLanguage: ", th2);
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarV2.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.y
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.Q(robotGeneralSettingViewModel$getCurrentLanguage$1, obj);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.getCurrentVoi…\n            .subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final LiveData<String> R() {
        return (LiveData) this.currentLanguageLiveData.getValue();
    }

    public final void S() {
        io.reactivex.disposables.b bVarL0 = W().X2().L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.getLedInfo().subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final LiveData<Boolean> T() {
        return W().a3();
    }

    public final void U() {
        ze0.q<Boolean> qVarB3 = W().b3();
        final RobotGeneralSettingViewModel$getMultipleData$1 robotGeneralSettingViewModel$getMultipleData$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$getMultipleData$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarB3.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.j0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.V(robotGeneralSettingViewModel$getMultipleData$1, obj);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.getMultipleDa…e()\n        }.subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    protected final RobotGeneralSettingsRepository W() {
        Object value = this.repository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-repository>(...)");
        return (RobotGeneralSettingsRepository) value;
    }

    public final LiveData<RobotComponent> X() {
        return this.robotComponentLiveData;
    }

    public final LiveData<VoicePackages> Y() {
        return (LiveData) this.robotVoicePackagesLiveData.getValue();
    }

    public final LiveData<Boolean> Z() {
        return (LiveData) this.saveAreaUnitResultLiveData.getValue();
    }

    public final LiveData<Boolean> a0() {
        return (LiveData) this.saveVolumeResultLiveData.getValue();
    }

    protected final RobotSettingsRepository b0() {
        Object value = this.settingsRepository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-settingsRepository>(...)");
        return (RobotSettingsRepository) value;
    }

    public final LiveData<Boolean> c0() {
        return W().m3();
    }

    public final LiveData<Boolean> d0() {
        return (LiveData) this.testVolumeResultLiveData.getValue();
    }

    public final void e0() {
        io.reactivex.disposables.b bVarL0 = W().n3().L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.getVoiceDownloadState().subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final LiveData<VoiceDownloadState> f0() {
        return (LiveData) this.voiceDownloadStateLiveData.getValue();
    }

    public final void g0() {
        io.reactivex.disposables.b bVarL0 = W().h3().L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.getRobotVoicePackages().subscribe()");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final void h0() {
        ze0.q<VolumeResult> qVarR3 = W().r3();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$getVolume$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsLoading().set(true);
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarR3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.g0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.i0(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.h0
            @Override // df0.a
            public final void run() {
                RobotGeneralSettingViewModel.j0(this.f48544a);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun getVolume() {\n      …ompositeDisposable)\n    }");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final LiveData<Integer> k0() {
        Object value = this.volumeLiveData.getValue();
        kotlin.jvm.internal.j.g(value, "<get-volumeLiveData>(...)");
        return (LiveData) value;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final boolean getIsOnlyDeviceUser() {
        return this.isOnlyDeviceUser;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public final boolean getIsSupportIoTCloud() {
        return this.isSupportIoTCloud;
    }

    public final void t0() {
        ze0.q<Boolean> qVarV3 = b0().v3(PlaySelectAudioParams.TYPE_TEST);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$playTestAudio$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.q<Boolean> qVarA = qVarV3.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.k0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.w0(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.l0
            @Override // df0.a
            public final void run() {
                RobotGeneralSettingViewModel.x0(this.f48568a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$playTestAudio$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.n0().setValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarG = qVarA.G(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.m0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.u0(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$playTestAudio$4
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
                this.this$0.n0().setValue(Boolean.FALSE);
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.n0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.v0(lVar3, obj);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun playTestAudio() {\n  …ompositeDisposable)\n    }");
        ku.a.a(bVarL0, this.compositeDisposable);
    }

    public final void y0(int i11) {
        ze0.q<Boolean> qVarL3 = W().L3(i11);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$setAreaUnit$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.l0().setValue(Boolean.TRUE);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.d0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.z0(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotGeneralSettingViewModel$setAreaUnit$2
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
                this.this$0.l0().setValue(Boolean.FALSE);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarL3.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.e0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotGeneralSettingViewModel.A0(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun setAreaUnit(unit: In…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, this.compositeDisposable);
    }
}
