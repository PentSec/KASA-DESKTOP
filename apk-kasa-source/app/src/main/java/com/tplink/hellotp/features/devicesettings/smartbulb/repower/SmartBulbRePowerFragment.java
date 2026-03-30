package com.tplink.hellotp.features.devicesettings.smartbulb.repower;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.RePowerState;
import pn.d;
import rg.b;
import rg.c;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbRePowerFragment extends AbstractMvpFragment<b, rg.a> implements b, d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f17092o = "SmartBulbRePowerFragment";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f17093p = SmartBulbRePowerFragment.class.getSimpleName() + "_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RadioGroup f17094i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RePowerState f17095k = RePowerState.ALWAYS_ON;

    class a implements RadioGroup.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            SmartBulbRePowerFragment smartBulbRePowerFragment = SmartBulbRePowerFragment.this;
            smartBulbRePowerFragment.f17095k = smartBulbRePowerFragment.Ld(i11);
        }
    }

    private int Ed(RePowerState rePowerState) {
        return rePowerState == RePowerState.LAST_STATES ? i.rb_re_power_state_last_state : i.rb_re_power_state_always_on;
    }

    @Nullable
    private DeviceContext Gd() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f17093p;
            if (arguments.containsKey(str)) {
                return this.f21517a.c().z(getArguments().getString(str));
            }
        }
        return null;
    }

    public static SmartBulbRePowerFragment Od(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString(f17093p, deviceContext.getDeviceId());
        SmartBulbRePowerFragment smartBulbRePowerFragment = new SmartBulbRePowerFragment();
        smartBulbRePowerFragment.setArguments(bundle);
        return smartBulbRePowerFragment;
    }

    private void Sd(View view) {
        RadioGroup radioGroup = (RadioGroup) view.findViewById(i.rg_re_power_state);
        this.f17094i = radioGroup;
        radioGroup.setOnCheckedChangeListener(new a());
    }

    private void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), ln.b.f82009a, true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public rg.a i1() {
        return new c(td0.c.o(zd0.a.r()));
    }

    public RePowerState Ld(int i11) {
        return i11 == i.rb_re_power_state_last_state ? RePowerState.LAST_STATES : RePowerState.ALWAYS_ON;
    }

    @Override // rg.b
    public void Nb(@NonNull RePowerState rePowerState) {
        f1(false);
        this.f17095k = rePowerState;
        this.f17094i.check(Ed(rePowerState));
    }

    @Override // rg.b
    public void i() {
        if (!this.f21519c || getView() == null) {
            return;
        }
        Snackbar.make(getView(), p.text_something_went_wrong, -1).show();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        this.f17095k = Ld(this.f17094i.getCheckedRadioButtonId());
        getPresenter().X2(Gd(), this.f17095k);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_smart_bulb_re_power_setting, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        f1(true);
        getPresenter().g0(Gd());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Sd(view);
    }
}
