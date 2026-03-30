package com.tplink.iot.view.ipcamera.preview;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.ActivityCameraPreviewBinding;
import com.tplink.iot.databinding.ItemCameraPreviewBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewActivity;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewSortActivity;
import com.tplink.iot.view.ipcamera.preview.display.PreviewDisplayAdapter;
import com.tplink.iot.view.ipcamera.preview.mode.HomeAwayModeManager;
import com.tplink.iot.view.ipcamera.preview.mode.ModeSettingActivity;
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
import com.tplink.libbaseui.base.core.BaseActivity;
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
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CameraPreviewActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u0095\u00012\u00020\u0001:\u0001<B\t¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J(\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0002H\u0002JP\u0010\u0016\u001a\u00020\u00022\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002J@\u0010\u0019\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002J\b\u0010\u001a\u001a\u00020\u0002H\u0002J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u001c\u001a\u00020\u0002H\u0002J\b\u0010\u001d\u001a\u00020\u0002H\u0002J(\u0010!\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\bH\u0002J\u0018\u0010%\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0002J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010'\u001a\u00020\u000fH\u0002J8\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH\u0002J\u0010\u0010)\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010*\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010-\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010+H\u0014J\b\u0010.\u001a\u00020\u0002H\u0014J\b\u0010/\u001a\u00020\u0002H\u0014J\b\u00100\u001a\u00020\u0002H\u0014J\b\u00101\u001a\u00020\u0002H\u0014J\b\u00102\u001a\u00020\u0002H\u0014J\b\u00103\u001a\u00020\u0002H\u0014J\u0010\u00106\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0016J\"\u0010;\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u000109H\u0014R\u0014\u0010>\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR&\u0010U\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\b0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\b0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010[R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\b0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010[R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\b0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010[R$\u0010d\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010TR$\u0010g\u001a\u0012\u0012\u0004\u0012\u00020e0\nj\b\u0012\u0004\u0012\u00020e`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010TR$\u0010j\u001a\u0012\u0012\u0004\u0012\u00020h0\nj\b\u0012\u0004\u0012\u00020h`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010TR\u0014\u0010l\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010WR\u0014\u0010n\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bm\u0010WR\u0014\u0010p\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bo\u0010WR0\u0010u\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020e0qj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020e`r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010y\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0017\u0010\u007f\u001a\u00020z8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001R\u001b\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b=\u0010\u0086\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0096\u0001"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "Nh", "initData", "vi", "Wh", "", "inHomeModel", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "deviceIdMD5List", "ei", "", "cameraNum", "qi", "Qh", "sourceDeviceIdMD5List", "onlineDeviceIdMd5List", "offlineDeviceIdMd5List", "ui", "connectionErrorDeviceIdMD5List", "allDeviceIdMD5List", "ki", "Oh", "oi", "Ph", "ji", "position", "deviceIdMD5", "isOnline", "fi", "startRotate", "Landroid/widget/ImageView;", "ivRefresh", "ti", "Vh", "Rh", "Sh", "ri", "ii", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "onPause", "onStart", "onStop", "onResume", "onDestroy", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "a", "I", "REQUEST_CODE_SORT", "", "b", "J", "CHECK_DELAY", "Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "c", "Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "Th", "()Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "gi", "(Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;)V", "cameraPreviewViewModel", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "d", "Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "Uh", "()Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;", "hi", "(Lcom/tplink/iot/viewmodel/cloudvideo/CloudVideoViewModel;)V", "cloudVideoViewModel", "e", "Ljava/util/ArrayList;", "orderList", "f", "Ljava/lang/String;", "mCurrentUserName", "Landroidx/lifecycle/MutableLiveData;", "g", "Landroidx/lifecycle/MutableLiveData;", "isDeviceListEmpty", "i", "isTapoDeviceEmpty", "k", "isOnlyDeviceUser", "o", "isShowCloudVideoAd", "p", "cameraDeviceIdMD5List", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "q", "previewDeviceListData", "Lcom/tplink/iot/view/ipcamera/preview/e0;", "r", "deviceListWithConnectionError", "s", "MODE_LOADING_TAG", "v", "MODE_FAIL_TAG", "w", "MODE_SUCCESS_TAG", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "x", "Ljava/util/HashMap;", "cameraPreviewInfoMap", "Lcom/tplink/iot/view/ipcamera/preview/display/PreviewDisplayAdapter;", "y", "Lcom/tplink/iot/view/ipcamera/preview/display/PreviewDisplayAdapter;", "recyclerViewAdapter", "Lio/reactivex/disposables/a;", "z", "Lio/reactivex/disposables/a;", "getCompositeDisposable", "()Lio/reactivex/disposables/a;", "compositeDisposable", "Lo1/a;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lo1/a;", "preConnectivity", "Lcom/tplink/iot/widget/UniversalDialog;", "B", "Lcom/tplink/iot/widget/UniversalDialog;", "modeLoadingDialog", "H", "modeActivateFailDialog", "modeActivateSuccessDialog", "Landroidx/recyclerview/widget/RecyclerView;", "L", "Landroidx/recyclerview/widget/RecyclerView;", "dialogRecyclerView", "Lcom/tplink/iot/databinding/ActivityCameraPreviewBinding;", "M", "Lcom/tplink/iot/databinding/ActivityCameraPreviewBinding;", "dataBinding", "<init>", "()V", "Q", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPreviewActivity extends BaseActivity {

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String W = "currentUserName";

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private o1.a preConnectivity;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private UniversalDialog modeLoadingDialog;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private UniversalDialog modeActivateFailDialog;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private UniversalDialog modeActivateSuccessDialog;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private RecyclerView dialogRecyclerView;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private ActivityCameraPreviewBinding dataBinding;
    public Map<Integer, View> P = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int REQUEST_CODE_SORT = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long CHECK_DELAY = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public CameraPreviewViewModel cameraPreviewViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public CloudVideoViewModel cloudVideoViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ArrayList<String> orderList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mCurrentUserName;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isDeviceListEmpty;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isTapoDeviceEmpty;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isOnlyDeviceUser;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isShowCloudVideoAd;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> cameraDeviceIdMD5List;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<CameraPreviewInfo> previewDeviceListData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<CameraPreviewInfoWithConnectionError> deviceListWithConnectionError;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final String MODE_LOADING_TAG;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final String MODE_FAIL_TAG;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final String MODE_SUCCESS_TAG;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, CameraPreviewInfo> cameraPreviewInfoMap;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private PreviewDisplayAdapter recyclerViewAdapter;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.CameraPreviewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraPreviewActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewActivity$a;", "", "", "CURRENT_USER_NAME", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return CameraPreviewActivity.W;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.CameraPreviewActivity$initView$3, reason: invalid class name */
    /* JADX INFO: compiled from: CameraPreviewActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/view/ipcamera/preview/CameraPreviewActivity$initView$3", "Landroidx/core/widget/NestedScrollView$OnScrollChangeListener;", "Landroidx/core/widget/NestedScrollView;", "v", "", "scrollX", "scrollY", "oldScrollX", "oldScrollY", "Lpf0/j;", "onScrollChange", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class AnonymousClass3 implements NestedScrollView.OnScrollChangeListener {
        AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(CameraPreviewActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.Nh();
        }

        @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
        public void onScrollChange(NestedScrollView v11, int i11, int i12, int i13, int i14) {
            kotlin.jvm.internal.j.h(v11, "v");
            ((BaseActivity) CameraPreviewActivity.this).mHandler.removeCallbacksAndMessages(null);
            com.tplink.libbaseui.base.core.r rVar = ((BaseActivity) CameraPreviewActivity.this).mHandler;
            final CameraPreviewActivity cameraPreviewActivity = CameraPreviewActivity.this;
            rVar.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.r
                @Override // java.lang.Runnable
                public final void run() {
                    CameraPreviewActivity.AnonymousClass3.b(cameraPreviewActivity);
                }
            }, CameraPreviewActivity.this.CHECK_DELAY);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.CameraPreviewActivity$onRestart$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraPreviewActivity.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Long;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<Long, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(CameraPreviewInfo previewInfo, com.tplink.libtpmediaother.database.model.c cVar) {
            kotlin.jvm.internal.j.h(previewInfo, "$previewInfo");
            previewInfo.m(cVar.j());
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
            invoke2(l11);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Long l11) {
            for (final CameraPreviewInfo cameraPreviewInfo : CameraPreviewActivity.this.previewDeviceListData) {
                z70.o.p(cameraPreviewInfo.getDeviceIdMD5(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.s
                    @Override // h80.b
                    public final void a(Object obj) {
                        CameraPreviewActivity.AnonymousClass1.b(cameraPreviewInfo, (com.tplink.libtpmediaother.database.model.c) obj);
                    }
                });
            }
            PreviewDisplayAdapter previewDisplayAdapter = CameraPreviewActivity.this.recyclerViewAdapter;
            if (previewDisplayAdapter == null) {
                kotlin.jvm.internal.j.y("recyclerViewAdapter");
                previewDisplayAdapter = null;
            }
            previewDisplayAdapter.notifyDataSetChanged();
        }
    }

    public CameraPreviewActivity() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.TRUE;
        mutableLiveData.setValue(bool);
        this.isDeviceListEmpty = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(bool);
        this.isTapoDeviceEmpty = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(bool);
        this.isOnlyDeviceUser = mutableLiveData3;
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
    public final void Nh() {
        View childAt;
        PreviewDisplayView previewDisplayView;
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
                    ViewDataBinding dataBinding = ((DataBindingListAdapter.ViewHolder) childViewHolder).getDataBinding();
                    View root = dataBinding != null ? dataBinding.getRoot() : null;
                    if (root != null && (previewDisplayView = (PreviewDisplayView) root.findViewById(R.id.previewDisplayView)) != null) {
                        previewDisplayView.I();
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

    private final void Oh() {
        UniversalDialog universalDialog = this.modeActivateFailDialog;
        if (universalDialog != null) {
            universalDialog.dismissAllowingStateLoss();
        }
        this.modeActivateFailDialog = null;
        this.dialogRecyclerView = null;
    }

    private final void Ph() {
        UniversalDialog universalDialog = this.modeActivateSuccessDialog;
        if (universalDialog != null) {
            universalDialog.dismissAllowingStateLoss();
        }
        this.modeActivateSuccessDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Qh() {
        UniversalDialog universalDialog = this.modeLoadingDialog;
        if (universalDialog != null) {
            universalDialog.dismissAllowingStateLoss();
        }
        this.modeLoadingDialog = null;
    }

    private final int Rh() {
        int i11 = 0;
        for (CameraPreviewInfoWithConnectionError cameraPreviewInfoWithConnectionError : this.deviceListWithConnectionError) {
            if (!cameraPreviewInfoWithConnectionError.d().getOnline() || cameraPreviewInfoWithConnectionError.c()) {
                i11++;
            }
        }
        return i11;
    }

    private final ArrayList<String> Sh(boolean inHomeModel, ArrayList<String> deviceIdMD5List) {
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
            ALCameraDevice cameraDevice = TPIoTClientManager.Y0(deviceIdMD5List.get(size2)).getCameraDevice();
            if (cameraDevice == null || cameraDevice.isUserRoleTypeDevice()) {
                deviceIdMD5List.remove(size2);
            }
        }
        return deviceIdMD5List;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Vh(boolean inHomeModel) {
        int size = this.deviceListWithConnectionError.size();
        int iRh = Rh();
        int i11 = R.string.one_camera_set_home_mode;
        int i12 = R.string.some_cameras_set_home_mode;
        if (size == 1) {
            if (iRh == 0) {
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
        if (size == 2 && iRh == 1) {
            StringBuilder sb4 = new StringBuilder();
            if (!inHomeModel) {
                i11 = R.string.one_camera_set_away_mode;
            }
            sb4.append(getString(i11, 1));
            sb4.append(' ');
            sb4.append(getString(R.string.one_camera_fail_to_set, 1));
            return sb4.toString();
        }
        if (iRh == 1) {
            StringBuilder sb5 = new StringBuilder();
            if (!inHomeModel) {
                i12 = R.string.some_cameras_set_away_mode;
            }
            sb5.append(getString(i12, Integer.valueOf(size - iRh)));
            sb5.append(' ');
            sb5.append(getString(R.string.one_camera_fail_to_set, 1));
            return sb5.toString();
        }
        if (iRh == size - 1) {
            StringBuilder sb6 = new StringBuilder();
            if (!inHomeModel) {
                i11 = R.string.one_camera_set_away_mode;
            }
            sb6.append(getString(i11, 1));
            sb6.append(' ');
            sb6.append(getString(R.string.some_cameras_fail_to_set, Integer.valueOf(iRh)));
            return sb6.toString();
        }
        StringBuilder sb7 = new StringBuilder();
        if (!inHomeModel) {
            i12 = R.string.some_cameras_set_away_mode;
        }
        sb7.append(getString(i12, Integer.valueOf(size - iRh)));
        sb7.append(' ');
        sb7.append(getString(R.string.some_cameras_fail_to_set, Integer.valueOf(iRh)));
        return sb7.toString();
    }

    private final void Wh() {
        ze0.q<o1.a> qVarO0 = o1.d.a(AppContext.f64084c).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<o1.a, pf0.j> lVar = new yf0.l<o1.a, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.CameraPreviewActivity$initNetworkStateListener$1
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
                    previewDisplayAdapter.notifyDataSetChanged();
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
                            this.this$0.Th().C();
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
        this.compositeDisposable.c(qVarO0.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.j
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewActivity.Xh(lVar, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(CameraPreviewActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = view.getId() == R.id.item_home_mode;
        if (z11) {
            if (w10.c.d0()) {
                this$0.ii(z11);
            }
        } else if (w10.c.c0()) {
            this$0.ii(z11);
        }
        if (w10.c.b0()) {
            this$0.ji();
            return;
        }
        Object objClone = this$0.cameraDeviceIdMD5List.clone();
        kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        if (this$0.Sh(z11, (ArrayList) objClone).isEmpty()) {
            this$0.ri(z11);
            return;
        }
        Object objClone2 = this$0.cameraDeviceIdMD5List.clone();
        kotlin.jvm.internal.j.f(objClone2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        this$0.ei(z11, this$0.Sh(z11, (ArrayList) objClone2));
        if (z11) {
            uo.f.n();
        } else {
            uo.f.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zh(CameraPreviewActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = view.getId() == R.id.iv_home_mode_more;
        if (z11) {
            if (w10.c.d0()) {
                this$0.ii(z11);
            }
        } else if (w10.c.c0()) {
            this$0.ii(z11);
        }
        if (w10.c.b0()) {
            this$0.ji();
        } else {
            ModeSettingActivity.INSTANCE.a(this$0, view.getId() == R.id.iv_home_mode_more, this$0.previewDeviceListData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ai(CameraPreviewActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.z.C();
        BillingActivity.fh(this$0, com.tplink.libbaseui.base.utils.v.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(CameraPreviewActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isShowCloudVideoAd.setValue(Boolean.FALSE);
        this$0.Uh().y2();
        uo.z.G(UriStreamType.PREVIEW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ci(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void di(CameraPreviewActivity this$0) {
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

    private final void ei(boolean z11, ArrayList<String> arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else if (TPIoTClientManager.W0(arrayList.get(size)) instanceof ALKasaDevice) {
                arrayList.remove(size);
            }
        }
        for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
            ALCameraDevice cameraDevice = TPIoTClientManager.Y0(arrayList.get(size2)).getCameraDevice();
            if (cameraDevice == null || cameraDevice.isUserRoleTypeDevice()) {
                arrayList.remove(size2);
            }
        }
        final int size3 = arrayList.size();
        if (size3 == 0) {
            return;
        }
        qi(arrayList.size());
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ui(arrayList, arrayList2, arrayList3);
        HomeAwayModeManager.f52942a.o(arrayList2, z11, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.CameraPreviewActivity$sendHomeAwayModeCommand$progressCallBack$1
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
                CameraPreviewActivity cameraPreviewActivity = this.this$0;
                int i12 = size3 == 1 ? R.string.home_one_camera : R.string.home_all_camera;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i11);
                sb2.append('/');
                sb2.append(size3);
                String string = cameraPreviewActivity.getString(i12, sb2.toString());
                kotlin.jvm.internal.j.g(string, "getString(if (cameraNum …\"$sentNumber/$cameraNum\")");
                UniversalDialog universalDialog = this.this$0.modeLoadingDialog;
                if (universalDialog != null) {
                    universalDialog.Vc(string);
                }
            }
        }, new CameraPreviewActivity$sendHomeAwayModeCommand$sentCallBack$1(arrayList3, this, z11, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fi(int i11, final boolean z11, String str, boolean z12) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView = this.dialogRecyclerView;
        View viewFindViewByPosition = (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.findViewByPosition(i11);
        kotlin.jvm.internal.j.f(viewFindViewByPosition, "null cannot be cast to non-null type android.view.ViewGroup");
        View childAt = ((ViewGroup) viewFindViewByPosition).getChildAt(5);
        kotlin.jvm.internal.j.f(childAt, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) childAt;
        ti(true, imageView);
        HomeAwayModeManager.f52942a.o(kotlin.collections.q.d(str), z11, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.CameraPreviewActivity$sendHomeAwayModeCommandToSpecificDevice$progressCallBack$1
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
                    universalDialog.Vc(this.this$0.Vh(z11));
                }
            }
        }, new CameraPreviewActivity$sendHomeAwayModeCommandToSpecificDevice$sentCallBack$1(z12, this, i11, str, z11, imageView));
    }

    private final void ii(boolean z11) {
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
            ALCameraDevice cameraDevice = TPIoTClientManager.Y0((String) arrayList.get(size)).getCameraDevice();
            if (cameraDevice == null || cameraDevice.isUserRoleTypeDevice()) {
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

    private final void initData() {
        ArrayList<String> arrayList;
        Bundle extras;
        gi((CameraPreviewViewModel) ViewModelProviders.of(this).get(CameraPreviewViewModel.class));
        hi((CloudVideoViewModel) ViewModelProviders.of(this).get(CloudVideoViewModel.class));
        CameraPreviewSortActivity.Companion companion = CameraPreviewSortActivity.INSTANCE;
        String string = new zb0.a(this, companion.a()).f(companion.b(), "");
        kotlin.jvm.internal.j.g(string, "string");
        if ((string.length() == 0) || (arrayList = (ArrayList) JsonUtils.b(string, ArrayList.class)) == null) {
            arrayList = new ArrayList<>();
        }
        this.orderList = arrayList;
        Intent intent = getIntent();
        this.mCurrentUserName = String.valueOf((intent == null || (extras = intent.getExtras()) == null) ? null : extras.get(W));
    }

    private final void initView() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_camera_preview);
        ActivityCameraPreviewBinding activityCameraPreviewBinding = (ActivityCameraPreviewBinding) contentView;
        activityCameraPreviewBinding.setLifecycleOwner(this);
        activityCameraPreviewBinding.e(this.isDeviceListEmpty);
        activityCameraPreviewBinding.f(this.isOnlyDeviceUser);
        activityCameraPreviewBinding.h(this.isTapoDeviceEmpty);
        activityCameraPreviewBinding.d(this.isShowCloudVideoAd);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraPreviewActivity.Yh(this.f52939a, view);
            }
        };
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraPreviewActivity.Zh(this.f53151a, view);
            }
        };
        activityCameraPreviewBinding.f26099c.f26135b.setOnClickListener(onClickListener);
        activityCameraPreviewBinding.f26099c.f26134a.setOnClickListener(onClickListener);
        activityCameraPreviewBinding.f26099c.f26137d.setOnClickListener(onClickListener2);
        activityCameraPreviewBinding.f26099c.f26136c.setOnClickListener(onClickListener2);
        kotlin.jvm.internal.j.g(contentView, "setContentView<ActivityC…ckListener)\n            }");
        this.dataBinding = activityCameraPreviewBinding;
        setToolbarTitle(getString(R.string.camera_preview_title));
        PreviewDisplayAdapter previewDisplayAdapter = new PreviewDisplayAdapter(this.cameraDeviceIdMD5List, this.previewDeviceListData, new int[]{gp.a.f76739b, gp.a.f76740c}, new int[]{gp.a.f76739b});
        this.recyclerViewAdapter = previewDisplayAdapter;
        previewDisplayAdapter.D(this);
        int i11 = oo.a.recyclerView;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(i11);
        PreviewDisplayAdapter previewDisplayAdapter2 = this.recyclerViewAdapter;
        if (previewDisplayAdapter2 == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
            previewDisplayAdapter2 = null;
        }
        recyclerView.setAdapter(previewDisplayAdapter2);
        ((RecyclerView) _$_findCachedViewById(i11)).addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.tplink.iot.view.ipcamera.preview.CameraPreviewActivity.initView.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(View view) {
                kotlin.jvm.internal.j.h(view, "view");
                ItemCameraPreviewBinding itemCameraPreviewBinding = (ItemCameraPreviewBinding) DataBindingUtil.getBinding(view);
                if (itemCameraPreviewBinding == null || TextUtils.isEmpty(itemCameraPreviewBinding.d())) {
                    return;
                }
                String strD = itemCameraPreviewBinding.d();
                kotlin.jvm.internal.j.e(strD);
                ALCameraDevice cameraDevice = TPIoTClientManager.Y0(strD).getCameraDevice();
                ViewGroup.LayoutParams layoutParams = itemCameraPreviewBinding.f36182c.getLayoutParams();
                kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                DisplayMetrics displayMetrics = new DisplayMetrics();
                CameraPreviewActivity.this.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = displayMetrics.widthPixels - z70.t.a(CameraPreviewActivity.this, 20.0f);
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
        ((NestedScrollView) _$_findCachedViewById(oo.a.scroll_view)).setOnScrollChangeListener(new AnonymousClass3());
        PullToRefreshContainer pullToRefreshContainer = (PullToRefreshContainer) _$_findCachedViewById(oo.a.refresh_container);
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        pullToRefreshContainer.setEnableFooter(false);
        pullToRefreshContainer.setListener(new b());
        _$_findCachedViewById(oo.a.ll_preview_cloud_video_server).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraPreviewActivity.ai(this.f53154a, view);
            }
        });
        ((ImageView) _$_findCachedViewById(oo.a.iv_cloud_service_close)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.preview.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraPreviewActivity.bi(this.f53157a, view);
            }
        });
    }

    private final void ji() {
        w10.c.a1(false);
        new TPMaterialDialogV2.Builder(this).i(R.string.home_away_mode_setting_tips, R.color.common_iot_dark_black).o(R.string.common_ok, R.color.common_iot_main_blue, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ki(final boolean z11, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        Oh();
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
        final CameraPreviewActivity$showModeActivateFailDialog$dialogInit$1 cameraPreviewActivity$showModeActivateFailDialog$dialogInit$1 = new CameraPreviewActivity$showModeActivateFailDialog$dialogInit$1(this, z11);
        UniversalDialog universalDialogM = new UniversalDialog.a().q(R.layout.dialog_home_away_mode_fail, new UniversalDialog.e() { // from class: com.tplink.iot.view.ipcamera.preview.e
            @Override // com.tplink.iot.widget.UniversalDialog.e
            public final void a(View view) {
                CameraPreviewActivity.li(cameraPreviewActivity$showModeActivateFailDialog$dialogInit$1, view);
            }
        }).r(Vh(z11)).v(getString(R.string.try_again)).t(getString(R.string.common_finish)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.preview.f
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                CameraPreviewActivity.mi(this.f52916a, z11);
            }
        }).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.preview.g
            @Override // com.tplink.iot.widget.UniversalDialog.c
            public final void a() {
                CameraPreviewActivity.ni(this.f52921a);
            }
        }).n(true).m();
        this.modeActivateFailDialog = universalDialogM;
        if (universalDialogM != null) {
            universalDialogM.setCancelable(false);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        UniversalDialog universalDialog = this.modeActivateFailDialog;
        kotlin.jvm.internal.j.e(universalDialog);
        fragmentTransactionBeginTransaction.add(universalDialog, this.MODE_FAIL_TAG);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void li(yf0.l tmp0, View view) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mi(CameraPreviewActivity this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Object objClone = this$0.cameraDeviceIdMD5List.clone();
        kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        this$0.ei(z11, this$0.Sh(z11, (ArrayList) objClone));
        this$0.Oh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ni(CameraPreviewActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Oh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oi(boolean z11) {
        Ph();
        UniversalDialog.a aVarP = new UniversalDialog.a().p(R.layout.dialog_home_away_mode_success);
        Object[] objArr = new Object[1];
        objArr[0] = getString(z11 ? R.string.camera_home_mode : R.string.camera_away_mode);
        UniversalDialog universalDialogM = aVarP.r(getString(R.string.mode_active_success_detail_tapo_version, objArr)).t(getString(R.string.action_got_it)).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.preview.h
            @Override // com.tplink.iot.widget.UniversalDialog.c
            public final void a() {
                CameraPreviewActivity.pi(this.f52924a);
            }
        }).m();
        this.modeActivateSuccessDialog = universalDialogM;
        if (universalDialogM != null) {
            universalDialogM.setCancelable(false);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        UniversalDialog universalDialog = this.modeActivateSuccessDialog;
        kotlin.jvm.internal.j.e(universalDialog);
        fragmentTransactionBeginTransaction.add(universalDialog, this.MODE_SUCCESS_TAG);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        uo.f.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pi(CameraPreviewActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ph();
    }

    private final void qi(int i11) {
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
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        UniversalDialog universalDialog2 = this.modeLoadingDialog;
        if (!org.apache.commons.lang.b.d(universalDialog2 != null ? Boolean.valueOf(universalDialog2.isAdded()) : null)) {
            UniversalDialog universalDialog3 = this.modeLoadingDialog;
            kotlin.jvm.internal.j.e(universalDialog3);
            fragmentTransactionBeginTransaction.add(universalDialog3, this.MODE_LOADING_TAG);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private final void ri(final boolean z11) {
        new TPMaterialDialogV2.Builder(this).i(R.string.home_away_mode_no_device, R.color.common_iot_dark_black).o(R.string.guard_mode_settings, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.preview.q
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                CameraPreviewActivity.si(this.f53160a, z11, view);
            }
        }).l(R.string.action_cancel, R.color.common_iot_main_blue, null).setCancelable(false).c(false).g(8, 8).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void si(CameraPreviewActivity this$0, boolean z11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ModeSettingActivity.INSTANCE.a(this$0, z11, this$0.previewDeviceListData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ti(boolean z11, ImageView imageView) {
        if (z11) {
            imageView.startAnimation(AnimationUtils.loadAnimation(this, R.anim.anim_common_roate));
        } else {
            imageView.clearAnimation();
        }
        imageView.setEnabled(!z11);
    }

    private final void ui(ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3) {
        for (String str : arrayList) {
            CameraPreviewInfo cameraPreviewInfo = this.cameraPreviewInfoMap.get(str);
            boolean z11 = false;
            if (cameraPreviewInfo != null && cameraPreviewInfo.getOnline()) {
                z11 = true;
            }
            (z11 ? arrayList2 : arrayList3).add(str);
        }
    }

    private final void vi() {
        Th().w().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraPreviewActivity.wi(this.f52933a, (List) obj);
            }
        });
        Th().y().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraPreviewActivity.yi(this.f52937a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wi(final CameraPreviewActivity this$0, List list) {
        boolean z11;
        PreviewDisplayAdapter previewDisplayAdapter;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ((PullToRefreshContainer) this$0._$_findCachedViewById(oo.a.refresh_container)).A();
        if (PreviewMediaAPI.getPlayingDevices().size() > 0) {
            return;
        }
        Collections.sort(list, new h0());
        this$0.cameraDeviceIdMD5List.clear();
        this$0.cameraPreviewInfoMap.clear();
        this$0.previewDeviceListData.clear();
        boolean z12 = true;
        this$0.isDeviceListEmpty.setValue(Boolean.valueOf(list == null || list.isEmpty()));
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
                g0 g0Var = g0.f52922a;
                final String strB = g0Var.b(this$0, baseALIoTDevice);
                if (baseALIoTDevice instanceof ALCameraDevice) {
                    z70.o.p(((ALCameraDevice) baseALIoTDevice).getDeviceIdMD5(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.d
                        @Override // h80.b
                        public final void a(Object obj) {
                            CameraPreviewActivity.xi(baseALIoTDevice, this$0, strB, (com.tplink.libtpmediaother.database.model.c) obj);
                        }
                    });
                } else if (baseALIoTDevice instanceof ALKasaDevice) {
                    ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
                    String deviceIdMD5 = aLKasaDevice.getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
                    String strA = g0Var.a(baseALIoTDevice);
                    String strD = g0Var.d(this$0, baseALIoTDevice);
                    boolean zIsOnline = aLKasaDevice.isOnline();
                    boolean z14 = aLKasaDevice.getDeviceState() == EnumIoTDeviceState.ONLINE;
                    li.a aVarJ = x7.i.u().p().a().j(aLKasaDevice.getDeviceId());
                    CameraPreviewInfo cameraPreviewInfo = new CameraPreviewInfo(deviceIdMD5, strA, strD, zIsOnline, z14, aVarJ != null ? aVarJ.c() : null, strB);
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
            previewDisplayAdapter = null;
        } else {
            previewDisplayAdapter = previewDisplayAdapter2;
        }
        previewDisplayAdapter.s();
        if (z12 || !this$0.Uh().q0()) {
            this$0.isShowCloudVideoAd.setValue(Boolean.FALSE);
        } else {
            this$0.Uh().e1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xi(BaseALIoTDevice device, CameraPreviewActivity this$0, String location, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(device, "$device");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(location, "$location");
        ALCameraDevice aLCameraDevice = (ALCameraDevice) device;
        String deviceIdMD5 = aLCameraDevice.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
        g0 g0Var = g0.f52922a;
        CameraPreviewInfo cameraPreviewInfo = new CameraPreviewInfo(deviceIdMD5, g0Var.a(device), g0Var.d(this$0, device), aLCameraDevice.isOnline(), aLCameraDevice.getDeviceState() == EnumIoTDeviceState.LOADING, vv.d.a(cVar.j()), location);
        HashMap<String, CameraPreviewInfo> map = this$0.cameraPreviewInfoMap;
        String deviceIdMD52 = aLCameraDevice.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD52, "device.deviceIdMD5");
        map.put(deviceIdMD52, cameraPreviewInfo);
        this$0.previewDeviceListData.add(cameraPreviewInfo);
        this$0.cameraDeviceIdMD5List.add(cameraPreviewInfo.getDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yi(CameraPreviewActivity this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!yz.b.g()) {
            this$0.isShowCloudVideoAd.setValue(Boolean.FALSE);
        } else if (list == null || list.isEmpty()) {
            this$0.isShowCloudVideoAd.setValue(Boolean.TRUE);
        } else {
            this$0.isShowCloudVideoAd.setValue(Boolean.valueOf(!this$0.Uh().X0(list)));
        }
    }

    public final CameraPreviewViewModel Th() {
        CameraPreviewViewModel cameraPreviewViewModel = this.cameraPreviewViewModel;
        if (cameraPreviewViewModel != null) {
            return cameraPreviewViewModel;
        }
        kotlin.jvm.internal.j.y("cameraPreviewViewModel");
        return null;
    }

    public final CloudVideoViewModel Uh() {
        CloudVideoViewModel cloudVideoViewModel = this.cloudVideoViewModel;
        if (cloudVideoViewModel != null) {
            return cloudVideoViewModel;
        }
        kotlin.jvm.internal.j.y("cloudVideoViewModel");
        return null;
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.P;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public final void gi(CameraPreviewViewModel cameraPreviewViewModel) {
        kotlin.jvm.internal.j.h(cameraPreviewViewModel, "<set-?>");
        this.cameraPreviewViewModel = cameraPreviewViewModel;
    }

    public final void hi(CloudVideoViewModel cloudVideoViewModel) {
        kotlin.jvm.internal.j.h(cloudVideoViewModel, "<set-?>");
        this.cloudVideoViewModel = cloudVideoViewModel;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 != this.REQUEST_CODE_SORT) {
            if (i11 == 1345) {
                Uh().e1();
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
            Th().w().setValue(Th().w().getValue());
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
        vi();
        Wh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        PreviewDisplayAdapter previewDisplayAdapter = null;
        this.mHandler.removeCallbacksAndMessages(null);
        PreviewMediaAPI.destroyAllDisplayAndStream();
        PreviewDisplayAdapter previewDisplayAdapter2 = this.recyclerViewAdapter;
        if (previewDisplayAdapter2 == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
        } else {
            previewDisplayAdapter = previewDisplayAdapter2;
        }
        previewDisplayAdapter.C();
        com.tplink.libbaseui.base.utils.f0.k();
        this.compositeDisposable.dispose();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.action_sort) {
            startActivityForResult(new Intent(this, (Class<?>) CameraPreviewSortActivity.class), this.REQUEST_CODE_SORT);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        PreviewMediaAPI.allDisplayScreenshotPreview();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        ze0.q<Long> qVarO0 = ze0.q.f1(1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        this.compositeDisposable.c(qVarO0.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.c
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewActivity.ci(anonymousClass1, obj);
            }
        }));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        PreviewMediaAPI.onDetectPipeResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        PreviewMediaAPI.setPlayInPreviewPage(true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.i
            @Override // java.lang.Runnable
            public final void run() {
                CameraPreviewActivity.di(this.f52926a);
            }
        }, 500L);
        PreviewMediaAPI.onDetectPipePause();
    }

    /* JADX INFO: compiled from: CameraPreviewActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/ipcamera/preview/CameraPreviewActivity$b", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PullToRefreshContainer.f {
        b() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            CameraPreviewActivity.this.Th().C();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
