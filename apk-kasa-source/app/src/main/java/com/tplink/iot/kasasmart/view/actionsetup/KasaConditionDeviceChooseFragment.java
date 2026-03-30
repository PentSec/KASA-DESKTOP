package com.tplink.iot.kasasmart.view.actionsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.smartactions.SmartActionType;
import com.tplink.hellotp.ui.web.WebViewerActivity;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.adapter.smart.SmartDeviceTriggerAdapter;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.kasasmart.viewmodel.template.KasaSmartActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.DeviceChooseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import et.d;
import ey.i;
import ey.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import pf0.f;

/* JADX INFO: compiled from: KasaConditionDeviceChooseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002:\u0001@B\u0007¢\u0006\u0004\b>\u0010?J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\b\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0002J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u0002J&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006A"}, d2 = {"Lcom/tplink/iot/kasasmart/view/actionsetup/KasaConditionDeviceChooseFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lcom/tplink/iot/adapter/smart/SmartDeviceTriggerAdapter$b;", "Lpf0/j;", "td", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "iotDeviceList", "yd", "cd", "Ley/i;", "gd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "bean", "h6", "Lcom/tplink/iot/kasasmart/view/actionsetup/KasaConditionDeviceChooseFragment$a;", "callback", "sd", "Lcom/tplink/iot/kasasmart/viewmodel/template/KasaSmartActionSetupViewModel;", "c", "Lpf0/f;", "pd", "()Lcom/tplink/iot/kasasmart/viewmodel/template/KasaSmartActionSetupViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "d", "jd", "()Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "Lcom/tplink/iot/viewmodel/smart/DeviceChooseViewModel;", "e", "kd", "()Lcom/tplink/iot/viewmodel/smart/DeviceChooseViewModel;", "mDeviceChooseViewModel", "Landroidx/recyclerview/widget/RecyclerView;", "f", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "g", "Landroid/view/View;", "mEmptyLayout", "Landroid/widget/TextView;", "i", "Landroid/widget/TextView;", "mEmptyTipTv", "Lcom/tplink/iot/adapter/smart/SmartDeviceTriggerAdapter;", "k", "Lcom/tplink/iot/adapter/smart/SmartDeviceTriggerAdapter;", "mAdapter", "o", "Lcom/tplink/iot/kasasmart/view/actionsetup/KasaConditionDeviceChooseFragment$a;", "mDeviceClickCallback", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaConditionDeviceChooseFragment extends BaseFragment implements SmartDeviceTriggerAdapter.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private RecyclerView mRecyclerView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private View mEmptyLayout;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TextView mEmptyTipTv;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SmartDeviceTriggerAdapter mAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private a mDeviceClickCallback;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f46134p = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, m.b(KasaSmartActionSetupViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f mActionSetupViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, m.b(ActionSetupViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment$special$$inlined$activityViewModels$default$3
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment$special$$inlined$activityViewModels$default$4
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f mDeviceChooseViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, m.b(DeviceChooseViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment$special$$inlined$activityViewModels$default$5
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment$special$$inlined$activityViewModels$default$6
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    /* JADX INFO: compiled from: KasaConditionDeviceChooseFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/kasasmart/view/actionsetup/KasaConditionDeviceChooseFragment$a;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: KasaConditionDeviceChooseFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46135a;

        static {
            int[] iArr = new int[SmartActionType.values().length];
            try {
                iArr[SmartActionType.MOTION_SENSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SmartActionType.CONTROL_WITH_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SmartActionType.SCHEDULE_SCENE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SmartActionType.AUTO_OFF_TIMER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SmartActionType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f46135a = iArr;
        }
    }

    private final List<BaseALIoTDevice> cd(List<? extends BaseALIoTDevice> iotDeviceList) {
        boolean z11;
        List<? extends BaseALIoTDevice> list = iotDeviceList;
        if (list == null || list.isEmpty()) {
            return r.i();
        }
        ArrayList arrayList = new ArrayList();
        List<i> listGd = gd();
        for (BaseALIoTDevice baseALIoTDevice : iotDeviceList) {
            List<i> list2 = listGd;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                z11 = true;
            } else {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (!((i) it.next()).a(baseALIoTDevice)) {
                        z11 = false;
                        break;
                    }
                }
                z11 = true;
            }
            if (z11) {
                arrayList.add(baseALIoTDevice);
            }
        }
        return arrayList;
    }

    private final List<i> gd() {
        List listN = r.n(new ey.j(), new l(new yf0.l<BaseALIoTDevice, ThingModel>() { // from class: com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment$getDeviceValidatorsForType$validators$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ThingModel invoke(BaseALIoTDevice device) {
                j.h(device, "device");
                return this.this$0.kd().p(device);
            }
        }));
        int i11 = b.f46135a[pd().getSmartActionType().ordinal()];
        if (i11 == 1) {
            return CollectionsKt___CollectionsKt.d0(listN, new et.b());
        }
        if (i11 == 2) {
            return CollectionsKt___CollectionsKt.d0(listN, new et.c());
        }
        if (i11 == 3) {
            return q.d(new d());
        }
        if (i11 == 4) {
            return CollectionsKt___CollectionsKt.d0(listN, new et.a());
        }
        if (i11 == 5) {
            return q.d(new d());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ActionSetupViewModel jd() {
        return (ActionSetupViewModel) this.mActionSetupViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceChooseViewModel kd() {
        return (DeviceChooseViewModel) this.mDeviceChooseViewModel.getValue();
    }

    private final KasaSmartActionSetupViewModel pd() {
        return (KasaSmartActionSetupViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(KasaConditionDeviceChooseFragment this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(KasaConditionDeviceChooseFragment this$0) {
        j.h(this$0, "this$0");
        WebViewerActivity.qh(this$0.getActivity(), "https://www.kasasmart.com");
    }

    private final void td() {
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataW = jd().W();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasasmart.view.actionsetup.KasaConditionDeviceChooseFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> list) {
                this.this$0.yd(list);
            }
        };
        mutableLiveDataW.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasasmart.view.actionsetup.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaConditionDeviceChooseFragment.ud(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yd(List<? extends BaseALIoTDevice> list) {
        List<BaseALIoTDevice> listCd = cd(list);
        SmartDeviceTriggerAdapter smartDeviceTriggerAdapter = null;
        RecyclerView recyclerView = null;
        if (listCd.isEmpty()) {
            View view = this.mEmptyLayout;
            if (view == null) {
                j.y("mEmptyLayout");
                view = null;
            }
            view.setVisibility(0);
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 == null) {
                j.y("mRecyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setVisibility(8);
            return;
        }
        View view2 = this.mEmptyLayout;
        if (view2 == null) {
            j.y("mEmptyLayout");
            view2 = null;
        }
        view2.setVisibility(8);
        RecyclerView recyclerView3 = this.mRecyclerView;
        if (recyclerView3 == null) {
            j.y("mRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setVisibility(0);
        SmartDeviceTriggerAdapter smartDeviceTriggerAdapter2 = this.mAdapter;
        if (smartDeviceTriggerAdapter2 == null) {
            j.y("mAdapter");
        } else {
            smartDeviceTriggerAdapter = smartDeviceTriggerAdapter2;
        }
        smartDeviceTriggerAdapter.p(listCd);
    }

    public void _$_clearFindViewByIdCache() {
        this.f46134p.clear();
    }

    @Override // com.tplink.iot.adapter.smart.SmartDeviceTriggerAdapter.b
    public void h6(ThingInfo thingInfo) {
        jd().r1(jd().O(thingInfo != null ? thingInfo.getThingName() : null));
        a aVar = this.mDeviceClickCallback;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_smart_task_item_add_list_card_ui, container, false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        setHasOptionsMenu(true);
        View viewFindViewById = view.findViewById(R.id.toolbar_title);
        j.g(viewFindViewById, "view.findViewById(R.id.toolbar_title)");
        ((TextView) viewFindViewById).setText(R.string.smart_action_add_tasks_control_devices_choose);
        View viewFindViewById2 = view.findViewById(R.id.toolbar);
        j.g(viewFindViewById2, "view.findViewById(R.id.toolbar)");
        Toolbar toolbar = (Toolbar) viewFindViewById2;
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasasmart.view.actionsetup.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KasaConditionDeviceChooseFragment.qd(this.f46136a, view2);
            }
        });
        com.tplink.iot.view.quicksetup.base.j.P(requireActivity(), toolbar);
        SmartDeviceTriggerAdapter smartDeviceTriggerAdapter = new SmartDeviceTriggerAdapter(requireActivity());
        smartDeviceTriggerAdapter.q(this);
        this.mAdapter = smartDeviceTriggerAdapter;
        View viewFindViewById3 = view.findViewById(R.id.recycler_view);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById3;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        SmartDeviceTriggerAdapter smartDeviceTriggerAdapter2 = this.mAdapter;
        TextView textView = null;
        if (smartDeviceTriggerAdapter2 == null) {
            j.y("mAdapter");
            smartDeviceTriggerAdapter2 = null;
        }
        recyclerView.setAdapter(smartDeviceTriggerAdapter2);
        j.g(viewFindViewById3, "view.findViewById<Recycl…pter = mAdapter\n        }");
        this.mRecyclerView = recyclerView;
        View viewFindViewById4 = view.findViewById(R.id.layout_empty);
        j.g(viewFindViewById4, "view.findViewById(R.id.layout_empty)");
        this.mEmptyLayout = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.tv_tip);
        j.g(viewFindViewById5, "view.findViewById(R.id.tv_tip)");
        this.mEmptyTipTv = (TextView) viewFindViewById5;
        String str = getString(R.string.nor_available_device) + ' ' + getString(R.string.wss_function_learn_more);
        String string = getString(R.string.wss_function_learn_more);
        j.g(string, "getString(R.string.wss_function_learn_more)");
        TextView textView2 = this.mEmptyTipTv;
        if (textView2 == null) {
            j.y("mEmptyTipTv");
        } else {
            textView = textView2;
        }
        w0.j(textView, str, string, getResources().getColor(R.color.common_iot_main_blue), new w0.i() { // from class: com.tplink.iot.kasasmart.view.actionsetup.b
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                KasaConditionDeviceChooseFragment.rd(this.f46137a);
            }
        });
        td();
    }

    public final void sd(a callback) {
        j.h(callback, "callback");
        this.mDeviceClickCallback = callback;
    }
}
