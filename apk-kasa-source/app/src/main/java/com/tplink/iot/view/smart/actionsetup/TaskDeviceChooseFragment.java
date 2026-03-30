package com.tplink.iot.view.smart.actionsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.smart.SmartDeviceTaskAdapter;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.DeviceChooseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TaskDeviceChooseFragment extends BaseFragment implements SmartDeviceTaskAdapter.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f57140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionSetupViewModel f57141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SmartDeviceTaskAdapter f57142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceChooseViewModel f57143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<BaseALIoTDevice> f57144g = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<GroupInfo> f57145i = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SmartActionDetailActivity f57146k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f57147o;

    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cd(List list) {
        Ed(list, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dd(List list) {
        Ed(null, list);
    }

    private void Ed(@Nullable List<BaseALIoTDevice> list, @Nullable List<GroupInfo> list2) {
        BaseALIoTDevice baseALIoTDeviceW0;
        if (this.f57141d.U0() && (baseALIoTDeviceW0 = this.f57141d.w0()) != null) {
            this.f57142e.q(Collections.singletonList(baseALIoTDeviceW0), null);
            return;
        }
        if (list != null && !list.isEmpty()) {
            this.f57144g.clear();
            this.f57144g.addAll(pd(list));
        }
        if (list2 != null && !list2.isEmpty()) {
            this.f57145i.clear();
            this.f57145i.addAll(list2);
        }
        this.f57142e.q(this.f57144g, this.f57145i);
    }

    private void Ld() {
        this.f57141d.W().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.a1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57181a.Cd((List) obj);
            }
        });
        this.f57141d.V().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57184a.Dd((List) obj);
            }
        });
    }

    private void initView() {
        ((TextView) this.f57140c.findViewById(R.id.toolbar_title)).setText(R.string.smart_action_add_tasks_control_devices_choose);
        ((Toolbar) this.f57140c.findViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57187a.Ad(view);
            }
        });
        SmartDeviceTaskAdapter smartDeviceTaskAdapter = new SmartDeviceTaskAdapter(this.f57146k, this.f57143f);
        this.f57142e = smartDeviceTaskAdapter;
        smartDeviceTaskAdapter.r(this);
        RecyclerView recyclerView = (RecyclerView) this.f57140c.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f57146k));
        recyclerView.setAdapter(this.f57142e);
    }

    private List<BaseALIoTDevice> pd(@NonNull List<BaseALIoTDevice> list) {
        boolean z11;
        ArrayList arrayList = new ArrayList();
        SmartTrigger triggerSetting = this.f57141d.Z().getTriggerSetting();
        final ArrayList arrayList2 = new ArrayList();
        if (triggerSetting != null && triggerSetting.getThings() != null) {
            arrayList2.addAll(triggerSetting.getThings());
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new ey.j());
        arrayList3.add(new ey.b(new yf0.l() { // from class: com.tplink.iot.view.smart.actionsetup.d1
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return this.f57368a.qd((BaseALIoTDevice) obj);
            }
        }));
        arrayList3.add(new ey.c());
        arrayList3.add(new ey.a());
        arrayList3.add(new ey.d(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.e1
            @Override // yf0.a
            public final Object invoke() {
                return TaskDeviceChooseFragment.rd(arrayList2);
            }
        }));
        arrayList3.add(new ey.f(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.f1
            @Override // yf0.a
            public final Object invoke() {
                return TaskDeviceChooseFragment.sd(arrayList2);
            }
        }));
        arrayList3.add(new ey.e(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.g1
            @Override // yf0.a
            public final Object invoke() {
                return this.f57377a.td();
            }
        }, new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.h1
            @Override // yf0.a
            public final Object invoke() {
                return TaskDeviceChooseFragment.ud(arrayList2);
            }
        }));
        arrayList3.add(new ey.h(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.i1
            @Override // yf0.a
            public final Object invoke() {
                return TaskDeviceChooseFragment.yd(arrayList2);
            }
        }));
        for (BaseALIoTDevice baseALIoTDevice : list) {
            Iterator it = arrayList3.iterator();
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
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ThingModel qd(BaseALIoTDevice baseALIoTDevice) {
        return this.f57143f.p(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SmartInfo td() {
        return this.f57141d.Z();
    }

    public void Gd(a aVar) {
        this.f57147o = aVar;
    }

    @Override // com.tplink.iot.adapter.smart.SmartDeviceTaskAdapter.b
    public void Za(@NonNull GroupInfo groupInfo) {
        ActionSetupViewModel actionSetupViewModel = this.f57141d;
        actionSetupViewModel.z1(actionSetupViewModel.P(groupInfo.getId()));
        a aVar = this.f57147o;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.tplink.iot.adapter.smart.SmartDeviceTaskAdapter.b
    public void j5(ThingInfo thingInfo) {
        String thingName = thingInfo != null ? thingInfo.getThingName() : null;
        ActionSetupViewModel actionSetupViewModel = this.f57141d;
        actionSetupViewModel.r1(actionSetupViewModel.O(thingName));
        a aVar = this.f57147o;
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

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f57140c = layoutInflater.inflate(R.layout.fragment_smart_task_item_add_list_card_ui, viewGroup, false);
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) getActivity();
        this.f57146k = smartActionDetailActivity;
        if (smartActionDetailActivity == null) {
            Lc();
        }
        com.tplink.iot.view.quicksetup.base.j.P(this.f57146k, this.f57140c.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        this.f57141d = (ActionSetupViewModel) ViewModelProviders.of(this.f57146k).get(ActionSetupViewModel.class);
        this.f57143f = (DeviceChooseViewModel) ViewModelProviders.of(this.f57146k).get(DeviceChooseViewModel.class);
        initView();
        Ld();
        return this.f57140c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List rd(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List sd(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List ud(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List yd(List list) {
        return list;
    }
}
