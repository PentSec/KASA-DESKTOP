package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.MarkPositionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CloudTerracePoint;
import com.tplink.libtapocameranetwork.model.CloudTerraceResetInfo;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.MarkPositionConfirmInfo;
import com.tplink.libtapocameranetwork.model.MarkedPositionInfo;
import com.tplink.libtapocameranetwork.model.MarkedPositionListInfo;
import com.tplink.libtapocameranetwork.net.CameraException;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: CloudTerracePresetViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u009c\u00012\u00020\u00012\u00020\u0002:\u0001?B\u0013\u0012\b\u0010\u0099\u0001\u001a\u00030\u0098\u0001¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002J \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J*\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u001c\u0010\u001e\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0002J \u0010\u001f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010 \u001a\u00020\u0003H\u0002J\b\u0010!\u001a\u00020\u0003H\u0002J\u001c\u0010%\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010&\u001a\u00020\bH\u0002J\u0012\u0010'\u001a\u00020\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010(\u001a\u00020\bH\u0002J\u000e\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020)J\u000e\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,J\u0010\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u0010J\u000e\u00102\u001a\u00020\b2\u0006\u00101\u001a\u00020\u0003J\u0006\u00103\u001a\u00020\bJ\u0006\u00104\u001a\u00020\bJ\u000e\u00105\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012J\u0016\u00106\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u00107\u001a\u00020\u0003J\u0006\u00108\u001a\u00020\bJ\u0016\u00109\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000eJ\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u00100\fj\b\u0012\u0004\u0012\u00020\u0010`\u000eJ\u0016\u0010<\u001a\u0012\u0012\u0004\u0012\u00020;0\fj\b\u0012\u0004\u0012\u00020;`\u000eJ\b\u0010=\u001a\u00020\bH\u0007J\b\u0010>\u001a\u00020\bH\u0007R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010H\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010R\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010U\u001a\u0012\u0012\u0004\u0012\u00020\u00100\fj\b\u0012\u0004\u0012\u00020\u0010`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010W\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR$\u0010Y\u001a\u0012\u0012\u0004\u0012\u00020;0\fj\b\u0012\u0004\u0012\u00020;`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010TR-\u0010_\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e0Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00100`8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bG\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR(\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00030`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010b\u001a\u0004\bn\u0010c\"\u0004\bo\u0010pR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00030`8\u0006¢\u0006\f\n\u0004\br\u0010b\u001a\u0004\bs\u0010cR\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00030`8\u0006¢\u0006\f\n\u0004\bu\u0010b\u001a\u0004\bv\u0010cR#\u0010{\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030x0`8\u0006¢\u0006\f\n\u0004\by\u0010b\u001a\u0004\bz\u0010cR0\u0010\u0080\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100}0|0`8\u0006¢\u0006\f\n\u0004\b~\u0010b\u001a\u0004\b\u007f\u0010cR&\u0010\u0083\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100x0`8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010b\u001a\u0005\b\u0082\u0001\u0010cR&\u0010\u0086\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030x0`8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010b\u001a\u0005\b\u0085\u0001\u0010cR9\u0010\u008b\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00030\u0087\u00010x0`8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010b\u001a\u0005\b\u0089\u0001\u0010c\"\u0005\b\u008a\u0001\u0010pR2\u0010\u008f\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030x0`8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010b\u001a\u0005\b\u008d\u0001\u0010c\"\u0005\b\u008e\u0001\u0010pR,\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u009d\u0001"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/play/CloudTerracePresetViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "", "F0", "E0", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "Lpf0/j;", "C0", "Lcom/tplink/libtapocameranetwork/model/MarkedPositionListInfo;", "info", "Ljava/util/ArrayList;", "Lcom/tplink/libtapocameranetwork/model/MarkedPositionInfo;", "Lkotlin/collections/ArrayList;", "J0", "", "macAddress", "", "id", AppMeasurementSdk.ConditionalUserProperty.NAME, "Ljava/io/File;", "o0", "key", "n0", "deviceIdMD5", "Landroid/graphics/Bitmap;", "bitmap", "c1", "bmp", "d1", "X", "y0", "z0", "", "throwable", "defaultErrorHint", "A0", "b1", "s0", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Landroidx/lifecycle/LifecycleOwner;", "lifeCycleOwner", "V0", "Lcom/tplink/iot/viewmodel/ipcamera/play/CloudTerraceControlViewModel;", "viewModel", "U", "newDeviceIdMD5", "S0", "shouldShowLoading", "h0", "I0", "O0", "u0", "K0", "H0", ExifInterface.LONGITUDE_WEST, "e0", "f0", "", "g0", "onActivityStarted", "onActivityDestroyed", "a", "Ljava/lang/String;", "b", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "c", "Lcom/tplink/iot/viewmodel/ipcamera/play/CloudTerraceControlViewModel;", "cloudTerraceControlViewModel", "d", "Z", "isVisibleToUser", "()Z", "a1", "(Z)V", "e", "Landroid/graphics/Bitmap;", "r0", "()Landroid/graphics/Bitmap;", "Z0", "(Landroid/graphics/Bitmap;)V", "screenShotBitmap", "f", "Ljava/util/ArrayList;", "presetNameList", "g", "presetIdList", "i", "presetImageList", "Landroidx/lifecycle/MediatorLiveData;", "k", "Landroidx/lifecycle/MediatorLiveData;", "d0", "()Landroidx/lifecycle/MediatorLiveData;", "markPositionMediatorLiveData", "Landroidx/lifecycle/MutableLiveData;", "o", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "currentMarkedPositionNameLiveData", "Lio/reactivex/disposables/a;", "p", "Lio/reactivex/disposables/a;", "compositeDisposable", "Lcom/tplink/libtapocameraapi/repo/MarkPositionRepository;", "q", "Lcom/tplink/libtapocameraapi/repo/MarkPositionRepository;", "markPositionRepository", "r", "m0", "setOnlyShowMarkPositionBtn", "(Landroidx/lifecycle/MutableLiveData;)V", "onlyShowMarkPositionBtn", "s", "G0", "isEditModel", "v", "b0", "loading", "Lp20/a;", "w", "p0", "presetLimitEvent", "Lx40/f;", "Landroid/util/Pair;", "x", "a0", "getCurrentBitmapLiveData", "y", "t0", "toastTextEvent", "z", "c0", "markPositionEvent", "Lg20/b;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Y", "setAddMarkPositionEvent", "addMarkPositionEvent", "B", "q0", "setRemoveMarkPositionEvent", "removeMarkPositionEvent", "Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter;", "H", "Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter;", "l0", "()Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter;", "Y0", "(Lcom/tplink/iot/adapter/databinding/DataBindingListAdapter;)V", "markedPositionListAdapter", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "I", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudTerracePresetViewModel extends AndroidViewModel implements LifecycleObserver {
    private static final String L;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private MutableLiveData<p20.a<g20.b<Boolean>>> addMarkPositionEvent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private MutableLiveData<p20.a<Boolean>> removeMarkPositionEvent;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private DataBindingListAdapter markedPositionListAdapter;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TPCameraDeviceContext deviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CloudTerraceControlViewModel cloudTerraceControlViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isVisibleToUser;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Bitmap screenShotBitmap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> presetNameList;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Integer> presetIdList;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Object> presetImageList;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<ArrayList<MarkedPositionInfo>> markPositionMediatorLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> currentMarkedPositionNameLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private MarkPositionRepository markPositionRepository;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Boolean> onlyShowMarkPositionBtn;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isEditModel;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> loading;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> presetLimitEvent;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<x40.f<Pair<Bitmap, String>>> getCurrentBitmapLiveData;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<String>> toastTextEvent;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> markPositionEvent;

    static {
        String simpleName = CloudTerracePresetViewModel.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "CloudTerracePresetViewModel::class.java.simpleName");
        L = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudTerracePresetViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.presetNameList = new ArrayList<>();
        this.presetIdList = new ArrayList<>();
        this.presetImageList = new ArrayList<>();
        this.markPositionMediatorLiveData = new MediatorLiveData<>();
        this.currentMarkedPositionNameLiveData = new MutableLiveData<>();
        this.compositeDisposable = new io.reactivex.disposables.a();
        this.onlyShowMarkPositionBtn = new MutableLiveData<>();
        this.isEditModel = new MutableLiveData<>();
        this.loading = new MutableLiveData<>();
        this.presetLimitEvent = new MutableLiveData<>();
        this.getCurrentBitmapLiveData = new MutableLiveData<>();
        this.toastTextEvent = new MutableLiveData<>();
        this.markPositionEvent = new MutableLiveData<>();
        this.addMarkPositionEvent = new MutableLiveData<>();
        this.removeMarkPositionEvent = new MutableLiveData<>();
        this.onlyShowMarkPositionBtn.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0(Throwable th2, String str) {
        qb0.a.f(L, Log.getStackTraceString(th2));
        if (th2 instanceof CameraException) {
            switch (((CameraException) th2).getErrorCode()) {
                case -64306:
                    this.presetLimitEvent.setValue(new p20.a<>(Boolean.TRUE));
                    break;
                case -64305:
                case -64303:
                    this.toastTextEvent.postValue(new p20.a<>(s0(R.string.cloud_terrace_motor_busy_hint_v2)));
                    break;
                case -64304:
                    this.toastTextEvent.postValue(new p20.a<>(s0(R.string.video_live_ptz_ready_boundary)));
                    break;
            }
            return;
        }
        if (str != null) {
            this.toastTextEvent.postValue(new p20.a<>(str));
        }
    }

    static /* synthetic */ void B0(CloudTerracePresetViewModel cloudTerracePresetViewModel, Throwable th2, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = cloudTerracePresetViewModel.s0(R.string.general_failed);
        }
        cloudTerracePresetViewModel.A0(th2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C0(@NonNull TPCameraDeviceContext tPCameraDeviceContext) {
        MarkPositionRepository markPositionRepository = this.markPositionRepository;
        if (markPositionRepository != null) {
            this.markPositionMediatorLiveData.removeSource(markPositionRepository.M());
        }
        MarkPositionRepository markPositionRepository2 = (MarkPositionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, MarkPositionRepository.class);
        this.markPositionRepository = markPositionRepository2;
        if (markPositionRepository2 != null) {
            this.markPositionMediatorLiveData.removeSource(markPositionRepository2.M());
        }
        MediatorLiveData<ArrayList<MarkedPositionInfo>> mediatorLiveData = this.markPositionMediatorLiveData;
        MarkPositionRepository markPositionRepository3 = this.markPositionRepository;
        kotlin.jvm.internal.j.e(markPositionRepository3);
        MutableLiveData<ArrayList<MarkedPositionInfo>> mutableLiveDataM = markPositionRepository3.M();
        final CloudTerracePresetViewModel$initRepository$3 cloudTerracePresetViewModel$initRepository$3 = new CloudTerracePresetViewModel$initRepository$3(this.markPositionMediatorLiveData);
        mediatorLiveData.addSource(mutableLiveDataM, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudTerracePresetViewModel.D0(cloudTerracePresetViewModel$initRepository$3, obj);
            }
        });
        h0(this.isVisibleToUser);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean E0() {
        CloudTerraceControlViewModel cloudTerraceControlViewModel = this.cloudTerraceControlViewModel;
        if (cloudTerraceControlViewModel == null) {
            kotlin.jvm.internal.j.y("cloudTerraceControlViewModel");
            cloudTerraceControlViewModel = null;
        }
        return cloudTerraceControlViewModel.f0();
    }

    private final boolean F0() {
        CloudTerraceControlViewModel cloudTerraceControlViewModel = this.cloudTerraceControlViewModel;
        if (cloudTerraceControlViewModel == null) {
            kotlin.jvm.internal.j.y("cloudTerraceControlViewModel");
            cloudTerraceControlViewModel = null;
        }
        return cloudTerraceControlViewModel.g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<MarkedPositionInfo> J0(MarkedPositionListInfo info) {
        ArrayList<MarkedPositionInfo> arrayList = new ArrayList<>();
        int length = info.getIdList().length;
        for (int i11 = 0; i11 < length; i11++) {
            int iIntValue = info.getIdList()[i11].intValue();
            String str = info.getNameList()[i11];
            double d11 = info.getPositionPanList()[i11];
            double d12 = info.getPositionTiltList()[i11];
            String str2 = this.deviceIdMD5;
            kotlin.jvm.internal.j.e(str2);
            arrayList.add(new MarkedPositionInfo(iIntValue, str, Integer.valueOf(info.getReadOnlyList()[i11]), Double.valueOf(d11), Double.valueOf(d12), o0(str2, iIntValue, str)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(yf0.l tmp0, Object obj) {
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
    public static final void R0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void V() {
        String[] list;
        if (this.deviceIdMD5 == null || this.presetIdList.size() == 0 || (list = new File(a80.d.i()).list()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.presetIdList.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(this.deviceIdMD5 + '_' + this.presetIdList.get(i11).intValue() + '_' + this.presetNameList.get(i11) + ".PNG");
        }
        for (String str : list) {
            String str2 = this.deviceIdMD5;
            kotlin.jvm.internal.j.e(str2);
            if (kotlin.text.t.C(str, str2, false, 2, null) && kotlin.text.t.q(str, ".PNG", false, 2, null) && !arrayList.contains(str)) {
                getApplication().deleteFile(str);
                qb0.a.k(L, "delete redundant picture:" + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(CloudTerracePresetViewModel this$0, ArrayList arrayList) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.presetIdList.clear();
        this$0.presetImageList.clear();
        this$0.presetNameList.clear();
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            MarkedPositionInfo markedPositionInfo = (MarkedPositionInfo) it.next();
            this$0.presetIdList.add(0, Integer.valueOf(markedPositionInfo.getId()));
            this$0.presetImageList.add(0, markedPositionInfo.getFileOrBitmap());
            this$0.presetNameList.add(0, markedPositionInfo.getName());
        }
        DataBindingListAdapter dataBindingListAdapter = this$0.markedPositionListAdapter;
        if (dataBindingListAdapter != null) {
            dataBindingListAdapter.s();
        }
        boolean z11 = arrayList.size() == 0;
        if (g80.i.c(this$0.onlyShowMarkPositionBtn, Boolean.valueOf(z11))) {
            return;
        }
        this$0.onlyShowMarkPositionBtn.postValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X(String str, int i11, String str2) {
        getApplication().deleteFile(str + '_' + i11 + '_' + str2 + ".PNG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(CloudTerracePresetViewModel this$0, Boolean bool) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (g80.i.j(this$0.isEditModel) && kotlin.jvm.internal.j.c(bool, Boolean.TRUE)) {
            this$0.isEditModel.postValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b1() {
        if (g80.i.i(this.loading)) {
            this.loading.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c1(String str, int i11, String str2, Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        d1(str + '_' + i11 + '_' + str2 + ".PNG", bitmap);
    }

    private final void d1(String str, Bitmap bitmap) {
        if (str != null) {
            if ((str.length() == 0) || bitmap == null) {
                return;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(a80.d.i(), str));
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                bitmap.recycle();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final File n0(String key) {
        return new File(a80.d.i(), key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File o0(String macAddress, int id2, String name) {
        return n0(macAddress + '_' + id2 + '_' + name + ".PNG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String s0(@StringRes int id2) {
        String string = getApplication().getString(id2);
        kotlin.jvm.internal.j.g(string, "getApplication<Application>().getString(id)");
        return string;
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
    public static final void x0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean y0() {
        if (!E0()) {
            return false;
        }
        this.toastTextEvent.postValue(new p20.a<>(s0(R.string.cloud_terrace_correcting_hint)));
        return true;
    }

    private final boolean z0() {
        if (!F0()) {
            return false;
        }
        this.toastTextEvent.postValue(new p20.a<>(s0(R.string.cloud_terrace_control_cruising)));
        return true;
    }

    public final MutableLiveData<Boolean> G0() {
        return this.isEditModel;
    }

    public final boolean H0() {
        return this.presetIdList.size() >= 8;
    }

    public final void I0() {
        if (y0() || z0()) {
            return;
        }
        b1();
        String str = this.deviceIdMD5;
        kotlin.jvm.internal.j.e(str);
        LiveMediaAPI.snapshot(str, this.getCurrentBitmapLiveData);
        String string = "";
        for (int i11 = 1; i11 < 9; i11++) {
            boolean z11 = false;
            string = getApplication().getResources().getString(R.string.cloud_terrace_mark_position_name_default_v2, String.valueOf(i11));
            kotlin.jvm.internal.j.g(string, "getApplication<Applicati…default_v2, i.toString())");
            Iterator<String> it = this.presetNameList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (kotlin.jvm.internal.j.c(string, it.next())) {
                        z11 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z11) {
                break;
            }
        }
        this.currentMarkedPositionNameLiveData.setValue(string);
    }

    public final void K0(final String name, final int i11) {
        kotlin.jvm.internal.j.h(name, "name");
        if (y0() || z0()) {
            return;
        }
        MarkPositionRepository markPositionRepository = this.markPositionRepository;
        kotlin.jvm.internal.j.e(markPositionRepository);
        ze0.q<Boolean> qVarO0 = markPositionRepository.T(new CloudTerraceResetInfo(new String[]{String.valueOf(i11)})).o0(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$removeMarkedPosition$removeDisposable$1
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
                this.this$0.b1();
            }
        };
        ze0.q<Boolean> qVarA = qVarO0.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.j0
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerracePresetViewModel.L0(lVar, obj);
            }
        }).A(new e0(this));
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$removeMarkedPosition$removeDisposable$3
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
                CloudTerracePresetViewModel cloudTerracePresetViewModel = this.this$0;
                String str = cloudTerracePresetViewModel.deviceIdMD5;
                kotlin.jvm.internal.j.e(str);
                cloudTerracePresetViewModel.X(str, i11, name);
                int size = this.this$0.presetIdList.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        break;
                    }
                    Integer num = (Integer) this.this$0.presetIdList.get(i12);
                    int i13 = i11;
                    if (num != null && num.intValue() == i13) {
                        this.this$0.presetNameList.remove(i12);
                        this.this$0.presetImageList.remove(i12);
                        this.this$0.presetIdList.remove(i12);
                        break;
                    }
                    i12++;
                }
                DataBindingListAdapter markedPositionListAdapter = this.this$0.getMarkedPositionListAdapter();
                if (markedPositionListAdapter != null) {
                    markedPositionListAdapter.s();
                }
                if (this.this$0.presetIdList.size() == 0 && !((Boolean) g80.i.f(this.this$0.m0(), Boolean.FALSE)).booleanValue()) {
                    this.this$0.m0().setValue(Boolean.TRUE);
                }
                this.this$0.q0().postValue(new p20.a<>(Boolean.TRUE));
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.k0
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerracePresetViewModel.M0(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$removeMarkedPosition$removeDisposable$4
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
                CloudTerracePresetViewModel cloudTerracePresetViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                CloudTerracePresetViewModel.B0(cloudTerracePresetViewModel, it, null, 2, null);
                this.this$0.q0().postValue(new p20.a<>(Boolean.FALSE));
            }
        };
        this.compositeDisposable.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.l0
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerracePresetViewModel.N0(lVar3, obj);
            }
        }));
    }

    public final void O0() {
        Object objF = g80.i.f(this.currentMarkedPositionNameLiveData, "");
        kotlin.jvm.internal.j.g(objF, "getValue(currentMarkedPositionNameLiveData, \"\")");
        String str = (String) objF;
        MarkPositionRepository markPositionRepository = this.markPositionRepository;
        if (markPositionRepository != null) {
            ze0.q<MarkPositionConfirmInfo> qVarO0 = markPositionRepository.R(new CloudTerracePoint(str, "1")).o0(bf0.a.a());
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$sendMarkPositionRequest$1$markDisposable$1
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
                    this.this$0.b1();
                }
            };
            ze0.q<MarkPositionConfirmInfo> qVarA = qVarO0.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.b0
                @Override // df0.g
                public final void accept(Object obj) {
                    CloudTerracePresetViewModel.P0(lVar, obj);
                }
            }).A(new e0(this));
            final yf0.l<MarkPositionConfirmInfo, pf0.j> lVar2 = new yf0.l<MarkPositionConfirmInfo, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$sendMarkPositionRequest$1$markDisposable$3
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(MarkPositionConfirmInfo markPositionConfirmInfo) {
                    invoke2(markPositionConfirmInfo);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MarkPositionConfirmInfo markPositionConfirmInfo) {
                    CloudTerracePresetViewModel cloudTerracePresetViewModel = this.this$0;
                    String str2 = cloudTerracePresetViewModel.deviceIdMD5;
                    kotlin.jvm.internal.j.e(str2);
                    cloudTerracePresetViewModel.c1(str2, markPositionConfirmInfo.getId(), markPositionConfirmInfo.getName(), this.this$0.getScreenShotBitmap());
                    MutableLiveData<Boolean> mutableLiveDataM0 = this.this$0.m0();
                    Boolean bool = Boolean.FALSE;
                    Object objF2 = g80.i.f(mutableLiveDataM0, bool);
                    kotlin.jvm.internal.j.g(objF2, "getValue(onlyShowMarkPositionBtn, false)");
                    if (((Boolean) objF2).booleanValue()) {
                        this.this$0.m0().setValue(bool);
                    }
                    this.this$0.presetIdList.add(0, Integer.valueOf(markPositionConfirmInfo.getId()));
                    ArrayList arrayList = this.this$0.presetImageList;
                    CloudTerracePresetViewModel cloudTerracePresetViewModel2 = this.this$0;
                    String str3 = cloudTerracePresetViewModel2.deviceIdMD5;
                    kotlin.jvm.internal.j.e(str3);
                    arrayList.add(0, cloudTerracePresetViewModel2.o0(str3, markPositionConfirmInfo.getId(), markPositionConfirmInfo.getName()));
                    this.this$0.presetNameList.add(0, markPositionConfirmInfo.getName());
                    DataBindingListAdapter markedPositionListAdapter = this.this$0.getMarkedPositionListAdapter();
                    if (markedPositionListAdapter != null) {
                        markedPositionListAdapter.s();
                    }
                    this.this$0.t0().postValue(new p20.a<>(this.this$0.s0(R.string.wss_success)));
                    this.this$0.Y().postValue(new p20.a<>(new g20.b(Boolean.TRUE)));
                    uo.f.r(this.this$0.deviceIdMD5);
                }
            };
            df0.g<? super MarkPositionConfirmInfo> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.c0
                @Override // df0.g
                public final void accept(Object obj) {
                    CloudTerracePresetViewModel.Q0(lVar2, obj);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$sendMarkPositionRequest$1$markDisposable$4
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
                    this.this$0.Y().postValue(new p20.a<>(new g20.b(Boolean.FALSE, it)));
                    CloudTerracePresetViewModel cloudTerracePresetViewModel = this.this$0;
                    kotlin.jvm.internal.j.g(it, "it");
                    CloudTerracePresetViewModel.B0(cloudTerracePresetViewModel, it, null, 2, null);
                }
            };
            this.compositeDisposable.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.d0
                @Override // df0.g
                public final void accept(Object obj) {
                    CloudTerracePresetViewModel.R0(lVar3, obj);
                }
            }));
        }
    }

    public final void S0(String str) {
        if (g80.x.a(this.deviceIdMD5, str)) {
            return;
        }
        this.deviceIdMD5 = str;
        this.deviceContext = null;
        this.markPositionRepository = null;
        if (str != null) {
            kotlin.jvm.internal.j.e(str);
            TPCameraDeviceContext tPCameraDeviceContextY0 = TPIoTClientManager.Y0(str);
            this.deviceContext = tPCameraDeviceContextY0;
            kotlin.jvm.internal.j.e(tPCameraDeviceContextY0);
            ze0.q<CameraComponent> qVarO0 = ((CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContextY0, CommonCameraRepository.class)).V1().R0(jf0.a.c()).o0(bf0.a.a());
            final yf0.l<CameraComponent, pf0.j> lVar = new yf0.l<CameraComponent, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$setDeviceIdMD5$1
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
                    if (cameraComponent.hasComponent(ComponentType.PTZ)) {
                        CloudTerracePresetViewModel cloudTerracePresetViewModel = this.this$0;
                        TPCameraDeviceContext tPCameraDeviceContext = cloudTerracePresetViewModel.deviceContext;
                        kotlin.jvm.internal.j.e(tPCameraDeviceContext);
                        cloudTerracePresetViewModel.C0(tPCameraDeviceContext);
                    }
                }
            };
            df0.g<? super CameraComponent> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.m0
                @Override // df0.g
                public final void accept(Object obj) {
                    CloudTerracePresetViewModel.T0(lVar, obj);
                }
            };
            final CloudTerracePresetViewModel$setDeviceIdMD5$2 cloudTerracePresetViewModel$setDeviceIdMD5$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$setDeviceIdMD5$2
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    qb0.a.f(CloudTerracePresetViewModel.L, Log.getStackTraceString(th2));
                }
            };
            this.compositeDisposable.c(qVarO0.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.w
                @Override // df0.g
                public final void accept(Object obj) {
                    CloudTerracePresetViewModel.U0(cloudTerracePresetViewModel$setDeviceIdMD5$2, obj);
                }
            }));
        }
    }

    public final void U(CloudTerraceControlViewModel viewModel) {
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        this.cloudTerraceControlViewModel = viewModel;
    }

    public final void V0(LifecycleOwner lifeCycleOwner) {
        kotlin.jvm.internal.j.h(lifeCycleOwner, "lifeCycleOwner");
        lifeCycleOwner.getLifecycle().addObserver(this);
        this.markPositionMediatorLiveData.observe(lifeCycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudTerracePresetViewModel.W0(this.f59532a, (ArrayList) obj);
            }
        });
        this.onlyShowMarkPositionBtn.observe(lifeCycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.play.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudTerracePresetViewModel.X0(this.f59541a, (Boolean) obj);
            }
        });
    }

    public final void W() {
        if (g80.i.j(this.loading)) {
            this.loading.postValue(Boolean.FALSE);
        }
    }

    public final MutableLiveData<p20.a<g20.b<Boolean>>> Y() {
        return this.addMarkPositionEvent;
    }

    public final void Y0(DataBindingListAdapter dataBindingListAdapter) {
        this.markedPositionListAdapter = dataBindingListAdapter;
    }

    public final MutableLiveData<String> Z() {
        return this.currentMarkedPositionNameLiveData;
    }

    public final void Z0(Bitmap bitmap) {
        this.screenShotBitmap = bitmap;
    }

    public final MutableLiveData<x40.f<Pair<Bitmap, String>>> a0() {
        return this.getCurrentBitmapLiveData;
    }

    public final void a1(boolean z11) {
        this.isVisibleToUser = z11;
    }

    public final MutableLiveData<Boolean> b0() {
        return this.loading;
    }

    public final MutableLiveData<p20.a<Boolean>> c0() {
        return this.markPositionEvent;
    }

    public final MediatorLiveData<ArrayList<MarkedPositionInfo>> d0() {
        return this.markPositionMediatorLiveData;
    }

    public final ArrayList<Integer> e0() {
        return this.presetIdList;
    }

    public final ArrayList<String> f0() {
        return this.presetNameList;
    }

    public final ArrayList<Object> g0() {
        return this.presetImageList;
    }

    public final void h0(final boolean z11) {
        MarkPositionRepository markPositionRepository = this.markPositionRepository;
        if (markPositionRepository != null) {
            kotlin.jvm.internal.j.e(markPositionRepository);
            ze0.q<ArrayList<MarkedPositionInfo>> qVarI = markPositionRepository.I(new CloudTerracePresetViewModel$getMarkedPosition$1(this));
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$getMarkedPosition$2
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
                    if (z11) {
                        this.b1();
                    }
                }
            };
            ze0.q<ArrayList<MarkedPositionInfo>> qVarA = qVarI.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.v
                @Override // df0.g
                public final void accept(Object obj) {
                    CloudTerracePresetViewModel.j0(lVar, obj);
                }
            }).A(new e0(this));
            final CloudTerracePresetViewModel$getMarkedPosition$4 cloudTerracePresetViewModel$getMarkedPosition$4 = new yf0.l<ArrayList<MarkedPositionInfo>, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$getMarkedPosition$4
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(ArrayList<MarkedPositionInfo> arrayList) {
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(ArrayList<MarkedPositionInfo> arrayList) {
                    invoke2(arrayList);
                    return pf0.j.f86523a;
                }
            };
            df0.g<? super ArrayList<MarkedPositionInfo>> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.f0
                @Override // df0.g
                public final void accept(Object obj) {
                    CloudTerracePresetViewModel.k0(cloudTerracePresetViewModel$getMarkedPosition$4, obj);
                }
            };
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$getMarkedPosition$5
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
                public final void invoke2(Throwable it) {
                    if (z11) {
                        CloudTerracePresetViewModel cloudTerracePresetViewModel = this;
                        kotlin.jvm.internal.j.g(it, "it");
                        CloudTerracePresetViewModel.B0(cloudTerracePresetViewModel, it, null, 2, null);
                    } else {
                        CloudTerracePresetViewModel cloudTerracePresetViewModel2 = this;
                        kotlin.jvm.internal.j.g(it, "it");
                        cloudTerracePresetViewModel2.A0(it, null);
                    }
                    this.d0().postValue(new ArrayList<>());
                }
            };
            this.compositeDisposable.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.g0
                @Override // df0.g
                public final void accept(Object obj) {
                    CloudTerracePresetViewModel.i0(lVar2, obj);
                }
            }));
        }
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final DataBindingListAdapter getMarkedPositionListAdapter() {
        return this.markedPositionListAdapter;
    }

    public final MutableLiveData<Boolean> m0() {
        return this.onlyShowMarkPositionBtn;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onActivityDestroyed() {
        this.compositeDisposable.e();
        V();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onActivityStarted() {
        h0(this.presetIdList.size() == 0 && this.isVisibleToUser);
    }

    public final MutableLiveData<p20.a<Boolean>> p0() {
        return this.presetLimitEvent;
    }

    public final MutableLiveData<p20.a<Boolean>> q0() {
        return this.removeMarkPositionEvent;
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public final Bitmap getScreenShotBitmap() {
        return this.screenShotBitmap;
    }

    public final MutableLiveData<p20.a<String>> t0() {
        return this.toastTextEvent;
    }

    public final void u0(int i11) {
        if (y0() || z0()) {
            return;
        }
        MarkPositionRepository markPositionRepository = this.markPositionRepository;
        kotlin.jvm.internal.j.e(markPositionRepository);
        ze0.q<Boolean> qVarN = markPositionRepository.N(i11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$gotoMarkedPosition$1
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
                this.this$0.b1();
            }
        };
        ze0.q<Boolean> qVarA = qVarN.H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.x
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerracePresetViewModel.v0(lVar, obj);
            }
        }).A(new e0(this));
        final CloudTerracePresetViewModel$gotoMarkedPosition$3 cloudTerracePresetViewModel$gotoMarkedPosition$3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$gotoMarkedPosition$3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.y
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerracePresetViewModel.w0(cloudTerracePresetViewModel$gotoMarkedPosition$3, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel$gotoMarkedPosition$4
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
                CloudTerracePresetViewModel cloudTerracePresetViewModel = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                CloudTerracePresetViewModel.B0(cloudTerracePresetViewModel, it, null, 2, null);
            }
        };
        this.compositeDisposable.c(qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.play.z
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerracePresetViewModel.x0(lVar2, obj);
            }
        }));
    }
}
