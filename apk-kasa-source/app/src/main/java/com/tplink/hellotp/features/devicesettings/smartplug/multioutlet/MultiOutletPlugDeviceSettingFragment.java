package com.tplink.hellotp.features.devicesettings.smartplug.multioutlet;

import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.customizeicon.CustomizeIconFragment;
import com.tplink.hellotp.features.device.devicedeleter.BoundDeviceRemovePromptActivity;
import com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameFragment;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.base.NoMvpAbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceButton;
import com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.featuretutorial.DeviceFeatureTutorialActivity;
import com.tplink.hellotp.features.devicesettings.common.led.LEDSettingComponentView;
import com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment;
import com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.SmartIndoorPowerOutletSwapFragment;
import com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.SmartPlugTwoOutletSwapFragment;
import com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.SmartPlugPowerStripSwapFragment;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.ClassADeviceState;
import gh.b;
import java.util.ArrayList;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class MultiOutletPlugDeviceSettingFragment extends NoMvpAbstractDeviceSettingFragment {
    private List<gh.a> A;
    private gh.a B;
    private gh.a H;
    private gh.a I;
    private LEDSettingComponentView L;
    private gh.a M;
    private com.tplink.hellotp.features.onboarding.settingsetup.a P = new f();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MultiOutletPlugDeviceSettingFragment.this.Ke();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceFeatureTutorialActivity.Fh(MultiOutletPlugDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) MultiOutletPlugDeviceSettingFragment.this).f15814i.getDeviceId());
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) MultiOutletPlugDeviceSettingFragment.this).f15819r.jf(DeviceInfoSettingFragment.yd(((AbstractDeviceSettingFragment) MultiOutletPlugDeviceSettingFragment.this).f15814i), DeviceInfoSettingFragment.A);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BoundDeviceRemovePromptActivity.th(MultiOutletPlugDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) MultiOutletPlugDeviceSettingFragment.this).f15814i, q.AppTheme2);
        }
    }

    class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17563a;

        e(int i11) {
            this.f17563a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MultiOutletPlugDeviceSettingFragment.this.Le(this.f17563a);
        }
    }

    class f implements com.tplink.hellotp.features.onboarding.settingsetup.a {
        f() {
        }

        @Override // com.tplink.hellotp.features.onboarding.settingsetup.a
        public void a(DeviceContext deviceContext) {
            if (MultiOutletPlugDeviceSettingFragment.this.getActivity() == null) {
                return;
            }
            MultiOutletPlugDeviceSettingFragment.this.getActivity().onBackPressed();
        }
    }

    private class g implements DeviceSetNameFragment.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17566a;

        public g(int i11) {
            this.f17566a = i11;
        }

        @Override // com.tplink.hellotp.features.device.setdevicename.setting.DeviceSetNameFragment.e
        public void a(DeviceContext deviceContext) {
            CustomizeIconFragment customizeIconFragmentYe = CustomizeIconFragment.Ye(deviceContext, this.f17566a);
            customizeIconFragmentYe.qf(MultiOutletPlugDeviceSettingFragment.this.P);
            ((AbstractDeviceSettingFragment) MultiOutletPlugDeviceSettingFragment.this).f15819r.jf(customizeIconFragmentYe, CustomizeIconFragment.I);
        }
    }

    @NonNull
    private String De(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "" : getString(p.device_settings_plug6) : getString(p.device_settings_plug5) : getString(p.device_settings_plug4) : getString(p.device_settings_plug3) : getString(p.device_settings_plug2) : getString(p.device_settings_plug1);
    }

    private void Fe() {
        List<gh.a> list = this.A;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<DeviceContext> listX = this.f21517a.c().x(this.f15814i);
        if (listX.isEmpty()) {
            return;
        }
        DeviceImageResolver deviceImageResolver = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext());
        for (int i11 = 0; i11 < this.A.size(); i11++) {
            gh.a aVar = this.A.get(i11);
            DeviceContext deviceContext = listX.get(i11);
            String strTrim = deviceContext.getDeviceAlias().trim();
            StateListDrawable stateListDrawableA = deviceImageResolver.a(deviceContext);
            aVar.a(new b.C0502b().o(strTrim).t(De(i11)).p(new e(i11)).n());
            aVar.m(true);
            aVar.o(stateListDrawableA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ke() {
        if (DeviceRegistry.SmartPlug.KP200.equals(this.f15814i.getModel())) {
            this.f15819r.jf(SmartIndoorPowerOutletSwapFragment.de(this.f15814i), AbstractSwapSlotsFragment.f17568o);
        } else if (DeviceRegistry.SmartPlug.HS300.equals(this.f15814i.getModel()) || DeviceRegistry.SmartPlug.KP303.equals(this.f15814i.getModel())) {
            this.f15819r.jf(SmartPlugPowerStripSwapFragment.Od(this.f15814i), AbstractSwapSlotsFragment.f17568o);
        } else {
            this.f15819r.jf(SmartPlugTwoOutletSwapFragment.de(this.f15814i), AbstractSwapSlotsFragment.f17568o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Le(int i11) {
        List<DeviceContext> listX = this.f21517a.c().x(this.f15814i);
        if (listX == null || listX.isEmpty() || i11 > listX.size()) {
            return;
        }
        this.f15819r.jf(DeviceSetNameFragment.de(listX.get(i11), new g(i11), i11), DeviceSetNameFragment.f15775z);
    }

    private void ne(View view) {
        if (view == null) {
            return;
        }
        this.A.add(new gh.a(view));
    }

    private void pe(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ClassADeviceState classADeviceState = (ClassADeviceState) td0.b.e(this.f15814i, ClassADeviceState.class);
        if (classADeviceState == null) {
            return;
        }
        int iJ = Utils.J(classADeviceState.getNumChildren(), 2);
        for (int i11 = 0; i11 < iJ; i11++) {
            View viewInflate = layoutInflaterFrom.inflate(j.layout_setting_control_row_view_template, viewGroup, false);
            viewGroup.addView(viewInflate);
            ne(viewInflate);
            viewGroup.addView(layoutInflaterFrom.inflate(j.view_setting_divider, viewGroup, false));
        }
    }

    private int re() {
        ClassADeviceState classADeviceState = (ClassADeviceState) td0.b.e(this.f15814i, ClassADeviceState.class);
        if (classADeviceState == null) {
            return 2;
        }
        return Utils.J(classADeviceState.getNumChildren(), 2);
    }

    private boolean ve() {
        if (DeviceRegistry.SmartPlug.HS300.equalsIgnoreCase(this.f15814i.getModel())) {
            return nb.d.b(this.f15814i, "2.0");
        }
        return false;
    }

    public static MultiOutletPlugDeviceSettingFragment xe(Bundle bundle) {
        MultiOutletPlugDeviceSettingFragment multiOutletPlugDeviceSettingFragment = new MultiOutletPlugDeviceSettingFragment();
        multiOutletPlugDeviceSettingFragment.setArguments(bundle);
        return multiOutletPlugDeviceSettingFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        return j.fragment_multi_outlet_device_setting;
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        super.X();
        Fe();
        this.L.p(this.f15814i);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        DeviceContext deviceContext = this.f15814i;
        if (deviceContext != null && !td0.b.Q(deviceContext)) {
            this.f15814i = this.f15814i.getParentDeviceContext();
        }
        this.A = new ArrayList();
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (viewOnCreateView != null) {
            pe((ViewGroup) viewOnCreateView.findViewById(i.view_name_icon_row_container));
        }
        return viewOnCreateView;
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        gh.a aVar = new gh.a(view.findViewById(i.view_row_swap));
        this.B = aVar;
        aVar.a(new b.C0502b().o(getString(re() > 2 ? p.device_settings_reorder : p.device_settings_swap)).p(new a()).n());
        gh.a aVar2 = new gh.a(view.findViewById(i.view_feature_tutorial));
        this.M = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.device_settings_feature_tutorial)).p(new b()).n());
        gh.a aVar3 = new gh.a(view.findViewById(i.view_device_info));
        this.H = aVar3;
        aVar3.a(new b.C0502b().o(getString(p.device_settings_device_info)).p(new c()).n());
        DeleteDeviceButton deleteDeviceButton = (DeleteDeviceButton) view.findViewById(i.button_delete_device);
        this.f15818q = deleteDeviceButton;
        if (deleteDeviceButton != null) {
            deleteDeviceButton.setOnClickListener(new d());
        }
        View viewFindViewById = view.findViewById(i.view_status_led);
        this.L = (LEDSettingComponentView) view.findViewById(i.component_view_led);
        gh.a aVar4 = new gh.a(viewFindViewById);
        this.I = aVar4;
        aVar4.a(new b.C0502b().o(getString(p.device_setting_led_status)).t(ve() ? getString(p.hs300_v2_led_sub_text) : "").n());
    }
}
