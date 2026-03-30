package com.tplink.hellotp.features.rules.builder.edit.type;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.RulePickerActivity;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.features.rules.d;
import com.tplink.hellotp.ui.SettingRowView;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.router.iotrouter.xml.DeviceControl;
import com.tplinkra.router.iotrouter.xml.Rule;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RuleEditAutoOffTimerFragment extends AbstractRuleEditFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SettingRowView f20319p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SettingRowView f20320q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f20321r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f20322s = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleEditAutoOffTimerFragment ruleEditAutoOffTimerFragment = RuleEditAutoOffTimerFragment.this;
            if (ruleEditAutoOffTimerFragment.f20314f != null) {
                RulePickerActivity.Ph(ruleEditAutoOffTimerFragment.getActivity(), RuleBuildingType.RULE_BUILDING_STEP_DEVICE, RuleEditAutoOffTimerFragment.this.f20314f.getAction().getDeviceProperties().get(0).getDeviceUid(), RuleEditAutoOffTimerFragment.this.f20314f.getCloudRuleId(), RouterRuleType.TIMER_RULE);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleEditAutoOffTimerFragment ruleEditAutoOffTimerFragment = RuleEditAutoOffTimerFragment.this;
            if (ruleEditAutoOffTimerFragment.f20314f != null) {
                RulePickerActivity.Mh(ruleEditAutoOffTimerFragment.getActivity(), RuleBuildingType.RULE_BUILDING_STEP_TIMER, RuleEditAutoOffTimerFragment.this.f20314f.getAction().getDeviceProperties().get(0).getDeviceUid(), RuleEditAutoOffTimerFragment.this.f20314f.getAction().getDeviceProperties().get(0).getDeviceControl().getActionVettingTime().intValue(), RuleEditAutoOffTimerFragment.this.f20314f.getCloudRuleId(), RouterRuleType.TIMER_RULE);
            }
        }
    }

    private void Ad(Rule rule) {
        DeviceControl deviceControlA = d.a(rule);
        if (deviceControlA == null || deviceControlA.getActionVettingTime() == null || deviceControlA.getActionVettingTime().intValue() <= 0) {
            return;
        }
        this.f20320q.setRowSubText(getResources().getString(p.smart_action_settings_minutes, String.valueOf(deviceControlA.getActionVettingTime())));
    }

    public static RuleEditAutoOffTimerFragment ud() {
        RuleEditAutoOffTimerFragment ruleEditAutoOffTimerFragment = new RuleEditAutoOffTimerFragment();
        ruleEditAutoOffTimerFragment.setArguments(new Bundle());
        return ruleEditAutoOffTimerFragment;
    }

    private void yd(Rule rule) {
        DeviceContext deviceContextI = this.f20316i.i(rule);
        if (deviceContextI != null) {
            this.f20319p.setRowSubText(deviceContextI.getDeviceAlias());
        }
    }

    @Override // com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        SettingRowView settingRowView = (SettingRowView) view.findViewById(i.device_picker);
        this.f20319p = settingRowView;
        settingRowView.setRowLabel(getResources().getString(p.smart_action_settings_select_device));
        this.f20319p.setOnClickListener(this.f20321r);
        SettingRowView settingRowView2 = (SettingRowView) view.findViewById(i.timer_picker);
        this.f20320q = settingRowView2;
        settingRowView2.setRowLabel(getResources().getString(p.smart_action_settings_auto_off_after));
        this.f20320q.setOnClickListener(this.f20322s);
    }

    @Override // com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment
    protected int td() {
        return j.fragment_rule_edit_auto_off_timer;
    }

    @Override // com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment
    public void v2(Rule rule) {
        super.v2(rule);
        if (rule != null) {
            yd(rule);
            Ad(rule);
        }
    }
}
