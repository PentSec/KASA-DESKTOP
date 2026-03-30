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
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.view.smart.actionsetup.ConditionAddFragment;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.DeviceChooseViewModel;
import com.tplink.iot.widget.ItemSmartSettingLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TaskAddFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ItemSmartSettingLayout f57113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ItemSmartSettingLayout f57114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ItemSmartSettingLayout f57115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f57116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SmartActionDetailActivity f57117g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ActionSetupViewModel f57118i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceChooseViewModel f57119k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private f f57120o;

    class a implements Observer<List<BaseALIoTDevice>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BaseALIoTDevice> list) {
            TaskAddFragment.this.Ed(list);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TaskAddFragment.this.Lc();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TaskAddFragment.this.f57120o != null) {
                TaskAddFragment.this.f57120o.c();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TaskAddFragment.this.f57120o != null) {
                TaskAddFragment.this.f57120o.a();
            }
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TaskAddFragment.this.f57120o != null) {
                TaskAddFragment.this.f57120o.b();
            }
        }
    }

    public interface f {
        void a();

        void b();

        void c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SmartInfo Ad() {
        return this.f57118i.Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed(@Nullable List<BaseALIoTDevice> list) {
        this.f57113c.setVisibility(this.f57118i.R0() ? 8 : 0);
        this.f57116f.setVisibility(this.f57118i.R0() ? 8 : 0);
        if (!this.f57118i.R0()) {
            this.f57113c.setItemEnable(this.f57118i.J0());
            this.f57113c.setItemInfo(this.f57118i.J0() ? null : getString(R.string.smart_action_add_tasks_no_shortcuts));
            this.f57113c.setOnClickListener((this.f57118i.R0() || !this.f57118i.J0()) ? null : new c());
        }
        this.f57114d.setItemEnable(this.f57118i.H0());
        this.f57114d.setItemInfo(this.f57118i.H0() ? null : getString(R.string.smart_action_add_tasks_no_automations));
        this.f57114d.setOnClickListener(!this.f57118i.H0() ? null : new d());
        boolean zQd = qd(list);
        this.f57115e.setItemEnable(zQd);
        this.f57115e.setItemInfo(zQd ? null : getString(R.string.smart_action_add_tasks_no_devices));
        this.f57115e.setOnClickListener(zQd ? new e() : null);
        pd();
    }

    private void Ld() {
        this.f57118i.W().observe(getViewLifecycleOwner(), new a());
    }

    private void pd() {
        if (this.f57118i.U0()) {
            this.f57113c.setItemEnable(false);
            this.f57113c.setOnClickListener(null);
            this.f57114d.setItemEnable(false);
            this.f57114d.setOnClickListener(null);
        }
    }

    private boolean qd(@Nullable List<BaseALIoTDevice> list) {
        boolean z11;
        if (list != null && !list.isEmpty()) {
            SmartTrigger triggerSetting = this.f57118i.Z().getTriggerSetting();
            final ArrayList arrayList = new ArrayList();
            if (triggerSetting != null && triggerSetting.getThings() != null) {
                arrayList.addAll(triggerSetting.getThings());
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new ey.j());
            arrayList2.add(new ey.b(new yf0.l() { // from class: com.tplink.iot.view.smart.actionsetup.s0
                @Override // yf0.l
                public final Object invoke(Object obj) {
                    return this.f57411a.sd((BaseALIoTDevice) obj);
                }
            }));
            arrayList2.add(new ey.c());
            arrayList2.add(new ey.a());
            arrayList2.add(new ey.d(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.t0
                @Override // yf0.a
                public final Object invoke() {
                    return TaskAddFragment.td(arrayList);
                }
            }));
            arrayList2.add(new ey.f(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.u0
                @Override // yf0.a
                public final Object invoke() {
                    return TaskAddFragment.ud(arrayList);
                }
            }));
            arrayList2.add(new ey.g(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.v0
                @Override // yf0.a
                public final Object invoke() {
                    return TaskAddFragment.yd(arrayList);
                }
            }));
            arrayList2.add(new ey.e(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.w0
                @Override // yf0.a
                public final Object invoke() {
                    return this.f57590a.Ad();
                }
            }, new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.x0
                @Override // yf0.a
                public final Object invoke() {
                    return TaskAddFragment.Cd(arrayList);
                }
            }));
            arrayList2.add(new ey.h(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.y0
                @Override // yf0.a
                public final Object invoke() {
                    return TaskAddFragment.Dd(arrayList);
                }
            }));
            for (BaseALIoTDevice baseALIoTDevice : list) {
                Iterator it = arrayList2.iterator();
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
                    return true;
                }
            }
        }
        return false;
    }

    private void rd(View view) {
        ((TextView) view.findViewById(R.id.toolbar_title)).setText(R.string.smart_action_add_action);
        ((Toolbar) view.findViewById(R.id.toolbar)).setNavigationOnClickListener(new b());
        this.f57113c = (ItemSmartSettingLayout) view.findViewById(R.id.rl_run_shortcut);
        this.f57114d = (ItemSmartSettingLayout) view.findViewById(R.id.rl_enable_automation);
        this.f57115e = (ItemSmartSettingLayout) view.findViewById(R.id.rl_control_devices);
        this.f57116f = view.findViewById(R.id.divider_run_shortcut);
        if (com.tplink.libbaseui.base.core.m.i()) {
            this.f57113c.setItemIcon(R.drawable.ic_kasa_shortcut_one_click);
            this.f57114d.setItemIcon(R.drawable.ic_kasa_shortcut_auto);
            this.f57115e.setItemIcon(R.drawable.ic_kasa_smart_device_trigger);
        } else {
            com.bumptech.glide.c.x(this.f57117g).v("file:///android_asset/smart_icons/SmartOneClickBlueBackground.png").F0(new ConditionAddFragment.f(this.f57113c));
            com.bumptech.glide.c.x(this.f57117g).v("file:///android_asset/smart_icons/SmartAutoBlueBackground.png").F0(new ConditionAddFragment.f(this.f57114d));
            com.bumptech.glide.c.x(this.f57117g).v("file:///android_asset/smart_icons/SmartDeviceTriggerBlueBackground.png").F0(new ConditionAddFragment.f(this.f57115e));
        }
        pd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ThingModel sd(BaseALIoTDevice baseALIoTDevice) {
        return this.f57119k.p(baseALIoTDevice);
    }

    public void Gd(f fVar) {
        this.f57120o = fVar;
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
        View viewInflate = layoutInflater.inflate(R.layout.fragment_smart_add_tasks_card_ui, viewGroup, false);
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) getActivity();
        this.f57117g = smartActionDetailActivity;
        if (smartActionDetailActivity == null) {
            Lc();
        }
        this.f57118i = (ActionSetupViewModel) ViewModelProviders.of(this.f57117g).get(ActionSetupViewModel.class);
        this.f57119k = (DeviceChooseViewModel) ViewModelProviders.of(this.f57117g).get(DeviceChooseViewModel.class);
        com.tplink.iot.view.quicksetup.base.j.P(this.f57117g, viewInflate.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        rd(viewInflate);
        Ld();
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List Cd(List list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List Dd(List list) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List yd(List list) {
        return list;
    }
}
