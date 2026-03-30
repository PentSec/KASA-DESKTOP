package com.tplink.iot.devices.camerahub.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.LedStatus;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RebootInfo;
import com.tplink.libtapocameranetwork.model.camerahub.CameraHubSettingsData;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.enumerate.EnumHubAvatarType;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: CameraHubSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010t\u001a\u00020s\u0012\u0006\u0010v\u001a\u00020u¢\u0006\u0004\bw\u0010xJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0004R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00103\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010/R\u0017\u00106\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/R\u0017\u00109\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/R#\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010;0:8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u0016\u001a\u0004\b=\u0010>R\u0017\u0010A\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010)\u001a\u0004\bA\u0010BR\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020C0:8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010>R\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\b0:8\u0006¢\u0006\f\n\u0004\bH\u0010E\u001a\u0004\bI\u0010>R\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020\b0:8\u0006¢\u0006\f\n\u0004\bK\u0010E\u001a\u0004\bL\u0010>R\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00020:8\u0006¢\u0006\f\n\u0004\bN\u0010E\u001a\u0004\bO\u0010>R\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00020:8\u0006¢\u0006\f\n\u0004\bQ\u0010E\u001a\u0004\bR\u0010>R\u001f\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020:8\u0006¢\u0006\f\n\u0004\bT\u0010E\u001a\u0004\bU\u0010>R\u0017\u0010Z\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bW\u0010\u0012\u001a\u0004\bX\u0010YR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\b0:8\u0006¢\u0006\f\n\u0004\b[\u0010E\u001a\u0004\b\\\u0010>R\u001f\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010^0:8\u0006¢\u0006\f\n\u0004\b_\u0010E\u001a\u0004\b`\u0010>R\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020\b0b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00020b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010d\u001a\u0004\bh\u0010fR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\b0b8\u0006¢\u0006\f\n\u0004\b\\\u0010d\u001a\u0004\bc\u0010fR'\u0010p\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010C\u0018\u00010l0k8\u0006¢\u0006\f\n\u0004\b\u000e\u0010m\u001a\u0004\bn\u0010oR\u0017\u0010r\u001a\u00020+8\u0006¢\u0006\f\n\u0004\bU\u0010-\u001a\u0004\bq\u0010/¨\u0006y"}, d2 = {"Lcom/tplink/iot/devices/camerahub/viewmodel/CameraHubSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "n0", "Lpf0/j;", "u0", "c0", "p0", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Y", "t0", ExifInterface.GPS_DIRECTION_TRUE, "M", "I", "q0", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "b", "Lbg0/d;", ExifInterface.LATITUDE_SOUTH, "()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "mSettingRepository", "Lcom/tplink/libtapocameraapi/repo/FirmwareRepository;", "c", "R", "()Lcom/tplink/libtapocameraapi/repo/FirmwareRepository;", "mFirmwareRepository", "Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "d", "Q", "()Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "mFirmwareManager", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "e", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "mComponent", "f", "Z", "mIsSupportAutoUpdate", "Landroidx/databinding/ObservableBoolean;", "g", "Landroidx/databinding/ObservableBoolean;", "g0", "()Landroidx/databinding/ObservableBoolean;", "isSupportDiagnoseComponent", "i", "j0", "isSupportSystemComponent", "k", "h0", "isSupportLedComponent", "o", "i0", "isSupportSirenComponent", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "p", "G", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "q", "isFirmwareSupportIoTCloud", "()Z", "", "r", "Landroidx/lifecycle/LiveData;", "J", "avatar", "s", "U", "nickname", "v", "X", "roomLocation", "w", "e0", "isSettingItemDisabled", "x", "k0", "isUserRoleTypeDevice", "y", "P", "ledEnabledLiveData", "z", "b0", "()Ljava/lang/String;", "userManualUrl", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "L", "firmwareVersion", "Lcom/tplink/libtapocameranetwork/model/LatestFirmwareInfo;", "B", "O", "latestFirmwareInfoLiveData", "Landroidx/databinding/ObservableField;", "H", "Landroidx/databinding/ObservableField;", "K", "()Landroidx/databinding/ObservableField;", "deviceLoadText", "getDeviceLoadHighHintVisible", "deviceLoadHighHintVisible", "autoRebootStatusText", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.LONGITUDE_WEST, "()Landroidx/lifecycle/MutableLiveData;", "rebootEvent", "d0", "isLoading", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "cameraDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSettingsViewModel extends AndroidViewModel {
    static final /* synthetic */ fg0.j<Object>[] Q = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(CameraHubSettingsViewModel.class, "mSettingRepository", "getMSettingRepository()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(CameraHubSettingsViewModel.class, "mFirmwareRepository", "getMFirmwareRepository()Lcom/tplink/libtapocameraapi/repo/FirmwareRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(CameraHubSettingsViewModel.class, "mFirmwareManager", "getMFirmwareManager()Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(CameraHubSettingsViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<String> firmwareVersion;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final LiveData<LatestFirmwareInfo> latestFirmwareInfoLiveData;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ObservableField<String> deviceLoadText;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final ObservableField<Boolean> deviceLoadHighHintVisible;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final ObservableField<String> autoRebootStatusText;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> rebootEvent;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mSettingRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mFirmwareRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mFirmwareManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final CameraComponent mComponent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean mIsSupportAutoUpdate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportDiagnoseComponent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportSystemComponent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportLedComponent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportSirenComponent;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean isFirmwareSupportIoTCloud;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Integer> avatar;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> nickname;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> roomLocation;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSettingItemDisabled;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isUserRoleTypeDevice;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> ledEnabledLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final String userManualUrl;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/camerahub/viewmodel/CameraHubSettingsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, FirmwareManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final FirmwareManager mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtapocameraapi.firmware.FirmwareManager, java.lang.Object, s7.a] */
        public a(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), FirmwareManager.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FirmwareManager getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/camerahub/viewmodel/CameraHubSettingsViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, CameraHubSettingRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CameraHubSettingRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(TPCameraDeviceContext tPCameraDeviceContext) {
            ?? B = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CameraHubSettingRepository.class);
            kotlin.jvm.internal.j.g(B, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = B;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CameraHubSettingRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/camerahub/viewmodel/CameraHubSettingsViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, FirmwareRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final FirmwareRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapocameraapi.repo.FirmwareRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public c(TPCameraDeviceContext tPCameraDeviceContext) {
            ?? B = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, FirmwareRepository.class);
            kotlin.jvm.internal.j.g(B, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = B;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FirmwareRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraHubSettingsViewModel(Application application, TPCameraDeviceContext cameraDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        String deviceIdMD5 = cameraDeviceContext.getDeviceIdMD5();
        this.mDeviceIdMD5 = deviceIdMD5 == null ? "" : deviceIdMD5;
        this.mSettingRepository = new b(cameraDeviceContext);
        this.mFirmwareRepository = new c(cameraDeviceContext);
        this.mFirmwareManager = new a(cameraDeviceContext);
        ALCameraDevice cameraDevice = cameraDeviceContext.getCameraDevice();
        CameraComponent cameraComponent = cameraDevice != null ? cameraDevice.getCameraComponent() : null;
        cameraComponent = cameraComponent == null ? new CameraComponent(new ArrayList()) : cameraComponent;
        this.mComponent = cameraComponent;
        this.mIsSupportAutoUpdate = cameraComponent.isSupportFwAutoUpdate();
        this.isSupportDiagnoseComponent = new ObservableBoolean(cameraComponent.hasComponent(ComponentType.DIAGNOSE));
        this.isSupportSystemComponent = new ObservableBoolean(cameraComponent.isSupportSystemComponent());
        this.isSupportLedComponent = new ObservableBoolean(cameraComponent.hasComponent(ComponentType.LED));
        this.isSupportSirenComponent = new ObservableBoolean(cameraComponent.hasComponent(ComponentType.SIREN));
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(cameraDeviceContext);
        ALCameraDevice ioTDevice = cameraDeviceContext.getIoTDevice();
        this.isFirmwareSupportIoTCloud = ioTDevice != null ? ioTDevice.isFirmwareSupportIoTCloud() : false;
        LiveData<Integer> map = Transformations.map(G(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.r
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubSettingsViewModel.E((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…), it?.deviceModel)\n    }");
        this.avatar = map;
        LiveData<String> map2 = Transformations.map(G(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.s
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubSettingsViewModel.o0(this.f39773a, (BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(alIoTDeviceLiveData)…e, it?.deviceModel)\n    }");
        this.nickname = map2;
        LiveData<String> map3 = Transformations.map(G(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.t
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubSettingsViewModel.s0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(alIoTDeviceLiveData)…getRoomLocation(it)\n    }");
        this.roomLocation = map3;
        LiveData<Boolean> map4 = Transformations.map(G(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.u
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubSettingsViewModel.f0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map4, "map(alIoTDeviceLiveData)…ypeDevice\n        }\n    }");
        this.isSettingItemDisabled = map4;
        LiveData<Boolean> map5 = Transformations.map(G(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.v
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubSettingsViewModel.l0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map5, "map(alIoTDeviceLiveData)…sUserRoleTypeDevice\n    }");
        this.isUserRoleTypeDevice = map5;
        LiveData<Boolean> map6 = Transformations.map(S().s0(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.w
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubSettingsViewModel.m0((LedStatus) obj);
            }
        });
        kotlin.jvm.internal.j.g(map6, "map(mSettingRepository.l…(it?.enabled ?: \"\")\n    }");
        this.ledEnabledLiveData = map6;
        this.userManualUrl = tq.b.d(cameraDeviceContext.getIoTDevice());
        LiveData<String> map7 = Transformations.map(G(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.x
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubSettingsViewModel.F((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map7, "map(alIoTDeviceLiveData)…    it?.deviceFwVer\n    }");
        this.firmwareVersion = map7;
        LiveData<LatestFirmwareInfo> liveDataX = R().X();
        kotlin.jvm.internal.j.g(liveDataX, "mFirmwareRepository.latestFirmwareInfoLiveData");
        this.latestFirmwareInfoLiveData = liveDataX;
        this.deviceLoadText = new ObservableField<>("");
        this.deviceLoadHighHintVisible = new ObservableField<>(Boolean.FALSE);
        this.autoRebootStatusText = new ObservableField<>();
        this.rebootEvent = new MutableLiveData<>();
        this.isLoading = new ObservableBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer E(BaseALIoTDevice baseALIoTDevice) {
        return Integer.valueOf(com.tplink.iot.Utils.iot.v.f(EnumHubAvatarType.fromString(baseALIoTDevice != null ? baseALIoTDevice.getDeviceIcon() : null), baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String F(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            return baseALIoTDevice.getDeviceFwVer();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FirmwareManager Q() {
        return (FirmwareManager) this.mFirmwareManager.getValue(this, Q[2]);
    }

    private final FirmwareRepository R() {
        return (FirmwareRepository) this.mFirmwareRepository.getValue(this, Q[1]);
    }

    private final CameraHubSettingRepository S() {
        return (CameraHubSettingRepository) this.mSettingRepository.getValue(this, Q[0]);
    }

    private final String V(String enabled) {
        String string = getApplication().getString(kotlin.jvm.internal.j.c("on", enabled) ? R.string.common_on : R.string.common_off);
        kotlin.jvm.internal.j.g(string, "getApplication<Application>().getString(strResId)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(CameraHubSettingsViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    private final void c0() {
        RebootInfo rebootInfo = S().getSettingsData().getRebootInfo();
        if (rebootInfo == null) {
            return;
        }
        this.autoRebootStatusText.set(V(rebootInfo.getEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean f0(BaseALIoTDevice baseALIoTDevice) {
        boolean z11 = true;
        if (baseALIoTDevice != null && baseALIoTDevice.isSupportIoTCloud() && !baseALIoTDevice.isUserRoleTypeDevice()) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean l0(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            return Boolean.valueOf(baseALIoTDevice.isUserRoleTypeDevice());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean m0(LedStatus ledStatus) {
        String enabled;
        OptionSwitch.Companion companion = OptionSwitch.INSTANCE;
        if (ledStatus == null || (enabled = ledStatus.getEnabled()) == null) {
            enabled = "";
        }
        return Boolean.valueOf(companion.isOn(enabled));
    }

    private final boolean n0() {
        CameraHubSettingsData settingsData = S().getSettingsData();
        return settingsData.getLedStatus() == null || settingsData.getRebootInfo() == null || settingsData.getSdCardInfoCache() == null || settingsData.getTimezone() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o0(CameraHubSettingsViewModel this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return com.tplink.iot.Utils.iot.q.h(this$0.getApplication(), baseALIoTDevice != null ? baseALIoTDevice.getDeviceType() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceName() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0() {
        ALCameraDevice ioTDevice;
        TPCameraDeviceContext tPCameraDeviceContextY0 = TPIoTClientManager.Y0(this.mDeviceIdMD5);
        if (tPCameraDeviceContextY0 == null || (ioTDevice = tPCameraDeviceContextY0.getIoTDevice()) == null) {
            return;
        }
        ioTDevice.setDeviceState(EnumIoTDeviceState.OFFLINE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t r0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String s0(BaseALIoTDevice baseALIoTDevice) {
        return com.tplink.iot.Utils.iot.q.o(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u0() {
        c0();
    }

    public final LiveData<BaseALIoTDevice> G() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, Q[3]);
    }

    public final ObservableField<String> H() {
        return this.autoRebootStatusText;
    }

    public final void I() {
        if (this.mIsSupportAutoUpdate) {
            R().R().L0();
        }
    }

    public final LiveData<Integer> J() {
        return this.avatar;
    }

    public final ObservableField<String> K() {
        return this.deviceLoadText;
    }

    public final LiveData<String> L() {
        return this.firmwareVersion;
    }

    public final void M() {
        ze0.q<LatestFirmwareInfo> qVarT = R().T();
        final yf0.l<LatestFirmwareInfo, pf0.j> lVar = new yf0.l<LatestFirmwareInfo, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.CameraHubSettingsViewModel$getLatestFirmwareInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LatestFirmwareInfo latestFirmwareInfo) {
                invoke2(latestFirmwareInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LatestFirmwareInfo latestFirmwareInfo) {
                this.this$0.Q().J(this.this$0.mDeviceIdMD5, latestFirmwareInfo);
            }
        };
        qVarT.G(new df0.g() { // from class: com.tplink.iot.devices.camerahub.viewmodel.q
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingsViewModel.N(lVar, obj);
            }
        }).L0();
    }

    public final LiveData<LatestFirmwareInfo> O() {
        return this.latestFirmwareInfoLiveData;
    }

    public final LiveData<Boolean> P() {
        return this.ledEnabledLiveData;
    }

    public final LiveData<String> U() {
        return this.nickname;
    }

    public final MutableLiveData<p20.a<Integer>> W() {
        return this.rebootEvent;
    }

    public final LiveData<String> X() {
        return this.roomLocation;
    }

    public final void Y() {
        u0();
        this.isLoading.set(n0());
        ze0.q<Boolean> qVarO0 = S().A0(this.mComponent).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.CameraHubSettingsViewModel$getSettings$1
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
                this.this$0.u0();
            }
        };
        qVarO0.G(new df0.g() { // from class: com.tplink.iot.devices.camerahub.viewmodel.y
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSettingsViewModel.Z(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.devices.camerahub.viewmodel.p
            @Override // df0.a
            public final void run() {
                CameraHubSettingsViewModel.a0(this.f39771a);
            }
        }).L0();
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final String getUserManualUrl() {
        return this.userManualUrl;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    public final LiveData<Boolean> e0() {
        return this.isSettingItemDisabled;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final ObservableBoolean getIsSupportDiagnoseComponent() {
        return this.isSupportDiagnoseComponent;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final ObservableBoolean getIsSupportLedComponent() {
        return this.isSupportLedComponent;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final ObservableBoolean getIsSupportSirenComponent() {
        return this.isSupportSirenComponent;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final ObservableBoolean getIsSupportSystemComponent() {
        return this.isSupportSystemComponent;
    }

    public final LiveData<Boolean> k0() {
        return this.isUserRoleTypeDevice;
    }

    public final void q0() {
        ze0.q<Boolean> qVarT0 = S().T0();
        final yf0.l<Boolean, ze0.t<? extends Long>> lVar = new yf0.l<Boolean, ze0.t<? extends Long>>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.CameraHubSettingsViewModel$rebootHub$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Long> invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.p0();
                return ze0.q.f1(3L, TimeUnit.SECONDS);
            }
        };
        qVarT0.P(new df0.l() { // from class: com.tplink.iot.devices.camerahub.viewmodel.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubSettingsViewModel.r0(lVar, obj);
            }
        }).k(RxJavaTransformersKt.i(this.rebootEvent)).L0();
    }

    public final void t0(boolean z11) {
        S().c1(z11).C();
    }

    public final void T() {
    }
}
