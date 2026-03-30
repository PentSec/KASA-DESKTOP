package com.tplink.hellotp.features.device.detail.light.common;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import cn.n;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.detail.common.header.DetailHeaderView;
import com.tplink.hellotp.features.device.detail.common.preset_old.PresetSelectionActivity;
import com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentView;
import com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment;
import com.tplink.hellotp.features.devicesettings.smartbulb_old.SBDeviceSettingActivity;
import com.tplink.hellotp.features.powerstats.light.SBPowerUsageActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.smarthome.ScheduleActivity;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.HashSet;
import java.util.Set;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractLightCommonDetailFragmentLegacy extends AbstractMvpFragment<com.tplink.hellotp.features.device.detail.light.common.f, com.tplink.hellotp.features.device.detail.light.common.e<com.tplink.hellotp.features.device.detail.light.common.f>> implements rb.f, com.tplink.hellotp.features.device.detail.light.common.f, BrightnessBarComponentView.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected DetailHeaderView f13900k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f13901o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f13902p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private View f13903q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AlertStyleDialogFragment f13904r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f13905s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected BrightnessBarComponentView f13906v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected DevicePowerButtonView f13907w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected n f13908x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected DeviceContext f13909y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected cd.b f13910z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set<String> f13899i = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy.1
        {
            add("KL110(JP)");
            add("KL130(JP)");
        }
    };
    private View.OnClickListener A = new a();
    private View.OnClickListener B = new b();
    private View.OnClickListener H = new c();
    private View.OnClickListener I = new d();
    private View.OnClickListener L = new e();
    private View.OnClickListener M = new f();
    private Runnable P = new h();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractLightCommonDetailFragmentLegacy.this.getActivity().onBackPressed();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zA = AbstractLightCommonDetailFragmentLegacy.this.f13907w.a();
            AbstractLightCommonDetailFragmentLegacy.this.f13907w.c(true);
            AbstractLightCommonDetailFragmentLegacy.this.getPresenter().p(AbstractLightCommonDetailFragmentLegacy.this.f13909y, zA);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PresetSelectionActivity.ph(AbstractLightCommonDetailFragmentLegacy.this.getActivity(), AbstractLightCommonDetailFragmentLegacy.this.f13909y);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScheduleActivity.Rh(AbstractLightCommonDetailFragmentLegacy.this.getActivity(), AbstractLightCommonDetailFragmentLegacy.this.f13909y);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractLightCommonDetailFragmentLegacy.this.getActivity().startActivity(SBPowerUsageActivity.ph(AbstractLightCommonDetailFragmentLegacy.this.getActivity(), AbstractLightCommonDetailFragmentLegacy.this.f13909y.getDeviceId()));
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractLightCommonDetailFragmentLegacy.this.getActivity().startActivity(SBDeviceSettingActivity.qh(AbstractLightCommonDetailFragmentLegacy.this.getActivity(), AbstractLightCommonDetailFragmentLegacy.this.f13909y.getDeviceId()));
        }
    }

    class g implements DialogInterface.OnClickListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractLightCommonDetailFragmentLegacy.this.re();
            AbstractLightCommonDetailFragmentLegacy.this.ce();
        }
    }

    private void Ed() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.P);
        }
    }

    private void Ld() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f13909y = i.u().c().z(string);
            }
        }
        if (this.f13909y == null) {
            this.f13909y = new DeviceContextImpl();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce() {
        if (getPresenter() != null) {
            getPresenter().H2(this.f13909y);
        }
    }

    private void le() {
        if (this.f13899i.contains(this.f13909y.getDeviceModel())) {
            this.f13907w.setImageDrawable(getResources().getDrawable(u7.h.icon_power_button_jp));
        } else {
            this.f13907w.setImageDrawable(getResources().getDrawable(u7.h.icon_power_button));
        }
    }

    private void me(DeviceContext deviceContext) {
        LightState lightStateDe = de(deviceContext);
        if (lightStateDe != null) {
            this.f13907w.setPowerState(Integer.valueOf(Utils.J(lightStateDe.getRelayState(), 0)).intValue() > 0);
        }
    }

    private void pe() {
        if (this.f13904r == null) {
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getActivity());
            String string = getResources().getString(p.alert_device_unreachable_title);
            String string2 = getResources().getString(p.alert_device_unreachable_message);
            builderTc.setPositiveButton(p.button_ok_uppercase, new g());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            this.f13904r = alertStyleDialogFragmentGd;
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (!this.f21519c || this.f13904r.isVisible() || this.f13904r.isAdded()) {
            return;
        }
        this.f13904r.sd(getActivity(), AbstractSmartBulbDetailFragment.class.getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.P);
            view.postDelayed(this.P, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.light.common.e<com.tplink.hellotp.features.device.detail.light.common.f> td() {
        return new com.tplink.hellotp.features.device.detail.light.common.h(zd0.a.s(getContext()), this.f21517a.c(), new com.tplink.hellotp.features.device.e(), (com.tplink.hellotp.domain.device.light.b) this.f21517a.h().get(com.tplink.hellotp.domain.device.light.b.class), (com.tplink.hellotp.domain.device.light.a) this.f21517a.h().get(com.tplink.hellotp.domain.device.light.a.class), (com.tplink.hellotp.domain.device.common.c) this.f21517a.h().get(com.tplink.hellotp.domain.device.common.c.class));
    }

    public void I(LightState lightState, boolean z11) {
        if (this.f13907w.b()) {
            return;
        }
        this.f13906v.A(lightState, z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.f
    public void K1(boolean z11, boolean z12, boolean z13) {
        Z2(z11, z12, z13, false);
    }

    protected abstract int Od();

    protected boolean Sd(LightState lightState) {
        return (lightState == null || lightState.getMode() == null || lightState.getMode() != LightMode.CIRCADIAN) ? false : true;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentView.b
    public void U0() {
        LightState lightStateDe = de(this.f13909y);
        LightState lightState = new LightState();
        lightState.setMode(LightMode.NORMAL);
        lightState.setRelayState(1);
        lightState.setBrightness(Integer.valueOf(this.f13906v.getBrightnessValue()));
        if (lightStateDe != null) {
            lightState.setHue(lightStateDe.getHue());
            lightState.setSaturation(lightStateDe.getSaturation());
            lightState.setColorTemperature(lightStateDe.getColorTemperature());
        }
        if (td0.b.e0(this.f13909y)) {
            je(this.f13906v.getBrightnessValue(), true);
        } else {
            this.f13910z.d(this.f13909y, lightState);
        }
        re();
    }

    protected boolean Wd(LightState lightState) {
        return lightState != null && (Utils.J(lightState.getSaturation(), -1) > 0 || Utils.J(lightState.getHue(), -1) > 0);
    }

    public void X() {
        this.f13900k.a(this.f13909y);
        this.f13906v.y(this.f13909y);
        me(this.f13909y);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.f
    public void Z2(boolean z11, boolean z12, boolean z13, boolean z14) {
        if (z13) {
            this.f13907w.setPowerState(z11);
        } else {
            this.f13907w.setPowerState(false);
        }
        this.f13907w.c(z12);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentView.b
    public void a0() {
        Ed();
    }

    @Nullable
    protected LightState de(DeviceContext deviceContext) {
        return ae.f.s(deviceContext);
    }

    protected void fe(int i11) {
        je(i11, false);
    }

    protected void je(int i11, boolean z11) {
        if (this.f13907w.a()) {
            if (!this.f13908x.c() || z11) {
                this.f13906v.B(this.f13909y, i11);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.f
    public void l(IOTResponse iOTResponse) {
        pe();
    }

    protected void ne(int i11) {
        ImageView imageView = this.f13905s;
        if (imageView != null) {
            imageView.setImageResource(i11);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f13910z = (cd.b) this.f21517a.h().get(cd.b.class);
        this.f13908x = new n(1.0d, 30.0d);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(Od(), viewGroup, false);
        Ld();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Ed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Ed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        X();
        re();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        DetailHeaderView detailHeaderView = (DetailHeaderView) view.findViewById(u7.i.detail_header_View);
        this.f13900k = detailHeaderView;
        detailHeaderView.setDeviceSettingButtonClickListener(this.M);
        this.f13900k.setToolbarNavigationClickListener(this.A);
        this.f13900k.setPowerButtonClickListener(this.B);
        this.f13907w = this.f13900k.getPowerButtonView();
        le();
        BrightnessBarComponentView brightnessBarComponentView = (BrightnessBarComponentView) view.findViewById(u7.i.brightnessBarComponentView);
        this.f13906v = brightnessBarComponentView;
        brightnessBarComponentView.setBrightnessChangeListener(this);
        View viewFindViewById = view.findViewById(u7.i.footerSectionView);
        View viewFindViewById2 = viewFindViewById.findViewById(u7.i.device_presets);
        this.f13901o = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.H);
        this.f13905s = (ImageView) this.f13901o.findViewById(u7.i.device_presets_icon);
        View viewFindViewById3 = viewFindViewById.findViewById(u7.i.device_schedule);
        this.f13902p = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.I);
        View viewFindViewById4 = viewFindViewById.findViewById(u7.i.device_usage);
        this.f13903q = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(this.L);
        }
    }

    public void p(int i11, boolean z11) {
        fe(i11);
    }

    @Override // rb.d
    public void E1(DeviceContext deviceContext) {
    }
}
