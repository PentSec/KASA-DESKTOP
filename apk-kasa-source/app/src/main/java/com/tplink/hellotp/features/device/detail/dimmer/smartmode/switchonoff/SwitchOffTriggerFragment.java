package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import am.a;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import gh.b;
import java.util.ArrayList;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchOffTriggerFragment extends AbstractSwitchOnOffFragment implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ListItemViewWithCheckBox f13709i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f13710k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f13711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f13712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private gh.a f13713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private NoMotionDetectedTimeSelector f13714r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f13715s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DeviceContext f13716v;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(Checkable checkable, boolean z11) {
        if (this.f13665g != null) {
            if (this.f13709i.isChecked()) {
                this.f13665g.setOffTriggerType(0);
            } else {
                this.f13665g.setOffTriggerType(2);
                this.f13665g.setOffWaitTime(this.f13714r.getSec());
            }
        }
        ud();
    }

    public static SwitchOffTriggerFragment Cd(int i11, String str) {
        Bundle bundle = new Bundle();
        SwitchOffTriggerFragment switchOffTriggerFragment = new SwitchOffTriggerFragment();
        bundle.putInt("EXTRA_ROUTINE_POSITION", i11);
        bundle.putString("EXTRA_DEVICE_ID", str);
        switchOffTriggerFragment.setArguments(bundle);
        return switchOffTriggerFragment;
    }

    @Override // am.a
    public void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
        this.f13665g.setOffWaitTime(this.f13714r.getSec());
        this.f13713q.x(this.f13714r.getTimeText());
        this.f13715s.setText(getString(p.switch_off_trigger_no_motion_detected_des, oc.a.E(getContext(), this.f13714r.getSec())));
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected int getLayoutId() {
        return j.fragment_layout_switch_off_trigger;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(i.manual_only);
        this.f13709i = listItemViewWithCheckBox;
        listItemViewWithCheckBox.setItemTitle(getString(p.switch_on_trigger_manual));
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(i.no_motion_detected);
        this.f13710k = listItemViewWithCheckBox2;
        listItemViewWithCheckBox2.setItemTitle(getString(p.switch_off_trigger_no_motion_detected));
        this.f13711o = (TextView) view.findViewById(i.manual_only_des);
        this.f13712p = view.findViewById(i.layout_no_motion_detected_container);
        gh.a aVar = new gh.a(view.findViewById(i.wait_time_view));
        this.f13713q = aVar;
        aVar.a(new b.C0502b().o(getString(p.text_for)).n());
        this.f13715s = (TextView) view.findViewById(i.no_motion_detected_des);
        NoMotionDetectedTimeSelector noMotionDetectedTimeSelector = (NoMotionDetectedTimeSelector) view.findViewById(i.no_motion_time_picker);
        this.f13714r = noMotionDetectedTimeSelector;
        noMotionDetectedTimeSelector.a(this);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f13709i);
        arrayList.add(this.f13710k);
        new c((View[]) arrayList.toArray(new View[0])).e(new com.tplink.hellotp.ui.i() { // from class: rc.i
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                this.f87922a.Ad(checkable, z11);
            }
        });
        Routine routine = this.f13665g;
        if (routine == null || routine.getOffTriggerType() != 0) {
            return;
        }
        this.f13714r.setSec(60);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void td() {
        super.td();
        String string = getArguments().getString("EXTRA_DEVICE_ID", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f13716v = x7.i.u().c().z(string);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void ud() {
        if (this.f13665g.getOffTriggerType() == 0) {
            this.f13709i.setChecked(true);
            this.f13711o.setVisibility(0);
            this.f13712p.setVisibility(8);
        } else {
            this.f13710k.setChecked(true);
            this.f13711o.setVisibility(8);
            this.f13712p.setVisibility(0);
            this.f13714r.setSec(this.f13665g.getOffWaitTime());
            this.f13713q.x(this.f13714r.getTimeText());
            this.f13715s.setText(getString(p.switch_off_trigger_no_motion_detected_des, oc.a.E(getContext(), this.f13714r.getSec())));
        }
    }
}
