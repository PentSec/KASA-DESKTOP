package com.tplink.hellotp.features.devicesettings.smartdimmer.holdon;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.HourMinPickerView;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import pn.d;
import u7.f;
import u7.i;
import u7.j;
import u7.p;
import xg.b;
import xg.c;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchHoldOnFragment extends AbstractMvpFragment<b, xg.a> implements b, View.OnClickListener, RadioGroup.OnCheckedChangeListener, d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f17310r = "SwitchHoldOnFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gh.a f17311i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RadioGroup f17312k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HourMinPickerView f17313o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f17314p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f17315q;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            SwitchHoldOnFragment.this.f17314p.setVisibility(z11 ? 0 : 8);
        }
    }

    private DeviceContext Ed() {
        if (getArguments() == null || !getArguments().containsKey("KEY_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("KEY_DEVICE_ID"));
    }

    private void Gd() {
        this.f17313o.setVisibility(8);
        this.f17313o.setMinStep(5);
        this.f17313o.l(0, 11);
        this.f17313o.k(0, 6);
        this.f17313o.setDefaultMinutes(5);
        this.f17313o.setMinimumMinutes(5);
        this.f17313o.setMaximumMinutes(360);
        this.f17313o.h(5);
        this.f17313o.d(true);
    }

    public static SwitchHoldOnFragment Ld(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        SwitchHoldOnFragment switchHoldOnFragment = new SwitchHoldOnFragment();
        switchHoldOnFragment.setArguments(bundle);
        return switchHoldOnFragment;
    }

    private void Od() {
        f1(true);
        getPresenter().M2(Integer.valueOf(this.f17311i.f() ? 1 : 0), Integer.valueOf(this.f17312k.getCheckedRadioButtonId() == i.rb_always ? 0 : this.f17313o.getTimeInMinutes()));
    }

    private void Sd(View view) {
        KasaLottieAnimationView kasaLottieAnimationView = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        kasaLottieAnimationView.setAnimation("lottie/featuretutorial/common/motion_switch_hold_on.json");
        kasaLottieAnimationView.q();
    }

    private void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.b((AppCompatActivity) getActivity(), ln.b.f82009a);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public xg.a i1() {
        return new c(zd0.a.s(getContext()), Ed());
    }

    @Override // xg.b
    public void Pa(Integer num, Integer num2) {
        Wd(false);
        if (num != null) {
            this.f17311i.s(num.equals(1));
            this.f17314p.setVisibility(num.equals(1) ? 0 : 8);
        }
        if (num2 != null) {
            if (num2.intValue() <= 0) {
                this.f17312k.check(i.rb_always);
            } else {
                this.f17312k.check(i.rb_custom);
                this.f17313o.h(num2.intValue());
            }
        }
    }

    public void Wd(boolean z11) {
        f1(z11);
        s7(z11);
    }

    @Override // xg.b
    public void i() {
        Wd(false);
        String string = getString(p.common_operation_failed);
        if (!this.f21519c || getView() == null) {
            return;
        }
        Snackbar.make(getView(), string, 0).show();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        if (radioGroup == this.f17312k) {
            this.f17313o.setVisibility(i11 == i.rb_always ? 8 : 0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.text_nav_action) {
            Od();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_layout_dimmer_hold_on, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Wd(true);
        getPresenter().q1();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f17315q = (TextView) view.findViewById(i.text_nav_action);
        this.f17314p = view.findViewById(i.ll_hold_time_config);
        this.f17313o = (HourMinPickerView) view.findViewById(i.time_picker_view);
        View viewFindViewById = view.findViewById(i.view_row_hold_on_switch);
        this.f17312k = (RadioGroup) view.findViewById(i.rg_hold_on_time);
        this.f17315q.setTextColor(getResources().getColor(f.common_iot_main_blue));
        this.f17315q.setOnClickListener(this);
        Gd();
        Sd(view);
        gh.a aVar = new gh.a(viewFindViewById);
        this.f17311i = aVar;
        aVar.a(new b.C0502b().o(getString(p.ks220m_title_hold_on)).u(new a()).n());
        this.f17312k.setOnCheckedChangeListener(this);
        this.f17312k.check(i.rb_always);
    }

    public void s7(boolean z11) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        this.f17311i.A(z11);
    }

    @Override // xg.b
    public void wa() {
        Wd(false);
        f0.P(getActivity(), null);
    }
}
