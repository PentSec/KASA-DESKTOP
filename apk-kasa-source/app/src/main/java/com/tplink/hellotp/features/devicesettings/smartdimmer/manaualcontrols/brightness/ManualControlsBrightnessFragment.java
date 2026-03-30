package com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.brightness;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.b;
import com.tplink.hellotp.ui.NumberSeekBarPlus;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import java.util.ArrayList;
import pn.d;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ManualControlsBrightnessFragment extends AbstractMvpFragment<b, com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.a> implements b, d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f17363r = "ManualControlsBrightnessFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f17364i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f17365k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f17366o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f17367p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private NumberSeekBarPlus f17368q;

    class a implements i {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            if (ManualControlsBrightnessFragment.this.f17364i.isChecked()) {
                ManualControlsBrightnessFragment.this.f17367p.setVisibility(0);
            } else {
                ManualControlsBrightnessFragment.this.f17367p.setVisibility(8);
            }
        }
    }

    private DeviceContext Gd() {
        if (getArguments() == null || !getArguments().containsKey("EXTRA_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("EXTRA_DEVICE_ID"));
    }

    public static ManualControlsBrightnessFragment Ld(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_DEVICE_ID", deviceContext.getDeviceId());
        ManualControlsBrightnessFragment manualControlsBrightnessFragment = new ManualControlsBrightnessFragment();
        manualControlsBrightnessFragment.setArguments(bundle);
        return manualControlsBrightnessFragment;
    }

    private void Od(View view) {
        ArrayList arrayList = new ArrayList();
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(u7.i.brightness);
        this.f17364i = listItemViewWithCheckBox;
        listItemViewWithCheckBox.setItemTitle(getString(p.group_details_tab_brightness));
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(u7.i.last_on_state);
        this.f17365k = listItemViewWithCheckBox2;
        listItemViewWithCheckBox2.setItemTitle(getString(p.dimmer_setting_last_on_state));
        arrayList.add(this.f17364i);
        arrayList.add(this.f17365k);
        this.f17367p = view.findViewById(u7.i.layout_seek_bar);
        NumberSeekBarPlus numberSeekBarPlus = (NumberSeekBarPlus) view.findViewById(u7.i.number_seek_bar_plus);
        this.f17368q = numberSeekBarPlus;
        numberSeekBarPlus.setActivated(true);
        this.f17368q.d(true);
        this.f17368q.setMaxValue(100);
        this.f17368q.setMinValue(1);
        this.f17368q.setNumber(100);
        this.f17368q.setDisplayMode(0);
        this.f17368q.setMyPadding(0, 14, 0, 0);
        c cVar = new c((View[]) arrayList.toArray(new View[0]));
        this.f17366o = cVar;
        cVar.e(new a());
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
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.a i1() {
        return new com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.c(zd0.a.s(getContext()), Gd());
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.b
    public void Vd(ManualAction manualAction) {
        f1(false);
        if (manualAction.getOnBrightnessResumeType() == null) {
            return;
        }
        this.f17366o.b();
        if (manualAction.getOnBrightnessResumeType().intValue() == 0) {
            this.f17365k.setChecked(true);
            this.f17367p.setVisibility(8);
        } else {
            this.f17364i.setChecked(true);
            this.f17368q.setNumber((manualAction.getOnBrightnessResumeValue() == null || manualAction.getOnBrightnessResumeValue().intValue() <= 0) ? 100 : manualAction.getOnBrightnessResumeValue().intValue());
            this.f17367p.setVisibility(0);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.b
    public void a(String str) {
        if (!this.f21519c || getView() == null) {
            return;
        }
        f1(false);
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (getPresenter() != null) {
            ManualAction manualAction = new ManualAction();
            if (this.f17365k.isChecked()) {
                manualAction.setOnBrightnessResumeType(0);
            } else {
                manualAction.setOnBrightnessResumeType(1);
                manualAction.setOnBrightnessResumeValue(Integer.valueOf(this.f17368q.getNumber()));
            }
            getPresenter().q6(manualAction);
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_manual_controls_brightness, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getPresenter() != null) {
            f1(true);
            getPresenter().w();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(u7.i.last_on_state_des)).setText(getString(p.dimmer_setting_last_on_state_description, getString(p.smart_dimmer)));
        Od(view);
    }
}
