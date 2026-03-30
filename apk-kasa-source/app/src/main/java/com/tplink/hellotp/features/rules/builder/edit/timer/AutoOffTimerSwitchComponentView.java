package com.tplink.hellotp.features.rules.builder.edit.timer;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.RulePickerActivity;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.features.rules.d;
import com.tplink.hellotp.ui.SettingRowView;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.router.iotrouter.xml.DeviceControl;
import com.tplinkra.router.iotrouter.xml.Rule;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AutoOffTimerSwitchComponentView extends AbstractMvpLinearLayout<xl.b, xl.a> implements xl.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rule f20297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SwitchWithProgressView f20298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SettingRowView f20299g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f20300i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f20301k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f20302o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f20303p;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (AutoOffTimerSwitchComponentView.this.getPresenter() != null) {
                AutoOffTimerSwitchComponentView.this.w();
                AutoOffTimerSwitchComponentView.this.getPresenter().Y3(AutoOffTimerSwitchComponentView.this.f20297e, z11);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!(AutoOffTimerSwitchComponentView.this.getContext() instanceof Activity) || AutoOffTimerSwitchComponentView.this.f20297e == null) {
                return;
            }
            RulePickerActivity.Mh((Activity) AutoOffTimerSwitchComponentView.this.getContext(), RuleBuildingType.RULE_BUILDING_STEP_TIMER, AutoOffTimerSwitchComponentView.this.f20297e.getAction().getDeviceProperties().get(0).getDeviceUid(), AutoOffTimerSwitchComponentView.this.f20297e.getAction().getDeviceProperties().get(0).getDeviceControl().getActionLifetime().intValue(), AutoOffTimerSwitchComponentView.this.f20297e.getCloudRuleId(), RouterRuleType.CONTROL_LIGHTING_RULE);
        }
    }

    public AutoOffTimerSwitchComponentView(Context context) {
        super(context);
        this.f20302o = new a();
        this.f20303p = new b();
    }

    @Override // xl.b
    public void Ce(Rule rule) {
        DeviceControl deviceControlA = d.a(rule);
        if (deviceControlA == null || deviceControlA.getActionLifetime() == null || deviceControlA.getActionLifetime().intValue() <= 0) {
            return;
        }
        this.f20299g.setRowSubText(getResources().getString(p.smart_action_settings_minutes, String.valueOf(deviceControlA.getActionLifetime())));
    }

    @Override // xl.b
    public void h(IOTResponse iOTResponse) {
        if (TextUtils.isEmpty(iOTResponse.getMsg())) {
            Toast.makeText(getContext(), getResources().getString(p.network_error), 0).show();
            return;
        }
        Toast.makeText(getContext(), getResources().getString(p.network_error) + SSLClient.WHITE_SPACE + iOTResponse.getMsg(), 0).show();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public xl.a i1() {
        return new com.tplink.hellotp.features.rules.builder.edit.timer.a(i.u().m().b(), zd0.a.s(getContext()));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        SwitchWithProgressView switchWithProgressView = (SwitchWithProgressView) findViewById(u7.i.rowSwitch);
        this.f20298f = switchWithProgressView;
        switchWithProgressView.setOnCheckedChangeListener(this.f20302o);
        this.f20301k = this.f20298f.findViewById(u7.i.switch_container);
        SettingRowView settingRowView = (SettingRowView) findViewById(u7.i.auto_off_delay_picker);
        this.f20299g = settingRowView;
        settingRowView.setRowLabel(getResources().getString(p.smart_action_settings_auto_off_delay));
        this.f20299g.setOnClickListener(this.f20303p);
        this.f20300i = findViewById(u7.i.divider);
    }

    public void p(Rule rule) {
        this.f20297e = rule;
        DeviceControl deviceControlA = d.a(rule);
        if (deviceControlA != null) {
            y2(deviceControlA.getActionLifetime() != null && deviceControlA.getActionLifetime().intValue() > 0);
            Ce(rule);
        }
    }

    public void w() {
        this.f20301k.setVisibility(4);
        this.f20298f.b();
    }

    @Override // xl.b
    public void y2(boolean z11) {
        this.f20301k.setVisibility(0);
        this.f20298f.setEnableState(z11, true);
        if (z11) {
            this.f20299g.setVisibility(0);
            this.f20300i.setVisibility(0);
        } else {
            this.f20299g.setVisibility(8);
            this.f20300i.setVisibility(8);
        }
    }

    public AutoOffTimerSwitchComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20302o = new a();
        this.f20303p = new b();
    }

    public AutoOffTimerSwitchComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f20302o = new a();
        this.f20303p = new b();
    }
}
