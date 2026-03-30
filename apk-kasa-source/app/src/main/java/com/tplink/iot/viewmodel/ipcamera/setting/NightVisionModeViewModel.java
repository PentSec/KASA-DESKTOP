package com.tplink.iot.viewmodel.ipcamera.setting;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.BatterySettingRepository;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.NightVisionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.BatteryPowerSave;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.DnSwitchCapability;
import com.tplink.libtapocameranetwork.model.DnSwitchMode;
import com.tplink.libtapocameranetwork.model.DnSwitchModeConfig;
import com.tplink.libtapocameranetwork.model.InfLampType;
import com.tplink.libtapocameranetwork.model.InfLampTypeCapability;
import com.tplink.libtapocameranetwork.model.NightVisionModeType;
import com.tplink.libtapocameranetwork.model.SettingCompositeV2;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NightVisionModeViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001c\u0012\b\u0010©\u0001\u001a\u00030¨\u0001\u0012\u0007\u0010ª\u0001\u001a\u00020.¢\u0006\u0006\b«\u0001\u0010¬\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0007J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\u0002J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u0002J\u000e\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0010J\u0017\u0010\u0015\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0016J\u0006\u0010\u0018\u001a\u00020\u0002J\u000e\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u0002J\u000e\u0010\u001e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u001dJ\u0006\u0010\u001f\u001a\u00020\u0002J\u0006\u0010 \u001a\u00020\tJ\u0006\u0010!\u001a\u00020\u0010J\u0006\u0010\"\u001a\u00020\u0010J\u0006\u0010#\u001a\u00020\u0010J\b\u0010$\u001a\u00020\u0002H\u0014R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010-\u001a\n +*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00105\u001a\n +*\u0004\u0018\u000102028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00109\u001a\n +*\u0004\u0018\u000106068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010=\u001a\n +*\u0004\u0018\u00010:0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010A\u001a\n +*\u0004\u0018\u00010>0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020\t0F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00060L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00100F8\u0006¢\u0006\f\n\u0004\bR\u0010H\u001a\u0004\bS\u0010JR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00100F8\u0006¢\u0006\f\n\u0004\bU\u0010H\u001a\u0004\bV\u0010JR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00100L8\u0006¢\u0006\f\n\u0004\bX\u0010N\u001a\u0004\bY\u0010PR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00100F8\u0006¢\u0006\f\n\u0004\b[\u0010H\u001a\u0004\b\\\u0010JR#\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060^0L8\u0006¢\u0006\f\n\u0004\b_\u0010N\u001a\u0004\b`\u0010PR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020\t0F8\u0006¢\u0006\f\n\u0004\bb\u0010H\u001a\u0004\bc\u0010JR\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0F8\u0006¢\u0006\f\n\u0004\be\u0010H\u001a\u0004\bf\u0010JR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\t0F8\u0006¢\u0006\f\n\u0004\bh\u0010H\u001a\u0004\bi\u0010JR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020\t0L8\u0006¢\u0006\f\n\u0004\bk\u0010N\u001a\u0004\bl\u0010PR\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020\t0F8\u0006¢\u0006\f\n\u0004\bn\u0010H\u001a\u0004\bo\u0010JR\u0017\u0010t\u001a\u00020q8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010x\u001a\u00020q8\u0006¢\u0006\f\n\u0004\bv\u0010s\u001a\u0004\bw\u0010uR\u0017\u0010{\u001a\u00020q8\u0006¢\u0006\f\n\u0004\by\u0010s\u001a\u0004\bz\u0010uR\u0017\u0010~\u001a\u00020q8\u0006¢\u0006\f\n\u0004\b|\u0010s\u001a\u0004\b}\u0010uR\u0019\u0010\u0081\u0001\u001a\u00020q8\u0006¢\u0006\r\n\u0004\b\u007f\u0010s\u001a\u0005\b\u0080\u0001\u0010uR\u001a\u0010\u0084\u0001\u001a\u00020q8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010s\u001a\u0005\b\u0083\u0001\u0010uR\u001a\u0010\u0087\u0001\u001a\u00020q8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010s\u001a\u0005\b\u0086\u0001\u0010uR\u001a\u0010\u008a\u0001\u001a\u00020q8\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010s\u001a\u0005\b\u0089\u0001\u0010uR#\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020%0\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001a\u0010\u0093\u0001\u001a\u00020q8\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010s\u001a\u0005\b\u0092\u0001\u0010uR\u001a\u0010\u0096\u0001\u001a\u00020q8\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010s\u001a\u0005\b\u0095\u0001\u0010uR\u0019\u0010\u0098\u0001\u001a\u00020q8\u0006¢\u0006\r\n\u0004\b\u001c\u0010s\u001a\u0005\b\u0097\u0001\u0010uR\u001c\u0010\u009d\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u000f\n\u0005\bo\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010\u009f\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u000f\n\u0005\bS\u0010\u009a\u0001\u001a\u0006\b\u009e\u0001\u0010\u009c\u0001R\u001c\u0010¡\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u000f\n\u0005\b\n\u0010\u009a\u0001\u001a\u0006\b \u0001\u0010\u009c\u0001R\u001c\u0010£\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u000f\n\u0005\b\u000b\u0010\u009a\u0001\u001a\u0006\b¢\u0001\u0010\u009c\u0001R\u001c\u0010¥\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u000f\n\u0005\b\u000e\u0010\u009a\u0001\u001a\u0006\b¤\u0001\u0010\u009c\u0001R\u001c\u0010§\u0001\u001a\u00030\u0099\u00018\u0006¢\u0006\u000f\n\u0005\b\b\u0010\u009a\u0001\u001a\u0006\b¦\u0001\u0010\u009c\u0001¨\u0006\u00ad\u0001"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/NightVisionModeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "Q0", "s1", "j1", "Lcom/tplink/libtapocameranetwork/model/NightVisionModeType;", "type", "y1", "", "p1", "v1", RtspHeaders.Values.MODE, "O1", "x1", "e1", "", FirebaseAnalytics.Param.LEVEL, "T1", "seekbarLevel", "E1", "B0", "(Ljava/lang/Integer;)I", "C0", "D0", "Lcom/tplink/libtapocameranetwork/model/InfLampType;", "lampType", "J1", "p0", "Lcom/tplink/libtapocameranetwork/model/DnSwitchMode;", "z1", "t1", "r1", "l0", "m0", "X0", "onCleared", "", "a", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "tag", "kotlin.jvm.PlatformType", "b", "mDeiceIDMD5", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "c", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "mCameraDeviceContext", "Lcom/tplink/libtapocameraapi/repo/NightVisionRepository;", "d", "Lcom/tplink/libtapocameraapi/repo/NightVisionRepository;", "nightVisionRepository", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "e", "Lcom/tplink/libtapocameraapi/repo/CameraSettingRepository;", "cameraSettingRepository", "Lcom/tplink/libtapocameraapi/repo/CommonCameraRepository;", "f", "Lcom/tplink/libtapocameraapi/repo/CommonCameraRepository;", "commonCameraRepository", "Lcom/tplink/libtapocameraapi/repo/BatterySettingRepository;", "g", "Lcom/tplink/libtapocameraapi/repo/BatterySettingRepository;", "batterySettingRepository", "Lio/reactivex/disposables/a;", "i", "Lio/reactivex/disposables/a;", "compositeDisposable", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "q1", "()Landroidx/lifecycle/MutableLiveData;", "isLoading", "Landroidx/lifecycle/MediatorLiveData;", "o", "Landroidx/lifecycle/MediatorLiveData;", "W0", "()Landroidx/lifecycle/MediatorLiveData;", "selectedModeLiveData", "p", "i1", "whiteLampLevelLiveData", "q", "getBatCamWhiteLampLevelLiveData", "batCamWhiteLampLevelLiveData", "r", "k0", "batCamInfIntensityLevelForSeekbar", "s", "V0", "seekbarProgressColor", "", "v", "P0", "modeTypesLiveData", "w", "x0", "errorLiveData", "x", "d1", "supportIntensity", "y", "a1", "smartTopTipInvisibleLiveData", "z", "U0", "powerSaveModeLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "b1", "starNightModeLiveData", "Landroidx/databinding/ObservableBoolean;", "B", "Landroidx/databinding/ObservableBoolean;", "isBatCamera", "()Landroidx/databinding/ObservableBoolean;", "H", "c1", "supportInfraredNightVisionDistance", "I", "K0", "infraredNightVisionMode", "L", "Z0", "smartNightVisionMode", "M", "z0", "fullColorNightVisionMode", "P", "w0", "doorbellNightVisionMode", "Q", "O0", "lampTypeNear", ExifInterface.LONGITUDE_WEST, "N0", "lampTypeFar", "Landroidx/databinding/ObservableField;", "X", "Landroidx/databinding/ObservableField;", "M0", "()Landroidx/databinding/ObservableField;", "lampTypeDescription", "Y", "v0", "dnSwitchModeView", "Z", "n0", "dnInfraredMode", "o0", "dnStarLightMode", "Landroidx/databinding/ObservableInt;", "Landroidx/databinding/ObservableInt;", "L0", "()Landroidx/databinding/ObservableInt;", "infraredNightVisionTitle", "J0", "infraredNightVisionDescription", "getSmartNightVisionTitle", "smartNightVisionTitle", "Y0", "smartNightVisionDescription", "A0", "fullColorNightVisionTitle", "y0", "fullColorNightVisionDescription", "Landroid/app/Application;", "application", "cameraDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NightVisionModeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> starNightModeLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ObservableBoolean isBatCamera;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ObservableBoolean supportInfraredNightVisionDistance;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final ObservableBoolean infraredNightVisionMode;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final ObservableBoolean smartNightVisionMode;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final ObservableBoolean fullColorNightVisionMode;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final ObservableBoolean doorbellNightVisionMode;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final ObservableBoolean lampTypeNear;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final ObservableBoolean lampTypeFar;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final ObservableField<String> lampTypeDescription;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final ObservableBoolean dnSwitchModeView;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final ObservableBoolean dnInfraredMode;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeiceIDMD5;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt infraredNightVisionTitle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TPCameraDeviceContext mCameraDeviceContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final NightVisionRepository nightVisionRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final CameraSettingRepository cameraSettingRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final CommonCameraRepository commonCameraRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final BatterySettingRepository batterySettingRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt infraredNightVisionDescription;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isLoading;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<NightVisionModeType> selectedModeLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> whiteLampLevelLiveData;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean dnStarLightMode;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt smartNightVisionTitle;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> batCamWhiteLampLevelLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Integer> batCamInfIntensityLevelForSeekbar;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> seekbarProgressColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<NightVisionModeType>> modeTypesLiveData;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt smartNightVisionDescription;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> errorLiveData;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> supportIntensity;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt fullColorNightVisionTitle;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> smartTopTipInvisibleLiveData;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt fullColorNightVisionDescription;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> powerSaveModeLiveData;

    /* JADX INFO: compiled from: NightVisionModeViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f60227b;

        static {
            int[] iArr = new int[DeviceModel.values().length];
            try {
                iArr[DeviceModel.CAMERA_C420.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceModel.CAMERA_DOORBELL_D230.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f60226a = iArr;
            int[] iArr2 = new int[NightVisionModeType.values().length];
            try {
                iArr2[NightVisionModeType.INFRARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[NightVisionModeType.FULL_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[NightVisionModeType.SMART.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[NightVisionModeType.DOORBELL.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f60227b = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NightVisionModeViewModel(Application application, TPCameraDeviceContext cameraDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        String simpleName = NightVisionModeViewModel.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "NightVisionModeViewModel::class.java.simpleName");
        this.tag = simpleName;
        String deviceIdMD5 = cameraDeviceContext.getDeviceIdMD5();
        this.mDeiceIDMD5 = deviceIdMD5;
        this.mCameraDeviceContext = cameraDeviceContext;
        NightVisionRepository nightVisionRepository = (NightVisionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, NightVisionRepository.class);
        this.nightVisionRepository = nightVisionRepository;
        this.cameraSettingRepository = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CameraSettingRepository.class);
        this.commonCameraRepository = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, CommonCameraRepository.class);
        this.batterySettingRepository = (BatterySettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, BatterySettingRepository.class);
        this.compositeDisposable = new io.reactivex.disposables.a();
        this.isLoading = new MutableLiveData<>();
        this.selectedModeLiveData = new MediatorLiveData<>();
        this.whiteLampLevelLiveData = new MutableLiveData<>();
        this.batCamWhiteLampLevelLiveData = new MutableLiveData<>();
        this.batCamInfIntensityLevelForSeekbar = new MediatorLiveData<>();
        this.seekbarProgressColor = new MutableLiveData<>();
        this.modeTypesLiveData = new MediatorLiveData<>();
        this.errorLiveData = new MutableLiveData<>();
        this.supportIntensity = nightVisionRepository.V0();
        this.smartTopTipInvisibleLiveData = new MutableLiveData<>();
        this.powerSaveModeLiveData = new MediatorLiveData<>();
        this.starNightModeLiveData = new MutableLiveData<>();
        this.isBatCamera = new ObservableBoolean(true);
        this.supportInfraredNightVisionDistance = new ObservableBoolean(false);
        this.infraredNightVisionMode = new ObservableBoolean(false);
        this.smartNightVisionMode = new ObservableBoolean(false);
        this.fullColorNightVisionMode = new ObservableBoolean(false);
        this.doorbellNightVisionMode = new ObservableBoolean(false);
        this.lampTypeNear = new ObservableBoolean(false);
        this.lampTypeFar = new ObservableBoolean(false);
        this.lampTypeDescription = new ObservableField<>();
        this.dnSwitchModeView = new ObservableBoolean(false);
        this.dnInfraredMode = new ObservableBoolean(false);
        this.dnStarLightMode = new ObservableBoolean(false);
        ObservableInt observableInt = new ObservableInt();
        this.infraredNightVisionTitle = observableInt;
        ObservableInt observableInt2 = new ObservableInt();
        this.infraredNightVisionDescription = observableInt2;
        this.smartNightVisionTitle = new ObservableInt();
        ObservableInt observableInt3 = new ObservableInt();
        this.smartNightVisionDescription = observableInt3;
        ObservableInt observableInt4 = new ObservableInt();
        this.fullColorNightVisionTitle = observableInt4;
        ObservableInt observableInt5 = new ObservableInt();
        this.fullColorNightVisionDescription = observableInt5;
        ALCameraDevice cameraDevice = cameraDeviceContext.getCameraDevice();
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(cameraDevice != null ? cameraDevice.getDeviceModel() : null);
        if ((deviceModelFromValue == null ? -1 : a.f60226a[deviceModelFromValue.ordinal()]) == 1) {
            observableInt.set(R.string.camera_setting_night_vision_white_black_mode);
            observableInt2.set(R.string.camera_setting_night_vision_black_white_tip);
            observableInt4.set(R.string.camera_setting_night_vision_color_mode);
            observableInt5.set(R.string.camera_setting_night_vision_color_mode_tip);
            observableInt3.set(R.string.camera_setting_night_vision_smart_mode_tip);
            return;
        }
        observableInt.set(R.string.camera_setting_night_vision_infrared);
        observableInt2.set(R.string.camera_setting_night_vision_infrared_tip);
        observableInt4.set(R.string.camera_setting_night_vision_full_color);
        observableInt5.set(R.string.whitelamp_full_color_night_vision_hint);
        observableInt3.set(R.string.camera_setting_night_vision_smart_tip_V2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D1(NightVisionModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t E0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G1(NightVisionModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(NightVisionModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N1(NightVisionModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0() {
        ze0.q<Boolean> qVarO0 = this.nightVisionRepository.O0();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getNightVisionModeConfig$1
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
                this.this$0.q1().postValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarA = qVarO0.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ed
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.R0(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.fd
            @Override // df0.a
            public final void run() {
                NightVisionModeViewModel.S0(this.f60983a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getNightVisionModeConfig$3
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
                this.this$0.W0().postValue(this.this$0.nightVisionRepository.getNightVisionMode());
            }
        };
        qVarA.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.gd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.T0(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S0(NightVisionModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S1(NightVisionModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V1(NightVisionModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(NightVisionModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean q0(yf0.p tmp0, Object obj, Object obj2) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.mo6invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s1() {
        String strY0 = this.nightVisionRepository.getWhitLampLevel();
        Integer numK = strY0 != null ? kotlin.text.s.k(strY0) : null;
        if (numK != null) {
            numK.intValue();
            this.whiteLampLevelLiveData.postValue(numK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(NightVisionModeViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public final ObservableInt getFullColorNightVisionTitle() {
        return this.fullColorNightVisionTitle;
    }

    public final int B0(Integer level) {
        if (level != null && level.intValue() == 1) {
            return 1;
        }
        return ((level != null && level.intValue() == 3) || level == null || level.intValue() != 5) ? 2 : 3;
    }

    public final int C0(Integer seekbarLevel) {
        if (seekbarLevel != null && seekbarLevel.intValue() == 1) {
            return 1;
        }
        return ((seekbarLevel != null && seekbarLevel.intValue() == 2) || seekbarLevel == null || seekbarLevel.intValue() != 3) ? 3 : 5;
    }

    public final void D0() {
        ze0.q qVarH0 = ze0.q.h0(1);
        final yf0.l<Integer, ze0.t<? extends Boolean>> lVar = new yf0.l<Integer, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getInfLampSetting$disposable$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(Integer num) {
                kotlin.jvm.internal.j.h(num, "<anonymous parameter 0>");
                if (g80.i.j(this.this$0.nightVisionRepository.W0())) {
                    return this.this$0.nightVisionRepository.H0();
                }
                if (g80.i.j(this.this$0.nightVisionRepository.V0())) {
                    return this.this$0.nightVisionRepository.C0();
                }
                ze0.q qVarH02 = ze0.q.h0(Boolean.FALSE);
                kotlin.jvm.internal.j.g(qVarH02, "{\n                      …                        }");
                return qVarH02;
            }
        };
        ze0.q qVarP = qVarH0.P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.yc
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionModeViewModel.E0(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getInfLampSetting$disposable$2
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
                String value;
                if (g80.i.j(this.this$0.nightVisionRepository.W0())) {
                    String value2 = InfLampType.FAR.getValue();
                    InfLampType infLampType = this.this$0.nightVisionRepository.getInfLampType();
                    if (infLampType == null || (value = infLampType.getValue()) == null) {
                        value = "";
                    }
                    boolean zC = kotlin.jvm.internal.j.c(value2, value);
                    this.this$0.getLampTypeFar().set(zC);
                    this.this$0.getLampTypeNear().set(!zC);
                    if (zC) {
                        this.this$0.M0().set(this.this$0.getApplication().getResources().getString(R.string.night_version_far_description));
                    } else {
                        this.this$0.M0().set(this.this$0.getApplication().getResources().getString(R.string.night_vision_near_description));
                    }
                }
            }
        };
        ze0.q qVarG = qVarP.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ad
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.F0(lVar2, obj);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar3 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getInfLampSetting$disposable$3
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
                this.this$0.q1().postValue(Boolean.TRUE);
            }
        };
        ze0.q qVarH = qVarG.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.bd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.G0(lVar3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar4 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getInfLampSetting$disposable$4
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
                this.this$0.x0().postValue(Boolean.TRUE);
            }
        };
        this.compositeDisposable.c(qVarH.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.cd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.H0(lVar4, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.dd
            @Override // df0.a
            public final void run() {
                NightVisionModeViewModel.I0(this.f60896a);
            }
        }).L0());
    }

    public final void E1(int i11) {
        Integer value = this.batCamInfIntensityLevelForSeekbar.getValue();
        if (value != null && value.intValue() == i11) {
            return;
        }
        ze0.q<Boolean> qVarB1 = this.nightVisionRepository.B1(i11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setInfLampIntensity$1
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
                this.this$0.q1().postValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarA = qVarB1.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pc
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.F1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.qc
            @Override // df0.a
            public final void run() {
                NightVisionModeViewModel.G1(this.f61444a);
            }
        });
        final NightVisionModeViewModel$setInfLampIntensity$3 nightVisionModeViewModel$setInfLampIntensity$3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setInfLampIntensity$3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }
        };
        ze0.q<Boolean> qVarG = qVarA.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.rc
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.H1(nightVisionModeViewModel$setInfLampIntensity$3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setInfLampIntensity$4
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
                this.this$0.x0().postValue(Boolean.TRUE);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.sc
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.I1(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: renamed from: J0, reason: from getter */
    public final ObservableInt getInfraredNightVisionDescription() {
        return this.infraredNightVisionDescription;
    }

    public final void J1(InfLampType lampType) {
        kotlin.jvm.internal.j.h(lampType, "lampType");
        ze0.q<Boolean> qVarF1 = this.nightVisionRepository.F1(lampType);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setInfLampType$disposable$1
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
                this.this$0.q1().postValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarH = qVarF1.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.md
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.K1(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setInfLampType$disposable$2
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
                String value;
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    String value2 = InfLampType.FAR.getValue();
                    InfLampType infLampType = this.this$0.nightVisionRepository.getInfLampType();
                    if (infLampType == null || (value = infLampType.getValue()) == null) {
                        value = "";
                    }
                    boolean zC = kotlin.jvm.internal.j.c(value2, value);
                    this.this$0.getLampTypeFar().set(zC);
                    this.this$0.getLampTypeNear().set(!zC);
                    if (zC) {
                        this.this$0.M0().set(this.this$0.getApplication().getResources().getString(R.string.night_version_far_description));
                    } else {
                        this.this$0.M0().set(this.this$0.getApplication().getResources().getString(R.string.night_vision_near_description));
                    }
                }
            }
        };
        ze0.q<Boolean> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.nd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.L1(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setInfLampType$disposable$3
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
                this.this$0.x0().postValue(Boolean.TRUE);
            }
        };
        this.compositeDisposable.c(qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.od
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.M1(lVar3, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.pd
            @Override // df0.a
            public final void run() {
                NightVisionModeViewModel.N1(this.f61376a);
            }
        }).L0());
    }

    /* JADX INFO: renamed from: K0, reason: from getter */
    public final ObservableBoolean getInfraredNightVisionMode() {
        return this.infraredNightVisionMode;
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public final ObservableInt getInfraredNightVisionTitle() {
        return this.infraredNightVisionTitle;
    }

    public final ObservableField<String> M0() {
        return this.lampTypeDescription;
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public final ObservableBoolean getLampTypeFar() {
        return this.lampTypeFar;
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public final ObservableBoolean getLampTypeNear() {
        return this.lampTypeNear;
    }

    public final void O1(NightVisionModeType mode) {
        kotlin.jvm.internal.j.h(mode, "mode");
        if (this.nightVisionRepository.getNightVisionMode() == mode) {
            return;
        }
        ze0.q<Boolean> qVarK1 = this.nightVisionRepository.K1(mode);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setMode$1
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
                this.this$0.q1().postValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarH = qVarK1.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ud
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.P1(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setMode$2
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
                this.this$0.W0().postValue(this.this$0.nightVisionRepository.getNightVisionMode());
            }
        };
        ze0.q<Boolean> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.wd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.Q1(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setMode$3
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
                this.this$0.x0().postValue(Boolean.TRUE);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.xd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.R1(lVar3, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.yd
            @Override // df0.a
            public final void run() {
                NightVisionModeViewModel.S1(this.f61664a);
            }
        }).L0();
    }

    public final MediatorLiveData<List<NightVisionModeType>> P0() {
        return this.modeTypesLiveData;
    }

    public final void T1(final int i11) {
        Integer value = this.whiteLampLevelLiveData.getValue();
        if (value != null && value.intValue() == i11) {
            return;
        }
        ze0.q<Boolean> qVarQ1 = this.nightVisionRepository.Q1(i11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setWhiteLampConfig$1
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
                this.this$0.q1().postValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarA = qVarQ1.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.qd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.U1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.rd
            @Override // df0.a
            public final void run() {
                NightVisionModeViewModel.V1(this.f61466a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setWhiteLampConfig$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.i1().postValue(Integer.valueOf(i11));
            }
        };
        ze0.q<Boolean> qVarG = qVarA.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.sd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.W1(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setWhiteLampConfig$4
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
                this.this$0.s1();
                this.this$0.x0().postValue(Boolean.TRUE);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.td
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.X1(lVar3, obj);
            }
        }).L0();
    }

    public final MediatorLiveData<Boolean> U0() {
        return this.powerSaveModeLiveData;
    }

    public final MutableLiveData<Integer> V0() {
        return this.seekbarProgressColor;
    }

    public final MediatorLiveData<NightVisionModeType> W0() {
        return this.selectedModeLiveData;
    }

    public final int X0() {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.mDeiceIDMD5).getCameraDevice();
        if (cameraDevice == null) {
            return R.mipmap.smart_night_vision;
        }
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(cameraDevice.getModel());
        int i11 = deviceModelFromValue == null ? -1 : a.f60226a[deviceModelFromValue.ordinal()];
        return i11 != 1 ? i11 != 2 ? R.mipmap.smart_night_vision : R.mipmap.smart_night_vision_image_d230 : R.mipmap.smart_night_vision_image;
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final ObservableInt getSmartNightVisionDescription() {
        return this.smartNightVisionDescription;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final ObservableBoolean getSmartNightVisionMode() {
        return this.smartNightVisionMode;
    }

    public final MutableLiveData<Boolean> a1() {
        return this.smartTopTipInvisibleLiveData;
    }

    public final MutableLiveData<Boolean> b1() {
        return this.starNightModeLiveData;
    }

    /* JADX INFO: renamed from: c1, reason: from getter */
    public final ObservableBoolean getSupportInfraredNightVisionDistance() {
        return this.supportInfraredNightVisionDistance;
    }

    public final MutableLiveData<Boolean> d1() {
        return this.supportIntensity;
    }

    public final void e1() {
        ze0.q<Boolean> qVarA1 = this.nightVisionRepository.a1();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getWhiteLampConfig$1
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
                this.this$0.q1().postValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarA = qVarA1.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.be
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.f1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ce
            @Override // df0.a
            public final void run() {
                NightVisionModeViewModel.g1(this.f60877a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getWhiteLampConfig$3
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
                this.this$0.s1();
            }
        };
        qVarA.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.de
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.h1(lVar2, obj);
            }
        }).L0();
    }

    public final MutableLiveData<Integer> i1() {
        return this.whiteLampLevelLiveData;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @SuppressLint({"CheckResult"})
    public final void j1() {
        String value;
        List<String> infLampTypeRange;
        MediatorLiveData<Boolean> mediatorLiveData = this.powerSaveModeLiveData;
        MutableLiveData<BatteryPowerSave> mutableLiveData = this.batterySettingRepository.f65931d;
        final yf0.l<BatteryPowerSave, pf0.j> lVar = new yf0.l<BatteryPowerSave, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$init$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BatteryPowerSave batteryPowerSave) {
                invoke2(batteryPowerSave);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BatteryPowerSave batteryPowerSave) {
                this.this$0.U0().postValue(Boolean.valueOf(this.this$0.p1()));
            }
        };
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.oc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeViewModel.k1(lVar, obj);
            }
        });
        ALCameraDevice cameraDevice = this.mCameraDeviceContext.getCameraDevice();
        CameraComponent cameraComponent = cameraDevice != null ? cameraDevice.getCameraComponent() : null;
        if (cameraComponent != null) {
            int size = 0;
            this.supportInfraredNightVisionDistance.set(cameraComponent.isSupportInfLamp() && !cameraComponent.isSupportNightVision());
            if (!cameraComponent.isSupportDnSwitchMode()) {
                if (this.nightVisionRepository.getNightVisionMode() == null || this.nightVisionRepository.T0().size() <= 0) {
                    MediatorLiveData<NightVisionModeType> mediatorLiveData2 = this.selectedModeLiveData;
                    MutableLiveData<NightVisionModeType> mutableLiveDataS0 = this.nightVisionRepository.S0();
                    final yf0.l<NightVisionModeType, pf0.j> lVar2 = new yf0.l<NightVisionModeType, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$init$2
                        {
                            super(1);
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ pf0.j invoke(NightVisionModeType nightVisionModeType) {
                            invoke2(nightVisionModeType);
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(NightVisionModeType nightVisionModeType) {
                            this.this$0.W0().postValue(nightVisionModeType);
                        }
                    };
                    mediatorLiveData2.addSource(mutableLiveDataS0, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.zc
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            NightVisionModeViewModel.l1(lVar2, obj);
                        }
                    });
                    MediatorLiveData<List<NightVisionModeType>> mediatorLiveData3 = this.modeTypesLiveData;
                    MutableLiveData<List<NightVisionModeType>> mutableLiveDataU0 = this.nightVisionRepository.U0();
                    final yf0.l<List<? extends NightVisionModeType>, pf0.j> lVar3 = new yf0.l<List<? extends NightVisionModeType>, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$init$3
                        {
                            super(1);
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends NightVisionModeType> list) {
                            invoke2(list);
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(List<? extends NightVisionModeType> list) {
                            this.this$0.P0().postValue(list);
                        }
                    };
                    mediatorLiveData3.addSource(mutableLiveDataU0, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.kd
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            NightVisionModeViewModel.m1(lVar3, obj);
                        }
                    });
                    this.nightVisionRepository.J0().L0();
                    ze0.q<Boolean> qVarO0 = this.nightVisionRepository.O0();
                    final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$init$4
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
                            this.this$0.t1();
                        }
                    };
                    qVarO0.M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.vd
                        @Override // df0.g
                        public final void accept(Object obj) {
                            NightVisionModeViewModel.n1(lVar4, obj);
                        }
                    });
                } else {
                    this.selectedModeLiveData.postValue(this.nightVisionRepository.getNightVisionMode());
                    this.modeTypesLiveData.postValue(this.nightVisionRepository.T0());
                    MutableLiveData<Integer> mutableLiveData2 = this.whiteLampLevelLiveData;
                    String strY0 = this.nightVisionRepository.getWhitLampLevel();
                    mutableLiveData2.postValue(strY0 != null ? Integer.valueOf(Integer.parseInt(strY0)) : null);
                }
                MediatorLiveData<Integer> mediatorLiveData4 = this.batCamInfIntensityLevelForSeekbar;
                MutableLiveData<Integer> mutableLiveDataP0 = this.nightVisionRepository.p0();
                final yf0.l<Integer, pf0.j> lVar5 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$init$5
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                        invoke2(num);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Integer num) {
                        this.this$0.k0().postValue(num);
                        this.this$0.V0().postValue(num);
                    }
                };
                mediatorLiveData4.addSource(mutableLiveDataP0, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.zd
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        NightVisionModeViewModel.o1(lVar5, obj);
                    }
                });
                return;
            }
            String value2 = DnSwitchMode.STAR_LIGHT.getValue();
            DnSwitchModeConfig dnSwitchModeConfigU0 = this.nightVisionRepository.getDnSwitchModeConfig();
            boolean zEquals = TextUtils.equals(value2, dnSwitchModeConfigU0 != null ? dnSwitchModeConfigU0.getDnSwitchMode() : null);
            this.starNightModeLiveData.postValue(Boolean.valueOf(zEquals));
            this.dnInfraredMode.set(!zEquals);
            this.dnStarLightMode.set(zEquals);
            InfLampTypeCapability infLampTypeCapabilityB0 = this.nightVisionRepository.getInfLampCapability();
            if (infLampTypeCapabilityB0 != null && (infLampTypeRange = infLampTypeCapabilityB0.getInfLampTypeRange()) != null) {
                size = infLampTypeRange.size();
            }
            if (size != 0) {
                String value3 = InfLampType.FAR.getValue();
                InfLampType infLampTypeG0 = this.nightVisionRepository.getInfLampType();
                if (infLampTypeG0 == null || (value = infLampTypeG0.getValue()) == null) {
                    value = "";
                }
                boolean zC = kotlin.jvm.internal.j.c(value3, value);
                this.lampTypeFar.set(zC);
                this.lampTypeNear.set(!zC);
                if (zC) {
                    this.lampTypeDescription.set(getApplication().getResources().getString(R.string.night_version_far_description));
                } else {
                    this.lampTypeDescription.set(getApplication().getResources().getString(R.string.night_vision_near_description));
                }
            }
        }
    }

    public final MediatorLiveData<Integer> k0() {
        return this.batCamInfIntensityLevelForSeekbar;
    }

    public final int l0() {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.mDeiceIDMD5).getCameraDevice();
        if (cameraDevice == null) {
            return R.mipmap.common_infrared_night_vision;
        }
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(cameraDevice.getModel());
        int i11 = deviceModelFromValue == null ? -1 : a.f60226a[deviceModelFromValue.ordinal()];
        return (i11 == 1 || i11 == 2) ? R.mipmap.black_and_white_night_vision_image : R.mipmap.common_infrared_night_vision;
    }

    public final int m0() {
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(this.mDeiceIDMD5).getCameraDevice();
        if (cameraDevice == null) {
            return R.mipmap.full_color_night_vision;
        }
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(cameraDevice.getModel());
        return (deviceModelFromValue == null ? -1 : a.f60226a[deviceModelFromValue.ordinal()]) == 1 ? R.mipmap.color_night_vision_image : R.mipmap.full_color_night_vision;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public final ObservableBoolean getDnInfraredMode() {
        return this.dnInfraredMode;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public final ObservableBoolean getDnStarLightMode() {
        return this.dnStarLightMode;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.powerSaveModeLiveData.removeSource(this.batterySettingRepository.f65931d);
        this.compositeDisposable.dispose();
        this.compositeDisposable.e();
    }

    public final void p0() {
        this.dnSwitchModeView.set(true);
        ze0.q<Boolean> qVarR0 = this.nightVisionRepository.r0();
        ze0.q<Boolean> qVarV0 = this.nightVisionRepository.v0();
        final NightVisionModeViewModel$getDnSwitchModeSetting$disposable$1 nightVisionModeViewModel$getDnSwitchModeSetting$disposable$1 = new yf0.p<Boolean, Boolean, Boolean>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getDnSwitchModeSetting$disposable$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Boolean mo6invoke(Boolean res1, Boolean res2) {
                kotlin.jvm.internal.j.h(res1, "res1");
                kotlin.jvm.internal.j.h(res2, "res2");
                return Boolean.valueOf(res1.booleanValue() && res2.booleanValue());
            }
        };
        ze0.q qVarM1 = ze0.q.m1(qVarR0, qVarV0, new df0.c() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.tc
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return NightVisionModeViewModel.q0(nightVisionModeViewModel$getDnSwitchModeSetting$disposable$1, obj, obj2);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getDnSwitchModeSetting$disposable$2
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
                this.this$0.q1().postValue(Boolean.TRUE);
            }
        };
        ze0.q qVarH = qVarM1.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.uc
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.r0(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getDnSwitchModeSetting$disposable$3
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
                if (it.booleanValue()) {
                    String value = DnSwitchMode.STAR_LIGHT.getValue();
                    DnSwitchModeConfig dnSwitchModeConfig = this.this$0.nightVisionRepository.getDnSwitchModeConfig();
                    boolean zEquals = TextUtils.equals(value, dnSwitchModeConfig != null ? dnSwitchModeConfig.getDnSwitchMode() : null);
                    this.this$0.b1().postValue(Boolean.valueOf(zEquals));
                    this.this$0.getDnInfraredMode().set(!zEquals);
                    this.this$0.getDnStarLightMode().set(zEquals);
                }
            }
        };
        ze0.q qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.vc
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.s0(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$getDnSwitchModeSetting$disposable$4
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
                this.this$0.x0().postValue(Boolean.TRUE);
            }
        };
        this.compositeDisposable.c(qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.wc
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.t0(lVar3, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.xc
            @Override // df0.a
            public final void run() {
                NightVisionModeViewModel.u0(this.f61645a);
            }
        }).L0());
    }

    public final boolean p1() {
        return this.batterySettingRepository.e0();
    }

    public final MutableLiveData<Boolean> q1() {
        return this.isLoading;
    }

    public final boolean r1() {
        DnSwitchCapability dnSwitchCapabilityQ0 = this.nightVisionRepository.getDnSwitchCapability();
        return (dnSwitchCapabilityQ0 != null ? dnSwitchCapabilityQ0.getDnSwitchModeRange() : null) != null;
    }

    public final void t1() {
        if (this.cameraSettingRepository.I0()) {
            this.smartTopTipInvisibleLiveData.postValue(Boolean.TRUE);
            return;
        }
        CameraSettingRepository cameraSettingRepository = this.cameraSettingRepository;
        ALCameraDevice cameraDevice = this.mCameraDeviceContext.getCameraDevice();
        ze0.q<SettingCompositeV2> qVarC0 = cameraSettingRepository.C0(cameraDevice != null ? cameraDevice.getCameraComponent() : null);
        final yf0.l<SettingCompositeV2, pf0.j> lVar = new yf0.l<SettingCompositeV2, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$loadDetectStatus$disposable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SettingCompositeV2 settingCompositeV2) {
                invoke2(settingCompositeV2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SettingCompositeV2 settingCompositeV2) {
                MutableLiveData<Boolean> mutableLiveDataA1 = this.this$0.a1();
                boolean z11 = true;
                if (!this.this$0.cameraSettingRepository.I0()) {
                    NightVisionModeType value = this.this$0.W0().getValue();
                    if (value != null && value.equals(NightVisionModeType.SMART)) {
                        z11 = false;
                    }
                }
                mutableLiveDataA1.postValue(Boolean.valueOf(z11));
            }
        };
        this.compositeDisposable.c(qVarC0.M0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ae
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.u1(lVar, obj);
            }
        }));
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final ObservableBoolean getDnSwitchModeView() {
        return this.dnSwitchModeView;
    }

    public final void v1() {
        D0();
        ze0.q<CameraComponent> qVarV1 = this.commonCameraRepository.V1();
        final yf0.l<CameraComponent, pf0.j> lVar = new yf0.l<CameraComponent, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$refreshConfig$disposable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CameraComponent cameraComponent) {
                invoke2(cameraComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CameraComponent cameraComponent) {
                if (cameraComponent.isSupportDnSwitchMode()) {
                    this.this$0.p0();
                } else {
                    this.this$0.Q0();
                }
            }
        };
        this.compositeDisposable.c(qVarV1.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ee
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.w1(lVar, obj);
            }
        }).L0());
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    public final ObservableBoolean getDoorbellNightVisionMode() {
        return this.doorbellNightVisionMode;
    }

    public final MutableLiveData<Boolean> x0() {
        return this.errorLiveData;
    }

    public final void x1() {
        e1();
    }

    /* JADX INFO: renamed from: y0, reason: from getter */
    public final ObservableInt getFullColorNightVisionDescription() {
        return this.fullColorNightVisionDescription;
    }

    public final void y1(NightVisionModeType type) {
        kotlin.jvm.internal.j.h(type, "type");
        int i11 = a.f60227b[type.ordinal()];
        if (i11 == 1) {
            this.infraredNightVisionMode.set(true);
            this.fullColorNightVisionMode.set(false);
            this.smartNightVisionMode.set(false);
            this.doorbellNightVisionMode.set(false);
            return;
        }
        if (i11 == 2) {
            this.infraredNightVisionMode.set(false);
            this.fullColorNightVisionMode.set(true);
            this.smartNightVisionMode.set(false);
            this.doorbellNightVisionMode.set(false);
            return;
        }
        if (i11 == 3) {
            this.infraredNightVisionMode.set(false);
            this.fullColorNightVisionMode.set(false);
            this.smartNightVisionMode.set(true);
            this.doorbellNightVisionMode.set(false);
            return;
        }
        if (i11 != 4) {
            return;
        }
        this.infraredNightVisionMode.set(false);
        this.fullColorNightVisionMode.set(false);
        this.smartNightVisionMode.set(false);
        this.doorbellNightVisionMode.set(true);
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    public final ObservableBoolean getFullColorNightVisionMode() {
        return this.fullColorNightVisionMode;
    }

    public final void z1(final DnSwitchMode mode) {
        kotlin.jvm.internal.j.h(mode, "mode");
        ze0.q<Boolean> qVarT1 = this.nightVisionRepository.t1(mode);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setDnSwitchModeConfig$disposable$1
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
                this.this$0.q1().postValue(Boolean.TRUE);
            }
        };
        ze0.q<Boolean> qVarH = qVarT1.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.hd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.A1(lVar, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setDnSwitchModeConfig$disposable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                if (it.booleanValue()) {
                    DnSwitchMode dnSwitchMode = DnSwitchMode.STAR_LIGHT;
                    this.b1().postValue(Boolean.valueOf(dnSwitchMode == mode));
                    this.getDnStarLightMode().set(dnSwitchMode == mode);
                    this.getDnInfraredMode().set(dnSwitchMode != mode);
                }
            }
        };
        ze0.q<Boolean> qVarG = qVarH.G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.id
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.B1(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel$setDnSwitchModeConfig$disposable$3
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
                this.this$0.x0().postValue(Boolean.TRUE);
            }
        };
        this.compositeDisposable.c(qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.jd
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionModeViewModel.C1(lVar3, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ld
            @Override // df0.a
            public final void run() {
                NightVisionModeViewModel.D1(this.f61246a);
            }
        }).L0());
    }
}
