package com.tplink.iot.devices.camerahub.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.StringRes;
import androidx.arch.core.util.Function;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.devicecommon.feature.LocalControlRefreshTimer;
import com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapocameraapi.firmware.FirmwareManager;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameraapi.repo.camerahub.CommonCameraHubRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.SdCardInfoCache;
import com.tplink.libtapocameranetwork.model.SdCardStatus;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.db.android.model.Device;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: CameraHubDetailViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001\u0012\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0002J\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u0002J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012J\u0006\u0010\u0014\u001a\u00020\u0002J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\u0006\u0010\u0017\u001a\u00020\u0002J\u0006\u0010\u0018\u001a\u00020\u0002R\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010/R#\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u000102018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001e\u001a\u0004\b4\u00105R%\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000202\u0018\u000107018\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u00105R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\n018\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u00105R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020\n018\u0006¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b@\u00105R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000e018\u0006¢\u0006\f\n\u0004\bB\u00109\u001a\u0004\bC\u00105R\u0017\u0010H\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bE\u0010\u001a\u001a\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010=R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000e0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0017\u0010R\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bO\u0010=\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0017\u0010Z\u001a\u00020W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0017\u0010^\u001a\u00020W8\u0006¢\u0006\f\n\u0004\b\\\u0010Y\u001a\u0004\b]\u0010[R\u001f\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e018\u0006¢\u0006\f\n\u0004\b_\u00109\u001a\u0004\b`\u00105R\u0017\u0010g\u001a\u00020b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001f\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h018\u0006¢\u0006\f\n\u0004\bi\u00109\u001a\u0004\bj\u00105R\u0017\u0010n\u001a\u00020W8\u0006¢\u0006\f\n\u0004\bl\u0010Y\u001a\u0004\bm\u0010[R\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u001f\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n018\u0006¢\u0006\f\n\u0004\bs\u00109\u001a\u0004\bt\u00105R\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020\u0004018\u0006¢\u0006\f\n\u0004\b\u0014\u00109\u001a\u0004\bv\u00105R\u001d\u0010}\u001a\b\u0012\u0004\u0012\u00020\n0x8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u0017\u0010\u007f\u001a\u00020W8\u0006¢\u0006\f\n\u0004\b4\u0010Y\u001a\u0004\b~\u0010[R\u0019\u0010\u0081\u0001\u001a\u00020W8\u0006¢\u0006\r\n\u0004\b:\u0010Y\u001a\u0005\b\u0080\u0001\u0010[R\u0019\u0010\u0082\u0001\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010qR\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e018F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u00105R\u0013\u0010\u0086\u0001\u001a\u00020\u000e8F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010Q¨\u0006\u008d\u0001"}, d2 = {"Lcom/tplink/iot/devices/camerahub/viewmodel/CameraHubDetailViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "E0", "", "timeLeft", "N", "o0", "z0", "textId", "", "n0", "j0", "i0", "", "on", "C0", ExifInterface.GPS_DIRECTION_TRUE, "Lze0/q;", "J", "L", "Lcom/tplink/libtapocameranetwork/model/SdCardStatus;", "f0", "p0", "d0", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/libtapocameraapi/repo/FirmwareRepository;", "b", "Lbg0/d;", "X", "()Lcom/tplink/libtapocameraapi/repo/FirmwareRepository;", "mFirmwareRepository", "Lcom/tplink/libtapocameraapi/repo/camerahub/CommonCameraHubRepository;", "c", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Lcom/tplink/libtapocameraapi/repo/camerahub/CommonCameraHubRepository;", "mCommonRepository", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "d", "Y", "()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "mSettingRepository", "Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "e", ExifInterface.LONGITUDE_WEST, "()Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", "mFirmwareManager", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "f", "P", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "", "g", "Landroidx/lifecycle/LiveData;", "Q", "allChildDeviceListLiveData", "i", "Z", "nickname", "k", "b0", "roomLocation", "o", "q0", "isLocationVisible", "p", ExifInterface.LATITUDE_SOUTH, "()Ljava/lang/String;", Device.DEVICE_MODEL, "q", "mIsRedPointEventSet", "Landroidx/lifecycle/MediatorLiveData;", "r", "Landroidx/lifecycle/MediatorLiveData;", "mSettingRedPointLiveData", "s", "x0", "()Z", "isUserRoleTypeDevice", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "v", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "mComponent", "Landroidx/databinding/ObservableBoolean;", "w", "Landroidx/databinding/ObservableBoolean;", "isSupportSirenComponent", "()Landroidx/databinding/ObservableBoolean;", "x", "w0", "isSupportSdCardComponent", "y", "u0", "isSupportIoTCloud", "Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$b;", "z", "Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$b;", "a0", "()Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$b;", "refreshHelper", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "l0", "sirenStatusLiveData", "B", "t0", "isSirenOn", "Lio/reactivex/disposables/b;", "H", "Lio/reactivex/disposables/b;", "mGetSirenStatusDisposable", "I", "m0", "sirenTypeLiveData", "R", "connectedDevicesCount", "Landroidx/databinding/ObservableField;", "M", "Landroidx/databinding/ObservableField;", "g0", "()Landroidx/databinding/ObservableField;", "sdCardStatusText", "c0", "sdCardItemClickable", "getHasSdcard", "hasSdcard", "mFormattingTimerDisposable", "h0", "settingRedPointLiveData", "s0", "isNoCloud", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "cameraDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubDetailViewModel extends AndroidViewModel {
    static final /* synthetic */ fg0.j<Object>[] X = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(CameraHubDetailViewModel.class, "mFirmwareRepository", "getMFirmwareRepository()Lcom/tplink/libtapocameraapi/repo/FirmwareRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(CameraHubDetailViewModel.class, "mCommonRepository", "getMCommonRepository()Lcom/tplink/libtapocameraapi/repo/camerahub/CommonCameraHubRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(CameraHubDetailViewModel.class, "mSettingRepository", "getMSettingRepository()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(CameraHubDetailViewModel.class, "mFirmwareManager", "getMFirmwareManager()Lcom/tplink/libtapocameraapi/firmware/FirmwareManager;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(CameraHubDetailViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final LiveData<SirenStatusResult> sirenStatusLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ObservableBoolean isSirenOn;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private io.reactivex.disposables.b mGetSirenStatusDisposable;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final LiveData<String> sirenTypeLiveData;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final LiveData<Integer> connectedDevicesCount;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final ObservableField<String> sdCardStatusText;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final ObservableBoolean sdCardItemClickable;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final ObservableBoolean hasSdcard;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private io.reactivex.disposables.b mFormattingTimerDisposable;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mFirmwareRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mCommonRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mSettingRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mFirmwareManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<BaseALIoTDevice>> allChildDeviceListLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> nickname;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> roomLocation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isLocationVisible;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final String deviceModel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mIsRedPointEventSet;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> mSettingRedPointLiveData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final boolean isUserRoleTypeDevice;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final CameraComponent mComponent;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportSirenComponent;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isSupportSdCardComponent;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSupportIoTCloud;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final LocalControlRefreshTimer.b refreshHelper;

    /* JADX INFO: compiled from: CameraHubDetailViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39733a;

        static {
            int[] iArr = new int[SdCardStatus.values().length];
            try {
                iArr[SdCardStatus.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SdCardStatus.INSUFFICIENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SdCardStatus.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SdCardStatus.OFFLINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SdCardStatus.FORMATTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SdCardStatus.UNFORMATTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SdCardStatus.ABNORMAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f39733a = iArr;
        }
    }

    /* JADX INFO: compiled from: CameraHubDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/camerahub/viewmodel/CameraHubDetailViewModel$b", "Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$b;", "", "a", "Lpf0/j;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements LocalControlRefreshTimer.b {
        b() {
        }

        @Override // com.tplink.iot.devicecommon.feature.LocalControlRefreshTimer.b
        public boolean a() {
            return true;
        }

        @Override // com.tplink.iot.devicecommon.feature.LocalControlRefreshTimer.b
        public void b() {
            CameraHubDetailViewModel.this.V().H();
            CameraHubDetailViewModel.this.j0();
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/camerahub/viewmodel/CameraHubDetailViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, FirmwareManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final FirmwareManager mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtapocameraapi.firmware.FirmwareManager, java.lang.Object, s7.a] */
        public c(TPBaseDeviceContext tPBaseDeviceContext) {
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
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/camerahub/viewmodel/CameraHubDetailViewModel$d", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements bg0.d<Object, FirmwareRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final FirmwareRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapocameraapi.repo.FirmwareRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public d(TPCameraDeviceContext tPCameraDeviceContext) {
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

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/camerahub/viewmodel/CameraHubDetailViewModel$e", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements bg0.d<Object, CommonCameraHubRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CommonCameraHubRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapocameraapi.repo.camerahub.CommonCameraHubRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public e(TPCameraDeviceContext tPCameraDeviceContext) {
            ?? B = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CommonCameraHubRepository.class);
            kotlin.jvm.internal.j.g(B, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = B;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommonCameraHubRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/camerahub/viewmodel/CameraHubDetailViewModel$f", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements bg0.d<Object, CameraHubSettingRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CameraHubSettingRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public f(TPCameraDeviceContext tPCameraDeviceContext) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraHubDetailViewModel(Application application, TPCameraDeviceContext cameraDeviceContext) {
        boolean zIsCameraHubSirenOn;
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        String deviceIdMD5 = cameraDeviceContext.getDeviceIdMD5();
        this.mDeviceIdMD5 = deviceIdMD5 == null ? "" : deviceIdMD5;
        this.mFirmwareRepository = new d(cameraDeviceContext);
        this.mCommonRepository = new e(cameraDeviceContext);
        this.mSettingRepository = new f(cameraDeviceContext);
        this.mFirmwareManager = new c(cameraDeviceContext);
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(cameraDeviceContext);
        LiveData<List<BaseALIoTDevice>> liveDataG = V().G();
        this.allChildDeviceListLiveData = liveDataG;
        LiveData<String> map = Transformations.map(P(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.g
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubDetailViewModel.y0(this.f39767a, (BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…e, it?.deviceModel)\n    }");
        this.nickname = map;
        LiveData<String> map2 = Transformations.map(P(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.h
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubDetailViewModel.B0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map2, "map(alIoTDeviceLiveData)…getRoomLocation(it)\n    }");
        this.roomLocation = map2;
        LiveData<Boolean> map3 = Transformations.map(map2, new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.i
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubDetailViewModel.r0((String) obj);
            }
        });
        kotlin.jvm.internal.j.g(map3, "map(roomLocation) {\n    …xtUtils.isEmpty(it)\n    }");
        this.isLocationVisible = map3;
        ALCameraDevice ioTDevice = cameraDeviceContext.getIoTDevice();
        String deviceModel = ioTDevice != null ? ioTDevice.getDeviceModel() : null;
        this.deviceModel = deviceModel == null ? "" : deviceModel;
        this.mSettingRedPointLiveData = new MediatorLiveData<>();
        ALCameraDevice ioTDevice2 = cameraDeviceContext.getIoTDevice();
        this.isUserRoleTypeDevice = ioTDevice2 != null ? ioTDevice2.isUserRoleTypeDevice() : false;
        ALCameraDevice cameraDevice = cameraDeviceContext.getCameraDevice();
        CameraComponent cameraComponent = cameraDevice != null ? cameraDevice.getCameraComponent() : null;
        cameraComponent = cameraComponent == null ? new CameraComponent(new ArrayList()) : cameraComponent;
        this.mComponent = cameraComponent;
        this.isSupportSirenComponent = new ObservableBoolean(cameraComponent.hasComponent(ComponentType.SIREN));
        this.isSupportSdCardComponent = new ObservableBoolean(cameraComponent.hasComponent(ComponentType.SD_CARD));
        LiveData<Boolean> map4 = Transformations.map(P(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.j
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubDetailViewModel.v0((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map4, "map(alIoTDeviceLiveData)…?.isSupportIoTCloud\n    }");
        this.isSupportIoTCloud = map4;
        this.refreshHelper = new b();
        LiveData<SirenStatusResult> liveDataL0 = Y().L0();
        this.sirenStatusLiveData = liveDataL0;
        ObservableBoolean observableBoolean = new ObservableBoolean();
        this.isSirenOn = observableBoolean;
        SirenStatusResult value = liveDataL0.getValue();
        if (value != null) {
            zIsCameraHubSirenOn = value.isSirenOn();
        } else {
            ALCameraDevice ioTDevice3 = cameraDeviceContext.getIoTDevice();
            zIsCameraHubSirenOn = ioTDevice3 != null ? ioTDevice3.isCameraHubSirenOn() : false;
        }
        observableBoolean.set(zIsCameraHubSirenOn);
        LiveData<String> map5 = Transformations.map(Y().I0(), new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.k
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubDetailViewModel.G0((SirenConfig) obj);
            }
        });
        kotlin.jvm.internal.j.g(map5, "map(mSettingRepository.s…mTypeString(type) }\n    }");
        this.sirenTypeLiveData = map5;
        LiveData<Integer> map6 = Transformations.map(liveDataG, new Function() { // from class: com.tplink.iot.devices.camerahub.viewmodel.l
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CameraHubDetailViewModel.M((List) obj);
            }
        });
        kotlin.jvm.internal.j.g(map6, "map(allChildDeviceListLi…lDevices?.size ?: 0\n    }");
        this.connectedDevicesCount = map6;
        this.sdCardStatusText = new ObservableField<>("");
        this.sdCardItemClickable = new ObservableBoolean(false);
        this.hasSdcard = new ObservableBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String B0(BaseALIoTDevice baseALIoTDevice) {
        return com.tplink.iot.Utils.iot.q.o(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(CameraHubDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.j0();
    }

    private final void E0() {
        MediatorLiveData<Boolean> mediatorLiveData = this.mSettingRedPointLiveData;
        LiveData<LatestFirmwareInfo> liveDataX = X().X();
        final yf0.l<LatestFirmwareInfo, pf0.j> lVar = new yf0.l<LatestFirmwareInfo, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel$setupSettingRedPointEvent$1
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
                MediatorLiveData mediatorLiveData2 = this.this$0.mSettingRedPointLiveData;
                boolean z11 = false;
                if (latestFirmwareInfo != null && latestFirmwareInfo.needToUpgrade()) {
                    z11 = true;
                }
                mediatorLiveData2.postValue(Boolean.valueOf(z11));
            }
        };
        mediatorLiveData.addSource(liveDataX, new Observer() { // from class: com.tplink.iot.devices.camerahub.viewmodel.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubDetailViewModel.F0(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String G0(SirenConfig sirenConfig) {
        String sirenType;
        if (sirenConfig == null || (sirenType = sirenConfig.getSirenType()) == null) {
            return null;
        }
        return AlarmTypeAdapter.INSTANCE.a(sirenType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean K(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer M(List list) {
        return Integer.valueOf(list != null ? list.size() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(int i11) {
        io.reactivex.disposables.b bVar = this.mGetSirenStatusDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        this.mGetSirenStatusDisposable = ze0.q.f1(i11, TimeUnit.SECONDS).B(new df0.a() { // from class: com.tplink.iot.devices.camerahub.viewmodel.c
            @Override // df0.a
            public final void run() {
                CameraHubDetailViewModel.O(this.f39763a);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(CameraHubDetailViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.j0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommonCameraHubRepository V() {
        return (CommonCameraHubRepository) this.mCommonRepository.getValue(this, X[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FirmwareManager W() {
        return (FirmwareManager) this.mFirmwareManager.getValue(this, X[3]);
    }

    private final FirmwareRepository X() {
        return (FirmwareRepository) this.mFirmwareRepository.getValue(this, X[0]);
    }

    private final CameraHubSettingRepository Y() {
        return (CameraHubSettingRepository) this.mSettingRepository.getValue(this, X[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String n0(@StringRes int textId) {
        String string = getApplication().getString(textId);
        kotlin.jvm.internal.j.g(string, "getApplication<Application>().getString(textId)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o0() {
        SdCardStatus status;
        SdCardInfoCache sdCardInfoCache = Y().getSettingsData().getSdCardInfoCache();
        if (sdCardInfoCache == null || (status = sdCardInfoCache.getStatus()) == null) {
            return;
        }
        this.hasSdcard.set(status != SdCardStatus.OFFLINE);
        if (kotlin.jvm.internal.j.c(SdCardStatus.FORMATTING.getRaw(), status.getRaw())) {
            z0();
        }
        switch (a.f39733a[status.ordinal()]) {
            case 1:
            case 2:
                this.sdCardStatusText.set(n0(R.string.setting_storage_not_enough_storage));
                break;
            case 3:
                this.sdCardStatusText.set(n0(R.string.device_setting_good));
                break;
            case 4:
                this.sdCardStatusText.set(n0(R.string.setting_no_sdcard));
                break;
            case 5:
                this.sdCardStatusText.set(n0(R.string.device_setting_formatting));
                break;
            case 6:
                this.sdCardStatusText.set(n0(R.string.setting_storage_unformatted));
                break;
            case 7:
                this.sdCardStatusText.set(n0(R.string.setting_storage_unidentified));
                break;
        }
        if (SdCardStatus.FULL == status && sdCardInfoCache.getLoopEnable()) {
            this.sdCardStatusText.set(n0(R.string.setting_loop_enable));
        }
        ObservableBoolean observableBoolean = this.sdCardItemClickable;
        String str = this.sdCardStatusText.get();
        observableBoolean.set(!(str == null || str.length() == 0));
        if (this.hasSdcard.get()) {
            return;
        }
        w10.c.o0(this.mDeviceIdMD5, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean r0(String str) {
        return Boolean.valueOf(!TextUtils.isEmpty(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean v0(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            return Boolean.valueOf(baseALIoTDevice.isSupportIoTCloud());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String y0(CameraHubDetailViewModel this$0, BaseALIoTDevice baseALIoTDevice) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return com.tplink.iot.Utils.iot.q.h(this$0.getApplication(), baseALIoTDevice != null ? baseALIoTDevice.getDeviceType() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceName() : null, baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }

    private final void z0() {
        io.reactivex.disposables.b bVar = this.mFormattingTimerDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        ze0.q<Long> qVarF1 = ze0.q.f1(3L, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel$refreshSdCardStatusDelay$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                this.this$0.d0();
            }
        };
        this.mFormattingTimerDisposable = qVarF1.G(new df0.g() { // from class: com.tplink.iot.devices.camerahub.viewmodel.n
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubDetailViewModel.A0(lVar, obj);
            }
        }).L0();
    }

    public final void C0(boolean z11) {
        SirenStatusParams sirenStatusParams = new SirenStatusParams(OptionSwitch.INSTANCE.fromBoolean(z11).getRaw(), null, null, null);
        io.reactivex.disposables.b bVar = this.mGetSirenStatusDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        Y().t1(sirenStatusParams).o0(bf0.a.a()).A(new df0.a() { // from class: com.tplink.iot.devices.camerahub.viewmodel.e
            @Override // df0.a
            public final void run() {
                CameraHubDetailViewModel.D0(this.f39765a);
            }
        }).L0();
    }

    public final ze0.q<Boolean> J() {
        ze0.q<LatestFirmwareInfo> qVarU = X().U();
        final CameraHubDetailViewModel$checkNeedToUpgradeHub$1 cameraHubDetailViewModel$checkNeedToUpgradeHub$1 = new yf0.l<LatestFirmwareInfo, Boolean>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel$checkNeedToUpgradeHub$1
            @Override // yf0.l
            public final Boolean invoke(LatestFirmwareInfo it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(it.needToUpgrade());
            }
        };
        ze0.q<Boolean> qVarT0 = qVarU.i0(new df0.l() { // from class: com.tplink.iot.devices.camerahub.viewmodel.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubDetailViewModel.K(cameraHubDetailViewModel$checkNeedToUpgradeHub$1, obj);
            }
        }).t0(Boolean.FALSE);
        kotlin.jvm.internal.j.g(qVarT0, "mFirmwareRepository.firm….onErrorReturnItem(false)");
        return qVarT0;
    }

    public final void L() {
        io.reactivex.disposables.b bVar = this.mGetSirenStatusDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        io.reactivex.disposables.b bVar2 = this.mFormattingTimerDisposable;
        if (bVar2 != null) {
            com.tplink.iot.Utils.extension.m.a(bVar2);
        }
    }

    public final LiveData<BaseALIoTDevice> P() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, X[4]);
    }

    public final LiveData<List<BaseALIoTDevice>> Q() {
        return this.allChildDeviceListLiveData;
    }

    public final LiveData<Integer> R() {
        return this.connectedDevicesCount;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final void T() {
        ze0.q<LatestFirmwareInfo> qVarU = X().U();
        final yf0.l<LatestFirmwareInfo, pf0.j> lVar = new yf0.l<LatestFirmwareInfo, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel$getLatestFirmwareInfo$1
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
                this.this$0.W().J(this.this$0.mDeviceIdMD5, latestFirmwareInfo);
            }
        };
        qVarU.G(new df0.g() { // from class: com.tplink.iot.devices.camerahub.viewmodel.f
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubDetailViewModel.U(lVar, obj);
            }
        }).L0();
    }

    public final LiveData<String> Z() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final LocalControlRefreshTimer.b getRefreshHelper() {
        return this.refreshHelper;
    }

    public final LiveData<String> b0() {
        return this.roomLocation;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final ObservableBoolean getSdCardItemClickable() {
        return this.sdCardItemClickable;
    }

    public final void d0() {
        ze0.q<Boolean> qVarY0 = Y().y0(this.mComponent);
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel$getSdCardStatus$1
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
                this.this$0.o0();
            }
        };
        qVarY0.G(new df0.g() { // from class: com.tplink.iot.devices.camerahub.viewmodel.a
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubDetailViewModel.e0(lVar, obj);
            }
        }).L0();
    }

    public final SdCardStatus f0() {
        SdCardInfoCache sdCardInfoCache = Y().getSettingsData().getSdCardInfoCache();
        if (sdCardInfoCache != null) {
            return sdCardInfoCache.getStatus();
        }
        return null;
    }

    public final ObservableField<String> g0() {
        return this.sdCardStatusText;
    }

    public final LiveData<Boolean> h0() {
        if (!this.mIsRedPointEventSet) {
            this.mIsRedPointEventSet = true;
            E0();
        }
        return this.mSettingRedPointLiveData;
    }

    public final void i0() {
        if (Y().P0().getValue() == null) {
            Y().G0().L0();
        } else {
            Y().E0().L0();
        }
    }

    public final void j0() {
        io.reactivex.disposables.b bVar = this.mGetSirenStatusDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        ze0.q<SirenStatusResult> qVarO0 = Y().J0().o0(bf0.a.a());
        final yf0.l<SirenStatusResult, pf0.j> lVar = new yf0.l<SirenStatusResult, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel$getSirenStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SirenStatusResult sirenStatusResult) {
                invoke2(sirenStatusResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SirenStatusResult sirenStatusResult) {
                if (!sirenStatusResult.isSirenOn() || sirenStatusResult.getTimeLeft() < 0) {
                    return;
                }
                this.this$0.N(sirenStatusResult.getTimeLeft());
            }
        };
        this.mGetSirenStatusDisposable = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devices.camerahub.viewmodel.b
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubDetailViewModel.k0(lVar, obj);
            }
        }).L0();
    }

    public final LiveData<SirenStatusResult> l0() {
        return this.sirenStatusLiveData;
    }

    public final LiveData<String> m0() {
        return this.sirenTypeLiveData;
    }

    public final void p0() {
        o0();
    }

    public final LiveData<Boolean> q0() {
        return this.isLocationVisible;
    }

    public final boolean s0() {
        TPCameraDeviceContext tPCameraDeviceContextY0 = TPIoTClientManager.Y0(this.mDeviceIdMD5);
        ALCameraDevice cameraDevice = tPCameraDeviceContextY0 != null ? tPCameraDeviceContextY0.getCameraDevice() : null;
        if (cameraDevice == null) {
            return true;
        }
        if (cameraDevice.isFirmwareSupportIoTCloud()) {
            if (cameraDevice.getThingDevice() == null) {
                return true;
            }
        } else if (cameraDevice.getCloudIoTDevice() == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public final ObservableBoolean getIsSirenOn() {
        return this.isSirenOn;
    }

    public final LiveData<Boolean> u0() {
        return this.isSupportIoTCloud;
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    public final ObservableBoolean getIsSupportSdCardComponent() {
        return this.isSupportSdCardComponent;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public final boolean getIsUserRoleTypeDevice() {
        return this.isUserRoleTypeDevice;
    }
}
