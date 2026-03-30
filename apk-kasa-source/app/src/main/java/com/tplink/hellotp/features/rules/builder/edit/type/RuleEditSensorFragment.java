package com.tplink.hellotp.features.rules.builder.edit.type;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.RulePickerActivity;
import com.tplink.hellotp.features.rules.builder.edit.timer.AutoOffTimerSwitchComponentView;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.ui.SettingRowView;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.router.iotrouter.xml.Rule;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RuleEditSensorFragment extends AbstractRuleEditFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SettingRowView f20332p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SettingRowView f20333q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AutoOffTimerSwitchComponentView f20334r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f20335s = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f20336v = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleEditSensorFragment ruleEditSensorFragment = RuleEditSensorFragment.this;
            if (ruleEditSensorFragment.f20314f != null) {
                RulePickerActivity.Ph(ruleEditSensorFragment.getActivity(), RuleBuildingType.RULE_BUILDING_STEP_SENSOR, RuleEditSensorFragment.this.f20314f.getCondition().getDeviceProperties().get(0).getDeviceUid(), RuleEditSensorFragment.this.f20314f.getCloudRuleId(), RouterRuleType.CONTROL_LIGHTING_RULE);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleEditSensorFragment ruleEditSensorFragment = RuleEditSensorFragment.this;
            if (ruleEditSensorFragment.f20314f != null) {
                RulePickerActivity.Ph(ruleEditSensorFragment.getActivity(), RuleBuildingType.RULE_BUILDING_STEP_DEVICE, RuleEditSensorFragment.this.f20314f.getAction().getDeviceProperties().get(0).getDeviceUid(), RuleEditSensorFragment.this.f20314f.getCloudRuleId(), RouterRuleType.CONTROL_LIGHTING_RULE);
            }
        }
    }

    private void Ad(Rule rule) {
        DeviceContext deviceContextJ = this.f20316i.j(rule);
        if (deviceContextJ != null) {
            this.f20332p.setRowSubText(deviceContextJ.getDeviceAlias());
        }
    }

    public static RuleEditSensorFragment ud() {
        RuleEditSensorFragment ruleEditSensorFragment = new RuleEditSensorFragment();
        ruleEditSensorFragment.setArguments(new Bundle());
        return ruleEditSensorFragment;
    }

    private void yd(Rule rule) {
        DeviceContext deviceContextI = this.f20316i.i(rule);
        if (deviceContextI != null) {
            this.f20333q.setRowSubText(deviceContextI.getDeviceAlias());
        }
    }

    @Override // com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        SettingRowView settingRowView = (SettingRowView) view.findViewById(i.sensor_picker);
        this.f20332p = settingRowView;
        settingRowView.setRowLabel(getResources().getString(p.smart_action_settings_sensor));
        this.f20332p.setOnClickListener(this.f20335s);
        SettingRowView settingRowView2 = (SettingRowView) view.findViewById(i.device_picker);
        this.f20333q = settingRowView2;
        settingRowView2.setRowLabel(getResources().getString(p.smart_action_corresponding_device));
        this.f20333q.setOnClickListener(this.f20336v);
        this.f20334r = (AutoOffTimerSwitchComponentView) view.findViewById(i.auto_off_timer_component_view);
    }

    @Override // com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment
    protected int td() {
        return j.fragment_rule_edit_sensor;
    }

    @Override // com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment
    public void v2(Rule rule) {
        super.v2(rule);
        if (rule != null) {
            Ad(rule);
            yd(rule);
            this.f20334r.p(rule);
        }
    }
}
