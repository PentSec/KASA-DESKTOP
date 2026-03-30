package com.tplink.hellotp.features.onboarding.wifisetup.configprogress;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingLoadingUIResourceResolver;
import com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.b;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import u7.j;
import u7.p;
import vm.f;
import x7.i;
import yk.c;
import yk.d;
import yk.e;
import zk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ConfigDeviceProgressFragment extends AbstractMvpFragment<b, zk.a> implements b, d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f19814y = "ConfigDeviceProgressFragment";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static String f19815z = ConfigDeviceProgressFragment.class.getSimpleName() + ".EXTRA_ACCESS_POINT";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AccessPoint f19816i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f19817k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f19818o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private e f19819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AppSVGImageView f19820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AppSVGImageView f19821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AddDeviceViewType f19822s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private KasaLottieAnimationView f19823v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private OnboardingLoadingUIResourceResolver f19824w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c f19825x;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    private void Dd() {
        if (getArguments() != null && getArguments().containsKey(f19815z)) {
            this.f19816i = (AccessPoint) getArguments().getSerializable(f19815z);
        }
        c cVar = this.f19818o;
        if (cVar != null) {
            this.f19817k = cVar.getDeviceContext();
        }
    }

    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a Ed() {
        zd0.a aVarT = zd0.a.t(this.f21517a);
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(i.e());
        f fVarA = this.f21517a.i().a();
        vm.a aVar = new vm.a(this.f21517a.i().b());
        return new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a(new b.C0329b().o(aVarT).z(timeZoneInfo).t(fVarA).q(aVar).y(this.f21517a.p()).u(this.f21517a.i().b()).s((com.tplink.hellotp.data.kasacare.b) this.f21517a.h().get(com.tplink.hellotp.data.kasacare.b.class)).v((com.tplink.hellotp.domain.device.psecertification.a) this.f21517a.h().get(com.tplink.hellotp.domain.device.psecertification.a.class)).r((com.tplink.hellotp.data.kasacare.d) this.f21517a.h().get(com.tplink.hellotp.data.kasacare.d.class)).n());
    }

    public static ConfigDeviceProgressFragment Gd(Bundle bundle) {
        ConfigDeviceProgressFragment configDeviceProgressFragment = new ConfigDeviceProgressFragment();
        configDeviceProgressFragment.setArguments(bundle);
        return configDeviceProgressFragment;
    }

    private zk.a Ld() {
        UserContext userContextO = td0.c.o(zd0.a.t(this.f21517a));
        return new zk.d(this.f21517a, zd0.a.s(getContext()), Ed(), this.f19817k, userContextO);
    }

    private void Od() {
        this.f19823v.setAnimation(this.f19824w.a());
        this.f19823v.o(true);
        this.f19823v.q();
    }

    private void Sd(AddDeviceViewType addDeviceViewType) {
        String strB = this.f19824w.b(addDeviceViewType);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        this.f19820q.setImageAsset(strB);
    }

    private void Wd(AddDeviceViewType addDeviceViewType) {
        String strD = this.f19824w.d(addDeviceViewType, this.f19817k);
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        this.f19821r.setImageAsset(strD);
    }

    private void ce() {
        AnalyticsUtil.k(this.f19817k, this.f19822s, "device_discovery_failed");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public zk.a i1() {
        return Ld();
    }

    @Override // zk.b
    public void Q() {
        com.tplink.hellotp.features.onboarding.wifisetup.networklist.d dVar = new com.tplink.hellotp.features.onboarding.wifisetup.networklist.d(getContext());
        AccessPoint accessPoint = this.f19816i;
        if (accessPoint != null && !TextUtils.isEmpty(accessPoint.getSsid())) {
            dVar.i(this.f19816i.getSsid(), this.f19816i.getPassword());
        }
        e eVar = this.f19819p;
        if (eVar != null) {
            eVar.m8();
        }
    }

    @Override // zk.b
    public void R4() {
        e eVar = this.f19819p;
        if (eVar != null) {
            eVar.U8();
        }
    }

    @Override // yk.d
    public void Xb(c cVar) {
        this.f19818o = cVar;
    }

    @Override // zk.b
    public void e8() {
        e eVar = this.f19819p;
        if (eVar != null) {
            eVar.A2();
        }
    }

    @Override // yk.d
    public String f() {
        return f19814y;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof e) {
            this.f19819p = (e) activity;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.layout_connecting_progress, viewGroup, false);
        Dd();
        this.f21518b.setOnTouchListener(new a());
        this.f19825x = new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c(zd0.a.s(i.e()));
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getPresenter().p7();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        getPresenter().a();
        if (!td0.b.F(this.f19817k)) {
            getPresenter().l7(this.f19816i);
        } else {
            this.f19825x.d(this.f19817k);
            getPresenter().l1();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        getPresenter().b();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19824w = (OnboardingLoadingUIResourceResolver) this.f21517a.h().get(OnboardingLoadingUIResourceResolver.class);
        TextView textView = (TextView) view.findViewById(u7.i.text_title);
        TextView textView2 = (TextView) view.findViewById(u7.i.text_subtitle);
        this.f19823v = (KasaLottieAnimationView) view.findViewById(u7.i.view_animation);
        this.f19822s = com.tplink.hellotp.features.onboarding.d.b(getArguments()).e0();
        if (td0.b.F(this.f19817k)) {
            textView.setText(getString(p.adding_your_device, this.f19822s.getDisplayString(getContext())));
        } else {
            textView.setText(getString(p.config_device_progress_title, this.f19822s.getDisplayString(getContext())));
        }
        textView2.setText(p.config_device_progress_message);
        this.f19820q = (AppSVGImageView) view.findViewById(u7.i.image_svg_background);
        Sd(this.f19822s);
        Od();
        this.f19821r = (AppSVGImageView) view.findViewById(u7.i.image_svg_foreground);
        Wd(this.f19822s);
    }

    @Override // zk.b
    public void t3() {
        ce();
        e eVar = this.f19819p;
        if (eVar != null) {
            eVar.P3();
        }
    }
}
