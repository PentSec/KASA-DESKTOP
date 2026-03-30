package com.tplink.iot.view.smart.actionsetup;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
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
public class ConditionAddFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ItemSmartSettingLayout f57009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SmartActionDetailActivity f57010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ActionSetupViewModel f57011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceChooseViewModel f57012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f57013g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ConditionAddFragment.this.Lc();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ConditionAddFragment.this.f57013g != null) {
                ConditionAddFragment.this.f57013g.a();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ConditionAddFragment.this.f57013g != null) {
                ConditionAddFragment.this.f57013g.b();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!com.tplink.iot.view.smart.actionsetup.conditionterminal.f.j(ConditionAddFragment.this.requireContext())) {
                com.tplink.iot.view.smart.actionsetup.conditionterminal.f.k(ConditionAddFragment.this.requireContext());
            } else if (ConditionAddFragment.this.f57011e.I0()) {
                ConditionAddFragment.this.Ed();
            } else if (ConditionAddFragment.this.f57013g != null) {
                ConditionAddFragment.this.f57013g.c();
            }
        }
    }

    public interface e {
        void a();

        void b();

        void c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd(List<BaseALIoTDevice> list) {
        boolean z11;
        boolean z12;
        SmartAction actionSetting = this.f57011e.Z().getActionSetting();
        final ArrayList arrayList = new ArrayList();
        if (actionSetting != null && actionSetting.getThings() != null) {
            arrayList.addAll(actionSetting.getThings());
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new ey.j());
        arrayList2.add(new ey.l(new yf0.l() { // from class: com.tplink.iot.view.smart.actionsetup.q
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return this.f57404a.rd((BaseALIoTDevice) obj);
            }
        }));
        arrayList2.add(new ey.m());
        arrayList2.add(new ey.n(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.r
            @Override // yf0.a
            public final Object invoke() {
                return ConditionAddFragment.sd(arrayList);
            }
        }));
        arrayList2.add(new ey.k());
        arrayList2.add(new ey.s(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.s
            @Override // yf0.a
            public final Object invoke() {
                return ConditionAddFragment.td(arrayList);
            }
        }));
        arrayList2.add(new ey.r(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.t
            @Override // yf0.a
            public final Object invoke() {
                return ConditionAddFragment.ud(arrayList);
            }
        }));
        arrayList2.add(new ey.p(new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.u
            @Override // yf0.a
            public final Object invoke() {
                return this.f57585a.yd();
            }
        }, new yf0.a() { // from class: com.tplink.iot.view.smart.actionsetup.v
            @Override // yf0.a
            public final Object invoke() {
                return ConditionAddFragment.Ad(arrayList);
            }
        }));
        ey.o oVar = new ey.o(com.tplink.iot.view.smart.utils.h.x(this.f57011e.Z()));
        if (list != null) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((ey.i) it.next()).a(baseALIoTDevice)) {
                            z12 = false;
                            break;
                        }
                    } else {
                        z12 = true;
                        break;
                    }
                }
                if (z12 || oVar.a(baseALIoTDevice)) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        } else {
            z11 = false;
        }
        if (z11) {
            this.f57009c.setEnabled(true);
            this.f57009c.setItemEnable(true);
            this.f57009c.setItemInfo(getString(R.string.smart_action_trigger_device_description));
        } else {
            this.f57009c.setEnabled(false);
            this.f57009c.setItemEnable(false);
            this.f57009c.setItemInfo(getString(R.string.not_add_device_remind));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed() {
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(getContext());
        TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        builder.q(getString(R.string.geofencing_trigger_limit_reach)).l(R.string.common_ok, R.color.common_iot_main_blue, null).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    private void Gd() {
        this.f57011e.W().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57401a.Cd((List) obj);
            }
        });
    }

    private void qd(View view) {
        ((TextView) view.findViewById(R.id.toolbar_title)).setText(R.string.smart_action_add_trigger);
        ((Toolbar) view.findViewById(R.id.toolbar)).setNavigationOnClickListener(new a());
        ItemSmartSettingLayout itemSmartSettingLayout = (ItemSmartSettingLayout) view.findViewById(R.id.rl_trigger_timer);
        this.f57009c = (ItemSmartSettingLayout) view.findViewById(R.id.rl_trigger_device);
        ItemSmartSettingLayout itemSmartSettingLayout2 = (ItemSmartSettingLayout) view.findViewById(R.id.rl_trigger_terminal);
        if (com.tplink.libbaseui.base.core.m.i()) {
            itemSmartSettingLayout.setItemIcon(R.drawable.ic_kasa_smart_timer_trigger);
            this.f57009c.setItemIcon(R.drawable.ic_kasa_smart_device_trigger);
            itemSmartSettingLayout2.setItemIcon(R.drawable.ic_kasa_smart_terminal_trigger);
            itemSmartSettingLayout2.a(true);
            if (com.tplink.iot.view.smart.actionsetup.conditionterminal.f.i()) {
                itemSmartSettingLayout2.setVisibility(0);
            } else {
                itemSmartSettingLayout2.setVisibility(8);
            }
        } else {
            com.bumptech.glide.c.x(this.f57010d).v("file:///android_asset/smart_icons/SmartTimeTriggerBlueBackground.png").F0(new f(itemSmartSettingLayout));
            com.bumptech.glide.c.x(this.f57010d).v("file:///android_asset/smart_icons/SmartDeviceTriggerBlueBackground.png").F0(new f(this.f57009c));
        }
        itemSmartSettingLayout.setOnClickListener(new b());
        this.f57009c.setOnClickListener(new c());
        itemSmartSettingLayout2.setOnClickListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ThingModel rd(BaseALIoTDevice baseALIoTDevice) {
        return this.f57012f.p(baseALIoTDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SmartInfo yd() {
        return this.f57011e.Z();
    }

    public void Dd(e eVar) {
        this.f57013g = eVar;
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
        View viewInflate = layoutInflater.inflate(R.layout.fragment_smart_add_conditions_card_ui, viewGroup, false);
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) getActivity();
        this.f57010d = smartActionDetailActivity;
        if (smartActionDetailActivity == null) {
            Lc();
        }
        com.tplink.iot.view.quicksetup.base.j.P(this.f57010d, viewInflate.findViewById(R.id.toolbar));
        this.f57011e = (ActionSetupViewModel) ViewModelProviders.of(this.f57010d).get(ActionSetupViewModel.class);
        this.f57012f = (DeviceChooseViewModel) ViewModelProviders.of(this.f57010d).get(DeviceChooseViewModel.class);
        setHasOptionsMenu(true);
        qd(viewInflate);
        Gd();
        return viewInflate;
    }

    public static class f extends o0.d<ItemSmartSettingLayout, Drawable> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ImageView f57018g;

        f(@NonNull ItemSmartSettingLayout itemSmartSettingLayout) {
            super(itemSmartSettingLayout);
            this.f57018g = (ImageView) itemSmartSettingLayout.findViewById(R.id.iv_setting_item_icon);
        }

        @Override // o0.k
        public void k(@Nullable Drawable drawable) {
            ImageView imageView = this.f57018g;
            if (imageView != null) {
                imageView.setImageResource(R.mipmap.ic_blue_add);
            }
        }

        @Override // o0.k
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void h(@NonNull Drawable drawable, @Nullable p0.d<? super Drawable> dVar) {
            ImageView imageView = this.f57018g;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
        }

        @Override // o0.d
        protected void j(@Nullable Drawable drawable) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List Ad(List list) {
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
