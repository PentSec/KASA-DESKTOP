package com.tplink.iot.kasasmart.view.template;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.kasasmart.adapter.KasaSmartTemplateItemAdapter;
import com.tplink.iot.kasasmart.model.KasaSceneTemplateBean;
import com.tplink.iot.kasasmart.model.KasaSmartActionTemplateBean;
import com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity;
import com.tplink.iot.model.smart.SmartTemplateBaseBean;
import com.tplink.iot.model.smart.SmartTemplateTitleBean;
import com.tplink.iot.view.smart.SmartFragment;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.iot.viewmodel.smart.SmartTemplateViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: KasaSmartTemplateFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001;B\u0007¢\u0006\u0004\b8\u00109J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J&\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\"\u0010!\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0007H\u0016J\b\u0010$\u001a\u00020\u0003H\u0016R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106¨\u0006<"}, d2 = {"Lcom/tplink/iot/kasasmart/view/template/KasaSmartTemplateFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lcom/tplink/iot/kasasmart/adapter/KasaSmartTemplateItemAdapter$a;", "Lpf0/j;", "sd", "jd", "qd", "", "fragmentType", "yd", "Lcom/tplink/hellotp/features/smartactions/SmartActionType;", "type", "gd", "Yc", "rd", "", "recommendName", "kd", "pd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "templateIndex", "i0", "onResume", "Lcom/tplink/iot/viewmodel/smart/SmartTemplateViewModel;", "c", "Lpf0/f;", "cd", "()Lcom/tplink/iot/viewmodel/smart/SmartTemplateViewModel;", "mTemplateViewModel", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "d", "Zc", "()Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "Lcom/tplink/iot/kasasmart/adapter/KasaSmartTemplateItemAdapter;", "e", "Lcom/tplink/iot/kasasmart/adapter/KasaSmartTemplateItemAdapter;", "mAdapter", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer;", "f", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer;", "mRefreshLayout", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSmartTemplateFragment extends BaseFragment implements KasaSmartTemplateItemAdapter.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTemplateViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSmartActionViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private KasaSmartTemplateItemAdapter mAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private PullToRefreshContainer mRefreshLayout;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f46169g = new LinkedHashMap();

    /* JADX INFO: compiled from: KasaSmartTemplateFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46170a;

        static {
            int[] iArr = new int[SmartActionType.values().length];
            try {
                iArr[SmartActionType.SCHEDULE_SCENE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f46170a = iArr;
        }
    }

    public KasaSmartTemplateFragment() {
        final yf0.a<Fragment> aVar = new yf0.a<Fragment>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartTemplateFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Fragment invoke() {
                return this;
            }
        };
        this.mTemplateViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, m.b(SmartTemplateViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartTemplateFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) aVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.j.d(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, null);
        final yf0.a<Fragment> aVar2 = new yf0.a<Fragment>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartTemplateFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Fragment invoke() {
                return this;
            }
        };
        this.mSmartActionViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, m.b(SmartActionViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartTemplateFragment$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) aVar2.invoke()).getViewModelStore();
                kotlin.jvm.internal.j.d(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, null);
    }

    private final void Yc() {
        boolean z11 = false;
        if (Zc().h0().getValue() != null && (!r0.isEmpty())) {
            z11 = true;
        }
        if (z11) {
            KasaSmartActionSetupActivity.Companion aVar = KasaSmartActionSetupActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
            startActivityForResult(aVar.a(contextRequireContext, SmartActionType.SCHEDULE_SCENE), 567);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l.I(activity, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartTemplateFragment$checkScheduleScene$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                    invoke2(uVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(u showTPMaterialDialogV3) {
                    kotlin.jvm.internal.j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.m(R.string.smart_action_no_scenes_alert_title);
                    showTPMaterialDialogV3.l(R.string.smart_action_no_scenes_alert_content);
                    u.j(showTPMaterialDialogV3, R.string.common_ok, showTPMaterialDialogV3.getBtnColorBlue(), null, 4, null);
                }
            });
        }
    }

    private final SmartActionViewModel Zc() {
        return (SmartActionViewModel) this.mSmartActionViewModel.getValue();
    }

    private final SmartTemplateViewModel cd() {
        return (SmartTemplateViewModel) this.mTemplateViewModel.getValue();
    }

    private final void gd(SmartActionType smartActionType) {
        if (b.f46170a[smartActionType.ordinal()] == 1) {
            Yc();
            return;
        }
        KasaSmartActionSetupActivity.Companion aVar = KasaSmartActionSetupActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        startActivityForResult(aVar.a(contextRequireContext, smartActionType), 567);
    }

    private final void jd() {
        cd().t();
    }

    private final void kd(String str) {
        zo.a.j(str);
    }

    private final void pd(String str) {
        zo.a.l(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qd() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SmartTemplateTitleBean(getString(R.string.text_scenes)));
        List<KasaSceneTemplateBean> listW = cd().w();
        kotlin.jvm.internal.j.g(listW, "mTemplateViewModel.kasaSceneTemplateBeans");
        arrayList.addAll(listW);
        arrayList.add(new SmartTemplateTitleBean(getString(R.string.main_smart)));
        List<KasaSmartActionTemplateBean> listY = cd().y();
        kotlin.jvm.internal.j.g(listY, "mTemplateViewModel.kasaSmartActionTemplateBeans");
        arrayList.addAll(listY);
        KasaSmartTemplateItemAdapter kasaSmartTemplateItemAdapter = this.mAdapter;
        if (kasaSmartTemplateItemAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            kasaSmartTemplateItemAdapter = null;
        }
        kasaSmartTemplateItemAdapter.y(arrayList);
    }

    private final void rd() {
        if (Zc().h0().getValue() == null) {
            Zc().N();
        }
    }

    private final void sd() {
        LiveData<List<SmartTemplateBaseBean>> liveDataB = cd().B();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<List<SmartTemplateBaseBean>, pf0.j> lVar = new yf0.l<List<SmartTemplateBaseBean>, pf0.j>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartTemplateFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<SmartTemplateBaseBean> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SmartTemplateBaseBean> list) {
                this.this$0.qd();
            }
        };
        liveDataB.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasasmart.view.template.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSmartTemplateFragment.td(lVar, obj);
            }
        });
        MediatorLiveData<List<com.tplink.iot.model.smart.b>> mediatorLiveDataL0 = Zc().l0();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final KasaSmartTemplateFragment$subscribeToViewModel$2 kasaSmartTemplateFragment$subscribeToViewModel$2 = new yf0.l<List<com.tplink.iot.model.smart.b>, pf0.j>() { // from class: com.tplink.iot.kasasmart.view.template.KasaSmartTemplateFragment$subscribeToViewModel$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<com.tplink.iot.model.smart.b> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<com.tplink.iot.model.smart.b> list) {
                qb0.a.d("KasaSmartTemplateFragment", "sortedActionsLiveData Listener");
            }
        };
        mediatorLiveDataL0.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasasmart.view.template.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSmartTemplateFragment.ud(kasaSmartTemplateFragment$subscribeToViewModel$2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void yd(int i11) {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof SmartFragment) {
            ((SmartFragment) parentFragment).ve(i11);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f46169g.clear();
    }

    @Override // com.tplink.iot.kasasmart.adapter.KasaSmartTemplateItemAdapter.a
    public void i0(int i11) {
        List<KasaSceneTemplateBean> listW = cd().w();
        if (i11 >= 0 && i11 < listW.size()) {
            startActivityForResult(KasaSmartTemplateDetailActivity.sh(getContext(), i11), 567);
            kd(listW.get(i11).getRecommendName());
            return;
        }
        int size = i11 - listW.size();
        List<KasaSmartActionTemplateBean> listY = cd().y();
        if (size >= 0 && size < listY.size()) {
            KasaSmartActionTemplateBean kasaSmartActionTemplateBean = listY.get(size);
            gd(kasaSmartActionTemplateBean.getSmartActionType());
            pd(kasaSmartActionTemplateBean.getRecommendName());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 567 && i12 == -1) {
            yd(SmartFragment.qd(intent));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_kasa_smart_template_list, container, false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        rd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        setHasOptionsMenu(true);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        KasaSmartTemplateItemAdapter kasaSmartTemplateItemAdapter = new KasaSmartTemplateItemAdapter(contextRequireContext);
        kasaSmartTemplateItemAdapter.G(this);
        this.mAdapter = kasaSmartTemplateItemAdapter;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rv_smart_list);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        KasaSmartTemplateItemAdapter kasaSmartTemplateItemAdapter2 = this.mAdapter;
        if (kasaSmartTemplateItemAdapter2 == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            kasaSmartTemplateItemAdapter2 = null;
        }
        recyclerView.setAdapter(kasaSmartTemplateItemAdapter2);
        recyclerView.setNestedScrollingEnabled(true);
        View viewFindViewById = view.findViewById(R.id.refresh_layout);
        PullToRefreshContainer pullToRefreshContainer = (PullToRefreshContainer) viewFindViewById;
        pullToRefreshContainer.setEnableHeader(false);
        pullToRefreshContainer.setEnableFooter(false);
        kotlin.jvm.internal.j.g(viewFindViewById, "view.findViewById<PullTo…eFooter = false\n        }");
        this.mRefreshLayout = pullToRefreshContainer;
        sd();
        jd();
    }
}
