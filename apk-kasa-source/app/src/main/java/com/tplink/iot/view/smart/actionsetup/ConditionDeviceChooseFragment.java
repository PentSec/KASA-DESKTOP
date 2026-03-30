package com.tplink.iot.view.smart.actionsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.smart.SmartDeviceTriggerAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.DeviceChooseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import ey.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ConditionDeviceChooseFragment extends BaseFragment implements SmartDeviceTriggerAdapter.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f57019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SmartActionDetailActivity f57020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ActionSetupViewModel f57021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceChooseViewModel f57022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SmartDeviceTriggerAdapter f57023g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f57024i;

    public interface a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(List list) {
        this.f57023g.p(pd(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ed(View view) {
        onBackPressed();
    }

    private void initView() {
        ((TextView) this.f57019c.findViewById(R.id.toolbar_title)).setText(R.string.smart_action_add_tasks_control_devices_choose);
        ((Toolbar) this.f57019c.findViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57589a.Ed(view);
            }
        });
        SmartDeviceTriggerAdapter smartDeviceTriggerAdapter = new SmartDeviceTriggerAdapter(this.f57020d);
        this.f57023g = smartDeviceTriggerAdapter;
        smartDeviceTriggerAdapter.q(this);
        RecyclerView recyclerView = (RecyclerView) this.f57019c.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f57020d));
        recyclerView.setAdapter(this.f57023g);
    }

    private List<BaseALIoTDevice> pd(List<BaseALIoTDevice> list) {
        boolean z11;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            SmartAction actionSetting = this.f57021e.Z().getActionSetting();
            final ArrayList arrayList2 = new ArrayList();
            if (actionSetting != null && actionSetting.getThings() != null) {
                arrayList2.addAll(actionSetting.getThings());
            }
            SmartTrigger triggerSetting = this.f57021e.Z().getTriggerSetting();
            final ArrayList arrayList3 = new ArrayList();
            if (triggerSetting != null && triggerSetting.getThings() != null) {
                arrayList3.addAll(triggerSetting.getThings());
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(new ey.j());
            arrayList4.add(new ey.l(new yf0.l() { // from class: com.tplink.iot.view.smart.actionsetup.y
                @Override // yf0.l
                public final Object invoke(Object obj) {
                    return this.f57593a.rd((BaseALIoTDevice) obj);
                }
            }));
            arrayList4.add(new ey.m());
            arrayList4.add(new ey.n(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.z
                @Override // yf0.a
                public final Object invoke() {
                    return ConditionDeviceChooseFragment.sd(arrayList2);
                }
            }));
            arrayList4.add(new ey.k());
            arrayList4.add(new ey.s(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.a0
                @Override // yf0.a
                public final Object invoke() {
                    return ConditionDeviceChooseFragment.td(arrayList2);
                }
            }));
            arrayList4.add(new ey.r(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.b0
                @Override // yf0.a
                public final Object invoke() {
                    return ConditionDeviceChooseFragment.ud(arrayList2);
                }
            }));
            arrayList4.add(new ey.p(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.c0
                @Override // yf0.a
                public final Object invoke() {
                    return this.f57186a.yd();
                }
            }, new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.d0
                @Override // yf0.a
                public final Object invoke() {
                    return ConditionDeviceChooseFragment.Ad(arrayList2);
                }
            }));
            arrayList4.add(new ey.h(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.e0
                @Override // yf0.a
                public final Object invoke() {
                    return ConditionDeviceChooseFragment.Cd(arrayList3);
                }
            }));
            arrayList4.add(new ey.q());
            new o.a();
            for (BaseALIoTDevice baseALIoTDevice : list) {
                Iterator it = arrayList4.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = true;
                        break;
                    }
                    if (!((ey.i) it.next()).a(baseALIoTDevice)) {
                        z11 = false;
                        break;
                    }
                }
                if (z11) {
                    arrayList.add(baseALIoTDevice);
                }
            }
        }
        return arrayList;
    }

    private void qd() {
        this.f57021e.W().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57591a.Dd((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ThingModel rd(BaseALIoTDevice baseALIoTDevice) {
        return this.f57022f.p(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SmartInfo yd() {
        return this.f57021e.Z();
    }

    public void Gd(a aVar) {
        this.f57024i = aVar;
    }

    @Override // com.tplink.iot.adapter.smart.SmartDeviceTriggerAdapter.b
    public void h6(ThingInfo thingInfo) {
        String thingName = thingInfo != null ? thingInfo.getThingName() : null;
        ActionSetupViewModel actionSetupViewModel = this.f57021e;
        actionSetupViewModel.r1(actionSetupViewModel.O(thingName));
        a aVar = this.f57024i;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        if (getFragmentManager() == null) {
            return true;
        }
        getFragmentManager().popBackStackImmediate();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f57019c = layoutInflater.inflate(R.layout.fragment_smart_task_item_add_list_card_ui, viewGroup, false);
        FragmentActivity activity = getActivity();
        if (!(activity instanceof SmartActionDetailActivity)) {
            Lc();
            return this.f57019c;
        }
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) activity;
        this.f57020d = smartActionDetailActivity;
        com.tplink.iot.view.quicksetup.base.j.P(smartActionDetailActivity, this.f57019c.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        this.f57021e = (ActionSetupViewModel) ViewModelProviders.of(this.f57020d).get(ActionSetupViewModel.class);
        this.f57022f = (DeviceChooseViewModel) ViewModelProviders.of(this.f57020d).get(DeviceChooseViewModel.class);
        initView();
        qd();
        return this.f57019c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List Ad(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List Cd(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List sd(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List td(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List ud(List list) {
        return list;
    }
}
