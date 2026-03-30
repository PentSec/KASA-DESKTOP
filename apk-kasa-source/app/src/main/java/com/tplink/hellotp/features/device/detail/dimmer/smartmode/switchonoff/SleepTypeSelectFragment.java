package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Checkable;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel;
import com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.TimeHour2SecPickerView;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import gh.b;
import java.util.ArrayList;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SleepTypeSelectFragment extends AbstractSwitchOnOffFragment implements TimePickerSlidingPanel.b, View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13686i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListItemViewWithCheckBox f13687k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ListItemViewWithCheckBox f13688o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ListItemViewWithCheckBox f13689p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f13690q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private gh.a f13691r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LinearLayout f13692s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LinearLayout f13693v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TimeHour2SecPickerView f13694w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TimePickerSlidingPanel f13695x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f13696y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private DeviceContext f13697z;

    class a implements am.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ gh.a f13698a;

        a(gh.a aVar) {
            this.f13698a = aVar;
        }

        @Override // am.a
        public void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
            this.f13698a.x(oc.a.F(SleepTypeSelectFragment.this.f13694w.getSecs()));
            if (SleepTypeSelectFragment.this.f13686i == 0) {
                SleepTypeSelectFragment.this.f13665g.getManualAction().setOnSleepSeconds(Integer.valueOf(SleepTypeSelectFragment.this.f13694w.getSecs()));
                return;
            }
            if (SleepTypeSelectFragment.this.f13686i == 1) {
                SleepTypeSelectFragment sleepTypeSelectFragment = SleepTypeSelectFragment.this;
                sleepTypeSelectFragment.f13665g.setOffWaitTime(sleepTypeSelectFragment.f13694w.getSecs());
            } else if (SleepTypeSelectFragment.this.f13686i == 2) {
                SleepTypeSelectFragment.this.f13665g.getManualAction().setOffSleepSeconds(Integer.valueOf(SleepTypeSelectFragment.this.f13694w.getSecs()));
            }
        }
    }

    private String Dd() {
        int i11 = this.f13686i;
        return i11 == 0 ? getString(p.dimmer_setting_sleep_until_next_manual_off) : i11 == 2 ? getString(p.dimmer_setting_sleep_until_next_manual_on) : "";
    }

    private void Ed(View view) {
        ((TextView) view.findViewById(i.text_title)).setText(this.f13686i == 1 ? getString(p.idle) : getString(p.sleep));
        ((TextView) view.findViewById(i.sleep_settings_description)).setText(this.f13686i == 1 ? getString(p.dimmer_setting_idle_description, oc.a.t(getContext(), this.f13697z)) : getString(p.device_setting_sleep_description));
        ArrayList arrayList = new ArrayList();
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) view.findViewById(i.by_time);
        this.f13687k = listItemViewWithCheckBox;
        listItemViewWithCheckBox.setItemTitle(getString(p.dimmer_setting_sleep_by_time));
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) view.findViewById(i.until_certain_time);
        this.f13688o = listItemViewWithCheckBox2;
        listItemViewWithCheckBox2.setItemTitle(getString(p.dimmer_setting_sleep_until_certain_time));
        this.f13696y = (TextView) view.findViewById(i.tv_until_next_time_desc);
        String strT = oc.a.t(getContext(), this.f13697z);
        this.f13696y.setText(this.f13686i == 0 ? getString(p.dimmer_setting_sleep_on_until_next_time_msg, strT) : getString(p.dimmer_setting_sleep_off_until_next_time_msg, strT));
        ListItemViewWithCheckBox listItemViewWithCheckBox3 = (ListItemViewWithCheckBox) view.findViewById(i.until_next_manual_action);
        this.f13689p = listItemViewWithCheckBox3;
        listItemViewWithCheckBox3.setItemTitle(Dd());
        arrayList.add(this.f13687k);
        arrayList.add(this.f13688o);
        arrayList.add(this.f13689p);
        this.f13693v = (LinearLayout) view.findViewById(i.layout_by_time_picker_view);
        gh.a aVar = new gh.a(view.findViewById(i.view_row_by_time));
        aVar.a(new b.C0502b().p(this).o(getString(p.usage_time)).n());
        TimeHour2SecPickerView timeHour2SecPickerView = (TimeHour2SecPickerView) view.findViewById(i.by_time_picker);
        this.f13694w = timeHour2SecPickerView;
        timeHour2SecPickerView.e(new a(aVar));
        this.f13692s = (LinearLayout) view.findViewById(i.layout_certain_time_picker);
        gh.a aVar2 = new gh.a(view.findViewById(i.view_row_until_time));
        this.f13691r = aVar2;
        aVar2.a(new b.C0502b().p(this).o(getString(p.dimmer_setting_sleep_until_the_next)).n());
        this.f13695x = (TimePickerSlidingPanel) view.findViewById(i.certain_time_picker);
        c cVar = new c((View[]) arrayList.toArray(new View[0]));
        this.f13690q = cVar;
        cVar.e(new com.tplink.hellotp.ui.i() { // from class: rc.b
            @Override // com.tplink.hellotp.ui.i
            public final void v9(Checkable checkable, boolean z11) {
                this.f87915a.Gd(checkable, z11);
            }
        });
        view.findViewById(i.parent_view).setOnClickListener(this);
        view.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gd(Checkable checkable, boolean z11) {
        int i11 = 0;
        if (!this.f13687k.isChecked()) {
            if (this.f13688o.isChecked()) {
                i11 = 1;
            } else if (this.f13689p.isChecked()) {
                i11 = 2;
            }
        }
        int i12 = this.f13686i;
        if (i12 == 0) {
            this.f13665g.getManualAction().setOnSleepType(Integer.valueOf(i11));
        } else if (i12 == 2) {
            this.f13665g.getManualAction().setOffSleepType(Integer.valueOf(i11));
        }
        ud();
    }

    public static SleepTypeSelectFragment Ld(int i11, int i12, String str) {
        Bundle bundle = new Bundle();
        SleepTypeSelectFragment sleepTypeSelectFragment = new SleepTypeSelectFragment();
        bundle.putInt("EXTRA_ROUTINE_POSITION", i11);
        bundle.putInt("SleepTypeSelectFragment.EXTRA_SLEEP_TYPE_MODE", i12);
        bundle.putString("SleepTypeSelectFragment.EXTRA_DEVICE_ID", str);
        sleepTypeSelectFragment.setArguments(bundle);
        return sleepTypeSelectFragment;
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected int getLayoutId() {
        return j.fragment_manual_controls_sleep;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.view_row_by_time) {
            TimeHour2SecPickerView timeHour2SecPickerView = this.f13694w;
            timeHour2SecPickerView.setVisibility(timeHour2SecPickerView.getVisibility() == 0 ? 8 : 0);
        } else if (id2 == i.view_row_until_time) {
            TimePickerSlidingPanel timePickerSlidingPanel = this.f13695x;
            timePickerSlidingPanel.setVisibility(timePickerSlidingPanel.getVisibility() == 0 ? 8 : 0);
        } else {
            this.f13694w.setVisibility(8);
            this.f13695x.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ed(view);
        ud();
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void td() {
        super.td();
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("SleepTypeSelectFragment.EXTRA_SLEEP_TYPE_MODE") && arguments.containsKey("SleepTypeSelectFragment.EXTRA_DEVICE_ID")) {
            this.f13686i = arguments.getInt("SleepTypeSelectFragment.EXTRA_SLEEP_TYPE_MODE", 0);
            String string = arguments.getString("SleepTypeSelectFragment.EXTRA_DEVICE_ID", "");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.f13697z = x7.i.u().c().z(string);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff.AbstractSwitchOnOffFragment
    protected void ud() {
        int i11 = this.f13686i;
        if (i11 == 0) {
            int iIntValue = this.f13665g.getManualAction().getOnSleepType() != null ? this.f13665g.getManualAction().getOnSleepType().intValue() : 0;
            if (iIntValue == 0) {
                this.f13687k.setChecked(true);
                this.f13694w.g(Math.max(this.f13665g.getManualAction().getOnSleepSeconds() != null ? this.f13665g.getManualAction().getOnSleepSeconds().intValue() : 5, 5));
            } else if (iIntValue == 1) {
                this.f13688o.setChecked(true);
                Schedule schedule = new Schedule();
                schedule.setMin(this.f13665g.getManualAction().getOnSleepCertainTime());
                this.f13695x.d(false, false, schedule, null, new TimePickerSlidingPanel.b() { // from class: rc.c
                    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel.b
                    public final void v4(int i12) {
                        this.f87916a.v4(i12);
                    }
                }, false);
            } else {
                this.f13689p.setChecked(true);
            }
        } else if (i11 == 1) {
            this.f13688o.setVisibility(8);
            this.f13689p.setVisibility(8);
            this.f13687k.setChecked(true);
            this.f13694w.g(Math.max(this.f13665g.getOffWaitTime(), 5));
        } else if (i11 == 2) {
            int iIntValue2 = this.f13665g.getManualAction().getOffSleepType() != null ? this.f13665g.getManualAction().getOffSleepType().intValue() : 0;
            if (iIntValue2 == 0) {
                this.f13687k.setChecked(true);
                this.f13694w.g(Math.max(this.f13665g.getManualAction().getOffSleepSeconds() != null ? this.f13665g.getManualAction().getOffSleepSeconds().intValue() : 5, 5));
            } else if (iIntValue2 == 1) {
                this.f13688o.setChecked(true);
                Schedule schedule2 = new Schedule();
                schedule2.setMin(this.f13665g.getManualAction().getOffSleepCertainTime());
                this.f13695x.d(false, false, schedule2, null, new TimePickerSlidingPanel.b() { // from class: rc.c
                    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel.b
                    public final void v4(int i12) {
                        this.f87916a.v4(i12);
                    }
                }, false);
            } else {
                this.f13689p.setChecked(true);
            }
        }
        this.f13692s.setVisibility(this.f13688o.isChecked() ? 0 : 8);
        this.f13693v.setVisibility(this.f13687k.isChecked() ? 0 : 8);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerSlidingPanel.b
    public void v4(int i11) {
        this.f13691r.x(TpTime.c(i11, getContext()).e(getContext()));
        int i12 = this.f13686i;
        if (i12 == 0) {
            this.f13665g.getManualAction().setOnSleepCertainTime(Integer.valueOf(i11));
        } else if (i12 == 2) {
            this.f13665g.getManualAction().setOffSleepCertainTime(Integer.valueOf(i11));
        }
    }
}
