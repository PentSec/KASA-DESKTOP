package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.snackbar.Snackbar;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import gh.a;
import gh.b;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchOnFragment extends AbstractSwitchOnOffFragment {
    private View A;
    private DeviceContext B;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f13717i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f13718k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f13719o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f13720p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f13721q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f13722r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f13723s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f13724v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f13725w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f13726x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f13727y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f13728z;

    private String Sd(ManualAction manualAction) {
        if (manualAction == null || manualAction.getOnSleepType() == null) {
            return "";
        }
        int iIntValue = manualAction.getOnSleepType().intValue();
        if (iIntValue == 0) {
            int i11 = p.manual_on_sleep_certain_time_msg;
            Object[] objArr = new Object[1];
            objArr[0] = oc.a.A(getContext(), manualAction.getOnSleepSeconds() != null ? manualAction.getOnSleepSeconds().intValue() : 0);
            return getString(i11, objArr);
        }
        if (iIntValue != 1) {
            return iIntValue != 2 ? "" : getString(p.manual_on_sleep_until_next_manual_off);
        }
        int i12 = p.manual_on_sleep_until_next_time_msg;
        Object[] objArr2 = new Object[1];
        objArr2[0] = oc.a.y(getContext(), manualAction.getOnSleepCertainTime() != null ? manualAction.getOnSleepCertainTime().intValue() : 0);
        return getString(i12, objArr2);
    }

    private void Wd(View view) {
        TextView textView = (TextView) view.findViewById(i.text_title);
        int i11 = p.switch_on;
        textView.setText(getString(i11));
        View viewFindViewById = view.findViewById(i.view_row_switch_on_mode);
        if (viewFindViewById != null) {
            a aVar = new a(viewFindViewById);
            this.f13717i = aVar;
            aVar.a(new b.C0502b().o(getString(i11)).p(new View.OnClickListener() { // from class: rc.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87923a.ce(view2);
                }
            }).n());
            this.f13717i.A(true);
        }
        View viewFindViewById2 = view.findViewById(i.motion_detected_row_view);
        this.f13724v = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: rc.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f87924a.de(view2);
            }
        });
        View viewFindViewById3 = view.findViewById(i.when_dark_row_view);
        this.f13725w = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: rc.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f87925a.fe(view2);
            }
        });
        this.f13726x = (ImageView) view.findViewById(i.when_dark_check_view);
        View viewFindViewById4 = view.findViewById(i.view_row_switch_on_fade_on_time);
        if (viewFindViewById4 != null) {
            if (!oc.a.D(this.B)) {
                viewFindViewById4.setVisibility(8);
            }
            a aVar2 = new a(viewFindViewById4);
            this.f13718k = aVar2;
            aVar2.a(new b.C0502b().o(getString(p.fade_on)).p(new View.OnClickListener() { // from class: rc.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87926a.je(view2);
                }
            }).n());
            this.f13718k.A(true);
        }
        View viewFindViewById5 = view.findViewById(i.view_row_switch_on_brightness_value);
        if (viewFindViewById5 != null) {
            if (!oc.a.D(this.B)) {
                viewFindViewById5.setVisibility(8);
            }
            a aVar3 = new a(viewFindViewById5);
            this.f13719o = aVar3;
            aVar3.a(new b.C0502b().o(getString(p.group_details_tab_brightness)).p(new View.OnClickListener() { // from class: rc.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87927a.le(view2);
                }
            }).n());
            this.f13719o.A(true);
        }
        View viewFindViewById6 = view.findViewById(i.view_row_switch_on_when_manual_fade_on_time);
        if (viewFindViewById6 != null) {
            if (!oc.a.D(this.B)) {
                viewFindViewById6.setVisibility(8);
            }
            a aVar4 = new a(viewFindViewById6);
            this.f13720p = aVar4;
            aVar4.a(new b.C0502b().o(getString(p.fade_on)).p(new View.OnClickListener() { // from class: rc.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87928a.me(view2);
                }
            }).n());
            this.f13720p.A(true);
        }
        View viewFindViewById7 = view.findViewById(i.view_row_switch_on_when_manual_brightness_value);
        if (viewFindViewById7 != null) {
            if (!oc.a.D(this.B)) {
                viewFindViewById7.setVisibility(8);
            }
            a aVar5 = new a(viewFindViewById7);
            this.f13721q = aVar5;
            aVar5.a(new b.C0502b().o(getString(p.group_details_tab_brightness)).p(new View.OnClickListener() { // from class: rc.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87929a.ne(view2);
                }
            }).n());
            this.f13721q.A(true);
        }
        View viewFindViewById8 = view.findViewById(i.view_row_switch_on_when_manual_sleep_time);
        if (viewFindViewById8 != null) {
            a aVar6 = new a(viewFindViewById8);
            this.f13722r = aVar6;
            aVar6.a(new b.C0502b().o(getString(p.sleep)).p(new View.OnClickListener() { // from class: rc.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f87930a.pe(view2);
                }
            }).n());
            this.f13722r.A(true);
        }
        this.A = view.findViewById(i.ll_on_effect);
        View viewFindViewById9 = view.findViewById(i.ll_fade_brightness);
        if (!oc.a.D(this.B)) {
            viewFindViewById9.setVisibility(8);
        }
        this.f13723s = (TextView) view.findViewById(i.tv_switch_on_when_manual_sleep_msg);
        this.f13728z = view.findViewById(i.switch_on_auto_effect_layout);
        this.f13727y = view.findViewById(i.switch_on_auto_trigger_layout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ce(View view) {
        SwitchOnOffActivity.vh(getActivity(), this.f13664f, 21, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void de(View view) {
        Snackbar.make(getView(), getString(p.motion_is_required), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fe(View view) {
        Routine routine = this.f13665g;
        routine.setOnTriggerType(routine.getOnTriggerType() == 1 ? 2 : 1);
        this.f13726x.setImageDrawable(this.f13665g.getOnTriggerType() == 1 ? getResources().getDrawable(h.ic_selected_disable) : getResources().getDrawable(h.ic_selected_enable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void je(View view) {
        SwitchOnOffActivity.sh(getActivity(), this.f13664f, 16, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void le(View view) {
        SwitchOnOffActivity.rh(getActivity(), this.f13664f, 17, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void me(View view) {
        SwitchOnOffActivity.sh(getActivity(), this.f13664f, 16, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ne(View view) {
        SwitchOnOffActivity.rh(getActivity(), this.f13664f, 17, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pe(View view) {
        SwitchOnOffActivity.wh(getActivity(), this.f13664f, 18, 0, this.B.getDeviceId());
    }

    public static SwitchOnFragment re(int i11, String str) {
        Bundle bundle = new Bundle();
        SwitchOnFragment switchOnFragment = new SwitchOnFragment();
        bundle.putInt("EXTRA_ROUTINE_POSITION", i11);
        bundle.putString("SwitchOnFragment.EXTRA_KEY_DEVICE_ID", str);
        switchOnFragment.setArguments(bundle);
        return switchOnFragment;
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected int getLayoutId() {
        return j.fragment_smart_mode_switch_on;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Wd(view);
        ud();
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void td() {
        super.td();
        String string = getArguments().getString("SwitchOnFragment.EXTRA_KEY_DEVICE_ID", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.B = x7.i.u().c().z(string);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    public void ud() {
        this.f13717i.A(false);
        if (this.f13665g.getOnTriggerType() == 0) {
            this.f13728z.setVisibility(8);
            this.f13727y.setVisibility(8);
            this.A.setVisibility(0);
            this.f13717i.x(getString(p.manual));
        } else {
            this.f13728z.setVisibility(0);
            this.f13727y.setVisibility(0);
            if (oc.a.D(this.B)) {
                this.A.setVisibility(0);
            } else {
                this.A.setVisibility(8);
            }
            this.f13717i.x(getString(p.power_save_mode_setting_automatically_abbreviation));
            this.f13726x.setImageDrawable(this.f13665g.getOnTriggerType() == 1 ? getResources().getDrawable(h.ic_selected_disable) : getResources().getDrawable(h.ic_selected_enable));
            this.f13718k.x(oc.a.n(getContext(), this.f13665g.getOnFadeTime()));
            this.f13718k.A(false);
            this.f13719o.x(oc.a.j(getContext(), this.f13665g.getOnBrightness(), this.f13665g.getOnStatus() == 0));
            this.f13719o.A(false);
        }
        ManualAction manualAction = this.f13665g.getManualAction();
        if (manualAction != null) {
            this.f13720p.x(oc.a.n(getContext(), manualAction.getOnFadeInTime() != null ? manualAction.getOnFadeInTime().intValue() : 0));
            this.f13720p.A(false);
            this.f13721q.x(oc.a.j(getContext(), manualAction.getOnBrightnessResumeValue() != null ? manualAction.getOnBrightnessResumeValue().intValue() : 0, manualAction.getOnBrightnessResumeType() != null && manualAction.getOnBrightnessResumeType().intValue() == 0));
            this.f13721q.A(false);
            this.f13722r.x(oc.a.C(getContext(), manualAction));
            this.f13722r.A(false);
            this.f13723s.setText(Sd(manualAction));
        }
    }
}
