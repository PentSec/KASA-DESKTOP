package com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.manualoffbuffer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.a;
import com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.b;
import com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.c;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import gh.b;
import pn.d;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ManualOffBufferFragment extends AbstractMvpFragment<b, a> implements b, am.a, d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f17384o = "ManualOffBufferFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gh.a f17385i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TimeSecPickerView f17386k;

    private DeviceContext Dd() {
        if (getArguments() == null || !getArguments().containsKey("KEY_DEVICE_ID")) {
            return null;
        }
        return this.f21517a.c().z(getArguments().getString("KEY_DEVICE_ID"));
    }

    public static ManualOffBufferFragment Ed(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
        ManualOffBufferFragment manualOffBufferFragment = new ManualOffBufferFragment();
        manualOffBufferFragment.setArguments(bundle);
        return manualOffBufferFragment;
    }

    private String Gd(Integer num) {
        if (num == null) {
            return "";
        }
        return getString(p.dimmer_settings_sec, num.toString() + "");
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
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new c(zd0.a.s(getContext()), Dd());
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.b
    public void Vd(ManualAction manualAction) {
        f1(false);
        this.f17385i.A(false);
        if (manualAction.getOffSleepType() == null || manualAction.getOffSleepType().intValue() != 0) {
            return;
        }
        Integer offSleepSeconds = manualAction.getOffSleepSeconds();
        if (offSleepSeconds == null || offSleepSeconds.intValue() < 5 || offSleepSeconds.intValue() > 60) {
            offSleepSeconds = 10;
        }
        this.f17385i.x(Gd(offSleepSeconds));
        this.f17386k.setSec(offSleepSeconds.intValue());
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.fadeonoff.b
    public void a(String str) {
        f1(false);
        this.f17385i.A(false);
        if (!this.f21519c || getView() == null) {
            return;
        }
        Snackbar.make(getView(), str, 0).show();
    }

    @Override // am.a
    public void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
        this.f17385i.x(getString(p.dimmer_settings_sec, this.f17386k.getSecs() + ""));
    }

    @Override // pn.d
    public boolean onBackPressed() {
        ManualAction manualAction = new ManualAction();
        manualAction.setOffSleepType(0);
        manualAction.setOffSleepSeconds(Integer.valueOf(this.f17386k.getSecs()));
        getPresenter().q6(manualAction);
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_layout_manual_off_buffer, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        f1(true);
        this.f17385i.A(true);
        getPresenter().w();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(i.subtitle)).setText(getString(p.manual_off_buffer_subtitle, oc.a.t(getContext(), Dd())));
        gh.a aVar = new gh.a(view.findViewById(i.view_row_manual_off_buffer));
        this.f17385i = aVar;
        aVar.a(new b.C0502b().o(getString(p.schedule_regular)).n());
        TimeSecPickerView timeSecPickerView = (TimeSecPickerView) view.findViewById(i.time_sec_picker_view);
        this.f17386k = timeSecPickerView;
        timeSecPickerView.a(this);
    }
}
