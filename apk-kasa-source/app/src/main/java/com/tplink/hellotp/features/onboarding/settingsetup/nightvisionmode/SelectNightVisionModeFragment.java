package com.tplink.hellotp.features.onboarding.settingsetup.nightvisionmode;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.SelectModeView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.NightVisionMode;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SelectNightVisionModeFragment extends AbstractMvpFragment<Object, com.tplink.hellotp.features.onboarding.settingsetup.nightvisionmode.a> {
    public static final String A = "SelectNightVisionModeFragment";
    private static final String B = SelectNightVisionModeFragment.class.getSimpleName() + ".EXTRA_KEY_DEVICE_CONTEXT";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f19451i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private xk.a f19452k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f19453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SelectModeView f19454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SelectModeView f19455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SelectModeView f19456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private NightVisionMode f19457s = NightVisionMode.LAMP;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f19458v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f19459w = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f19460x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f19461y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f19462z = new e();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SelectNightVisionModeFragment.this.getPresenter() != null) {
                SelectNightVisionModeFragment.this.getPresenter().r(SelectNightVisionModeFragment.this.f19457s);
            }
            if (SelectNightVisionModeFragment.this.f19453o != null) {
                SelectNightVisionModeFragment.this.f19453o.a(null);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SelectNightVisionModeFragment.this.getActivity() == null) {
                return;
            }
            SelectNightVisionModeFragment.this.getActivity().onBackPressed();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SelectNightVisionModeFragment.this.f19457s = NightVisionMode.IR_LED;
            SelectNightVisionModeFragment.this.f19454p.w(true);
            SelectNightVisionModeFragment.this.f19455q.w(false);
            SelectNightVisionModeFragment.this.f19456r.w(false);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SelectNightVisionModeFragment.this.fe();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SelectNightVisionModeFragment.this.f19457s = NightVisionMode.MOTION_LAMP;
            SelectNightVisionModeFragment.this.f19454p.w(false);
            SelectNightVisionModeFragment.this.f19455q.w(false);
            SelectNightVisionModeFragment.this.f19456r.w(true);
        }
    }

    private DeviceContext ce() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return null;
        }
        String str = B;
        if (arguments.containsKey(str)) {
            return (DeviceContextImpl) arguments.getSerializable(str);
        }
        return null;
    }

    public static SelectNightVisionModeFragment de(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(B, (DeviceContextImpl) deviceContext);
        SelectNightVisionModeFragment selectNightVisionModeFragment = new SelectNightVisionModeFragment();
        selectNightVisionModeFragment.setArguments(bundle);
        return selectNightVisionModeFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fe() {
        this.f19457s = NightVisionMode.LAMP;
        this.f19454p.w(false);
        this.f19455q.w(true);
        this.f19456r.w(false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Wd, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.onboarding.settingsetup.nightvisionmode.a i1() {
        return new com.tplink.hellotp.features.onboarding.settingsetup.nightvisionmode.b(this.f19451i, td0.c.o(zd0.a.r()));
    }

    public void je(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f19453o = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_with_one_button_template, viewGroup, false);
        this.f19451i = ce();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19452k = new xk.a(view);
        this.f19452k.d(new b.C0802b().f0(getString(p.onboarding_select_night_vision_title)).c0(getString(p.onboarding_select_night_vision_subTitle)).I(j.select_night_vision_mode_view).V(getString(p.button_next)).T(this.f19458v).R(this.f19459w).S(h.ic_arrow_back).E());
        SelectModeView selectModeView = (SelectModeView) view.findViewById(i.infrared_mode);
        this.f19454p = selectModeView;
        selectModeView.setOnClickListener(this.f19460x);
        SelectModeView selectModeView2 = (SelectModeView) view.findViewById(i.full_color_mode);
        this.f19455q = selectModeView2;
        selectModeView2.setOnClickListener(this.f19461y);
        SelectModeView selectModeView3 = (SelectModeView) view.findViewById(i.smart_mode);
        this.f19456r = selectModeView3;
        selectModeView3.setOnClickListener(this.f19462z);
        fe();
    }
}
