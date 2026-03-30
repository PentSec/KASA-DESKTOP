package com.tplink.iot.view.ipcamera.preview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.FragmentCameraPreviewBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewFragment;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewSortActivity;
import com.tplink.iot.view.ipcamera.preview.display.PreviewDisplayAdapter;
import com.tplink.iot.viewmodel.ipcamera.CameraPreviewViewModel;
import com.tplink.iot.widget.camerapreview.PreviewDisplayView;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libmediaapi.live.PreviewMediaAPI;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: CameraPreviewFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0001mB\u0007¢\u0006\u0004\bj\u0010kJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\"\u0010 \u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010!\u001a\u00020\u0005H\u0016J\u0006\u0010\"\u001a\u00020\u0005R\u0014\u0010%\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020302j\b\u0012\u0004\u0012\u000203`48\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00190;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00190;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00190;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010=R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00190;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010=R$\u0010F\u001a\u0012\u0012\u0004\u0012\u00020302j\b\u0012\u0004\u0012\u000203`48\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u00106R$\u0010I\u001a\u0012\u0012\u0004\u0012\u00020G02j\b\u0012\u0004\u0012\u00020G`48\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00106R$\u0010L\u001a\u0012\u0012\u0004\u0012\u00020J02j\b\u0012\u0004\u0012\u00020J`48\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00106R\u0014\u0010N\u001a\u0002038\u0002X\u0082D¢\u0006\u0006\n\u0004\bM\u00109R\u0014\u0010P\u001a\u0002038\u0002X\u0082D¢\u0006\u0006\n\u0004\bO\u00109R\u0014\u0010R\u001a\u0002038\u0002X\u0082D¢\u0006\u0006\n\u0004\bQ\u00109R0\u0010W\u001a\u001e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020G0Sj\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020G`T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0017\u0010a\u001a\u00020\\8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010h¨\u0006n"}, d2 = {"Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lg10/a;", "Landroid/view/LayoutInflater;", "inflater", "Lpf0/j;", "Dd", "yd", "Wd", "td", "Ad", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "onPause", "onStart", "onStop", "onResume", "onDestroy", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "u3", "Od", "c", "I", "REQUEST_CODE_SORT", "", "d", "J", "CHECK_DELAY", "Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "e", "Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "ud", "()Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;", "Ld", "(Lcom/tplink/iot/viewmodel/ipcamera/CameraPreviewViewModel;)V", "cameraPreviewViewModel", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "f", "Ljava/util/ArrayList;", "orderList", "g", "Ljava/lang/String;", "mCurrentUserName", "Landroidx/lifecycle/MutableLiveData;", "i", "Landroidx/lifecycle/MutableLiveData;", "isDeviceListEmpty", "k", "isTapoDeviceEmpty", "o", "isOnlyDeviceUser", "p", "isShowCloudVideoAd", "q", "cameraDeviceIdMD5List", "Lcom/tplink/iot/view/ipcamera/preview/CameraPreviewInfo;", "r", "previewDeviceListData", "Lcom/tplink/iot/view/ipcamera/preview/e0;", "s", "deviceListWithConnectionError", "v", "MODE_LOADING_TAG", "w", "MODE_FAIL_TAG", "x", "MODE_SUCCESS_TAG", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "y", "Ljava/util/HashMap;", "cameraPreviewInfoMap", "Lcom/tplink/iot/view/ipcamera/preview/display/PreviewDisplayAdapter;", "z", "Lcom/tplink/iot/view/ipcamera/preview/display/PreviewDisplayAdapter;", "recyclerViewAdapter", "Lio/reactivex/disposables/a;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lio/reactivex/disposables/a;", "getCompositeDisposable", "()Lio/reactivex/disposables/a;", "compositeDisposable", "Lo1/a;", "B", "Lo1/a;", "preConnectivity", "Lcom/tplink/iot/databinding/FragmentCameraPreviewBinding;", "H", "Lcom/tplink/iot/databinding/FragmentCameraPreviewBinding;", "dataBinding", "<init>", "()V", "L", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPreviewFragment extends BaseFragment implements g10.a {
    private static final String M = "currentUserName";

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private o1.a preConnectivity;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private FragmentCameraPreviewBinding dataBinding;
    public Map<Integer, View> I = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int REQUEST_CODE_SORT = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long CHECK_DELAY = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public CameraPreviewViewModel cameraPreviewViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ArrayList<String> orderList;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mCurrentUserName;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isDeviceListEmpty;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isTapoDeviceEmpty;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isOnlyDeviceUser;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> isShowCloudVideoAd;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> cameraDeviceIdMD5List;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<CameraPreviewInfo> previewDeviceListData;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<CameraPreviewInfoWithConnectionError> deviceListWithConnectionError;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final String MODE_LOADING_TAG;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final String MODE_FAIL_TAG;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final String MODE_SUCCESS_TAG;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, CameraPreviewInfo> cameraPreviewInfoMap;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private PreviewDisplayAdapter recyclerViewAdapter;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.preview.CameraPreviewFragment$onResume$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraPreviewFragment.kt */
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
            for (final CameraPreviewInfo cameraPreviewInfo : CameraPreviewFragment.this.previewDeviceListData) {
                z70.o.p(cameraPreviewInfo.getDeviceIdMD5(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.d0
                    @Override // h80.b
                    public final void a(Object obj) {
                        CameraPreviewFragment.AnonymousClass1.b(cameraPreviewInfo, (com.tplink.libtpmediaother.database.model.c) obj);
                    }
                });
            }
            PreviewDisplayAdapter previewDisplayAdapter = CameraPreviewFragment.this.recyclerViewAdapter;
            if (previewDisplayAdapter == null) {
                kotlin.jvm.internal.j.y("recyclerViewAdapter");
                previewDisplayAdapter = null;
            }
            previewDisplayAdapter.notifyDataSetChanged();
        }
    }

    public CameraPreviewFragment() {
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

    private final void Ad() {
        ze0.q<o1.a> qVarO0 = o1.d.a(AppContext.f64084c).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<o1.a, pf0.j> lVar = new yf0.l<o1.a, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.preview.CameraPreviewFragment$initNetworkStateListener$1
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
                            this.this$0.ud().C();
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
        this.compositeDisposable.c(qVarO0.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.a0
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewFragment.Cd(lVar, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Dd(LayoutInflater layoutInflater) {
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding = null;
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(layoutInflater, R.layout.fragment_camera_preview, null, false);
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding2 = (FragmentCameraPreviewBinding) viewDataBindingInflate;
        fragmentCameraPreviewBinding2.setLifecycleOwner(this);
        fragmentCameraPreviewBinding2.e(this.isDeviceListEmpty);
        fragmentCameraPreviewBinding2.f(this.isOnlyDeviceUser);
        fragmentCameraPreviewBinding2.h(this.isTapoDeviceEmpty);
        fragmentCameraPreviewBinding2.d(this.isShowCloudVideoAd);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate<FragmentCameraPr…ckListener)\n            }");
        this.dataBinding = fragmentCameraPreviewBinding2;
        FragmentActivity activity = getActivity();
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding3 = this.dataBinding;
        if (fragmentCameraPreviewBinding3 == null) {
            kotlin.jvm.internal.j.y("dataBinding");
            fragmentCameraPreviewBinding3 = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(activity, fragmentCameraPreviewBinding3.f31818f);
        PreviewDisplayAdapter previewDisplayAdapter = new PreviewDisplayAdapter(this.cameraDeviceIdMD5List, this.previewDeviceListData, new int[]{gp.a.f76739b, gp.a.f76740c}, new int[]{gp.a.f76739b});
        this.recyclerViewAdapter = previewDisplayAdapter;
        previewDisplayAdapter.D(this);
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding4 = this.dataBinding;
        if (fragmentCameraPreviewBinding4 == null) {
            kotlin.jvm.internal.j.y("dataBinding");
            fragmentCameraPreviewBinding4 = null;
        }
        RecyclerView recyclerView = fragmentCameraPreviewBinding4.f31816d;
        PreviewDisplayAdapter previewDisplayAdapter2 = this.recyclerViewAdapter;
        if (previewDisplayAdapter2 == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
            previewDisplayAdapter2 = null;
        }
        recyclerView.setAdapter(previewDisplayAdapter2);
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding5 = this.dataBinding;
        if (fragmentCameraPreviewBinding5 == null) {
            kotlin.jvm.internal.j.y("dataBinding");
            fragmentCameraPreviewBinding5 = null;
        }
        fragmentCameraPreviewBinding5.f31815c.setOnScrollChangeListener(new CameraPreviewFragment$initView$2(this));
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding6 = this.dataBinding;
        if (fragmentCameraPreviewBinding6 == null) {
            kotlin.jvm.internal.j.y("dataBinding");
        } else {
            fragmentCameraPreviewBinding = fragmentCameraPreviewBinding6;
        }
        PullToRefreshContainer pullToRefreshContainer = fragmentCameraPreviewBinding.f31817e;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        pullToRefreshContainer.setEnableFooter(false);
        pullToRefreshContainer.setListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(CameraPreviewFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (com.tplink.libbaseui.base.core.l.d()) {
            return;
        }
        PreviewMediaAPI.destroyAllDisplayAndStream();
        PreviewDisplayAdapter previewDisplayAdapter = this$0.recyclerViewAdapter;
        PreviewDisplayAdapter previewDisplayAdapter2 = null;
        if (previewDisplayAdapter == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
            previewDisplayAdapter = null;
        }
        previewDisplayAdapter.C();
        PreviewDisplayAdapter previewDisplayAdapter3 = this$0.recyclerViewAdapter;
        if (previewDisplayAdapter3 == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
        } else {
            previewDisplayAdapter2 = previewDisplayAdapter3;
        }
        previewDisplayAdapter2.s();
        System.out.println((Object) "DisplayViewState,stopPlay due to enter background");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd() {
        PreviewMediaAPI.destroyAllDisplayAndStream();
    }

    private final void Wd() {
        ud().w().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.preview.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraPreviewFragment.ce(this.f53187a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v5, types: [T, java.lang.String] */
    public static final void ce(final CameraPreviewFragment this$0, List list) {
        boolean z11;
        boolean z12;
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding2 = this$0.dataBinding;
        if (fragmentCameraPreviewBinding2 == null) {
            kotlin.jvm.internal.j.y("dataBinding");
            fragmentCameraPreviewBinding2 = null;
        }
        fragmentCameraPreviewBinding2.f31817e.A();
        List<String> playingDevices = PreviewMediaAPI.getPlayingDevices();
        qb0.a.d("CameraPreviewFragment", "currentPlayingDevices: " + playingDevices);
        int iL = fb.h.k().l();
        qb0.a.d("CameraPreviewFragment", "kasaPlayingSize: " + iL);
        if (playingDevices.size() + iL > 0) {
            return;
        }
        if (fb.h.k().p()) {
            qb0.a.d("CameraPreviewFragment", "hasStreamPlaying...");
            return;
        }
        Collections.sort(list, new h0());
        this$0.cameraDeviceIdMD5List.clear();
        this$0.cameraPreviewInfoMap.clear();
        this$0.previewDeviceListData.clear();
        this$0.isDeviceListEmpty.setValue(Boolean.valueOf(list == null || list.isEmpty()));
        qb0.a.d("CameraPreviewFragment", "isDeviceListEmpty: " + this$0.isDeviceListEmpty.getValue());
        if (list != null) {
            Iterator it = list.iterator();
            z11 = true;
            z12 = true;
            while (it.hasNext()) {
                final BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) it.next();
                if (z11 && !baseALIoTDevice.isUserRoleTypeDevice()) {
                    z11 = false;
                }
                if (z12 && baseALIoTDevice.isTapoCamera()) {
                    z12 = false;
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
                    z70.o.p(((ALCameraDevice) baseALIoTDevice).getDeviceIdMD5(), new h80.b() { // from class: com.tplink.iot.view.ipcamera.preview.b0
                        @Override // h80.b
                        public final void a(Object obj) {
                            CameraPreviewFragment.de(baseALIoTDevice, ref$ObjectRef2, ref$ObjectRef, this$0, (com.tplink.libtpmediaother.database.model.c) obj);
                        }
                    });
                } else if (baseALIoTDevice instanceof ALKasaDevice) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("CameraPreviewFragment-- deviceId = ");
                    ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
                    sb2.append(aLKasaDevice.getDeviceId());
                    sb2.append("  isOnline = ");
                    sb2.append(aLKasaDevice.isOnline());
                    qb0.a.b(sb2.toString());
                    String deviceIdMD5 = aLKasaDevice.getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
                    String strA = g0.f52922a.a(baseALIoTDevice);
                    String str = (String) ref$ObjectRef2.element;
                    boolean zIsOnline = aLKasaDevice.isOnline();
                    boolean z13 = aLKasaDevice.getDeviceState() == EnumIoTDeviceState.ONLINE;
                    li.a aVarJ = x7.i.u().p().a().j(aLKasaDevice.getDeviceId());
                    CameraPreviewInfo cameraPreviewInfo = new CameraPreviewInfo(deviceIdMD5, strA, str, zIsOnline, z13, aVarJ != null ? aVarJ.c() : null, (String) ref$ObjectRef.element);
                    HashMap<String, CameraPreviewInfo> map = this$0.cameraPreviewInfoMap;
                    String deviceIdMD52 = aLKasaDevice.getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD52, "device.deviceIdMD5");
                    map.put(deviceIdMD52, cameraPreviewInfo);
                    this$0.previewDeviceListData.add(cameraPreviewInfo);
                    this$0.cameraDeviceIdMD5List.add(cameraPreviewInfo.getDeviceIdMD5());
                }
            }
        } else {
            z11 = true;
            z12 = true;
        }
        this$0.isOnlyDeviceUser.setValue(Boolean.valueOf(z11));
        this$0.isTapoDeviceEmpty.setValue(Boolean.valueOf(z12));
        PreviewDisplayAdapter previewDisplayAdapter = this$0.recyclerViewAdapter;
        if (previewDisplayAdapter == null) {
            kotlin.jvm.internal.j.y("recyclerViewAdapter");
            previewDisplayAdapter = null;
        }
        previewDisplayAdapter.s();
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding3 = this$0.dataBinding;
        if (fragmentCameraPreviewBinding3 == null) {
            kotlin.jvm.internal.j.y("dataBinding");
            fragmentCameraPreviewBinding = null;
        } else {
            fragmentCameraPreviewBinding = fragmentCameraPreviewBinding3;
        }
        fragmentCameraPreviewBinding.f31818f.setText(this$0.getString(R.string.kasa_preview_camera, Integer.valueOf(list.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void de(BaseALIoTDevice device, Ref$ObjectRef deviceStatusInfo, Ref$ObjectRef location, CameraPreviewFragment this$0, com.tplink.libtpmediaother.database.model.c cVar) {
        kotlin.jvm.internal.j.h(device, "$device");
        kotlin.jvm.internal.j.h(deviceStatusInfo, "$deviceStatusInfo");
        kotlin.jvm.internal.j.h(location, "$location");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ALCameraDevice aLCameraDevice = (ALCameraDevice) device;
        String deviceIdMD5 = aLCameraDevice.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "device.deviceIdMD5");
        CameraPreviewInfo cameraPreviewInfo = new CameraPreviewInfo(deviceIdMD5, g0.f52922a.a(device), (String) deviceStatusInfo.element, aLCameraDevice.isOnline(), aLCameraDevice.getDeviceState() == EnumIoTDeviceState.LOADING, cVar.j(), (String) location.element);
        HashMap<String, CameraPreviewInfo> map = this$0.cameraPreviewInfoMap;
        String deviceIdMD52 = aLCameraDevice.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD52, "device.deviceIdMD5");
        map.put(deviceIdMD52, cameraPreviewInfo);
        this$0.previewDeviceListData.add(cameraPreviewInfo);
        this$0.cameraDeviceIdMD5List.add(cameraPreviewInfo.getDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void td() {
        View childAt;
        KasaPreviewDisplayView kasaPreviewDisplayView;
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding = this.dataBinding;
        if (fragmentCameraPreviewBinding == null) {
            kotlin.jvm.internal.j.y("dataBinding");
            fragmentCameraPreviewBinding = null;
        }
        RecyclerView.LayoutManager layoutManager = fragmentCameraPreviewBinding.f31816d.getLayoutManager();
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
                FragmentCameraPreviewBinding fragmentCameraPreviewBinding2 = this.dataBinding;
                if (fragmentCameraPreviewBinding2 == null) {
                    kotlin.jvm.internal.j.y("dataBinding");
                    fragmentCameraPreviewBinding2 = null;
                }
                RecyclerView.ViewHolder childViewHolder = fragmentCameraPreviewBinding2.f31816d.getChildViewHolder(childAt);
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

    private final void yd() {
        ArrayList<String> arrayList;
        Ld((CameraPreviewViewModel) ViewModelProviders.of(this).get(CameraPreviewViewModel.class));
        Context context = getContext();
        CameraPreviewSortActivity.Companion companion = CameraPreviewSortActivity.INSTANCE;
        String string = new zb0.a(context, companion.a()).f(companion.b(), "");
        kotlin.jvm.internal.j.g(string, "string");
        if ((string.length() == 0) || (arrayList = (ArrayList) JsonUtils.b(string, ArrayList.class)) == null) {
            arrayList = new ArrayList<>();
        }
        this.orderList = arrayList;
        Bundle arguments = getArguments();
        this.mCurrentUserName = String.valueOf(arguments != null ? arguments.get(M) : null);
    }

    public final void Ld(CameraPreviewViewModel cameraPreviewViewModel) {
        kotlin.jvm.internal.j.h(cameraPreviewViewModel, "<set-?>");
        this.cameraPreviewViewModel = cameraPreviewViewModel;
    }

    public final void Od() {
        PreviewMediaAPI.allDisplayScreenshotPreview();
        com.tplink.libbaseui.base.core.r rVar = this.f64105a;
        if (rVar != null) {
            rVar.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.y
                @Override // java.lang.Runnable
                public final void run() {
                    CameraPreviewFragment.Sd();
                }
            }, 500L);
        }
        PreviewMediaAPI.onDetectPipePause();
        PreviewDisplayAdapter previewDisplayAdapter = this.recyclerViewAdapter;
        if (previewDisplayAdapter != null) {
            if (previewDisplayAdapter == null) {
                kotlin.jvm.internal.j.y("recyclerViewAdapter");
                previewDisplayAdapter = null;
            }
            previewDisplayAdapter.C();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.I.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 != this.REQUEST_CODE_SORT) {
            if (i11 != 1345) {
                super.onActivityResult(i11, i12, intent);
            }
        } else if (i12 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra(CameraPreviewSortActivity.INSTANCE.b()) : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            this.orderList = stringArrayListExtra;
            ud().w().setValue(ud().w().getValue());
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yd();
        Ad();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        Dd(inflater);
        Wd();
        FragmentCameraPreviewBinding fragmentCameraPreviewBinding = this.dataBinding;
        if (fragmentCameraPreviewBinding == null) {
            kotlin.jvm.internal.j.y("dataBinding");
            fragmentCameraPreviewBinding = null;
        }
        return fragmentCameraPreviewBinding.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PreviewMediaAPI.destroyAllDisplayAndStream();
        PreviewDisplayAdapter previewDisplayAdapter = this.recyclerViewAdapter;
        if (previewDisplayAdapter != null) {
            if (previewDisplayAdapter == null) {
                kotlin.jvm.internal.j.y("recyclerViewAdapter");
                previewDisplayAdapter = null;
            }
            previewDisplayAdapter.C();
        }
        com.tplink.libbaseui.base.utils.f0.k();
        this.compositeDisposable.dispose();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.action_sort) {
            startActivityForResult(new Intent(getContext(), (Class<?>) CameraPreviewSortActivity.class), this.REQUEST_CODE_SORT);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        PreviewMediaAPI.allDisplayScreenshotPreview();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ze0.q<Long> qVarO0 = ze0.q.f1(1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        this.compositeDisposable.c(qVarO0.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.preview.z
            @Override // df0.g
            public final void accept(Object obj) {
                CameraPreviewFragment.Ed(anonymousClass1, obj);
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        PreviewMediaAPI.setPlayInPreviewPage(true);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f64105a.postDelayed(new Runnable() { // from class: com.tplink.iot.view.ipcamera.preview.x
            @Override // java.lang.Runnable
            public final void run() {
                CameraPreviewFragment.Gd(this.f53189a);
            }
        }, 500L);
    }

    @Override // g10.a
    public void u3() {
        Od();
    }

    public final CameraPreviewViewModel ud() {
        CameraPreviewViewModel cameraPreviewViewModel = this.cameraPreviewViewModel;
        if (cameraPreviewViewModel != null) {
            return cameraPreviewViewModel;
        }
        kotlin.jvm.internal.j.y("cameraPreviewViewModel");
        return null;
    }

    /* JADX INFO: compiled from: CameraPreviewFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/ipcamera/preview/CameraPreviewFragment$b", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PullToRefreshContainer.f {
        b() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            CameraPreviewFragment.this.ud().C();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
