package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import gh.a;
import gh.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchOffFragment extends AbstractSwitchOnOffFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f13700i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f13701k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f13702o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f13703p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f13704q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f13705r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f13706s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f13707v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private DeviceContext f13708w;

    private String Gd(ManualAction manualAction) {
        if (manualAction == null || manualAction.getOffSleepType() == null) {
            return "";
        }
        int iIntValue = manualAction.getOffSleepType().intValue();
        if (iIntValue == 0) {
            int i11 = p.manual_off_sleep_certain_time_msg;
            Object[] objArr = new Object[1];
            objArr[0] = oc.a.A(getContext(), manualAction.getOffSleepSeconds() != null ? manualAction.getOffSleepSeconds().intValue() : 0);
            return getString(i11, objArr);
        }
        if (iIntValue != 1) {
            return iIntValue != 2 ? "" : getString(p.manual_off_sleep_until_next_manual_on);
        }
        int i12 = p.manual_off_sleep_until_next_time_msg;
        Object[] objArr2 = new Object[1];
        objArr2[0] = oc.a.y(getContext(), manualAction.getOffSleepCertainTime() != null ? manualAction.getOffSleepCertainTime().intValue() : 0);
        return getString(i12, objArr2);
    }

    private void Ld(View view) {
        TextView textView = (TextView) view.findViewById(i.text_title);
        int i11 = p.switch_off;
        textView.setText(getString(i11));
        View viewFindViewById = view.findViewById(i.view_row_switch_off_mode);
        if (viewFindViewById != null) {
            a aVar = new a(viewFindViewById);
            this.f13700i = aVar;
            aVar.a(new b.C0502b().o(getString(i11)).p(new View.OnClickListener() { // from class: rc.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87917a.Od(view2);
                }
            }).n());
            this.f13700i.A(true);
        }
        View viewFindViewById2 = view.findViewById(i.view_row_switch_off_fade_off_time);
        if (viewFindViewById2 != null) {
            if (!oc.a.D(this.f13708w)) {
                viewFindViewById2.setVisibility(8);
            }
            a aVar2 = new a(viewFindViewById2);
            this.f13701k = aVar2;
            aVar2.a(new b.C0502b().o(getString(p.fade_off)).p(new View.OnClickListener() { // from class: rc.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87918a.Sd(view2);
                }
            }).n());
            this.f13701k.A(true);
        }
        View viewFindViewById3 = view.findViewById(i.view_row_switch_off_idle);
        if (viewFindViewById3 != null) {
            a aVar3 = new a(viewFindViewById3);
            this.f13702o = aVar3;
            aVar3.a(new b.C0502b().o(getString(p.idle)).p(new View.OnClickListener() { // from class: rc.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87919a.Wd(view2);
                }
            }).n());
            this.f13702o.A(true);
        }
        View viewFindViewById4 = view.findViewById(i.view_row_switch_off_when_manual_fade_off_time);
        if (viewFindViewById4 != null) {
            if (!oc.a.D(this.f13708w)) {
                viewFindViewById4.setVisibility(8);
            }
            a aVar4 = new a(viewFindViewById4);
            this.f13703p = aVar4;
            aVar4.a(new b.C0502b().o(getString(p.fade_off)).p(new View.OnClickListener() { // from class: rc.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87920a.ce(view2);
                }
            }).n());
            this.f13703p.A(true);
        }
        View viewFindViewById5 = view.findViewById(i.view_row_switch_off_when_manual_sleep_value);
        if (viewFindViewById5 != null) {
            a aVar5 = new a(viewFindViewById5);
            this.f13704q = aVar5;
            aVar5.a(new b.C0502b().o(getString(p.sleep)).p(new View.OnClickListener() { // from class: rc.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87921a.de(view2);
                }
            }).n());
            this.f13704q.A(true);
        }
        this.f13705r = (TextView) view.findViewById(i.tv_switch_off_effect_idle_msg);
        this.f13706s = (TextView) view.findViewById(i.tv_switch_off_when_manual_sleep_msg);
        this.f13707v = view.findViewById(i.switch_off_auto_effect_layout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Od(View view) {
        SwitchOnOffActivity.vh(getActivity(), this.f13664f, 21, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sd(View view) {
        SwitchOnOffActivity.sh(getActivity(), this.f13664f, 16, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wd(View view) {
        SwitchOnOffActivity.wh(getActivity(), this.f13664f, 18, 1, this.f13708w.getDeviceId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ce(View view) {
        SwitchOnOffActivity.sh(getActivity(), this.f13664f, 16, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void de(View view) {
        SwitchOnOffActivity.wh(getActivity(), this.f13664f, 18, 2, this.f13708w.getDeviceId());
    }

    public static SwitchOffFragment fe(int i11, String str) {
        Bundle bundle = new Bundle();
        SwitchOffFragment switchOffFragment = new SwitchOffFragment();
        bundle.putInt("EXTRA_ROUTINE_POSITION", i11);
        bundle.putString("SwitchOffFragment.EXTRA_KEY_DEVICE_ID", str);
        switchOffFragment.setArguments(bundle);
        return switchOffFragment;
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected int getLayoutId() {
        return j.fragment_smart_mode_switch_off;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ld(view);
        ud();
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void td() {
        super.td();
        String string = getArguments().getString("SwitchOffFragment.EXTRA_KEY_DEVICE_ID", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f13708w = x7.i.u().c().z(string);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    public void ud() {
        this.f13700i.A(false);
        if (this.f13665g.getOffTriggerType() == 0) {
            this.f13707v.setVisibility(8);
            this.f13700i.x(getString(p.manual));
        } else {
            this.f13707v.setVisibility(0);
            this.f13700i.x(getString(p.power_save_mode_setting_automatically_abbreviation));
            this.f13701k.x(oc.a.n(getContext(), this.f13665g.getOffFadeTime()));
            this.f13701k.A(false);
            this.f13702o.x(oc.a.F(this.f13665g.getOffWaitTime()));
            this.f13702o.A(false);
            this.f13705r.setText(getString(p.switch_off_effect_msg, oc.a.t(getContext(), this.f13708w), oc.a.A(getContext(), this.f13665g.getOffWaitTime())));
        }
        ManualAction manualAction = this.f13665g.getManualAction();
        if (manualAction != null) {
            this.f13703p.x(oc.a.n(getContext(), manualAction.getOnFadeOutTime() != null ? manualAction.getOnFadeOutTime().intValue() : 0));
            this.f13703p.A(false);
            this.f13704q.x(oc.a.B(getContext(), manualAction));
            this.f13704q.A(false);
            this.f13706s.setText(Gd(manualAction));
        }
    }
}
