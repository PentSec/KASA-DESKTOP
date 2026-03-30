package com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.databinding.FragmentMarkPositionAddBinding;
import com.tplink.iot.view.ipcamera.setting.patrolmode.MarkPositionAddFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.ViewPointSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.MarkedPositionInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraChoosePanTiltPositionFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 J2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\bH\u0010IJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0003J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016J&\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0002H\u0014J\b\u0010\u0018\u001a\u00020\u0002H\u0014J\u001a\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u0002H\u0014J\u0012\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001e\u001a\u0004\u0018\u00010\tJ\u000e\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fR\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006L"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/CameraChoosePanTiltPositionFragment;", "Lcom/tplink/iot/view/ipcamera/setting/patrolmode/MarkPositionAddFragment;", "Lpf0/j;", "Ye", "markOnViewCreated", "Ff", "markPosition", "If", "ff", "Lcom/tplink/libtapocameranetwork/model/MarkedPositionInfo;", "info", "wf", "Landroid/content/Context;", "context", "onAttach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "rd", "initView", "view", "onViewCreated", "pd", "v", "onClick", "Ve", "", "posId", "Bf", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/k;", "s", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/k;", "mHost", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/PanTiltPresetPositionAdapter;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/PanTiltPresetPositionAdapter;", "mAdapter", "", "w", "Z", "mIsViewCreated", "x", "Ljava/lang/Integer;", "mPendingSelectPosId", "", "Ljava/lang/Runnable;", "y", "Ljava/util/List;", "mPendingViewRunQueue", "Landroid/app/Dialog;", "z", "Landroid/app/Dialog;", "mMarkPositionDialog", "Landroid/widget/EditText;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/widget/EditText;", "mMarkPositionDialogEditText", "Landroid/widget/ImageView;", "B", "Landroid/widget/ImageView;", "mMarkPositionDialogImage", "H", "Landroid/view/ViewGroup;", "mContainer", "", "Le", "()Ljava/lang/String;", "mDeviceIdMD5", "<init>", "()V", "L", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraChoosePanTiltPositionFragment extends MarkPositionAddFragment {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private EditText mMarkPositionDialogEditText;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ImageView mMarkPositionDialogImage;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ViewGroup mContainer;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private k mHost;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private PanTiltPresetPositionAdapter mAdapter;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean mIsViewCreated;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Integer mPendingSelectPosId;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Dialog mMarkPositionDialog;
    public Map<Integer, View> I = new LinkedHashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final List<Runnable> mPendingViewRunQueue = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.CameraChoosePanTiltPositionFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraChoosePanTiltPositionFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/CameraChoosePanTiltPositionFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/CameraChoosePanTiltPositionFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final CameraChoosePanTiltPositionFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            CameraChoosePanTiltPositionFragment cameraChoosePanTiltPositionFragment = new CameraChoosePanTiltPositionFragment();
            cameraChoosePanTiltPositionFragment.setArguments(bundle);
            return cameraChoosePanTiltPositionFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ff() {
        Integer num = this.mPendingSelectPosId;
        if (num != null) {
            int iIntValue = num.intValue();
            PanTiltPresetPositionAdapter panTiltPresetPositionAdapter = this.mAdapter;
            if (panTiltPresetPositionAdapter == null) {
                kotlin.jvm.internal.j.y("mAdapter");
                panTiltPresetPositionAdapter = null;
            }
            panTiltPresetPositionAdapter.z(iIntValue);
            PanTiltPresetPositionAdapter panTiltPresetPositionAdapter2 = this.mAdapter;
            if (panTiltPresetPositionAdapter2 == null) {
                kotlin.jvm.internal.j.y("mAdapter");
                panTiltPresetPositionAdapter2 = null;
            }
            int iQ = panTiltPresetPositionAdapter2.q();
            if (iQ != -1) {
                this.f54524k.f33451g.smoothScrollToPosition(iQ);
            }
            this.mPendingSelectPosId = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void If() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            com.tplink.iot.Utils.extension.l.I(activity, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.CameraChoosePanTiltPositionFragment$showPresetLimitDialog$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                    invoke2(uVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(u showTPMaterialDialogV3) {
                    kotlin.jvm.internal.j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.m(R.string.cloud_terrace_mark_position_limit);
                    showTPMaterialDialogV3.l(R.string.cloud_terrace_mark_position_limit_solution);
                    u.j(showTPMaterialDialogV3, R.string.action_got_it, showTPMaterialDialogV3.getBtnColorBlue(), null, 4, null);
                }
            });
        }
    }

    private final String Le() {
        String str = this.f54518c;
        return str == null ? "" : str;
    }

    private final void Ye() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        CloudTerracePresetViewModel presetVM = this.f54523i;
        kotlin.jvm.internal.j.g(presetVM, "presetVM");
        PanTiltPresetPositionAdapter panTiltPresetPositionAdapter = new PanTiltPresetPositionAdapter(contextRequireContext, presetVM);
        this.mAdapter = panTiltPresetPositionAdapter;
        panTiltPresetPositionAdapter.C(new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.CameraChoosePanTiltPositionFragment$initAdapter$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(boolean z11) {
                k kVar = this.this$0.mHost;
                if (kVar != null) {
                    kVar.w4(z11);
                }
            }
        });
        PanTiltPresetPositionAdapter panTiltPresetPositionAdapter2 = this.mAdapter;
        if (panTiltPresetPositionAdapter2 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            panTiltPresetPositionAdapter2 = null;
        }
        panTiltPresetPositionAdapter2.B(new yf0.l<MarkedPositionInfo, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.CameraChoosePanTiltPositionFragment$initAdapter$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(MarkedPositionInfo markedPositionInfo) {
                invoke2(markedPositionInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MarkedPositionInfo it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.wf(it);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ze(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @SuppressLint({"CheckResult"})
    private final void ff() {
        MutableLiveData<p20.a<g20.b<Boolean>>> mutableLiveDataY = this.f54523i.Y();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<p20.a<g20.b<Boolean>>, pf0.j> lVar = new yf0.l<p20.a<g20.b<Boolean>>, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.CameraChoosePanTiltPositionFragment$initPresetVMMarkPositionObserver$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<g20.b<Boolean>> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<g20.b<Boolean>> aVar) {
                g20.b<Boolean> bVarA;
                if (aVar == null || (bVarA = aVar.a()) == null) {
                    return;
                }
                if (kotlin.jvm.internal.j.c(bVarA.a(), Boolean.TRUE)) {
                    ((MarkPositionAddFragment) this.this$0).f54523i.h0(true);
                    return;
                }
                if (g80.u.a(bVarA.b()) == -64306) {
                    this.this$0.If();
                    ((MarkPositionAddFragment) this.this$0).f54523i.h0(false);
                } else {
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null) {
                        com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
                    }
                }
            }
        };
        mutableLiveDataY.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraChoosePanTiltPositionFragment.jf(lVar, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataQ0 = this.f54523i.q0();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar2 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.CameraChoosePanTiltPositionFragment$initPresetVMMarkPositionObserver$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA;
                if (aVar == null || (boolA = aVar.a()) == null) {
                    return;
                }
                if (boolA.booleanValue()) {
                    ((MarkPositionAddFragment) this.this$0).f54523i.h0(true);
                    return;
                }
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
                }
            }
        };
        mutableLiveDataQ0.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraChoosePanTiltPositionFragment.nf(lVar2, obj);
            }
        });
        MutableLiveData<p20.a<String>> mutableLiveDataT0 = this.f54523i.t0();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<p20.a<String>, pf0.j> lVar3 = new yf0.l<p20.a<String>, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.CameraChoosePanTiltPositionFragment$initPresetVMMarkPositionObserver$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<String> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<String> aVar) {
                String strA = aVar != null ? aVar.a() : null;
                if (strA != null) {
                    TSnackbar.C(this.this$0, strA, -1).O();
                }
            }
        };
        mutableLiveDataT0.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraChoosePanTiltPositionFragment.qf(lVar3, obj);
            }
        });
        MutableLiveData<x40.f<Pair<Bitmap, String>>> mutableLiveDataA0 = this.f54523i.a0();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final CameraChoosePanTiltPositionFragment$initPresetVMMarkPositionObserver$4 cameraChoosePanTiltPositionFragment$initPresetVMMarkPositionObserver$4 = new CameraChoosePanTiltPositionFragment$initPresetVMMarkPositionObserver$4(this);
        mutableLiveDataA0.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraChoosePanTiltPositionFragment.tf(cameraChoosePanTiltPositionFragment$initPresetVMMarkPositionObserver$4, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void markOnViewCreated() {
        this.mIsViewCreated = true;
        if (true ^ this.mPendingViewRunQueue.isEmpty()) {
            Iterator<Runnable> it = this.mPendingViewRunQueue.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
        this.mPendingViewRunQueue.clear();
    }

    private final void markPosition() {
        if (this.f54523i.H0()) {
            If();
        } else {
            this.f54523i.I0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wf(MarkedPositionInfo markedPositionInfo) {
        this.f54523i.K0(markedPositionInfo.getName(), markedPositionInfo.getId());
    }

    public final void Bf(int i11) {
        this.mPendingSelectPosId = Integer.valueOf(i11);
    }

    public final MarkedPositionInfo Ve() {
        PanTiltPresetPositionAdapter panTiltPresetPositionAdapter = this.mAdapter;
        if (panTiltPresetPositionAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            panTiltPresetPositionAdapter = null;
        }
        return panTiltPresetPositionAdapter.r();
    }

    public void _$_clearFindViewByIdCache() {
        this.I.clear();
    }

    @Override // com.tplink.iot.view.ipcamera.setting.patrolmode.MarkPositionAddFragment
    protected void initView() {
        FragmentMarkPositionAddBinding fragmentMarkPositionAddBinding = this.f54524k;
        fragmentMarkPositionAddBinding.d(this);
        fragmentMarkPositionAddBinding.f(this.f54521f);
        Ye();
        fragmentMarkPositionAddBinding.f33451g.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        RecyclerView recyclerView = fragmentMarkPositionAddBinding.f33451g;
        PanTiltPresetPositionAdapter panTiltPresetPositionAdapter = this.mAdapter;
        if (panTiltPresetPositionAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            panTiltPresetPositionAdapter = null;
        }
        recyclerView.setAdapter(panTiltPresetPositionAdapter);
        fragmentMarkPositionAddBinding.f33450f.setOnLongPressListener(null);
        Toolbar mtb = fragmentMarkPositionAddBinding.f33447c;
        kotlin.jvm.internal.j.g(mtb, "mtb");
        mtb.setVisibility(8);
        Button patrolMarkPosition = fragmentMarkPositionAddBinding.f33449e;
        kotlin.jvm.internal.j.g(patrolMarkPosition, "patrolMarkPosition");
        patrolMarkPosition.setVisibility(0);
        qd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        super.onAttach(context);
        LifecycleOwner parentFragment = getParentFragment();
        this.mHost = parentFragment instanceof k ? (k) parentFragment : null;
    }

    @Override // com.tplink.iot.view.ipcamera.setting.patrolmode.MarkPositionAddFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.patrol_mark_position) {
            markPosition();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.setting.patrolmode.MarkPositionAddFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this.mContainer = container;
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    @Override // com.tplink.iot.view.ipcamera.setting.patrolmode.MarkPositionAddFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        markOnViewCreated();
    }

    @Override // com.tplink.iot.view.ipcamera.setting.patrolmode.MarkPositionAddFragment
    protected void pd() {
        super.pd();
        MediatorLiveData<ArrayList<MarkedPositionInfo>> mediatorLiveDataD0 = this.f54523i.d0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<ArrayList<MarkedPositionInfo>, pf0.j> lVar = new yf0.l<ArrayList<MarkedPositionInfo>, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.CameraChoosePanTiltPositionFragment$initObserver$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ArrayList<MarkedPositionInfo> arrayList) {
                invoke2(arrayList);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ArrayList<MarkedPositionInfo> arrayList) {
                PanTiltPresetPositionAdapter panTiltPresetPositionAdapter = this.this$0.mAdapter;
                if (panTiltPresetPositionAdapter == null) {
                    kotlin.jvm.internal.j.y("mAdapter");
                    panTiltPresetPositionAdapter = null;
                }
                panTiltPresetPositionAdapter.y(arrayList);
                this.this$0.Ff();
            }
        };
        mediatorLiveDataD0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraChoosePanTiltPositionFragment.Ze(lVar, obj);
            }
        });
        ff();
    }

    @Override // com.tplink.iot.view.ipcamera.setting.patrolmode.MarkPositionAddFragment
    protected void rd() {
        this.f54520e = (PatrolModeViewModel) ((AndroidViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, Le())).get(PatrolModeViewModel.class));
        this.f54521f = (ViewPointSettingViewModel) ((AndroidViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, Le())).get(ViewPointSettingViewModel.class));
        CloudTerraceControlViewModel cloudTerraceControlViewModel = (CloudTerraceControlViewModel) new ViewModelProvider(this).get(CloudTerraceControlViewModel.class);
        cloudTerraceControlViewModel.E0(Le());
        cloudTerraceControlViewModel.F0(getViewLifecycleOwner());
        this.f54522g = cloudTerraceControlViewModel;
        CloudTerracePresetViewModel cloudTerracePresetViewModel = (CloudTerracePresetViewModel) new ViewModelProvider(this).get(CloudTerracePresetViewModel.class);
        cloudTerracePresetViewModel.S0(Le());
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.j.g(viewLifecycleOwner, "viewLifecycleOwner");
        cloudTerracePresetViewModel.V0(viewLifecycleOwner);
        CloudTerraceControlViewModel controlVM = this.f54522g;
        kotlin.jvm.internal.j.g(controlVM, "controlVM");
        cloudTerracePresetViewModel.U(controlVM);
        this.f54523i = cloudTerracePresetViewModel;
    }
}
