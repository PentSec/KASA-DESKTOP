package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import android.os.Bundle;
import android.view.View;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchOnTriggerFragment extends AbstractSwitchOnOffFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f13741i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f13742k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ListItemViewWithCheckBox f13743o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f13744p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f13745q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f13746r;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(Checkable checkable, boolean z11) {
        if (this.f13741i.isChecked()) {
            this.f13665g.setOnTriggerType(0);
        } else if (this.f13742k.isChecked()) {
            this.f13665g.setOnTriggerType(1);
        } else {
            this.f13665g.setOnTriggerType(2);
        }
        Dd();
    }

    public static SwitchOnTriggerFragment Cd(int i11) {
        Bundle bundle = new Bundle();
        SwitchOnTriggerFragment switchOnTriggerFragment = new SwitchOnTriggerFragment();
        bundle.putInt("EXTRA_ROUTINE_POSITION", i11);
        switchOnTriggerFragment.setArguments(bundle);
        return switchOnTriggerFragment;
    }

    private void Dd() {
        this.f13744p.setVisibility(this.f13741i.isChecked() ? 0 : 8);
        this.f13745q.setVisibility(this.f13742k.isChecked() ? 0 : 8);
        this.f13746r.setVisibility(this.f13743o.isChecked() ? 0 : 8);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected int getLayoutId() {
        return j.fragment_layout_switch_on_trigger;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(i.manual_only);
        this.f13741i = listItemViewWithCheckBox;
        listItemViewWithCheckBox.setItemTitle(getString(p.switch_on_trigger_manual));
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(i.motion_detected);
        this.f13742k = listItemViewWithCheckBox2;
        listItemViewWithCheckBox2.setItemTitle(getString(p.sensor_state_motion));
        ListItemViewWithCheckBox listItemViewWithCheckBox3 = (ListItemViewWithCheckBox) view.findViewById(i.motion_detected_and_dark);
        this.f13743o = listItemViewWithCheckBox3;
        listItemViewWithCheckBox3.setItemTitle(getString(p.switch_on_trigger_motion_and_dark));
        this.f13744p = (TextView) view.findViewById(i.manual_only_des);
        this.f13745q = (TextView) view.findViewById(i.motion_detected_des);
        this.f13746r = (TextView) view.findViewById(i.motion_detected_and_dark_des);
        new c(this.f13741i, this.f13742k, this.f13743o).e(new com.tplink.hellotp.ui.i() { // from class: rc.s
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                this.f87932a.Ad(checkable, z11);
            }
        });
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void ud() {
        int onTriggerType = this.f13665g.getOnTriggerType();
        if (onTriggerType == 0) {
            this.f13741i.setChecked(true);
        } else if (onTriggerType == 1) {
            this.f13742k.setChecked(true);
        } else if (onTriggerType == 2) {
            this.f13743o.setChecked(true);
        }
        Dd();
    }
}
