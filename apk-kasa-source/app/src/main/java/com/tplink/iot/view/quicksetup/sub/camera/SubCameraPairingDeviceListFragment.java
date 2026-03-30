package com.tplink.iot.view.quicksetup.sub.camera;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.adapter.quicksetup.sub.SubPairingDeviceAdapter;
import com.tplink.iot.databinding.FragmentSubCameraPairingDeviceListBinding;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGPairingDeviceListViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceInfo;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import df0.g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: SubCameraPairingDeviceListFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001$B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\n\u001a\u00020\u00062\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bH\u0002J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u001a\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0005H\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camera/SubCameraPairingDeviceListFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraPairingDeviceListBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGPairingDeviceListViewModel;", "Lrp/a;", "Lcom/tplink/libtapocameranetwork/model/camerahub/PairingDeviceInfo;", "Lpf0/j;", "pe", "", "pairingDeviceInfoList", "fe", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "de", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "value", "je", "Lcom/tplink/iot/adapter/quicksetup/sub/SubPairingDeviceAdapter;", "e", "Lpf0/f;", "ce", "()Lcom/tplink/iot/adapter/quicksetup/sub/SubPairingDeviceAdapter;", "mPairingDeviceAdapter", "", "f", "Z", "mIsRefreshing", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraPairingDeviceListFragment extends SubGBaseFragment<FragmentSubCameraPairingDeviceListBinding, SubGPairingDeviceListViewModel> implements rp.a<PairingDeviceInfo> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIsRefreshing;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f56620g = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mPairingDeviceAdapter = kotlin.b.b(new yf0.a<SubPairingDeviceAdapter>() { // from class: com.tplink.iot.view.quicksetup.sub.camera.SubCameraPairingDeviceListFragment$mPairingDeviceAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SubPairingDeviceAdapter invoke() {
            Context contextRequireContext = this.this$0.requireContext();
            j.g(contextRequireContext, "requireContext()");
            return new SubPairingDeviceAdapter(contextRequireContext);
        }
    });

    private final SubPairingDeviceAdapter ce() {
        return (SubPairingDeviceAdapter) this.mPairingDeviceAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fe(List<PairingDeviceInfo> list) {
        if (this.mIsRefreshing) {
            this.mIsRefreshing = false;
            ((FragmentSubCameraPairingDeviceListBinding) this.f56515a).f35085b.A();
        }
        List<PairingDeviceInfo> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            ce().q(r.i());
        } else {
            ce().q(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void me(SubCameraPairingDeviceListFragment this$0, PairingDeviceInfo value) {
        j.h(this$0, "this$0");
        j.h(value, "$value");
        com.tplink.iot.Utils.extension.l.j();
        SubGViewModel subGViewModel = this$0.f56518d;
        subGViewModel.f61972f = value;
        subGViewModel.s2(value.getDeviceModel(), true);
        this$0.f56517c.Od("SubGSearchingDeviceFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void pe() {
        SubGViewModel subGViewModel = this.f56518d;
        subGViewModel.f61972f = null;
        subGViewModel.f61973g = false;
        LiveData<List<PairingDeviceInfo>> liveDataZ = ((SubGPairingDeviceListViewModel) this.f56516b).z();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final SubCameraPairingDeviceListFragment$subscribeToViewModel$2 subCameraPairingDeviceListFragment$subscribeToViewModel$2 = new SubCameraPairingDeviceListFragment$subscribeToViewModel$2(this);
        liveDataZ.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.camera.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SubCameraPairingDeviceListFragment.re(subCameraPairingDeviceListFragment$subscribeToViewModel$2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public void _$_clearFindViewByIdCache() {
        this.f56620g.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: de, reason: merged with bridge method [inline-methods] */
    public SubGPairingDeviceListViewModel cd() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        j.g(fragmentActivityRequireActivity, "requireActivity()");
        return (SubGPairingDeviceListViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SubGPairingDeviceListViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_pairing_device_list;
    }

    @Override // rp.a
    /* JADX INFO: renamed from: je, reason: merged with bridge method [inline-methods] */
    public void T4(final PairingDeviceInfo value) {
        j.h(value, "value");
        ze0.a aVarU = ((SubGPairingDeviceListViewModel) this.f56516b).s(value).u(bf0.a.a());
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camera.SubCameraPairingDeviceListFragment.onClick.1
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
                FragmentActivity activity = SubCameraPairingDeviceListFragment.this.getActivity();
                if (activity != null) {
                    com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
                }
            }
        };
        ze0.a aVarL = aVarU.o(new g() { // from class: com.tplink.iot.view.quicksetup.sub.camera.b
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraPairingDeviceListFragment.le(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.view.quicksetup.sub.camera.c
            @Override // df0.a
            public final void run() {
                SubCameraPairingDeviceListFragment.me(this.f56636a, value);
            }
        });
        final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camera.SubCameraPairingDeviceListFragment.onClick.3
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
                ((SubGBaseFragment) SubCameraPairingDeviceListFragment.this).f56518d.f61972f = null;
                FragmentActivity activity = SubCameraPairingDeviceListFragment.this.getActivity();
                if (activity != null) {
                    com.tplink.iot.Utils.extension.l.l(activity, null, 1, null);
                }
            }
        };
        aVarL.m(new g() { // from class: com.tplink.iot.view.quicksetup.sub.camera.d
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraPairingDeviceListFragment.ne(lVar2, obj);
            }
        }).C();
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_bottom_tip) {
            this.f56517c.Od("SubCameraEnablePairingModeFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        PullToRefreshContainer pullToRefreshContainer = ((FragmentSubCameraPairingDeviceListBinding) this.f56515a).f35085b;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        pullToRefreshContainer.setEnableFooter(false);
        pullToRefreshContainer.setListener(new b());
        RecyclerView recyclerView = ((FragmentSubCameraPairingDeviceListBinding) this.f56515a).f35086c;
        SubPairingDeviceAdapter subPairingDeviceAdapterCe = ce();
        subPairingDeviceAdapterCe.p(this);
        recyclerView.setAdapter(subPairingDeviceAdapterCe);
        z.c(((FragmentSubCameraPairingDeviceListBinding) this.f56515a).f35087d);
        pe();
    }

    /* JADX INFO: compiled from: SubCameraPairingDeviceListFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/quicksetup/sub/camera/SubCameraPairingDeviceListFragment$b", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PullToRefreshContainer.f {
        b() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            SubCameraPairingDeviceListFragment.this.mIsRefreshing = true;
            ((SubGPairingDeviceListViewModel) ((SubGBaseFragment) SubCameraPairingDeviceListFragment.this).f56516b).v().L0();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
