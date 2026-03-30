package com.tplink.hellotp.features.devicesettings.smartdimmer.lightsensor;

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
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import u7.i;
import u7.j;
import u7.p;
import yg.e;
import yg.f;

/* JADX INFO: loaded from: classes3.dex */
public class LightSensorFragment extends AbstractMvpFragment<e, yg.d> implements e, pn.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f17334q = "LightSensorFragment";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f17335r = LightSensorFragment.class.getSimpleName() + "KEY_DIALOG_TAG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gh.a f17336i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gh.a f17337k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f17338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f17339p;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (!z11) {
                LightSensorFragment.this.de();
            } else {
                LightSensorFragment.this.s7(true);
                LightSensorFragment.this.getPresenter().N6(z11);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LightSensorFragment.this.fe(LightSensorAmbianceFragment.Ke(LightSensorFragment.this.Ld()), LightSensorAmbianceFragment.Z);
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            LightSensorFragment.this.g0(true);
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            LightSensorFragment.this.s7(true);
            LightSensorFragment.this.getPresenter().N6(false);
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

    public static LightSensorFragment Sd(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        LightSensorFragment lightSensorFragment = new LightSensorFragment();
        lightSensorFragment.setArguments(bundle);
        return lightSensorFragment;
    }

    public static LightSensorFragment Wd(DeviceContext deviceContext, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        bundle.putBoolean("KEY_FROM_SMART_CONTROL", z11);
        LightSensorFragment lightSensorFragment = new LightSensorFragment();
        lightSensorFragment.setArguments(bundle);
        return lightSensorFragment;
    }

    private String ce(LightSensorParameters lightSensorParameters) {
        int iIntValue = lightSensorParameters.getDarkIndex().intValue();
        if (iIntValue == 0) {
            return getString(p.dimmer_light_sensor_preset_cloudy);
        }
        if (iIntValue == 1) {
            return getString(p.dimmer_light_sensor_preset_overcast);
        }
        if (iIntValue == 2) {
            return getString(p.dimmer_light_sensor_preset_dusk_dawn);
        }
        if (iIntValue == 3) {
            return getString(p.dimmer_light_sensor_preset_twilight);
        }
        if (iIntValue == 4) {
            return getString(p.dimmer_light_sensor_preset_total_darkness);
        }
        if (lightSensorParameters.getLevelArray().size() <= lightSensorParameters.getDarkIndex().intValue() || lightSensorParameters.getLevelArray().get(lightSensorParameters.getDarkIndex().intValue()) == null) {
            return "";
        }
        return lightSensorParameters.getLevelArray().get(lightSensorParameters.getDarkIndex().intValue()).getValue() + "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de() {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        String str = f17335r;
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) supportFragmentManager.findFragmentByTag(str);
        if (alertStyleDialogFragmentGd == null) {
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(p.turn_off_light_sensor_title), getString(p.turn_off_light_sensor_msg), AlertStyleDialogFragment.Tc(getContext()).setPositiveButton(p.schedule_turn_off, new d()).setNegativeButton(p.button_cancel, new c()));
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
    public yg.d i1() {
        return new f(zd0.a.s(getContext()), Ld(), getContext());
    }

    @Override // yg.e
    public void Yg(LightSensorParameters lightSensorParameters) {
        f1(false);
        s7(false);
        if (lightSensorParameters == null) {
            return;
        }
        if (lightSensorParameters.getEnable() != null) {
            g0(lightSensorParameters.getEnable().intValue() == 1);
        }
        if (lightSensorParameters.getDarkIndex() == null || lightSensorParameters.getLevelArray() == null) {
            return;
        }
        this.f17337k.x(ce(lightSensorParameters));
    }

    @Override // yg.e
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        s7(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // yg.e
    public void g0(boolean z11) {
        s7(false);
        this.f17336i.t(z11, true);
        this.f17339p.setVisibility(z11 ? 0 : 8);
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (!Od() || getActivity() == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("KEY_EXTRA_FRAGMENT_CODE", 17);
        intent.putExtra("KEY_EXTRA_RETURN_STATE", this.f17336i.f());
        getActivity().setResult(-1, intent);
        getActivity().finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_dimmer_setting_light_sensor, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getPresenter() != null) {
            f1(true);
            s7(true);
            getPresenter().I();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        gh.a aVar = new gh.a(view.findViewById(i.view_row_light_sensor_switch));
        this.f17336i = aVar;
        aVar.a(new b.C0502b().o(getString(p.device_setting_ambient_light_sensor)).u(new a()).n());
        this.f17339p = view.findViewById(i.layout_light_sensor_ambiance);
        View viewFindViewById = view.findViewById(i.view_row_light_sensor_ambiance);
        this.f17338o = viewFindViewById;
        gh.a aVar2 = new gh.a(viewFindViewById);
        this.f17337k = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.dimmer_light_sensor_ambiance)).p(new b()).n());
    }

    public void s7(boolean z11) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        this.f17336i.A(z11);
    }
}
