package com.tplink.iot.view.ipcamera.play;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import com.tplink.iot.databinding.FragmentCloudTerracePresetBinding;
import com.tplink.iot.databinding.FragmentOperationShellBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CloudTerracePresetFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 G2\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\bE\u0010FJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0002H\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0017R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006I"}, d2 = {"Lcom/tplink/iot/view/ipcamera/play/CloudTerracePresetFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lpf0/j;", "initView", "Wd", "markPosition", "Sd", "re", "ne", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "", "isVisibleToUser", "setUserVisibleHint", "onDestroyView", "Landroid/app/Dialog;", "c", "Landroid/app/Dialog;", "markPositionDialog", "Landroid/widget/EditText;", "d", "Landroid/widget/EditText;", "markPositionDialogEditText", "Landroid/widget/ImageView;", "e", "Landroid/widget/ImageView;", "markPositionDialogImage", "f", "markPositionLimitDialog", "g", "Landroid/view/LayoutInflater;", "i", "Landroid/view/ViewGroup;", "Lcom/tplink/iot/viewmodel/ipcamera/play/CloudTerracePresetViewModel;", "k", "Lcom/tplink/iot/viewmodel/ipcamera/play/CloudTerracePresetViewModel;", "presetVM", "Lcom/tplink/iot/databinding/FragmentCloudTerracePresetBinding;", "o", "Lcom/tplink/iot/databinding/FragmentCloudTerracePresetBinding;", "presetBinding", "Lcom/tplink/iot/viewmodel/ipcamera/play/VideoPlayViewModel;", "p", "Lcom/tplink/iot/viewmodel/ipcamera/play/VideoPlayViewModel;", "playVM", "", "q", "I", "Od", "()I", "me", "(I)V", "recyclerViewItemHeight", "Lcom/tplink/iot/viewmodel/ipcamera/play/g1;", "r", "Lcom/tplink/iot/viewmodel/ipcamera/play/g1;", "gotoClickListener", "s", "removeMarkedPositionClickListener", "Landroid/view/View$OnLongClickListener;", "v", "Landroid/view/View$OnLongClickListener;", "markedPositionImageLongClickListener", "<init>", "()V", "x", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CloudTerracePresetFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Dialog markPositionDialog;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private EditText markPositionDialogEditText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ImageView markPositionDialogImage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Dialog markPositionLimitDialog;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutInflater inflater;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ViewGroup container;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private CloudTerracePresetViewModel presetVM;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private FragmentCloudTerracePresetBinding presetBinding;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private VideoPlayViewModel playVM;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int recyclerViewItemHeight;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f52191w = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.iot.viewmodel.ipcamera.play.g1 gotoClickListener = new b();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.iot.viewmodel.ipcamera.play.g1 removeMarkedPositionClickListener = new c();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final View.OnLongClickListener markedPositionImageLongClickListener = new View.OnLongClickListener() { // from class: com.tplink.iot.view.ipcamera.play.s
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return CloudTerracePresetFragment.le(this.f52726a, view);
        }
    };

    /* JADX INFO: compiled from: CloudTerracePresetFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/tplink/iot/view/ipcamera/play/CloudTerracePresetFragment$b", "Lcom/tplink/iot/viewmodel/ipcamera/play/g1;", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "id", "Lpf0/j;", "a", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.tplink.iot.viewmodel.ipcamera.play.g1 {
        b() {
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.g1
        public void a(String name, Integer id2) {
            if (id2 != null) {
                CloudTerracePresetFragment cloudTerracePresetFragment = CloudTerracePresetFragment.this;
                int iIntValue = id2.intValue();
                CloudTerracePresetViewModel cloudTerracePresetViewModel = cloudTerracePresetFragment.presetVM;
                if (cloudTerracePresetViewModel == null) {
                    kotlin.jvm.internal.j.y("presetVM");
                    cloudTerracePresetViewModel = null;
                }
                cloudTerracePresetViewModel.u0(iIntValue);
            }
        }
    }

    /* JADX INFO: compiled from: CloudTerracePresetFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/tplink/iot/view/ipcamera/play/CloudTerracePresetFragment$c", "Lcom/tplink/iot/viewmodel/ipcamera/play/g1;", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "id", "Lpf0/j;", "a", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.iot.viewmodel.ipcamera.play.g1 {
        c() {
        }

        @Override // com.tplink.iot.viewmodel.ipcamera.play.g1
        public void a(String name, Integer id2) {
            if (id2 != null) {
                CloudTerracePresetFragment cloudTerracePresetFragment = CloudTerracePresetFragment.this;
                int iIntValue = id2.intValue();
                CloudTerracePresetViewModel cloudTerracePresetViewModel = cloudTerracePresetFragment.presetVM;
                if (cloudTerracePresetViewModel == null) {
                    kotlin.jvm.internal.j.y("presetVM");
                    cloudTerracePresetViewModel = null;
                }
                kotlin.jvm.internal.j.e(name);
                cloudTerracePresetViewModel.K0(name, iIntValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(CloudTerracePresetFragment this$0, p20.a aVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String str = aVar != null ? (String) aVar.a() : null;
        if (str != null) {
            TSnackbar.C(this$0, str, -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(CloudTerracePresetFragment this$0, p20.a aVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar != null ? kotlin.jvm.internal.j.c(aVar.a(), Boolean.TRUE) : false) {
            this$0.markPosition();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ke(CloudTerracePresetFragment this$0, x40.f fVar) {
        Pair pair;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (fVar == null || (pair = (Pair) fVar.a()) == null) {
            return;
        }
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this$0.presetVM;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        cloudTerracePresetViewModel.W();
        ze0.q<Bitmap> qVarO0 = vo.d.c(this$0.getContext(), (String) pair.second).o0(bf0.a.a());
        final CloudTerracePresetFragment$subscribeEvent$2$4$1 cloudTerracePresetFragment$subscribeEvent$2$4$1 = new CloudTerracePresetFragment$subscribeEvent$2$4$1(this$0);
        qVarO0.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.play.t
            @Override // df0.g
            public final void accept(Object obj) {
                CloudTerracePresetFragment.Le(cloudTerracePresetFragment$subscribeEvent$2$4$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Sd() {
        Fragment parentFragment = getParentFragment();
        kotlin.jvm.internal.j.e(parentFragment);
        CloudTerracePresetViewModel cloudTerracePresetViewModel = (CloudTerracePresetViewModel) ViewModelProviders.of(parentFragment).get(CloudTerracePresetViewModel.class);
        this.presetVM = cloudTerracePresetViewModel;
        CloudTerracePresetViewModel cloudTerracePresetViewModel2 = null;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        cloudTerracePresetViewModel.V0(this);
        FragmentActivity activity = getActivity();
        kotlin.jvm.internal.j.e(activity);
        CloudTerraceControlViewModel cloudTerraceControlViewModel = (CloudTerraceControlViewModel) ViewModelProviders.of(activity).get(CloudTerraceControlViewModel.class);
        CloudTerracePresetViewModel cloudTerracePresetViewModel3 = this.presetVM;
        if (cloudTerracePresetViewModel3 == null) {
            kotlin.jvm.internal.j.y("presetVM");
        } else {
            cloudTerracePresetViewModel2 = cloudTerracePresetViewModel3;
        }
        cloudTerracePresetViewModel2.U(cloudTerraceControlViewModel);
        FragmentActivity activity2 = getActivity();
        kotlin.jvm.internal.j.e(activity2);
        this.playVM = (VideoPlayViewModel) ViewModelProviders.of(activity2).get(VideoPlayViewModel.class);
    }

    private final void Wd() {
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this.presetVM;
        FragmentCloudTerracePresetBinding fragmentCloudTerracePresetBinding = null;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        final int[] iArr = {gp.a.f76745h, gp.a.f76746i, gp.a.f76747j, gp.a.f76748k, gp.a.f76749l, gp.a.f76750m, gp.a.f76751n};
        final int[] iArr2 = {gp.a.f76745h, gp.a.f76746i, gp.a.f76747j};
        final Object[] objArr = new Object[7];
        CloudTerracePresetViewModel cloudTerracePresetViewModel2 = this.presetVM;
        if (cloudTerracePresetViewModel2 == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel2 = null;
        }
        objArr[0] = cloudTerracePresetViewModel2.f0();
        CloudTerracePresetViewModel cloudTerracePresetViewModel3 = this.presetVM;
        if (cloudTerracePresetViewModel3 == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel3 = null;
        }
        objArr[1] = cloudTerracePresetViewModel3.e0();
        CloudTerracePresetViewModel cloudTerracePresetViewModel4 = this.presetVM;
        if (cloudTerracePresetViewModel4 == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel4 = null;
        }
        objArr[2] = cloudTerracePresetViewModel4.g0();
        CloudTerracePresetViewModel cloudTerracePresetViewModel5 = this.presetVM;
        if (cloudTerracePresetViewModel5 == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel5 = null;
        }
        objArr[3] = cloudTerracePresetViewModel5.G0();
        objArr[4] = this.gotoClickListener;
        objArr[5] = this.removeMarkedPositionClickListener;
        objArr[6] = this.markedPositionImageLongClickListener;
        DataBindingListAdapter dataBindingListAdapter = new DataBindingListAdapter(iArr, iArr2, objArr) { // from class: com.tplink.iot.view.ipcamera.play.CloudTerracePresetFragment$initPresetList$1
            @Override // com.tplink.iot.adapter.databinding.DataBindingListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            /* JADX INFO: renamed from: w */
            public DataBindingListAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                kotlin.jvm.internal.j.h(parent, "parent");
                DataBindingListAdapter.ViewHolder viewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
                if (this.f52194y.getRecyclerViewItemHeight() == 0) {
                    FragmentCloudTerracePresetBinding fragmentCloudTerracePresetBinding2 = this.f52194y.presetBinding;
                    if (fragmentCloudTerracePresetBinding2 == null) {
                        kotlin.jvm.internal.j.y("presetBinding");
                        fragmentCloudTerracePresetBinding2 = null;
                    }
                    this.f52194y.me((int) (fragmentCloudTerracePresetBinding2.f32436a.getWidth() / 4.0f));
                }
                viewHolderOnCreateViewHolder.itemView.getLayoutParams().height = this.f52194y.getRecyclerViewItemHeight();
                return viewHolderOnCreateViewHolder;
            }
        };
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater == null) {
            kotlin.jvm.internal.j.y("inflater");
            layoutInflater = null;
        }
        ViewGroup viewGroup = this.container;
        if (viewGroup == null) {
            kotlin.jvm.internal.j.y("container");
            viewGroup = null;
        }
        View viewInflate = layoutInflater.inflate(R.layout.item_cloud_terrace_mark_position, viewGroup, false);
        kotlin.jvm.internal.j.g(viewInflate, "inflater.inflate(R.layou…sition, container, false)");
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CloudTerracePresetFragment.ce(this.f52744a, view);
            }
        });
        dataBindingListAdapter.A(viewInflate);
        dataBindingListAdapter.B(this);
        FragmentCloudTerracePresetBinding fragmentCloudTerracePresetBinding2 = this.presetBinding;
        if (fragmentCloudTerracePresetBinding2 == null) {
            kotlin.jvm.internal.j.y("presetBinding");
        } else {
            fragmentCloudTerracePresetBinding = fragmentCloudTerracePresetBinding2;
        }
        fragmentCloudTerracePresetBinding.f32436a.setAdapter(dataBindingListAdapter);
        cloudTerracePresetViewModel.Y0(dataBindingListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(CloudTerracePresetFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.markPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(CloudTerracePresetFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(CloudTerracePresetFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.markPosition();
    }

    private final void initView() {
        View view;
        FragmentOperationShellBinding fragmentOperationShellBinding;
        FragmentCloudTerracePresetBinding fragmentCloudTerracePresetBinding = this.presetBinding;
        CloudTerracePresetViewModel cloudTerracePresetViewModel = null;
        if (fragmentCloudTerracePresetBinding == null) {
            kotlin.jvm.internal.j.y("presetBinding");
            fragmentCloudTerracePresetBinding = null;
        }
        CloudTerracePresetViewModel cloudTerracePresetViewModel2 = this.presetVM;
        if (cloudTerracePresetViewModel2 == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel2 = null;
        }
        fragmentCloudTerracePresetBinding.d(cloudTerracePresetViewModel2);
        fragmentCloudTerracePresetBinding.setLifecycleOwner(this);
        RecyclerView recyclerView = fragmentCloudTerracePresetBinding.f32436a;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 3, 1, false));
        recyclerView.post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.play.v
            @Override // java.lang.Runnable
            public final void run() {
                CloudTerracePresetFragment.de(this.f52750a);
            }
        });
        fragmentCloudTerracePresetBinding.f32438c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CloudTerracePresetFragment.fe(this.f52760a, view2);
            }
        });
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null || (view = parentFragment.getView()) == null || (fragmentOperationShellBinding = (FragmentOperationShellBinding) DataBindingUtil.bind(view)) == null) {
            return;
        }
        CloudTerracePresetViewModel cloudTerracePresetViewModel3 = this.presetVM;
        if (cloudTerracePresetViewModel3 == null) {
            kotlin.jvm.internal.j.y("presetVM");
        } else {
            cloudTerracePresetViewModel = cloudTerracePresetViewModel3;
        }
        fragmentOperationShellBinding.d(cloudTerracePresetViewModel.G0());
        fragmentOperationShellBinding.setLifecycleOwner(this);
        fragmentOperationShellBinding.f33641e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CloudTerracePresetFragment.je(this.f52774a, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(CloudTerracePresetFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this$0.presetVM;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        cloudTerracePresetViewModel.G0().setValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean le(CloudTerracePresetFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this$0.presetVM;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        cloudTerracePresetViewModel.G0().setValue(Boolean.TRUE);
        return true;
    }

    private final void markPosition() {
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this.presetVM;
        CloudTerracePresetViewModel cloudTerracePresetViewModel2 = null;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        if (cloudTerracePresetViewModel.H0()) {
            ne();
            return;
        }
        CloudTerracePresetViewModel cloudTerracePresetViewModel3 = this.presetVM;
        if (cloudTerracePresetViewModel3 == null) {
            kotlin.jvm.internal.j.y("presetVM");
        } else {
            cloudTerracePresetViewModel2 = cloudTerracePresetViewModel3;
        }
        cloudTerracePresetViewModel2.I0();
    }

    private final void ne() {
        if (this.markPositionLimitDialog == null) {
            Context context = getContext();
            kotlin.jvm.internal.j.e(context);
            final Dialog dialog = new Dialog(context);
            LayoutInflater layoutInflater = this.inflater;
            ViewGroup viewGroup = null;
            if (layoutInflater == null) {
                kotlin.jvm.internal.j.y("inflater");
                layoutInflater = null;
            }
            ViewGroup viewGroup2 = this.container;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.j.y("container");
            } else {
                viewGroup = viewGroup2;
            }
            dialog.setContentView(layoutInflater.inflate(R.layout.dialog_mark_position_up_to_limit, viewGroup, false));
            dialog.findViewById(R.id.confirmBtn).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CloudTerracePresetFragment.pe(dialog, view);
                }
            });
            TextView textView = (TextView) dialog.findViewById(R.id.message);
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string = getString(R.string.cloud_terrace_mark_position_limit_solution_v2);
            kotlin.jvm.internal.j.g(string, "getString(R.string.cloud…sition_limit_solution_v2)");
            String str = String.format(string, Arrays.copyOf(new Object[]{8}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            textView.setText(str);
            dialog.setCanceledOnTouchOutside(false);
            this.markPositionLimitDialog = dialog;
        }
        Dialog dialog2 = this.markPositionLimitDialog;
        if (dialog2 != null) {
            dialog2.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(Dialog this_apply, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this_apply.dismiss();
    }

    private final void re() {
        VideoPlayViewModel videoPlayViewModel = this.playVM;
        CloudTerracePresetViewModel cloudTerracePresetViewModel = null;
        if (videoPlayViewModel == null) {
            kotlin.jvm.internal.j.y("playVM");
            videoPlayViewModel = null;
        }
        videoPlayViewModel.f59444s.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudTerracePresetFragment.ve(this.f52782a, (String) obj);
            }
        });
        CloudTerracePresetViewModel cloudTerracePresetViewModel2 = this.presetVM;
        if (cloudTerracePresetViewModel2 == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel2 = null;
        }
        cloudTerracePresetViewModel2.p0().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudTerracePresetFragment.xe(this.f52790a, (p20.a) obj);
            }
        });
        cloudTerracePresetViewModel2.t0().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudTerracePresetFragment.De(this.f52489a, (p20.a) obj);
            }
        });
        cloudTerracePresetViewModel2.c0().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudTerracePresetFragment.Fe(this.f52500a, (p20.a) obj);
            }
        });
        CloudTerracePresetViewModel cloudTerracePresetViewModel3 = this.presetVM;
        if (cloudTerracePresetViewModel3 == null) {
            kotlin.jvm.internal.j.y("presetVM");
        } else {
            cloudTerracePresetViewModel = cloudTerracePresetViewModel3;
        }
        cloudTerracePresetViewModel.a0().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.play.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CloudTerracePresetFragment.Ke(this.f52510a, (x40.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(CloudTerracePresetFragment this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this$0.presetVM;
        if (cloudTerracePresetViewModel == null) {
            kotlin.jvm.internal.j.y("presetVM");
            cloudTerracePresetViewModel = null;
        }
        cloudTerracePresetViewModel.S0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(CloudTerracePresetFragment this$0, p20.a aVar) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || aVar.a() == null) {
            return;
        }
        this$0.ne();
    }

    /* JADX INFO: renamed from: Od, reason: from getter */
    public final int getRecyclerViewItemHeight() {
        return this.recyclerViewItemHeight;
    }

    public void _$_clearFindViewByIdCache() {
        this.f52191w.clear();
    }

    public final void me(int i11) {
        this.recyclerViewItemHeight = i11;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        this.inflater = inflater;
        Sd();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, R.layout.fragment_cloud_terrace_preset, container, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(inflater, R.layo…preset, container, false)");
        this.presetBinding = (FragmentCloudTerracePresetBinding) viewDataBindingInflate;
        kotlin.jvm.internal.j.e(container);
        this.container = container;
        initView();
        re();
        FragmentCloudTerracePresetBinding fragmentCloudTerracePresetBinding = this.presetBinding;
        if (fragmentCloudTerracePresetBinding == null) {
            kotlin.jvm.internal.j.y("presetBinding");
            fragmentCloudTerracePresetBinding = null;
        }
        return fragmentCloudTerracePresetBinding.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.markPositionDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.markPositionDialog = null;
        Dialog dialog2 = this.markPositionLimitDialog;
        if (dialog2 != null) {
            dialog2.dismiss();
        }
        this.markPositionLimitDialog = null;
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this.presetVM;
        if (cloudTerracePresetViewModel != null) {
            CloudTerracePresetViewModel cloudTerracePresetViewModel2 = null;
            if (cloudTerracePresetViewModel == null) {
                kotlin.jvm.internal.j.y("presetVM");
                cloudTerracePresetViewModel = null;
            }
            cloudTerracePresetViewModel.a1(z11);
            if (!z11) {
                CloudTerracePresetViewModel cloudTerracePresetViewModel3 = this.presetVM;
                if (cloudTerracePresetViewModel3 == null) {
                    kotlin.jvm.internal.j.y("presetVM");
                } else {
                    cloudTerracePresetViewModel2 = cloudTerracePresetViewModel3;
                }
                cloudTerracePresetViewModel2.G0().setValue(Boolean.FALSE);
                return;
            }
            CloudTerracePresetViewModel cloudTerracePresetViewModel4 = this.presetVM;
            if (cloudTerracePresetViewModel4 == null) {
                kotlin.jvm.internal.j.y("presetVM");
                cloudTerracePresetViewModel4 = null;
            }
            CloudTerracePresetViewModel cloudTerracePresetViewModel5 = this.presetVM;
            if (cloudTerracePresetViewModel5 == null) {
                kotlin.jvm.internal.j.y("presetVM");
            } else {
                cloudTerracePresetViewModel2 = cloudTerracePresetViewModel5;
            }
            cloudTerracePresetViewModel4.h0(cloudTerracePresetViewModel2.e0().size() == 0);
        }
    }
}
