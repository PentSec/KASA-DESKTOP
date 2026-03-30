package com.tplink.iot.view.smart.actionsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.smart.AutoOffTimerDeviceAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.DeviceChooseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutoOffTimerDeviceChooseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J \u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016R\u0016\u0010\u001e\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/AutoOffTimerDeviceChooseFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter$b;", "Lpf0/j;", "initView", "Zc", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "Wc", "", "ioTDeviceList", "Yc", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "bean", "B5", "", "onBackPressed", "c", "Landroid/view/View;", "mRootView", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "d", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "mActivity", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "e", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "Lcom/tplink/iot/viewmodel/smart/DeviceChooseViewModel;", "f", "Lcom/tplink/iot/viewmodel/smart/DeviceChooseViewModel;", "mDeviceChooseViewModel", "Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter;", "g", "Lcom/tplink/iot/adapter/smart/AutoOffTimerDeviceAdapter;", "mAdapter", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoOffTimerDeviceChooseFragment extends BaseFragment implements AutoOffTimerDeviceAdapter.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View mRootView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private SmartActionDetailActivity mActivity;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ActionSetupViewModel mActionSetupViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DeviceChooseViewModel mDeviceChooseViewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private AutoOffTimerDeviceAdapter mAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f57005i = new LinkedHashMap();

    private final SmartThingTrigger Wc(BaseALIoTDevice device) {
        SmartThingTrigger smartThingTrigger = new SmartThingTrigger();
        if (device == null) {
            return smartThingTrigger;
        }
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setKey("on");
        smartThingTriggerState.setDataType(StateValueDataType.BOOL);
        smartThingTriggerState.setOp(StateOperator.EQ);
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue("true"));
        smartThingTrigger.setThingName(device.getDeviceId());
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        ThingInfo thingInfoR = actionSetupViewModel.R(device.getDeviceId());
        if (thingInfoR != null) {
            kotlin.jvm.internal.j.g(thingInfoR, "findThingInfoByName(device.deviceId)");
            smartThingTrigger.setNickname(thingInfoR.getNickname());
            smartThingTrigger.setAvatarUrl(thingInfoR.getAvatarUrl());
            smartThingTrigger.setSubThing(thingInfoR.isSubThing());
            smartThingTrigger.setCategory(thingInfoR.getCategory());
            smartThingTrigger.setDeviceType(thingInfoR.getDeviceType());
            smartThingTrigger.setModel(thingInfoR.getModel());
            smartThingTrigger.setHwVer(device.getDeviceHwVer());
        }
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        smartThingStateReported.setStateList(kotlin.collections.q.d(smartThingTriggerState));
        smartThingTrigger.setStateReported(smartThingStateReported);
        return smartThingTrigger;
    }

    private final List<BaseALIoTDevice> Yc(List<? extends BaseALIoTDevice> ioTDeviceList) {
        qb0.a.q("Smart", g80.l.k(ioTDeviceList));
        ArrayList arrayList = new ArrayList();
        List<? extends BaseALIoTDevice> list = ioTDeviceList;
        if (!(list == null || list.isEmpty())) {
            for (BaseALIoTDevice baseALIoTDevice : ioTDeviceList) {
                if (baseALIoTDevice.isSupportIoTCloud() && baseALIoTDevice.isKasa() && !baseALIoTDevice.isKasaCamera()) {
                    arrayList.add(baseALIoTDevice);
                }
            }
        }
        qb0.a.q("Smart", "AutoOffTimerDeviceList: " + g80.l.k(arrayList));
        return arrayList;
    }

    private final void Zc() {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        actionSetupViewModel.W().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoOffTimerDeviceChooseFragment.cd(this.f57392a, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(AutoOffTimerDeviceChooseFragment this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        AutoOffTimerDeviceAdapter autoOffTimerDeviceAdapter = this$0.mAdapter;
        if (autoOffTimerDeviceAdapter != null) {
            autoOffTimerDeviceAdapter.r(this$0.Yc(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(AutoOffTimerDeviceChooseFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    private final void initView() {
        View view = this.mRootView;
        SmartActionDetailActivity smartActionDetailActivity = null;
        if (view == null) {
            kotlin.jvm.internal.j.y("mRootView");
            view = null;
        }
        TextView textView = (TextView) view.findViewById(R.id.toolbar_title);
        if (textView != null) {
            textView.setText(R.string.smart_action_add_tasks_control_devices_choose);
        }
        View view2 = this.mRootView;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("mRootView");
            view2 = null;
        }
        Toolbar toolbar = (Toolbar) view2.findViewById(R.id.toolbar);
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    AutoOffTimerDeviceChooseFragment.gd(this.f57389a, view3);
                }
            });
        }
        SmartActionDetailActivity smartActionDetailActivity2 = this.mActivity;
        if (smartActionDetailActivity2 == null) {
            kotlin.jvm.internal.j.y("mActivity");
            smartActionDetailActivity2 = null;
        }
        AutoOffTimerDeviceAdapter autoOffTimerDeviceAdapter = new AutoOffTimerDeviceAdapter(smartActionDetailActivity2);
        this.mAdapter = autoOffTimerDeviceAdapter;
        autoOffTimerDeviceAdapter.s(this);
        View view3 = this.mRootView;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("mRootView");
            view3 = null;
        }
        RecyclerView recyclerView = (RecyclerView) view3.findViewById(R.id.recycler_view);
        if (recyclerView != null) {
            SmartActionDetailActivity smartActionDetailActivity3 = this.mActivity;
            if (smartActionDetailActivity3 == null) {
                kotlin.jvm.internal.j.y("mActivity");
            } else {
                smartActionDetailActivity = smartActionDetailActivity3;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(smartActionDetailActivity));
            recyclerView.setAdapter(this.mAdapter);
        }
    }

    @Override // com.tplink.iot.adapter.smart.AutoOffTimerDeviceAdapter.b
    public void B5(ThingInfo thingInfo) {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        ActionSetupViewModel actionSetupViewModel2 = null;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        BaseALIoTDevice baseALIoTDeviceO = actionSetupViewModel.O(thingInfo != null ? thingInfo.getThingName() : null);
        ActionSetupViewModel actionSetupViewModel3 = this.mActionSetupViewModel;
        if (actionSetupViewModel3 == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel3 = null;
        }
        actionSetupViewModel3.r1(baseALIoTDeviceO);
        qb0.a.q("Smart", "AutoOffTimerDeviceChoose Device: " + g80.l.k(baseALIoTDeviceO));
        ActionSetupViewModel actionSetupViewModel4 = this.mActionSetupViewModel;
        if (actionSetupViewModel4 == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel4 = null;
        }
        SmartInfo smartInfoZ = actionSetupViewModel4.Z();
        SmartTrigger smartTrigger = new SmartTrigger();
        smartTrigger.setThings(kotlin.collections.r.n(Wc(baseALIoTDeviceO)));
        smartInfoZ.setTriggerSetting(smartTrigger);
        smartInfoZ.setActionSetting(null);
        ActionSetupViewModel actionSetupViewModel5 = this.mActionSetupViewModel;
        if (actionSetupViewModel5 == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
        } else {
            actionSetupViewModel2 = actionSetupViewModel5;
        }
        actionSetupViewModel2.N1(smartInfoZ);
    }

    public void _$_clearFindViewByIdCache() {
        this.f57005i.clear();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        getParentFragmentManager().popBackStackImmediate();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_smart_task_item_add_list, container, false);
        kotlin.jvm.internal.j.g(viewInflate, "inflater.inflate(R.layou…d_list, container, false)");
        this.mRootView = viewInflate;
        FragmentActivity activity = getActivity();
        if (activity instanceof SmartActionDetailActivity) {
            this.mActivity = (SmartActionDetailActivity) activity;
            View view = this.mRootView;
            if (view != null) {
                return view;
            }
            kotlin.jvm.internal.j.y("mRootView");
            return null;
        }
        Lc();
        View view2 = this.mRootView;
        if (view2 != null) {
            return view2;
        }
        kotlin.jvm.internal.j.y("mRootView");
        return null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        SmartActionDetailActivity smartActionDetailActivity = this.mActivity;
        SmartActionDetailActivity smartActionDetailActivity2 = null;
        if (smartActionDetailActivity == null) {
            kotlin.jvm.internal.j.y("mActivity");
            smartActionDetailActivity = null;
        }
        View view2 = this.mRootView;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("mRootView");
            view2 = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(smartActionDetailActivity, view2.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        SmartActionDetailActivity smartActionDetailActivity3 = this.mActivity;
        if (smartActionDetailActivity3 == null) {
            kotlin.jvm.internal.j.y("mActivity");
            smartActionDetailActivity3 = null;
        }
        this.mActionSetupViewModel = (ActionSetupViewModel) new ViewModelProvider(smartActionDetailActivity3).get(ActionSetupViewModel.class);
        SmartActionDetailActivity smartActionDetailActivity4 = this.mActivity;
        if (smartActionDetailActivity4 == null) {
            kotlin.jvm.internal.j.y("mActivity");
        } else {
            smartActionDetailActivity2 = smartActionDetailActivity4;
        }
        this.mDeviceChooseViewModel = (DeviceChooseViewModel) new ViewModelProvider(smartActionDetailActivity2).get(DeviceChooseViewModel.class);
        initView();
        Zc();
    }
}
