package com.tplink.hellotp.features.rules.builder.edit.type;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.RulePickerActivity;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.features.rules.d;
import com.tplink.hellotp.ui.SettingRowView;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.router.iotrouter.xml.Rule;
import com.tplinkra.scenes.impl.IOTScene;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RuleEditSceneFragment extends AbstractRuleEditFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SettingRowView f20325p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SettingRowView f20326q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f20327r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f20328s = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleEditSceneFragment ruleEditSceneFragment = RuleEditSceneFragment.this;
            if (ruleEditSceneFragment.f20314f != null) {
                RulePickerActivity.Ph(ruleEditSceneFragment.getActivity(), RuleBuildingType.RULE_BUILDING_STEP_SCENE, String.valueOf(RuleEditSceneFragment.this.f20314f.getCloudSceneMap()), RuleEditSceneFragment.this.f20314f.getCloudRuleId(), RouterRuleType.SCENE_RULE);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RuleEditSceneFragment ruleEditSceneFragment = RuleEditSceneFragment.this;
            if (ruleEditSceneFragment.f20314f != null) {
                RulePickerActivity.Sh(ruleEditSceneFragment.getActivity(), RuleBuildingType.RULE_BUILDING_STEP_SCHEDULE, d.f(RuleEditSceneFragment.this.f20314f), RuleEditSceneFragment.this.f20314f.getCloudRuleId(), RouterRuleType.SCENE_RULE);
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20331a;

        static {
            int[] iArr = new int[Schedule.TimeOption.values().length];
            f20331a = iArr;
            try {
                iArr[Schedule.TimeOption.SUNRISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20331a[Schedule.TimeOption.SUNSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20331a[Schedule.TimeOption.TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void Ad(Rule rule) {
        Schedule scheduleF = d.f(rule);
        if (scheduleF == null || getContext() == null || scheduleF.getTimeOption() == null) {
            return;
        }
        int i11 = c.f20331a[scheduleF.getTimeOption().ordinal()];
        if (i11 == 1) {
            this.f20326q.setRowSubText(getResources().getString(p.event_sunrise));
            return;
        }
        if (i11 == 2) {
            this.f20326q.setRowSubText(getResources().getString(p.event_sunset));
        } else {
            if (i11 != 3) {
                return;
            }
            this.f20326q.setRowSubText(TpTime.c(scheduleF.getMin().intValue(), getContext()).e(getContext()));
        }
    }

    public static RuleEditSceneFragment ud() {
        RuleEditSceneFragment ruleEditSceneFragment = new RuleEditSceneFragment();
        ruleEditSceneFragment.setArguments(new Bundle());
        return ruleEditSceneFragment;
    }

    private void yd(Rule rule) {
        IOTScene iOTSceneK = this.f20316i.k(rule);
        if (iOTSceneK != null) {
            this.f20325p.setRowSubText(iOTSceneK.getAlias());
        }
    }

    @Override // com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        SettingRowView settingRowView = (SettingRowView) view.findViewById(i.scene_picker);
        this.f20325p = settingRowView;
        settingRowView.setRowLabel(getResources().getString(p.smart_action_label_scene));
        this.f20325p.setOnClickListener(this.f20327r);
        SettingRowView settingRowView2 = (SettingRowView) view.findViewById(i.timer_picker);
        this.f20326q = settingRowView2;
        settingRowView2.setRowLabel(getResources().getString(p.smart_action_label_time));
        this.f20326q.setOnClickListener(this.f20328s);
    }

    @Override // com.tplink.hellotp.features.rules.builder.edit.type.AbstractRuleEditFragment
    protected int td() {
        return j.fragment_rule_edit_scene;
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
