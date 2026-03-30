package com.tplink.iot.view.ipcamera.preview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.ActivityCameraPreviewCloudVideoServerBinding;
import com.tplink.iot.databinding.ActivityCameraPreviewEmptyBinding;
import com.tplink.iot.databinding.FragmentTapoCameraPreviewBinding;
import com.tplink.iot.databinding.ItemCameraPreviewBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewSortActivity;
import com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment;
import com.tplink.iot.view.ipcamera.preview.display.PreviewDisplayAdapter;
import com.tplink.iot.view.ipcamera.preview.mode.HomeAwayModeManager;
import com.tplink.iot.view.ipcamera.preview.mode.ModeSettingActivity;
import com.tplink.iot.view.quicksetup.common.SelectDeviceModelActivity;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.CameraPreviewViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.iot.widget.camerapreview.PreviewDisplayView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libmediaapi.live.PreviewMediaAPI;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.VideoRatio;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.libpag.PAGView;

/* JADX INFO: compiled from: TapoCameraPreviewFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u009d\u00012\u00020\u0001:\u0002\u009e\u0001B\t¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0002J(\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012H\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\bH\u0002JP\u0010\u001c\u001a\u00020\b2\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012H\u0002J@\u0010\u001f\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012H\u0002J\b\u0010 \u001a\u00020\bH\u0002J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\"\u001a\u00020\bH\u0002J\b\u0010#\u001a\u00020\bH\u0002J(\u0010'\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u000eH\u0002J\u0018\u0010+\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)H\u0002J\u0010\u0010,\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010-\u001a\u00020\u0015H\u0002J8\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012H\u0002J\u0010\u0010/\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u00100\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J&\u00103\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u00102\u001a\u0004\u0018\u000101H\u0016J\b\u00104\u001a\u00020\bH\u0016J\b\u00105\u001a\u00020\bH\u0016J\u0006\u00106\u001a\u00020\bJ\u0010\u00109\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u000107J\b\u0010:\u001a\u00020\bH\u0016J\b\u0010;\u001a\u00020\bH\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u000eH\u0016J\b\u0010>\u001a\u00020\bH\u0016J\"\u0010C\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u00152\u0006\u0010@\u001a\u00020\u00152\b\u0010B\u001a\u0004\u0018\u00010AH\u0016R\u0014\u0010F\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082D¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR&\u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010`\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u000e0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\u000e0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010cR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u000e0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010cR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020\u000e0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010cR$\u0010l\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010\\R$\u0010o\u001a\u0012\u0012\u0004\u0012\u00020m0\u0010j\b\u0012\u0004\u0012\u00020m`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010\\R$\u0010r\u001a\u0012\u0012\u0004\u0012\u00020p0\u0010j\b\u0012\u0004\u0012\u00020p`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010\\R\u0014\u0010t\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\bs\u0010_R\u0014\u0010v\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\bu\u0010_R\u0014\u0010x\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\bw\u0010_R0\u0010}\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020m0yj\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020m`z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010\u0081\u0001\u001a\u00020~8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001d\u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010\u008d\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008d\u0001R\u001c\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/TapoCameraPreviewFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "Ff", "Lpf0/j;", "initView", "Ye", "Pf", "gh", "Sf", "", "inHomeModel", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "deviceIdMD5List", "lg", "", "cameraNum", "ah", "jf", "sourceDeviceIdMD5List", "onlineDeviceIdMd5List", "offlineDeviceIdMd5List", "fh", "connectionErrorDeviceIdMD5List", "allDeviceIdMD5List", "zg", "Ze", "Lg", "ff", "yg", "position", "deviceIdMD5", "isOnline", "ng", "startRotate", "Landroid/widget/ImageView;", "ivRefresh", "eh", "Bf", "nf", "qf", "ch", "vg", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "onPause", "onStart", "nh", "Landroid/view/MotionEvent;", "ev", "mh", "onStop", "onResume", "hidden", "onHiddenChanged", "onDestroyView", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "c", "I", "REQUEST_CODE_SORT", "", "d", "J", "CHECK_DELAY", "Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "e", "Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "tf", "()Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "sg", "(Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;)V", "cameraPreviewViewModel", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "f", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "wf", "()Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "tg", "(Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;)V", "cloudVideoViewModel", "g", "Ljava/util/ArrayList;", "orderList", "i", "Ljava/lang/String;", "mCurrentUserName", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "isDeviceListEmpty", "o", "isOnlyDeviceUser", "p", "isTapoDeviceEmpty", "q", "isShowCloudVideoAd", "r", "cameraDeviceIdMD5List", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "s", "previewDeviceListData", "Lcom/tplink/iot/view/ipcamera/preview/e0;", "v", "deviceListWithConnectionError", "w", "MODE_LOADING_TAG", "x", "MODE_FAIL_TAG", "y", "MODE_SUCCESS_TAG", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "z", "Ljava/util/HashMap;", "cameraPreviewInfoMap", "Lcom/tplink/iot/view/ipcamera/preview/display/PreviewDisplayAdapter;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/iot/view/ipcamera/preview/display/PreviewDisplayAdapter;", "recyclerViewAdapter", "Lio/reactivex/disposables/a;", "B", "Lio/reactivex/disposables/a;", "getCompositeDisposable", "()Lio/reactivex/disposables/a;", "compositeDisposable", "Lo1/a;", "H", "Lo1/a;", "preConnectivity", "Lcom/tplink/iot/widget/UniversalDialog;", "Lcom/tplink/iot/widget/UniversalDialog;", "modeLoadingDialog", "L", "modeActivateFailDialog", "M", "modeActivateSuccessDialog", "Landroidx/recyclerview/widget/RecyclerView;", "P", "Landroidx/recyclerview/widget/RecyclerView;", "dialogRecyclerView", "Lcom/tplink/iot/databinding/FragmentTapoCameraPreviewBinding;", "Q", "Lcom/tplink/iot/databinding/FragmentTapoCameraPreviewBinding;", "dataBinding", "<init>", "()V", "X", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoCameraPreviewFragment extends BaseFragment {
    private static final String Y = "currentUserName";

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private PreviewDisplayAdapter recyclerViewAdapter;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private o1.a preConnectivity;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private UniversalDialog modeLoadingDialog;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private UniversalDialog modeActivateFailDialog;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private UniversalDialog modeActivateSuccessDialog;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private RecyclerView dialogRecyclerView;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private FragmentTapoCameraPreviewBinding dataBinding;
    public Map<Integer, View> W = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int REQUEST_CODE_SORT = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long CHECK_DELAY = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public CameraPreviewViewModel cameraPreviewViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public CloudVideoViewModel cloudVideoViewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ArrayList<String> orderList;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mCurrentUserName;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isDeviceListEmpty;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isOnlyDeviceUser;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isTapoDeviceEmpty;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isShowCloudVideoAd;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> cameraDeviceIdMD5List;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<CameraPreviewInfo> previewDeviceListData;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<CameraPreviewInfoWithConnectionError> deviceListWithConnectionError;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final String MODE_LOADING_TAG;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final String MODE_FAIL_TAG;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final String MODE_SUCCESS_TAG;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, CameraPreviewInfo> cameraPreviewInfoMap;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment$initView$2, reason: invalid class name */
    /* JADX INFO: compiled from: TapoCameraPreviewFragment.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/view/ipcamera/preview/TapoCameraPreviewFragment$initView$2", "Landroidx/core/widget/NestedScrollView$OnScrollChangeListener;", "Landroidx/core/widget/NestedScrollView;", "v", "", "scrollX", "scrollY", "oldScrollX", "oldScrollY", "Lpf0/j;", "onScrollChange", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass2 implements NestedScrollView.OnScrollChangeListener {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(TapoCameraPreviewFragment this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.Ye();
        }

        @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
        public void onScrollChange(NestedScrollView v11, int i11, int i12, int i13, int i14) {
            kotlin.jvm.internal.j.h(v11, "v");
            ((BaseFragment) TapoCameraPreviewFragment.this).f64105a.removeCallbacksAndMessages(null);
            com.tplink.libbaseui.base.core.r rVar = ((BaseFragment) TapoCameraPreviewFragment.this).f64105a;
            final TapoCameraPreviewFragment tapoCameraPreviewFragment = TapoCameraPreviewFragment.this;
            rVar.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.q1
                @Override // java.lang.Runnable
                public final void run() {
                    TapoCameraPreviewFragment.AnonymousClass2.b(tapoCameraPreviewFragment);
                }
            }, TapoCameraPreviewFragment.this.CHECK_DELAY);
        }
    }

    public TapoCameraPreviewFragment() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.TRUE;
        mutableLiveData.setValue(bool);
        this.isDeviceListEmpty = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(bool);
        this.isOnlyDeviceUser = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(bool);
        this.isTapoDeviceEmpty = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(Boolean.FALSE);
        this.isShowCloudVideoAd = mutableLiveData4;
        this.cameraDeviceIdMD5List = new ArrayList<>();
        this.previewDeviceListData = new ArrayList<>();
        this.deviceListWithConnectionError = new ArrayList<>();
        this.MODE_LOADING_TAG = "mode_loading_tag";
        this.MODE_FAIL_TAG = "mode_fail_tag";
        this.MODE_SUCCESS_TAG = "mode_success_tag";
        this.cameraPreviewInfoMap = new HashMap<>();
        this.compositeDisposable = new io.reactivex.disposables.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Bf(boolean inHomeModel) {
        int size = this.deviceListWithConnectionError.size();
        int iNf = nf();
        int i11 = R.string.one_camera_set_home_mode;
        int i12 = R.string.some_cameras_set_home_mode;
        if (size == 1) {
            if (iNf == 0) {
                StringBuilder sb2 = new StringBuilder();
                if (!inHomeModel) {
                    i11 = R.string.one_camera_set_away_mode;
                }
                sb2.append(getString(i11, 1));
                sb2.append(' ');
                sb2.append(getString(R.string.some_cameras_fail_to_set, 0));
                return sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder();
            if (!inHomeModel) {
                i12 = R.string.some_cameras_set_away_mode;
            }
            sb3.append(getString(i12, 0));
            sb3.append(' ');
            sb3.append(getString(R.string.one_camera_fail_to_set, 1));
            return sb3.toString();
        }
        if (size == 2 && iNf == 1) {
            StringBuilder sb4 = new StringBuilder();
            if (!inHomeModel) {
                i11 = R.string.one_camera_set_away_mode;
            }
            sb4.append(getString(i11, 1));
            sb4.append(' ');
            sb4.append(getString(R.string.one_camera_fail_to_set, 1));
            return sb4.toString();
        }
        if (iNf == 1) {
            StringBuilder sb5 = new StringBuilder();
            if (!inHomeModel) {
                i12 = R.string.some_cameras_set_away_mode;
            }
            sb5.append(getString(i12, Integer.valueOf(size - iNf)));
            sb5.append(' ');
            sb5.append(getString(R.string.one_camera_fail_to_set, 1));
            return sb5.toString();
        }
        if (iNf == size - 1) {
            StringBuilder sb6 = new StringBuilder();
            if (!inHomeModel) {
                i11 = R.string.one_camera_set_away_mode;
            }
            sb6.append(getString(i11, 1));
            sb6.append(' ');
            sb6.append(getString(R.string.some_cameras_fail_to_set, Integer.valueOf(iNf)));
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder();
        if (!inHomeModel) {
            i12 = R.string.some_cameras_set_away_mode;
        }
        sb7.append(getString(i12, Integer.valueOf(size - iNf)));
        sb7.append(' ');
        sb7.append(getString(R.string.some_cameras_fail_to_set, Integer.valueOf(iNf)));
        return sb7.toString();
    }

    private final View Ff(LayoutInflater inflater, ViewGroup container) {
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding = (FragmentTapoCameraPreviewBinding) DataBindingUtil.inflate(inflater, R.layout.fragment_tapo_camera_preview, container, false);
        fragmentTapoCameraPreviewBinding.setLifecycleOwner(this);
        fragmentTapoCameraPreviewBinding.e(this.isDeviceListEmpty);
        fragmentTapoCameraPreviewBinding.f(this.isOnlyDeviceUser);
        fragmentTapoCameraPreviewBinding.h(this.isTapoDeviceEmpty);
        fragmentTapoCameraPreviewBinding.d(this.isShowCloudVideoAd);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCameraPreviewFragment.If(this.f53156a, view);
            }
        };
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCameraPreviewFragment.Lf(this.f53159a, view);
            }
        };
        fragmentTapoCameraPreviewBinding.f35684d.f26135b.setOnClickListener(onClickListener);
        fragmentTapoCameraPreviewBinding.f35684d.f26134a.setOnClickListener(onClickListener);
        fragmentTapoCameraPreviewBinding.f35684d.f26137d.setOnClickListener(onClickListener2);
        fragmentTapoCameraPreviewBinding.f35684d.f26136c.setOnClickListener(onClickListener2);
        this.dataBinding = fragmentTapoCameraPreviewBinding;
        if (fragmentTapoCameraPreviewBinding != null) {
            return fragmentTapoCameraPreviewBinding.getRoot();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hg(yf0.l tmp0, View view) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void If(TapoCameraPreviewFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = view.getId() == R.id.item_home_mode;
        if (z11) {
            if (w10.c.d0()) {
                this$0.vg(z11);
            }
        } else if (w10.c.c0()) {
            this$0.vg(z11);
        }
        if (w10.c.b0()) {
            this$0.yg();
            return;
        }
        Object objClone = this$0.cameraDeviceIdMD5List.clone();
        kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        if (this$0.qf(z11, (ArrayList) objClone).isEmpty()) {
            this$0.ch(z11);
            return;
        }
        Object objClone2 = this$0.cameraDeviceIdMD5List.clone();
        kotlin.jvm.internal.j.f(objClone2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        this$0.lg(z11, this$0.qf(z11, (ArrayList) objClone2));
        if (z11) {
            uo.f.n();
        } else {
            uo.f.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ig(TapoCameraPreviewFragment this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Object objClone = this$0.cameraDeviceIdMD5List.clone();
        kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        this$0.lg(z11, this$0.qf(z11, (ArrayList) objClone));
        this$0.Ze();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jg(TapoCameraPreviewFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ze();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lf(TapoCameraPreviewFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = view.getId() == R.id.iv_home_mode_more;
        if (z11) {
            if (w10.c.d0()) {
                this$0.vg(z11);
            }
        } else if (w10.c.c0()) {
            this$0.vg(z11);
        }
        if (w10.c.b0()) {
            this$0.yg();
            return;
        }
        ModeSettingActivity.Companion aVar = ModeSettingActivity.INSTANCE;
        Context contextRequireContext = this$0.requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        aVar.a(contextRequireContext, view.getId() == R.id.iv_home_mode_more, this$0.previewDeviceListData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lg(boolean z11) {
        ff();
        UniversalDialog.a aVarP = new UniversalDialog.a().p(R.layout.dialog_home_away_mode_success);
        Object[] objArr = new Object[1];
        objArr[0] = getString(z11 ? R.string.camera_home_mode : R.string.camera_away_mode);
        UniversalDialog universalDialogM = aVarP.r(getString(R.string.mode_active_success_detail, objArr)).t(getString(R.string.action_got_it)).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.preview.d1
            @Override // com.tplink.iot.widget.UniversalDialog.c
            public final void a() {
                TapoCameraPreviewFragment.Pg(this.f52909a);
            }
        }).m();
        this.modeActivateSuccessDialog = universalDialogM;
        if (universalDialogM != null) {
            universalDialogM.setCancelable(false);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "requireActivity().suppor…anager.beginTransaction()");
        UniversalDialog universalDialog = this.modeActivateSuccessDialog;
        kotlin.jvm.internal.j.e(universalDialog);
        fragmentTransactionBeginTransaction.add(universalDialog, this.MODE_SUCCESS_TAG);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        uo.f.u();
    }

    private final void Pf() {
        ArrayList<String> arrayList;
        sg((CameraPreviewViewModel) ViewModelProviders.of(this).get(CameraPreviewViewModel.class));
        tg((CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class));
        Context contextRequireContext = requireContext();
        CameraPreviewSortActivity.Companion companion = CameraPreviewSortActivity.INSTANCE;
        String string = new zb0.a(contextRequireContext, companion.a()).f(companion.b(), "");
        kotlin.jvm.internal.j.g(string, "string");
        if ((string.length() == 0) || (arrayList = (ArrayList) JsonUtils.b(string, ArrayList.class)) == null) {
            arrayList = new ArrayList<>();
        }
        this.orderList = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pg(TapoCameraPreviewFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ff();
    }

    private final void Sf() {
        ze0.q<o1.a> qVarO0 = o1.d.a(AppContext.f64084c).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<o1.a, pf0.j> lVar = new yf0.l<o1.a, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment$initNetworkStateListener$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(o1.a aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(o1.a aVar) {
                boolean z11 = false;
                if (!aVar.a()) {
                    Iterator it = this.this$0.previewDeviceListData.iterator();
                    while (it.hasNext()) {
                        ((CameraPreviewInfo) it.next()).o(false);
                    }
                    PreviewDisplayAdapter previewDisplayAdapter = this.this$0.recyclerViewAdapter;
                    if (previewDisplayAdapter == null) {
                        kotlin.jvm.internal.j.y("recyclerViewAdapter");
                        previewDisplayAdapter = null;
                    }
                    previewDisplayAdapter.s();
                    return;
                }
                if (this.this$0.preConnectivity != null) {
                    o1.a aVar2 = this.this$0.preConnectivity;
                    if (aVar2 != null && aVar2.i() == 0) {
                        z11 = true;
                    }
                    if (!z11 || aVar.i() != 0) {
                        if (this.this$0.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                            this.this$0.preConnectivity = aVar;
                            this.this$0.tf().C();
                            PreviewMediaAPI.onNetworkChanged();
                            PreviewMediaAPI.destroyAllDoubleTalkClient();
                            return;
                        }
                        return;
                    }
                }
                this.this$0.preConnectivity = aVar;
            }
        };
        this.compositeDisposable.c(qVarO0.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.k1
            @Override // df0.g
            public final void accept(Object obj) {
                TapoCameraPreviewFragment.Vf(lVar, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wf(TapoCameraPreviewFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            SelectDeviceModelActivity.INSTANCE.a(activity, 2, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xf(TapoCameraPreviewFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            SelectDeviceModelActivity.INSTANCE.a(activity, 2, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ye() {
        View childAt;
        KasaPreviewDisplayView kasaPreviewDisplayView;
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) _$_findCachedViewById(oo.a.recyclerView)).getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        ArrayList arrayList = new ArrayList();
        if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
            while (true) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition != null && viewFindViewByPosition.getGlobalVisibleRect(new Rect())) {
                    arrayList.add(Integer.valueOf(iFindFirstVisibleItemPosition));
                }
                if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                    break;
                } else {
                    iFindFirstVisibleItemPosition++;
                }
            }
        }
        int childCount = linearLayoutManager.getChildCount();
        if (childCount < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            if (!arrayList.contains(Integer.valueOf(i11)) && (childAt = linearLayoutManager.getChildAt(i11)) != null) {
                RecyclerView.ViewHolder childViewHolder = ((RecyclerView) _$_findCachedViewById(oo.a.recyclerView)).getChildViewHolder(childAt);
                if (childViewHolder instanceof DataBindingListAdapter.ViewHolder) {
                    DataBindingListAdapter.ViewHolder viewHolder = (DataBindingListAdapter.ViewHolder) childViewHolder;
                    ViewDataBinding dataBinding = viewHolder.getDataBinding();
                    View root = dataBinding != null ? dataBinding.getRoot() : null;
                    if (root != null) {
                        int itemViewType = viewHolder.getItemViewType();
                        if (itemViewType == 1) {
                            PreviewDisplayView previewDisplayView = (PreviewDisplayView) root.findViewById(R.id.previewDisplayView);
                            if (previewDisplayView != null) {
                                previewDisplayView.I();
                            }
                        } else if (itemViewType == 2 && (kasaPreviewDisplayView = (KasaPreviewDisplayView) root.findViewById(R.id.live_stream_component_view)) != null) {
                            kasaPreviewDisplayView.E();
                        }
                    }
                }
            }
            if (i11 == childCount) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final void Ze() {
        UniversalDialog universalDialog = this.modeActivateFailDialog;
        if (universalDialog != null) {
            universalDialog.dismissAllowingStateLoss();
        }
        this.modeActivateFailDialog = null;
        this.dialogRecyclerView = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ag(TapoCameraPreviewFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.z.C();
        BillingActivity.fh(this$0.requireActivity(), com.tplink.libbaseui.base.utils.v.j());
    }

    private final void ah(int i11) {
        String string = getString(i11 == 1 ? R.string.home_one_camera : R.string.home_all_camera, "0/" + i11);
        kotlin.jvm.internal.j.g(string, "getString(if (cameraNum …          \"0/$cameraNum\")");
        UniversalDialog universalDialog = this.modeLoadingDialog;
        if (universalDialog != null) {
            universalDialog.Vc(string);
        }
        if (this.modeLoadingDialog == null) {
            UniversalDialog universalDialogM = new UniversalDialog.a().p(R.layout.dialog_home_away_mode_loading).r(string).m();
            this.modeLoadingDialog = universalDialogM;
            if (universalDialogM != null) {
                universalDialogM.setCancelable(false);
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "requireActivity().suppor…anager.beginTransaction()");
        UniversalDialog universalDialog2 = this.modeLoadingDialog;
        if (!org.apache.commons.lang.b.d(universalDialog2 != null ? Boolean.valueOf(universalDialog2.isAdded()) : null)) {
            UniversalDialog universalDialog3 = this.modeLoadingDialog;
            kotlin.jvm.internal.j.e(universalDialog3);
            fragmentTransactionBeginTransaction.add(universalDialog3, this.MODE_LOADING_TAG);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bg(TapoCameraPreviewFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isShowCloudVideoAd.setValue(Boolean.FALSE);
        this$0.wf().y2();
        uo.z.G(UriStreamType.PREVIEW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cg() {
        PreviewMediaAPI.destroyAllDisplayAndStream();
    }

    private final void ch(final boolean z11) {
        new TPMaterialDialogV2.Builder(requireContext()).i(R.string.home_away_mode_no_device, R.color.common_iot_dark_black).o(R.string.guard_mode_settings, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.preview.c1
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                TapoCameraPreviewFragment.dh(this.f52903a, z11, view);
            }
        }).l(R.string.action_cancel, R.color.common_iot_main_blue, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dg(TapoCameraPreviewFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (com.tplink.libbaseui.base.core.l.d()) {
            return;
        }
        PreviewMediaAPI.destroyAllDisplayAndStream();
        PreviewDisplayAdapter previewDisplayAdapter = this$0.recyclerViewAdapter;
        if (previewDisplayAdapter == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
            previewDisplayAdapter = null;
        }
        previewDisplayAdapter.C();
        System.out.println((Object) "DisplayViewState,stopPlay due to enter background");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dh(TapoCameraPreviewFragment this$0, boolean z11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ModeSettingActivity.Companion aVar = ModeSettingActivity.INSTANCE;
        Context contextRequireContext = this$0.requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        aVar.a(contextRequireContext, z11, this$0.previewDeviceListData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void eh(boolean z11, ImageView imageView) {
        if (z11) {
            imageView.startAnimation(AnimationUtils.loadAnimation(requireContext(), R.anim.anim_common_roate));
        } else {
            imageView.clearAnimation();
        }
        imageView.setEnabled(!z11);
    }

    private final void ff() {
        UniversalDialog universalDialog = this.modeActivateSuccessDialog;
        if (universalDialog != null) {
            universalDialog.dismissAllowingStateLoss();
        }
        this.modeActivateSuccessDialog = null;
    }

    private final void fh(ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3) {
        for (String str : arrayList) {
            CameraPreviewInfo cameraPreviewInfo = this.cameraPreviewInfoMap.get(str);
            boolean z11 = false;
            if (cameraPreviewInfo != null && cameraPreviewInfo.getOnline()) {
                z11 = true;
            }
            (z11 ? arrayList2 : arrayList3).add(str);
        }
    }

    private final void gh() {
        tf().w().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoCameraPreviewFragment.hh(this.f53188a, (List) obj);
            }
        });
        tf().y().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.h1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoCameraPreviewFragment.jh(this.f52925a, (List) obj);
            }
        });
        LiveData<TCAccountBean> liveDataZ = tf().z();
        if (liveDataZ != null) {
            final yf0.l<TCAccountBean, pf0.j> lVar = new yf0.l<TCAccountBean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment$subscribeData$3
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(TCAccountBean tCAccountBean) {
                    invoke2(tCAccountBean);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TCAccountBean tCAccountBean) {
                    this.this$0.mCurrentUserName = String.valueOf(tCAccountBean != null ? tCAccountBean.getCloudUserName() : null);
                }
            };
            liveDataZ.observeForever(new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.i1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    TapoCameraPreviewFragment.kh(lVar, obj);
                }
            });
        }
        MutableLiveData<Boolean> mutableLiveData = this.isDeviceListEmpty;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment$subscribeData$4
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
                ActivityCameraPreviewEmptyBinding activityCameraPreviewEmptyBinding;
                PAGView pAGView;
                ActivityCameraPreviewEmptyBinding activityCameraPreviewEmptyBinding2;
                PAGView pAGView2;
                if (org.apache.commons.lang.b.d(bool)) {
                    FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding = this.this$0.dataBinding;
                    if (fragmentTapoCameraPreviewBinding == null || (activityCameraPreviewEmptyBinding2 = fragmentTapoCameraPreviewBinding.f35682b) == null || (pAGView2 = activityCameraPreviewEmptyBinding2.f26128d) == null) {
                        return;
                    }
                    pAGView2.play();
                    return;
                }
                FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding2 = this.this$0.dataBinding;
                if (fragmentTapoCameraPreviewBinding2 == null || (activityCameraPreviewEmptyBinding = fragmentTapoCameraPreviewBinding2.f35682b) == null || (pAGView = activityCameraPreviewEmptyBinding.f26128d) == null) {
                    return;
                }
                pAGView.stop();
            }
        };
        mutableLiveData.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TapoCameraPreviewFragment.lh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v8, types: [T, java.lang.String] */
    public static final void hh(final TapoCameraPreviewFragment this$0, List list) {
        boolean z11;
        PullToRefreshContainer pullToRefreshContainer;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding = this$0.dataBinding;
        if (fragmentTapoCameraPreviewBinding != null && (pullToRefreshContainer = fragmentTapoCameraPreviewBinding.f35688i) != null) {
            pullToRefreshContainer.A();
        }
        if (PreviewMediaAPI.getPlayingDevices().size() + fb.h.k().l() > 0) {
            return;
        }
        Collections.sort(list, new h0());
        this$0.cameraDeviceIdMD5List.clear();
        this$0.cameraPreviewInfoMap.clear();
        this$0.previewDeviceListData.clear();
        boolean z12 = true;
        this$0.isDeviceListEmpty.setValue(Boolean.valueOf(list == null || list.isEmpty()));
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding2 = this$0.dataBinding;
        PreviewDisplayAdapter previewDisplayAdapter = null;
        TextView textView = fragmentTapoCameraPreviewBinding2 != null ? fragmentTapoCameraPreviewBinding2.f35685e : null;
        if (textView != null) {
            FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
            Object[] objArr = new Object[1];
            objArr[0] = list != null ? Integer.valueOf(list.size()) : null;
            textView.setText(fragmentActivityRequireActivity.getString(R.string.camera_preview_camera_title, objArr));
        }
        if (list != null) {
            Iterator it = list.iterator();
            boolean z13 = true;
            z11 = true;
            while (it.hasNext()) {
                final BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
                if (z13 && !baseALIoTDevice.isUserRoleTypeDevice()) {
                    z13 = false;
                }
                if (z11 && baseALIoTDevice.isTapoCamera()) {
                    z11 = false;
                }
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = "";
                final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                ref$ObjectRef2.element = "";
                Context context = this$0.getContext();
                if (context != null) {
                    g0 g0Var = g0.f52922a;
                    ref$ObjectRef.element = g0Var.b(context, baseALIoTDevice);
                    ref$ObjectRef2.element = g0Var.d(context, baseALIoTDevice);
                }
                if (baseALIoTDevice instanceof ALCameraDevice) {
                    z70.o.p(((ALCameraDevice) baseALIoTDevice).getDeviceIdMD5(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.b1
                        @Override // h80.b
                        public final void a(Object obj) {
                            TapoCameraPreviewFragment.ih(baseALIoTDevice, ref$ObjectRef2, ref$ObjectRef, this$0, (com.tplink.libtpmediaother.database.model.c) obj);
                        }
                    });
                } else if (baseALIoTDevice instanceof ALKasaDevice) {
                    ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
                    String deviceIdMD5 = aLKasaDevice.getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
                    String strA = g0.f52922a.a(baseALIoTDevice);
                    String str = (String) ref$ObjectRef2.element;
                    boolean zIsOnline = aLKasaDevice.isOnline();
                    boolean z14 = aLKasaDevice.getDeviceState() == EnumIoTDeviceState.ONLINE;
                    li.a aVarJ = x7.i.u().p().a().j(aLKasaDevice.getDeviceId());
                    CameraPreviewInfo cameraPreviewInfo = new CameraPreviewInfo(deviceIdMD5, strA, str, zIsOnline, z14, aVarJ != null ? aVarJ.c() : null, (String) ref$ObjectRef.element);
                    HashMap<String, CameraPreviewInfo> map = this$0.cameraPreviewInfoMap;
                    String deviceIdMD52 = aLKasaDevice.getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD52, "device.deviceIdMD5");
                    map.put(deviceIdMD52, cameraPreviewInfo);
                    this$0.previewDeviceListData.add(cameraPreviewInfo);
                    this$0.cameraDeviceIdMD5List.add(cameraPreviewInfo.getDeviceIdMD5());
                }
            }
            z12 = z13;
        } else {
            z11 = true;
        }
        this$0.isOnlyDeviceUser.setValue(Boolean.valueOf(z12));
        this$0.isTapoDeviceEmpty.setValue(Boolean.valueOf(z11));
        PreviewDisplayAdapter previewDisplayAdapter2 = this$0.recyclerViewAdapter;
        if (previewDisplayAdapter2 == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
        } else {
            previewDisplayAdapter = previewDisplayAdapter2;
        }
        previewDisplayAdapter.s();
        if (z12 || !this$0.wf().q0()) {
            this$0.isShowCloudVideoAd.setValue(Boolean.FALSE);
        } else {
            this$0.wf().e1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void ih(BaseALIoTDevice device, Ref$ObjectRef deviceStatusInfo, Ref$ObjectRef location, TapoCameraPreviewFragment this$0, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(device, "$device");
        kotlin.jvm.internal.j.h(deviceStatusInfo, "$deviceStatusInfo");
        kotlin.jvm.internal.j.h(location, "$location");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ALCameraDevice aLCameraDevice = (ALCameraDevice) device;
        String deviceIdMD5 = aLCameraDevice.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
        CameraPreviewInfo cameraPreviewInfo = new CameraPreviewInfo(deviceIdMD5, g0.f52922a.a(device), (String) deviceStatusInfo.element, aLCameraDevice.isOnline(), aLCameraDevice.getDeviceState() == EnumIoTDeviceState.LOADING, vv.d.a(cVar.j()), (String) location.element);
        qb0.a.d("PreviewLog", "preImageUrl=" + cVar.j());
        HashMap<String, CameraPreviewInfo> map = this$0.cameraPreviewInfoMap;
        String deviceIdMD52 = aLCameraDevice.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD52, "device.deviceIdMD5");
        map.put(deviceIdMD52, cameraPreviewInfo);
        this$0.previewDeviceListData.add(cameraPreviewInfo);
        this$0.cameraDeviceIdMD5List.add(cameraPreviewInfo.getDeviceIdMD5());
    }

    private final void initView() {
        ActivityCameraPreviewEmptyBinding activityCameraPreviewEmptyBinding;
        ActivityCameraPreviewEmptyBinding activityCameraPreviewEmptyBinding2;
        TextView textView;
        ImageView imageView;
        ActivityCameraPreviewCloudVideoServerBinding activityCameraPreviewCloudVideoServerBinding;
        ImageView imageView2;
        ActivityCameraPreviewCloudVideoServerBinding activityCameraPreviewCloudVideoServerBinding2;
        ConstraintLayout constraintLayout;
        PullToRefreshContainer pullToRefreshContainer;
        NestedScrollView nestedScrollView;
        RecyclerView recyclerView;
        PreviewDisplayAdapter previewDisplayAdapter = new PreviewDisplayAdapter(this.cameraDeviceIdMD5List, this.previewDeviceListData, new int[]{gp.a.f76739b, gp.a.f76740c}, new int[]{gp.a.f76739b});
        this.recyclerViewAdapter = previewDisplayAdapter;
        previewDisplayAdapter.D(this);
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding = this.dataBinding;
        PAGView pAGView = null;
        RecyclerView recyclerView2 = fragmentTapoCameraPreviewBinding != null ? fragmentTapoCameraPreviewBinding.f35687g : null;
        if (recyclerView2 != null) {
            PreviewDisplayAdapter previewDisplayAdapter2 = this.recyclerViewAdapter;
            if (previewDisplayAdapter2 == null) {
                kotlin.jvm.internal.j.y("recyclerViewAdapter");
                previewDisplayAdapter2 = null;
            }
            recyclerView2.setAdapter(previewDisplayAdapter2);
        }
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding2 = this.dataBinding;
        if (fragmentTapoCameraPreviewBinding2 != null && (recyclerView = fragmentTapoCameraPreviewBinding2.f35687g) != null) {
            recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment.initView.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public void onChildViewAttachedToWindow(View view) {
                    ItemCameraPreviewBinding itemCameraPreviewBinding;
                    kotlin.jvm.internal.j.h(view, "view");
                    if (!(DataBindingUtil.getBinding(view) instanceof ItemCameraPreviewBinding) || (itemCameraPreviewBinding = (ItemCameraPreviewBinding) DataBindingUtil.getBinding(view)) == null || TextUtils.isEmpty(itemCameraPreviewBinding.d())) {
                        return;
                    }
                    String strD = itemCameraPreviewBinding.d();
                    kotlin.jvm.internal.j.e(strD);
                    ALCameraDevice cameraDevice = TPIoTClientManager.Y0(strD).getCameraDevice();
                    ViewGroup.LayoutParams layoutParams = itemCameraPreviewBinding.f36182c.getLayoutParams();
                    kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    TapoCameraPreviewFragment.this.requireActivity().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = displayMetrics.widthPixels - z70.t.a(TapoCameraPreviewFragment.this.requireContext(), 20.0f);
                    if (cameraDevice == null || !TextUtils.equals(cameraDevice.getViewRatio(), VideoRatio.WIDTH_HEIGHT_4_3.getValue())) {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).height = (((ViewGroup.MarginLayoutParams) layoutParams2).width * 9) / 16;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams2).height = (((ViewGroup.MarginLayoutParams) layoutParams2).width * 3) / 4;
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public void onChildViewDetachedFromWindow(View view) {
                    kotlin.jvm.internal.j.h(view, "view");
                }
            });
        }
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding3 = this.dataBinding;
        if (fragmentTapoCameraPreviewBinding3 != null && (nestedScrollView = fragmentTapoCameraPreviewBinding3.f35689k) != null) {
            nestedScrollView.setOnScrollChangeListener(new AnonymousClass2());
        }
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding4 = this.dataBinding;
        if (fragmentTapoCameraPreviewBinding4 != null && (pullToRefreshContainer = fragmentTapoCameraPreviewBinding4.f35688i) != null) {
            pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
            pullToRefreshContainer.setEnableFooter(false);
            pullToRefreshContainer.setListener(new b());
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoCameraPreviewFragment.ag(this.f53190a, view);
            }
        };
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding5 = this.dataBinding;
        if (fragmentTapoCameraPreviewBinding5 != null && (activityCameraPreviewCloudVideoServerBinding2 = fragmentTapoCameraPreviewBinding5.f35686f) != null && (constraintLayout = activityCameraPreviewCloudVideoServerBinding2.f26114b) != null) {
            constraintLayout.setOnClickListener(onClickListener);
        }
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding6 = this.dataBinding;
        if (fragmentTapoCameraPreviewBinding6 != null && (activityCameraPreviewCloudVideoServerBinding = fragmentTapoCameraPreviewBinding6.f35686f) != null && (imageView2 = activityCameraPreviewCloudVideoServerBinding.f26113a) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TapoCameraPreviewFragment.bg(this.f53191a, view);
                }
            });
        }
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding7 = this.dataBinding;
        if (fragmentTapoCameraPreviewBinding7 != null && (imageView = fragmentTapoCameraPreviewBinding7.f35681a) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.z0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TapoCameraPreviewFragment.Wf(this.f53193a, view);
                }
            });
        }
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding8 = this.dataBinding;
        if (fragmentTapoCameraPreviewBinding8 != null && (activityCameraPreviewEmptyBinding2 = fragmentTapoCameraPreviewBinding8.f35682b) != null && (textView = activityCameraPreviewEmptyBinding2.f26125a) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.a1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TapoCameraPreviewFragment.Xf(this.f52891a, view);
                }
            });
        }
        FragmentTapoCameraPreviewBinding fragmentTapoCameraPreviewBinding9 = this.dataBinding;
        if (fragmentTapoCameraPreviewBinding9 != null) {
            ActivityCameraPreviewEmptyBinding activityCameraPreviewEmptyBinding3 = fragmentTapoCameraPreviewBinding9.f35682b;
        }
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        if (fragmentTapoCameraPreviewBinding9 != null && (activityCameraPreviewEmptyBinding = fragmentTapoCameraPreviewBinding9.f35682b) != null) {
            pAGView = activityCameraPreviewEmptyBinding.f26128d;
        }
        PAGView pAGView2 = pAGView;
        kotlin.jvm.internal.j.e(pAGView2);
        PAGViewFeature.Companion.d(companion, this, pAGView2, "camera/camera_tab_empty.pag", null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jf() {
        UniversalDialog universalDialog = this.modeLoadingDialog;
        if (universalDialog != null) {
            universalDialog.dismissAllowingStateLoss();
        }
        this.modeLoadingDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(TapoCameraPreviewFragment this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!yz.b.g()) {
            this$0.isShowCloudVideoAd.setValue(Boolean.FALSE);
        } else if (list == null || list.isEmpty()) {
            this$0.isShowCloudVideoAd.setValue(Boolean.TRUE);
        } else {
            this$0.isShowCloudVideoAd.setValue(Boolean.valueOf(!this$0.wf().X0(list)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void lg(boolean z11, ArrayList<String> arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            }
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(arrayList.get(size));
            if (baseALIoTDeviceW0 == null || baseALIoTDeviceW0.isUserRoleTypeDevice()) {
                arrayList.remove(size);
            }
        }
        final int size2 = arrayList.size();
        if (size2 == 0) {
            return;
        }
        ah(arrayList.size());
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        fh(arrayList, arrayList2, arrayList3);
        HomeAwayModeManager.f52942a.o(arrayList2, z11, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment$sendHomeAwayModeCommand$progressCallBack$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                TapoCameraPreviewFragment tapoCameraPreviewFragment = this.this$0;
                int i12 = size2 == 1 ? R.string.home_one_camera : R.string.home_all_camera;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i11);
                sb2.append('/');
                sb2.append(size2);
                String string = tapoCameraPreviewFragment.getString(i12, sb2.toString());
                kotlin.jvm.internal.j.g(string, "getString(if (cameraNum …\"$sentNumber/$cameraNum\")");
                UniversalDialog universalDialog = this.this$0.modeLoadingDialog;
                if (universalDialog != null) {
                    universalDialog.Vc(string);
                }
            }
        }, new TapoCameraPreviewFragment$sendHomeAwayModeCommand$sentCallBack$1(arrayList3, this, z11, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final int nf() {
        int i11 = 0;
        for (CameraPreviewInfoWithConnectionError cameraPreviewInfoWithConnectionError : this.deviceListWithConnectionError) {
            if (!cameraPreviewInfoWithConnectionError.d().getOnline() || cameraPreviewInfoWithConnectionError.c()) {
                i11++;
            }
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ng(int i11, final boolean z11, String str, boolean z12) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView = this.dialogRecyclerView;
        View viewFindViewByPosition = (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(i11);
        kotlin.jvm.internal.j.f(viewFindViewByPosition, "null cannot be cast to non-null type android.view.ViewGroup");
        View childAt = ((ViewGroup) viewFindViewByPosition).getChildAt(5);
        kotlin.jvm.internal.j.f(childAt, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) childAt;
        eh(true, imageView);
        HomeAwayModeManager.f52942a.o(kotlin.collections.q.d(str), z11, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.TapoCameraPreviewFragment$sendHomeAwayModeCommandToSpecificDevice$progressCallBack$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i12) {
                UniversalDialog universalDialog = this.this$0.modeActivateFailDialog;
                if (universalDialog != null) {
                    universalDialog.Vc(this.this$0.Bf(z11));
                }
            }
        }, new TapoCameraPreviewFragment$sendHomeAwayModeCommandToSpecificDevice$sentCallBack$1(z12, this, i11, str, z11, imageView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ArrayList<String> qf(boolean inHomeModel, ArrayList<String> deviceIdMD5List) {
        HashSet hashSet = inHomeModel ? (HashSet) w10.c.u() : (HashSet) w10.c.c();
        if (hashSet == null) {
            deviceIdMD5List.clear();
        } else {
            for (int size = deviceIdMD5List.size() - 1; -1 < size; size--) {
                if (!hashSet.contains(deviceIdMD5List.get(size))) {
                    deviceIdMD5List.remove(size);
                }
            }
        }
        for (int size2 = deviceIdMD5List.size() - 1; -1 < size2; size2--) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(deviceIdMD5List.get(size2));
            if (baseALIoTDeviceW0 == null || baseALIoTDeviceW0.isUserRoleTypeDevice()) {
                deviceIdMD5List.remove(size2);
            }
        }
        return deviceIdMD5List;
    }

    private final void vg(boolean z11) {
        ArrayList arrayList = new ArrayList();
        Iterator<CameraPreviewInfo> it = this.previewDeviceListData.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getDeviceIdMD5());
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            }
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0((String) arrayList.get(size));
            if (baseALIoTDeviceW0 == null || baseALIoTDeviceW0.isUserRoleTypeDevice()) {
                arrayList.remove(size);
            }
        }
        if (z11) {
            w10.c.M0(new HashSet(arrayList));
            w10.c.F0();
        } else {
            w10.c.n0(new HashSet(arrayList));
            w10.c.E0();
        }
    }

    private final void yg() {
        w10.c.a1(false);
        new TPMaterialDialogV2.Builder(requireContext()).i(R.string.home_away_mode_setting_tips, R.color.common_iot_dark_black).o(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zg(final boolean z11, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        Ze();
        this.deviceListWithConnectionError.clear();
        for (String str : arrayList2) {
            ArrayList<CameraPreviewInfoWithConnectionError> arrayList3 = this.deviceListWithConnectionError;
            CameraPreviewInfo cameraPreviewInfo = this.cameraPreviewInfoMap.get(str);
            if (cameraPreviewInfo != null) {
                arrayList3.add(new CameraPreviewInfoWithConnectionError(cameraPreviewInfo, false));
            }
        }
        for (String str2 : arrayList) {
            Iterator<CameraPreviewInfoWithConnectionError> it = this.deviceListWithConnectionError.iterator();
            while (true) {
                if (it.hasNext()) {
                    CameraPreviewInfoWithConnectionError next = it.next();
                    if (kotlin.jvm.internal.j.c(next.d().getDeviceIdMD5(), str2)) {
                        next.e(true);
                        break;
                    }
                }
            }
        }
        final TapoCameraPreviewFragment$showModeActivateFailDialog$dialogInit$1 tapoCameraPreviewFragment$showModeActivateFailDialog$dialogInit$1 = new TapoCameraPreviewFragment$showModeActivateFailDialog$dialogInit$1(this, z11);
        UniversalDialog universalDialogM = new UniversalDialog.a().q(R.layout.dialog_home_away_mode_fail, new UniversalDialog.e() { // from class: com.tplink.iot.view.ipcamera.preview.e1
            @Override // com.tplink.iot.widget.UniversalDialog.e
            public final void a(View view) {
                TapoCameraPreviewFragment.Hg(tapoCameraPreviewFragment$showModeActivateFailDialog$dialogInit$1, view);
            }
        }).r(Bf(z11)).v(getString(R.string.try_again)).t(getString(R.string.common_finish)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.preview.f1
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                TapoCameraPreviewFragment.Ig(this.f52919a, z11);
            }
        }).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.preview.g1
            @Override // com.tplink.iot.widget.UniversalDialog.c
            public final void a() {
                TapoCameraPreviewFragment.Jg(this.f52923a);
            }
        }).n(true).m();
        this.modeActivateFailDialog = universalDialogM;
        if (universalDialogM != null) {
            universalDialogM.setCancelable(false);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = requireActivity().getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "requireActivity().suppor…anager.beginTransaction()");
        UniversalDialog universalDialog = this.modeActivateFailDialog;
        kotlin.jvm.internal.j.e(universalDialog);
        fragmentTransactionBeginTransaction.add(universalDialog, this.MODE_FAIL_TAG);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public void _$_clearFindViewByIdCache() {
        this.W.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.W;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public final void mh(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            PreviewMediaAPI.disableRelayTimer();
            return;
        }
        boolean z11 = true;
        if ((numValueOf == null || numValueOf.intValue() != 1) && (numValueOf == null || numValueOf.intValue() != 3)) {
            z11 = false;
        }
        if (z11) {
            PreviewMediaAPI.enableRelayTimer();
        }
    }

    public final void nh() {
        ze0.q<Long> qVarO0 = ze0.q.f1(1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final TapoCameraPreviewFragment$updatePreview$1 tapoCameraPreviewFragment$updatePreview$1 = new TapoCameraPreviewFragment$updatePreview$1(this);
        this.compositeDisposable.c(qVarO0.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.n1
            @Override // df0.g
            public final void accept(Object obj) {
                TapoCameraPreviewFragment.oh(tapoCameraPreviewFragment$updatePreview$1, obj);
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 != this.REQUEST_CODE_SORT) {
            if (i11 == 1345) {
                wf().e1();
                return;
            } else {
                super.onActivityResult(i11, i12, intent);
                return;
            }
        }
        if (i12 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra(CameraPreviewSortActivity.INSTANCE.b()) : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            this.orderList = stringArrayListExtra;
            tf().w().setValue(tf().w().getValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        View viewFf = Ff(inflater, container);
        com.tplink.iot.view.quicksetup.base.j.P(getActivity(), viewFf != null ? viewFf.findViewById(R.id.camera_preview_header) : null);
        setHasOptionsMenu(true);
        initView();
        Pf();
        gh();
        Sf();
        return viewFf;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        PreviewDisplayAdapter previewDisplayAdapter = null;
        this.f64105a.removeCallbacksAndMessages(null);
        PreviewMediaAPI.destroyAllDisplayAndStream();
        PreviewDisplayAdapter previewDisplayAdapter2 = this.recyclerViewAdapter;
        if (previewDisplayAdapter2 != null) {
            if (previewDisplayAdapter2 == null) {
                kotlin.jvm.internal.j.y("recyclerViewAdapter");
            } else {
                previewDisplayAdapter = previewDisplayAdapter2;
            }
            previewDisplayAdapter.C();
        }
        com.tplink.libbaseui.base.utils.f0.k();
        this.compositeDisposable.dispose();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        if (!z11) {
            PreviewMediaAPI.onDetectPipeResume();
            return;
        }
        PreviewMediaAPI.allDisplayScreenshotPreview();
        this.f64105a.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.l1
            @Override // java.lang.Runnable
            public final void run() {
                TapoCameraPreviewFragment.cg();
            }
        }, 500L);
        PreviewDisplayAdapter previewDisplayAdapter = this.recyclerViewAdapter;
        if (previewDisplayAdapter == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
            previewDisplayAdapter = null;
        }
        previewDisplayAdapter.C();
        PreviewMediaAPI.onDetectPipePause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        PreviewMediaAPI.allDisplayScreenshotPreview();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        PreviewMediaAPI.onDetectPipeResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        PreviewMediaAPI.setPlayInPreviewPage(true);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f64105a.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.m1
            @Override // java.lang.Runnable
            public final void run() {
                TapoCameraPreviewFragment.dg(this.f52941a);
            }
        }, 500L);
        PreviewMediaAPI.onDetectPipePause();
    }

    public final void sg(CameraPreviewViewModel cameraPreviewViewModel) {
        kotlin.jvm.internal.j.h(cameraPreviewViewModel, "<set-?>");
        this.cameraPreviewViewModel = cameraPreviewViewModel;
    }

    public final CameraPreviewViewModel tf() {
        CameraPreviewViewModel cameraPreviewViewModel = this.cameraPreviewViewModel;
        if (cameraPreviewViewModel != null) {
            return cameraPreviewViewModel;
        }
        kotlin.jvm.internal.j.y("cameraPreviewViewModel");
        return null;
    }

    public final void tg(CloudVideoViewModel cloudVideoViewModel) {
        kotlin.jvm.internal.j.h(cloudVideoViewModel, "<set-?>");
        this.cloudVideoViewModel = cloudVideoViewModel;
    }

    public final CloudVideoViewModel wf() {
        CloudVideoViewModel cloudVideoViewModel = this.cloudVideoViewModel;
        if (cloudVideoViewModel != null) {
            return cloudVideoViewModel;
        }
        kotlin.jvm.internal.j.y("cloudVideoViewModel");
        return null;
    }

    /* JADX INFO: compiled from: TapoCameraPreviewFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/ipcamera/preview/TapoCameraPreviewFragment$b", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PullToRefreshContainer.f {
        b() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            TapoCameraPreviewFragment.this.tf().C();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
