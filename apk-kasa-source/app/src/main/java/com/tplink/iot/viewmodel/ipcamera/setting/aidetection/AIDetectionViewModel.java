package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.text.TextUtils;
import android.util.Log;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.AIDetectionRepository;
import com.tplink.libtapocameraapi.repo.AlarmDetectionRepository;
import com.tplink.libtapocameraapi.repo.BarkDetectionRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.ExpressionDetectionRepository;
import com.tplink.libtapocameraapi.repo.GlassDetectionRepository;
import com.tplink.libtapocameraapi.repo.HprDetectionRepository;
import com.tplink.libtapocameraapi.repo.MeowDetectionRepository;
import com.tplink.libtapocameraapi.repo.MotionDetectionRepository;
import com.tplink.libtapocameraapi.repo.PackageDetectionRepository;
import com.tplink.libtapocameraapi.repo.PetDetectionRepository;
import com.tplink.libtapocameraapi.repo.VehicleDetectionRepository;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: AIDetectionViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0003\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010¢\u0001\u001a\u00030¡\u0001\u0012\b\u0010¤\u0001\u001a\u00030£\u0001¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0016\u0010\u0010\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0018\u0010\u0013\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0002J \u0010\u0017\u001a\u00020\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\f2\u0006\u0010\u0016\u001a\u00020\nH\u0002J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\nH\u0002J'\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0002J\u000e\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\nJ\b\u0010&\u001a\u0004\u0018\u00010\u0015J\u0014\u0010'\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0014\u0010(\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0014\u0010)\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u001f\u0010*\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b*\u0010+J\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\fJ\u0006\u0010-\u001a\u00020\u0002J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\b\u00100\u001a\u00020\u0002H\u0014R\u001c\u00104\u001a\n 1*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u001e\u0010:\u001a\n 1*\u0004\u0018\u000107078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001e\u0010>\u001a\n 1*\u0004\u0018\u00010;0;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010B\u001a\n 1*\u0004\u0018\u00010?0?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001e\u0010F\u001a\n 1*\u0004\u0018\u00010C0C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001e\u0010J\u001a\n 1*\u0004\u0018\u00010G0G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001e\u0010N\u001a\n 1*\u0004\u0018\u00010K0K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010R\u001a\n 1*\u0004\u0018\u00010O0O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001e\u0010V\u001a\n 1*\u0004\u0018\u00010S0S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001e\u0010Z\u001a\n 1*\u0004\u0018\u00010W0W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001e\u0010^\u001a\n 1*\u0004\u0018\u00010[0[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u001e\u0010b\u001a\n 1*\u0004\u0018\u00010_0_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010j\u001a\u00020c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001a\u0010o\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001a\u0010r\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bp\u0010l\u001a\u0004\bq\u0010nR\u001a\u0010u\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bs\u0010l\u001a\u0004\bt\u0010nR\u001d\u0010z\u001a\b\u0012\u0004\u0012\u00020\n0\f8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\"\u0010|\u001a\u00020c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010e\u001a\u0004\b|\u0010g\"\u0004\b}\u0010iR&\u0010\u0080\u0001\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u00010\r0\r0\f8\u0006¢\u0006\f\n\u0004\b~\u0010w\u001a\u0004\b\u007f\u0010yR\u001d\u0010\u0083\u0001\u001a\u00020\n8\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010l\u001a\u0005\b\u0082\u0001\u0010nR&\u0010\u0086\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\f8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010w\u001a\u0005\b\u0085\u0001\u0010yR\u0017\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bl\u0010\u0088\u0001R&\u0010\u008c\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00140\f8\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010w\u001a\u0005\b\u008b\u0001\u0010yR&\u0010\u008f\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00140\f8\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010w\u001a\u0005\b\u008e\u0001\u0010yR&\u0010$\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0090\u0001\u0010l\u001a\u0005\b\u0091\u0001\u0010n\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001f\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\r\n\u0004\b'\u0010w\u001a\u0005\b\u0094\u0001\u0010yR(\u0010\u0097\u0001\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0096\u0001\u0010/\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R(\u0010\u009c\u0001\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u009b\u0001\u0010/\u001a\u0006\b\u009c\u0001\u0010\u0098\u0001\"\u0006\b\u009d\u0001\u0010\u009a\u0001R \u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\f8\u0006¢\u0006\u000e\n\u0005\b\u009e\u0001\u0010w\u001a\u0005\b\u009f\u0001\u0010y¨\u0006§\u0001"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/aidetection/AIDetectionViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "b0", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "cameraComponent", "r0", "z0", "C0", "A0", "", "subscribedStatus", "Landroidx/lifecycle/MutableLiveData;", "", "curSwitchDetectionEnable", "t0", "N0", ExifInterface.GPS_DIRECTION_TRUE, "Lze0/q;", "U", "Lp20/a;", "", "t", "E0", "enableBabyCryingDetection", "babyCryingDetectionSensitivity", "H0", "enableHumanRecognition", "sensitivity", "I0", "(ZLjava/lang/Integer;)Lze0/q;", "F0", "(Ljava/lang/Integer;)V", "", "throwable", "s0", "homeAwayStatus", "x0", "e0", "Q", "D0", "S0", "J0", "(ZLjava/lang/Integer;)V", "h0", "u0", "g0", "Z", "onCleared", "kotlin.jvm.PlatformType", "a", "Ljava/lang/String;", "tag", "b", "mDeviceIdMD5", "Lcom/tplink/libtapocameraapi/repo/AIDetectionRepository;", "c", "Lcom/tplink/libtapocameraapi/repo/AIDetectionRepository;", "mAIDetectionRepository", "Lcom/tplink/libtapocameraapi/repo/MotionDetectionRepository;", "d", "Lcom/tplink/libtapocameraapi/repo/MotionDetectionRepository;", "motionRepository", "Lcom/tplink/libtapocameraapi/repo/PetDetectionRepository;", "e", "Lcom/tplink/libtapocameraapi/repo/PetDetectionRepository;", "petDetectionRepository", "Lcom/tplink/libtapocameraapi/repo/MeowDetectionRepository;", "f", "Lcom/tplink/libtapocameraapi/repo/MeowDetectionRepository;", "meowDetectionRepository", "Lcom/tplink/libtapocameraapi/repo/BarkDetectionRepository;", "g", "Lcom/tplink/libtapocameraapi/repo/BarkDetectionRepository;", "barkDetectionRepository", "Lcom/tplink/libtapocameraapi/repo/GlassDetectionRepository;", "i", "Lcom/tplink/libtapocameraapi/repo/GlassDetectionRepository;", "glassDetectionRepository", "Lcom/tplink/libtapocameraapi/repo/ExpressionDetectionRepository;", "k", "Lcom/tplink/libtapocameraapi/repo/ExpressionDetectionRepository;", "expressionDetectionRepository", "Lcom/tplink/libtapocameraapi/repo/HprDetectionRepository;", "o", "Lcom/tplink/libtapocameraapi/repo/HprDetectionRepository;", "hprDetectionRepository", "Lcom/tplink/libtapocameraapi/repo/PackageDetectionRepository;", "p", "Lcom/tplink/libtapocameraapi/repo/PackageDetectionRepository;", "packageDetectionRepository", "Lcom/tplink/libtapocameraapi/repo/VehicleDetectionRepository;", "q", "Lcom/tplink/libtapocameraapi/repo/VehicleDetectionRepository;", "vehicleDetectionRepository", "Lcom/tplink/libtapocameraapi/repo/AlarmDetectionRepository;", "r", "Lcom/tplink/libtapocameraapi/repo/AlarmDetectionRepository;", "alarmDetectionRepository", "Landroidx/databinding/ObservableBoolean;", "s", "Landroidx/databinding/ObservableBoolean;", "m0", "()Landroidx/databinding/ObservableBoolean;", "setSupportHumanDetectSensitivityRangeTen", "(Landroidx/databinding/ObservableBoolean;)V", "supportHumanDetectSensitivityRangeTen", "v", "I", "k0", "()I", "PROGRESS_LOW", "w", "l0", "PROGRESS_MID", "x", "j0", "PROGRESS_HIGH", "y", "Landroidx/lifecycle/MutableLiveData;", "a0", "()Landroidx/lifecycle/MutableLiveData;", "babyCryingSensitivity", "z", "isCurrentAccountRegionSupportTapoCare", "setCurrentAccountRegionSupportTapoCare", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "q0", "theSwitchCloseLiveData", "B", "p0", "ThePMDefineSensitivityRange", "H", "i0", "msgShowEvent", "Lio/reactivex/disposables/a;", "Lio/reactivex/disposables/a;", "compositeDisposable", "L", "n0", "tapoCareDialogShowEvent", "M", "o0", "tapoCareTrialDialogShowEvent", "P", "getHomeAwayStatus", "setHomeAwayStatus", "(I)V", "y0", "isLoading", ExifInterface.LONGITUDE_WEST, "isHumanRecognitionAvailable", "()Z", "setHumanRecognitionAvailable", "(Z)V", "X", "isHumanEnhancedAvailable", "setHumanEnhancedAvailable", "Y", "f0", "errorMessage", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "context", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AIDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> theSwitchCloseLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final int ThePMDefineSensitivityRange;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<String>> msgShowEvent;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> tapoCareDialogShowEvent;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> tapoCareTrialDialogShowEvent;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private int homeAwayStatus;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> isLoading;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private boolean isHumanRecognitionAvailable;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private boolean isHumanEnhancedAvailable;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final MutableLiveData<String> errorMessage;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private AIDetectionRepository mAIDetectionRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private MotionDetectionRepository motionRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private PetDetectionRepository petDetectionRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private MeowDetectionRepository meowDetectionRepository;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private BarkDetectionRepository barkDetectionRepository;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private GlassDetectionRepository glassDetectionRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ExpressionDetectionRepository expressionDetectionRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private HprDetectionRepository hprDetectionRepository;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private PackageDetectionRepository packageDetectionRepository;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private VehicleDetectionRepository vehicleDetectionRepository;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private AlarmDetectionRepository alarmDetectionRepository;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean supportHumanDetectSensitivityRangeTen;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_LOW;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_MID;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_HIGH;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> babyCryingSensitivity;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean isCurrentAccountRegionSupportTapoCare;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AIDetectionViewModel(android.app.Application r3, com.tplink.libtapocameranetwork.TPCameraDeviceContext r4) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel.<init>(android.app.Application, com.tplink.libtapocameranetwork.TPCameraDeviceContext):void");
    }

    private final void A0(final CameraComponent cameraComponent) {
        z70.o.s(this.mDeviceIdMD5, this.homeAwayStatus == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.g
            @Override // h80.b
            public final void a(Object obj) {
                AIDetectionViewModel.B0(cameraComponent, this, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(CameraComponent cameraComponent, AIDetectionViewModel this$0, com.tplink.libtpmediaother.database.model.e info) {
        kotlin.jvm.internal.j.h(cameraComponent, "$cameraComponent");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "info");
        if (cameraComponent.isSupportPersonDetection()) {
            this$0.mAIDetectionRepository.I().postValue(Boolean.valueOf(info.G()));
        } else if (cameraComponent.isSupportPersonEnhanced()) {
            this$0.motionRepository.f66080c.postValue(Boolean.valueOf(info.F()));
            this$0.mAIDetectionRepository.I().postValue(Boolean.valueOf(info.F()));
        }
        if (cameraComponent.isSupportBabyCry()) {
            this$0.mAIDetectionRepository.G().postValue(Boolean.valueOf(info.u()));
            this$0.babyCryingSensitivity.postValue(Integer.valueOf(info.v()));
        }
        if (cameraComponent.isSupportPetDetection()) {
            this$0.petDetectionRepository.C().postValue(Boolean.valueOf(info.Y()));
        }
        if (cameraComponent.isSupportVehicleDetection()) {
            this$0.vehicleDetectionRepository.D().postValue(Boolean.valueOf(info.h0()));
        }
        if (cameraComponent.isSupportPersonDetectionSensitivityRange()) {
            this$0.h0().postValue(Integer.valueOf(info.E()));
        }
        if (cameraComponent.isSupportGlassDetection()) {
            this$0.glassDetectionRepository.C().postValue(Boolean.valueOf(info.B()));
        }
        if (cameraComponent.isSupportMeowDetection()) {
            this$0.meowDetectionRepository.C().postValue(Boolean.valueOf(info.L()));
        }
        if (cameraComponent.isSupportBarkDetection()) {
            this$0.barkDetectionRepository.B().postValue(Boolean.valueOf(info.w()));
        }
        if (cameraComponent.isSupportAlarmDetection()) {
            this$0.alarmDetectionRepository.B().postValue(Boolean.valueOf(info.c()));
        }
        if (cameraComponent.isSupportExpressDetection()) {
            this$0.expressionDetectionRepository.C().postValue(Boolean.valueOf(info.A()));
        }
        if (cameraComponent.isSupportHprDetection()) {
            this$0.hprDetectionRepository.C().postValue(Boolean.valueOf(info.D()));
        }
        if (cameraComponent.isSupportPackageDetection()) {
            this$0.packageDetectionRepository.V1().postValue(Boolean.valueOf(info.X()));
        }
    }

    private final void C0() {
        this.babyCryingSensitivity.postValue(this.mAIDetectionRepository.H().getValue());
        if (this.isHumanRecognitionAvailable) {
            this.mAIDetectionRepository.I().postValue(this.mAIDetectionRepository.I().getValue());
        } else {
            this.mAIDetectionRepository.I().postValue(this.motionRepository.f66080c.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E0(MutableLiveData<p20.a<String>> mutableLiveData, int i11) {
        mutableLiveData.postValue(new p20.a<>(getApplication().getResources().getString(i11)));
    }

    private final void F0(final Integer sensitivity) {
        z70.o.H(this.mDeviceIdMD5, this.homeAwayStatus == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.h
            @Override // h80.b
            public final void a(Object obj) {
                AIDetectionViewModel.G0(sensitivity, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(Integer num, com.tplink.libtpmediaother.database.model.e info) {
        kotlin.jvm.internal.j.h(info, "info");
        if (num != null) {
            info.P0(num.intValue());
        }
    }

    private final ze0.q<Boolean> H0(boolean enableBabyCryingDetection, int babyCryingDetectionSensitivity) {
        return this.mAIDetectionRepository.L(enableBabyCryingDetection, babyCryingDetectionSensitivity);
    }

    private final ze0.q<Boolean> I0(boolean enableHumanRecognition, Integer sensitivity) {
        if (this.isHumanRecognitionAvailable) {
            return this.mAIDetectionRepository.P(enableHumanRecognition, sensitivity);
        }
        if (this.isHumanEnhancedAvailable) {
            ze0.q<Boolean> qVarK = this.motionRepository.K(Boolean.valueOf(enableHumanRecognition), sensitivity);
            kotlin.jvm.internal.j.g(qVarK, "motionRepository.changeH…Recognition, sensitivity)");
            return qVarK;
        }
        ze0.q<Boolean> qVarH0 = ze0.q.h0(Boolean.TRUE);
        kotlin.jvm.internal.j.g(qVarH0, "just(true)");
        return qVarH0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(AIDetectionViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void N0(androidx.lifecycle.MutableLiveData<java.lang.Boolean> r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r5.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.j.c(r0, r1)
            r0 = r0 ^ 1
            com.tplink.libtapocameraapi.repo.AIDetectionRepository r1 = r4.mAIDetectionRepository
            androidx.lifecycle.MutableLiveData r1 = r1.I()
            boolean r1 = kotlin.jvm.internal.j.c(r5, r1)
            java.lang.String r2 = "private fun switchToDevi…bscribe()\n        }\n    }"
            if (r1 == 0) goto L42
            r5 = 0
            ze0.q r5 = r4.I0(r0, r5)
            com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$switchToDevice$1 r1 = new com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$switchToDevice$1
            r1.<init>()
            com.tplink.iot.viewmodel.ipcamera.setting.aidetection.u r3 = new com.tplink.iot.viewmodel.ipcamera.setting.aidetection.u
            r3.<init>()
            ze0.q r5 = r5.G(r3)
            com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$switchToDevice$2 r1 = new com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$switchToDevice$2
            r1.<init>()
            com.tplink.iot.viewmodel.ipcamera.setting.aidetection.b r0 = new com.tplink.iot.viewmodel.ipcamera.setting.aidetection.b
            r0.<init>()
            ze0.q r5 = r5.E(r0)
            kotlin.jvm.internal.j.g(r5, r2)
            r4.U(r5)
            goto L9d
        L42:
            com.tplink.libtapocameraapi.repo.AIDetectionRepository r1 = r4.mAIDetectionRepository
            androidx.lifecycle.MutableLiveData r1 = r1.G()
            boolean r5 = kotlin.jvm.internal.j.c(r5, r1)
            if (r5 == 0) goto L9d
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r5 = r4.babyCryingSensitivity
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 != 0) goto L59
            goto L62
        L59:
            int r5 = r5.intValue()
            r1 = 100
            if (r5 != r1) goto L62
            goto L77
        L62:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r5 = r4.babyCryingSensitivity
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 != 0) goto L6d
            goto L76
        L6d:
            int r5 = r5.intValue()
            r1 = 50
            if (r5 != r1) goto L76
            goto L77
        L76:
            r1 = 0
        L77:
            ze0.q r5 = r4.H0(r0, r1)
            com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$switchToDevice$3 r1 = new com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$switchToDevice$3
            r1.<init>()
            com.tplink.iot.viewmodel.ipcamera.setting.aidetection.c r3 = new com.tplink.iot.viewmodel.ipcamera.setting.aidetection.c
            r3.<init>()
            ze0.q r5 = r5.G(r3)
            com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$switchToDevice$4 r1 = new com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$switchToDevice$4
            r1.<init>()
            com.tplink.iot.viewmodel.ipcamera.setting.aidetection.d r0 = new com.tplink.iot.viewmodel.ipcamera.setting.aidetection.d
            r0.<init>()
            ze0.q r5 = r5.E(r0)
            kotlin.jvm.internal.j.g(r5, r2)
            r4.U(r5)
        L9d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel.N0(androidx.lifecycle.MutableLiveData):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(AIDetectionViewModel this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.setValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(MutableLiveData curSwitchDetectionEnable, AIDetectionViewModel this$0, com.tplink.libtpmediaother.database.model.e info) {
        kotlin.jvm.internal.j.h(curSwitchDetectionEnable, "$curSwitchDetectionEnable");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "info");
        if (!kotlin.jvm.internal.j.c(curSwitchDetectionEnable, this$0.mAIDetectionRepository.I())) {
            if (kotlin.jvm.internal.j.c(curSwitchDetectionEnable, this$0.mAIDetectionRepository.G())) {
                T value = curSwitchDetectionEnable.getValue();
                Boolean bool = Boolean.TRUE;
                info.F0(kotlin.jvm.internal.j.c(value, bool));
                this$0.mAIDetectionRepository.G().postValue(Boolean.valueOf(kotlin.jvm.internal.j.c(curSwitchDetectionEnable.getValue(), bool)));
                return;
            }
            return;
        }
        T value2 = curSwitchDetectionEnable.getValue();
        Boolean bool2 = Boolean.TRUE;
        info.R0(kotlin.jvm.internal.j.c(value2, bool2));
        info.Q0(kotlin.jvm.internal.j.c(curSwitchDetectionEnable.getValue(), bool2));
        this$0.mAIDetectionRepository.I().postValue(Boolean.valueOf(kotlin.jvm.internal.j.c(curSwitchDetectionEnable.getValue(), bool2)));
        if (this$0.isHumanEnhancedAvailable) {
            this$0.motionRepository.f66080c.postValue(Boolean.valueOf(kotlin.jvm.internal.j.c(curSwitchDetectionEnable.getValue(), bool2)));
        }
    }

    private final <T> void U(ze0.q<T> qVar) {
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$commonSubscribe$1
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
                this.this$0.y0().postValue(Boolean.TRUE);
            }
        };
        ze0.q<T> qVarA = qVar.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.i
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionViewModel.V(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.j
            @Override // df0.a
            public final void run() {
                AIDetectionViewModel.W(this.f60625a);
            }
        });
        final AIDetectionViewModel$commonSubscribe$3 aIDetectionViewModel$commonSubscribe$3 = new yf0.l<T, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$commonSubscribe$3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t11) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Object obj) {
                invoke2(obj);
                return pf0.j.f86523a;
            }
        };
        df0.g<? super T> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.k
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionViewModel.X(aIDetectionViewModel$commonSubscribe$3, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$commonSubscribe$4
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
                qb0.a.f(this.this$0.tag, Log.getStackTraceString(th2));
                AIDetectionViewModel aIDetectionViewModel = this.this$0;
                aIDetectionViewModel.E0(aIDetectionViewModel.i0(), R.string.general_failed);
            }
        };
        this.compositeDisposable.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.m
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionViewModel.Y(lVar2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(AIDetectionViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void b0() {
        if (!TextUtils.isEmpty(this.mDeviceIdMD5) && g80.d.g(this.mDeviceIdMD5)) {
            ze0.q<CameraComponent> qVarO0 = ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.mDeviceIdMD5, CommonCameraRepository.class)).V1().R0(jf0.a.c()).o0(bf0.a.a());
            final AIDetectionViewModel$getComponentList$disposable$1 aIDetectionViewModel$getComponentList$disposable$1 = new AIDetectionViewModel$getComponentList$disposable$1(this);
            df0.g<? super CameraComponent> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.e
                @Override // df0.g
                public final void accept(Object obj) {
                    AIDetectionViewModel.c0(aIDetectionViewModel$getComponentList$disposable$1, obj);
                }
            };
            final AIDetectionViewModel$getComponentList$disposable$2 aIDetectionViewModel$getComponentList$disposable$2 = AIDetectionViewModel$getComponentList$disposable$2.INSTANCE;
            this.compositeDisposable.c(qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.f
                @Override // df0.g
                public final void accept(Object obj) {
                    AIDetectionViewModel.d0(aIDetectionViewModel$getComponentList$disposable$2, obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(CameraComponent cameraComponent) {
        this.isCurrentAccountRegionSupportTapoCare.get();
        this.supportHumanDetectSensitivityRangeTen.set(cameraComponent.isSupportPersonDetectionSensitivityRange());
        if (cameraComponent.isSupportPersonDetection()) {
            this.isHumanRecognitionAvailable = true;
        } else if (cameraComponent.isSupportPersonEnhanced()) {
            this.isHumanEnhancedAvailable = true;
        } else {
            this.isHumanRecognitionAvailable = false;
            this.isHumanEnhancedAvailable = false;
        }
        z0(cameraComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(Throwable th2) {
        if (th2 instanceof IoTCloudException) {
            this.tapoCareDialogShowEvent.setValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.msgShowEvent.setValue(new p20.a<>(getApplication().getString(R.string.common_operation_failed)));
        }
        qb0.a.f(this.tag, Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t0(int i11, MutableLiveData<Boolean> mutableLiveData) {
        if (i11 == 1) {
            this.tapoCareTrialDialogShowEvent.setValue(new p20.a<>(Boolean.TRUE));
            uo.z.j(this.mDeviceIdMD5);
        } else if (i11 == 2) {
            D0(mutableLiveData);
        } else if (i11 != 3) {
            this.tapoCareDialogShowEvent.setValue(new p20.a<>(Boolean.TRUE));
        } else {
            this.tapoCareDialogShowEvent.setValue(new p20.a<>(Boolean.TRUE));
            uo.z.i(this.mDeviceIdMD5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(AIDetectionViewModel this$0, com.tplink.libtpmediaother.database.model.e info) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "info");
        Integer value = this$0.babyCryingSensitivity.getValue();
        if (value != null) {
            info.G0(value.intValue());
        }
    }

    private final void z0(CameraComponent cameraComponent) {
        if (this.homeAwayStatus == 3) {
            C0();
        } else {
            A0(cameraComponent);
        }
    }

    public final void D0(MutableLiveData<Boolean> curSwitchDetectionEnable) {
        kotlin.jvm.internal.j.h(curSwitchDetectionEnable, "curSwitchDetectionEnable");
        if (this.homeAwayStatus == 3) {
            N0(curSwitchDetectionEnable);
        } else {
            curSwitchDetectionEnable.setValue(Boolean.valueOf(!kotlin.jvm.internal.j.c(curSwitchDetectionEnable.getValue(), Boolean.TRUE)));
            S0(curSwitchDetectionEnable);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object] */
    public final void J0(boolean enableHumanRecognition, final Integer sensitivity) {
        if (this.homeAwayStatus != 3) {
            F0(sensitivity);
            return;
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = h0().getValue();
        ze0.q<Boolean> qVarP = this.mAIDetectionRepository.P(enableHumanRecognition, sensitivity);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$setHumanRecognitionConfigV2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.y0().postValue(Boolean.TRUE);
                this.this$0.h0().postValue(sensitivity);
            }
        };
        ze0.q<Boolean> qVarH = qVarP.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.r
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionViewModel.K0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$setHumanRecognitionConfigV2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.f0().postValue(this.this$0.getApplication().getString(R.string.general_failed));
                this.this$0.h0().postValue(ref$ObjectRef.element);
            }
        };
        qVarH.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.s
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionViewModel.L0(lVar2, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.t
            @Override // df0.a
            public final void run() {
                AIDetectionViewModel.M0(this.f60682a);
            }
        }).L0();
    }

    public final void Q(final MutableLiveData<Boolean> curSwitchDetectionEnable) {
        kotlin.jvm.internal.j.h(curSwitchDetectionEnable, "curSwitchDetectionEnable");
        ze0.q<Integer> qVarF = com.tplink.iot.Utils.iot.m.f(this.mDeviceIdMD5, true, kotlin.jvm.internal.j.c(curSwitchDetectionEnable, this.mAIDetectionRepository.I()) ? this.isHumanRecognitionAvailable ? ComponentType.PERSON_DETECTION : this.isHumanEnhancedAvailable ? ComponentType.DETECTION : null : kotlin.jvm.internal.j.c(curSwitchDetectionEnable, this.mAIDetectionRepository.G()) ? ComponentType.BABY_CRYING_DETECTION : ComponentType.NONE, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.l
            @Override // h80.b
            public final void a(Object obj) {
                AIDetectionViewModel.R(this.f60637a, (Boolean) obj);
            }
        });
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$checkSubscribe$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                AIDetectionViewModel aIDetectionViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                aIDetectionViewModel.t0(it.intValue(), curSwitchDetectionEnable);
            }
        };
        df0.g<? super Integer> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.n
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionViewModel.S(lVar, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$checkSubscribe$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                AIDetectionViewModel aIDetectionViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                aIDetectionViewModel.s0(it);
            }
        };
        this.compositeDisposable.c(qVarF.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.o
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionViewModel.T(lVar2, obj);
            }
        }));
    }

    public final void S0(final MutableLiveData<Boolean> curSwitchDetectionEnable) {
        kotlin.jvm.internal.j.h(curSwitchDetectionEnable, "curSwitchDetectionEnable");
        z70.o.H(this.mDeviceIdMD5, this.homeAwayStatus == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.a
            @Override // h80.b
            public final void a(Object obj) {
                AIDetectionViewModel.T0(curSwitchDetectionEnable, this, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    public final MutableLiveData<Boolean> Z() {
        return this.mAIDetectionRepository.G();
    }

    public final MutableLiveData<Integer> a0() {
        return this.babyCryingSensitivity;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final String getMDeviceIdMD5() {
        return this.mDeviceIdMD5;
    }

    public final MutableLiveData<String> f0() {
        return this.errorMessage;
    }

    public final MutableLiveData<Boolean> g0() {
        return this.mAIDetectionRepository.I();
    }

    public final MutableLiveData<Integer> h0() {
        return this.mAIDetectionRepository.J();
    }

    public final MutableLiveData<p20.a<String>> i0() {
        return this.msgShowEvent;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final int getPROGRESS_HIGH() {
        return this.PROGRESS_HIGH;
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final int getPROGRESS_LOW() {
        return this.PROGRESS_LOW;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final int getPROGRESS_MID() {
        return this.PROGRESS_MID;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final ObservableBoolean getSupportHumanDetectSensitivityRangeTen() {
        return this.supportHumanDetectSensitivityRangeTen;
    }

    public final MutableLiveData<p20.a<Boolean>> n0() {
        return this.tapoCareDialogShowEvent;
    }

    public final MutableLiveData<p20.a<Boolean>> o0() {
        return this.tapoCareTrialDialogShowEvent;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.e();
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final int getThePMDefineSensitivityRange() {
        return this.ThePMDefineSensitivityRange;
    }

    public final MutableLiveData<Boolean> q0() {
        return this.theSwitchCloseLiveData;
    }

    public final void u0() {
        Integer sensitivity;
        int i11 = this.homeAwayStatus;
        if (i11 != 3) {
            z70.o.H(this.mDeviceIdMD5, i11 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.q
                @Override // h80.b
                public final void a(Object obj) {
                    AIDetectionViewModel.w0(this.f60667a, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            return;
        }
        Boolean value = this.mAIDetectionRepository.G().getValue();
        if (value == null || (sensitivity = this.babyCryingSensitivity.getValue()) == null) {
            return;
        }
        AIDetectionRepository aIDetectionRepository = this.mAIDetectionRepository;
        boolean zBooleanValue = value.booleanValue();
        kotlin.jvm.internal.j.g(sensitivity, "sensitivity");
        ze0.q<Boolean> qVarL = aIDetectionRepository.L(zBooleanValue, sensitivity.intValue());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel$handleSensitivity$1$1$1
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
                Integer value2 = this.this$0.mAIDetectionRepository.H().getValue();
                if (value2 != null) {
                    this.this$0.a0().setValue(value2);
                }
            }
        };
        ze0.q<Boolean> qVarE = qVarL.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.aidetection.p
            @Override // df0.g
            public final void accept(Object obj) {
                AIDetectionViewModel.v0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun handleSensitivity() …        }\n        }\n    }");
        U(qVarE);
    }

    public final void x0(int i11) {
        this.homeAwayStatus = i11;
        this.isCurrentAccountRegionSupportTapoCare.set(yz.b.f(this.mDeviceIdMD5));
        b0();
    }

    public final MutableLiveData<Boolean> y0() {
        return this.isLoading;
    }
}
