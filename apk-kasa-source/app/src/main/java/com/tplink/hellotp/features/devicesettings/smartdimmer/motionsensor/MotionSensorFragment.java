package com.tplink.hellotp.features.devicesettings.smartdimmer.motionsensor;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.MotionSensitivityHelper;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class MotionSensorFragment extends AbstractMvpFragment<ah.c, ah.b> implements ah.c, pn.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f17395q = "MotionSensorFragment";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f17396r = MotionSensorFragment.class.getSimpleName() + "KEY_DIALOG_TAG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gh.a f17397i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gh.a f17398k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f17399o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f17400p;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (z11) {
                MotionSensorFragment.this.getPresenter().o8(z11);
            } else {
                MotionSensorFragment.this.de();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MotionSensorFragment.this.fe(MotionSensorSensitivityFragment.Ed(MotionSensorFragment.this.Ld()), MotionSensorSensitivityFragment.f17405q);
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            MotionSensorFragment.this.g0(true);
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            MotionSensorFragment.this.getPresenter().o8(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public DeviceContext Ld() {
        if (getArguments() == null || !getArguments().containsKey("KEY_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("KEY_DEVICE_ID"));
    }

    private boolean Od() {
        if (getArguments() == null || !getArguments().containsKey("KEY_FROM_SMART_CONTROL")) {
            return false;
        }
        return getArguments().getBoolean("KEY_FROM_SMART_CONTROL");
    }

    public static MotionSensorFragment Sd(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        MotionSensorFragment motionSensorFragment = new MotionSensorFragment();
        motionSensorFragment.setArguments(bundle);
        return motionSensorFragment;
    }

    public static MotionSensorFragment Wd(DeviceContext deviceContext, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        bundle.putBoolean("KEY_FROM_SMART_CONTROL", z11);
        MotionSensorFragment motionSensorFragment = new MotionSensorFragment();
        motionSensorFragment.setArguments(bundle);
        return motionSensorFragment;
    }

    private String ce(Integer num, List<Integer> list) {
        if (num == null || list == null) {
            return "";
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return getString(p.dimmer_setting_far_range_title);
        }
        if (iIntValue == 1) {
            return getString(p.dimmer_motion_sensor_sens_mid_range);
        }
        if (iIntValue == 2) {
            return getString(p.dimmer_setting_close_range_title);
        }
        if (iIntValue != 3 || list.size() <= num.intValue() || list.get(num.intValue()) == null) {
            return "";
        }
        return MotionSensitivityHelper.b(list.get(num.intValue()).intValue()) + "ft";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de() {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        String str = f17396r;
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) supportFragmentManager.findFragmentByTag(str);
        if (alertStyleDialogFragmentGd == null) {
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.turn_off_motion_sensor_title), getString(p.turn_off_motion_sensor_msg), AlertStyleDialogFragment.Tc(getContext()).setPositiveButton(p.schedule_turn_off, new d()).setNegativeButton(p.button_cancel, new c()).setCancelable(false));
        }
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(getActivity(), str);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void fe(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().replace(i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public ah.b i1() {
        return new ah.d(zd0.a.s(getContext()), Ld(), getContext());
    }

    @Override // ah.c
    public void Je(ah.a aVar) {
        f1(false);
        s7(false);
        if (aVar == null) {
            return;
        }
        if (aVar.c() == null || aVar.c().intValue() != 1) {
            this.f17397i.s(false);
            this.f17400p.setVisibility(8);
        } else {
            this.f17397i.s(true);
            this.f17400p.setVisibility(0);
        }
        this.f17398k.x(ce(aVar.d(), aVar.b()));
    }

    @Override // ah.c
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        s7(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // ah.c
    public void g0(boolean z11) {
        this.f17397i.t(z11, true);
        this.f17400p.setVisibility(z11 ? 0 : 8);
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (!Od() || getActivity() == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("KEY_EXTRA_FRAGMENT_CODE", 16);
        intent.putExtra("KEY_EXTRA_RETURN_STATE", this.f17397i.f());
        getActivity().setResult(-1, intent);
        getActivity().finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_device_setting_motion_sensor, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getPresenter() != null) {
            f1(true);
            s7(true);
            getPresenter().y8();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        gh.a aVar = new gh.a(view.findViewById(i.view_row_motion_sensor_switch));
        this.f17397i = aVar;
        aVar.a(new b.C0502b().o(getString(p.motion_sensor)).u(new a()).n());
        this.f17400p = view.findViewById(i.layout_motion_sensor_sensitivity);
        View viewFindViewById = view.findViewById(i.view_row_motion_sensor_sensitivity);
        this.f17399o = viewFindViewById;
        gh.a aVar2 = new gh.a(viewFindViewById);
        this.f17398k = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.kc_sensitivity_title)).p(new b()).n());
    }

    @Override // ah.c
    public void s7(boolean z11) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        this.f17397i.A(z11);
    }
}
