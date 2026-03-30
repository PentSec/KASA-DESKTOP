package com.tplink.iot.view.smart.actionsetup;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.kasasmart.view.template.KasaSmartActionSetupActivity;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ConditionTriggerTimerFragment extends BaseFragment implements View.OnClickListener, InnerTimePicker.a, TimeOffsetPickerDialog.a, Toolbar.OnMenuItemClickListener {
    private b B;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f57030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RadioButton f57031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RadioButton f57032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RadioButton f57033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WeekdayPickerView f57034g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InnerTimePicker f57035i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f57036k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f57037o;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private FragmentActivity f57044x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ActionSetupViewModel f57045y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private SmartInfo f57046z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57038p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f57039q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f57040r = uv.a.a() + 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f57041s = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f57042v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f57043w = BR.liveTagVisible;
    private boolean A = false;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            com.tplink.libbaseui.base.utils.f0.j();
            if (bool == null || bool.booleanValue()) {
                com.tplink.libbaseui.base.utils.f0.A(ConditionTriggerTimerFragment.this.f57044x, R.string.tapo_request_permission_once);
                ConditionTriggerTimerFragment.this.f57038p = 0;
            } else {
                ConditionTriggerTimerFragment conditionTriggerTimerFragment = ConditionTriggerTimerFragment.this;
                conditionTriggerTimerFragment.f57038p = conditionTriggerTimerFragment.f57039q;
            }
            ConditionTriggerTimerFragment.this.kd();
        }
    }

    public interface b {
        void a();

        void b();
    }

    private void gd() {
        int i11 = this.f57038p;
        if (i11 == 2) {
            this.f57032e.setChecked(true);
            this.f57031d.setChecked(false);
            this.f57033f.setChecked(false);
        } else if (i11 == 1) {
            this.f57032e.setChecked(false);
            this.f57031d.setChecked(true);
            this.f57033f.setChecked(false);
        } else {
            this.f57032e.setChecked(false);
            this.f57031d.setChecked(false);
            this.f57033f.setChecked(true);
        }
        rd();
    }

    private void initView() {
        ((TextView) this.f57030c.findViewById(R.id.toolbar_title)).setText(R.string.smart_action_trigger_time);
        Toolbar toolbar = (Toolbar) this.f57030c.findViewById(R.id.toolbar);
        toolbar.inflateMenu(R.menu.menu_done);
        toolbar.setOnMenuItemClickListener(this);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f57382a.pd(view);
            }
        });
        WeekdayPickerView weekdayPickerView = (WeekdayPickerView) this.f57030c.findViewById(R.id.weekday_picker_view);
        this.f57034g = weekdayPickerView;
        weekdayPickerView.setDescriptionVisibility(true);
        this.f57034g.setWeekDay(this.f57043w);
        InnerTimePicker innerTimePicker = (InnerTimePicker) this.f57030c.findViewById(R.id.inner_time_select_view);
        this.f57035i = innerTimePicker;
        innerTimePicker.setOnTimePickerChangeListener(this);
        this.f57035i.setMinuteOfDay(this.f57040r);
        this.f57031d = (RadioButton) this.f57030c.findViewById(R.id.rb_sunrise);
        this.f57032e = (RadioButton) this.f57030c.findViewById(R.id.rb_sunset);
        this.f57033f = (RadioButton) this.f57030c.findViewById(R.id.rb_custom);
        this.f57031d.setOnClickListener(this);
        this.f57032e.setOnClickListener(this);
        this.f57033f.setOnClickListener(this);
        this.f57036k = (TextView) this.f57030c.findViewById(R.id.tv_set_offset_sunrise);
        this.f57037o = (TextView) this.f57030c.findViewById(R.id.tv_set_offset_sunset);
        this.f57036k.setOnClickListener(this);
        this.f57037o.setOnClickListener(this);
        this.f57035i.setVisibility(this.f57038p == 0 ? 0 : 8);
        gd();
    }

    private void jd() {
        boolean zN0 = this.f57045y.N0();
        this.A = zN0;
        if (zN0) {
            return;
        }
        SmartInfo smartInfoZ = this.f57045y.Z();
        this.f57046z = smartInfoZ;
        if (smartInfoZ == null || smartInfoZ.getTriggerSetting() == null || this.f57046z.getTriggerSetting().getSchedules() == null) {
            return;
        }
        List<SmartScheduleSetting> schedules = this.f57046z.getTriggerSetting().getSchedules();
        if (schedules.size() > 0) {
            SmartScheduleSetting smartScheduleSetting = schedules.get(this.f57045y.F0() < schedules.size() ? this.f57045y.F0() : 0);
            int iIntValue = smartScheduleSetting.getOffsetMins() == null ? 0 : smartScheduleSetting.getOffsetMins().intValue();
            this.f57038p = smartScheduleSetting.getMode();
            this.f57043w = smartScheduleSetting.getDaysOfWeek();
            int i11 = this.f57038p;
            if (i11 == 1) {
                this.f57041s = iIntValue;
            } else if (i11 == 2) {
                this.f57042v = iIntValue;
            } else {
                this.f57040r = smartScheduleSetting.getTime() != null ? smartScheduleSetting.getTime().intValue() : 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kd() {
        this.f57035i.setVisibility(this.f57038p == 0 ? 0 : 8);
        gd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(View view) {
        onBackPressed();
    }

    private void rd() {
        int i11 = this.f57038p;
        if (i11 == 2) {
            this.f57037o.setVisibility(0);
            this.f57036k.setVisibility(8);
            this.f57037o.setText(com.tplink.libbaseui.base.utils.y.q(getContext(), this.f57042v));
        } else if (i11 != 1) {
            this.f57036k.setVisibility(8);
            this.f57037o.setVisibility(8);
        } else {
            this.f57036k.setVisibility(0);
            this.f57037o.setVisibility(8);
            this.f57036k.setText(com.tplink.libbaseui.base.utils.y.q(getContext(), this.f57041s));
        }
    }

    private void sd() {
        this.f57045y.v0().observe(this, new a());
    }

    @Override // com.tplink.libbaseui.base.widget.TimeOffsetPickerDialog.a
    public void I5(TimeOffsetPickerDialog timeOffsetPickerDialog, int i11) {
        if (TextUtils.equals(timeOffsetPickerDialog.getTag(), "tag_sunrise_offset")) {
            this.f57041s = i11;
            this.f57038p = 1;
            this.f57036k.setText(com.tplink.libbaseui.base.utils.y.q(getContext(), i11));
        } else if (TextUtils.equals(timeOffsetPickerDialog.getTag(), "tag_sunset_offset")) {
            this.f57042v = i11;
            this.f57038p = 2;
            this.f57037o.setText(com.tplink.libbaseui.base.utils.y.q(getContext(), i11));
        }
    }

    @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
    public void R1() {
        this.f57040r = this.f57035i.getMinutesOfDay();
    }

    public void cd() {
        com.tplink.libbaseui.base.utils.f0.w(getActivity());
        this.f57045y.C1(this.f57045y.Z(), true);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        FragmentActivity fragmentActivity = this.f57044x;
        if (fragmentActivity instanceof KasaSmartActionSetupActivity) {
            fragmentActivity.finish();
            return true;
        }
        if (getFragmentManager() != null) {
            getFragmentManager().popBackStackImmediate();
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.B == null) {
        }
        kd();
        switch (view.getId()) {
            case R.id.rb_custom /* 2131367317 */:
                this.f57038p = 0;
                kd();
                break;
            case R.id.rb_sunrise /* 2131367375 */:
                this.f57039q = 1;
                this.B.b();
                break;
            case R.id.rb_sunset /* 2131367376 */:
                this.f57039q = 2;
                this.B.b();
                break;
            case R.id.tv_set_offset_sunrise /* 2131369944 */:
                com.tplink.libbaseui.base.utils.x.c(getFragmentManager(), this.f57041s, this, "tag_sunrise_offset");
                break;
            case R.id.tv_set_offset_sunset /* 2131369945 */:
                com.tplink.libbaseui.base.utils.x.c(getFragmentManager(), this.f57042v, this, "tag_sunset_offset");
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f57030c = layoutInflater.inflate(R.layout.fragment_smart_trigger_time_card_ui, viewGroup, false);
        FragmentActivity activity = getActivity();
        this.f57044x = activity;
        if (activity == null) {
            Lc();
        }
        com.tplink.iot.view.quicksetup.base.j.P(this.f57044x, this.f57030c.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        this.f57045y = (ActionSetupViewModel) ViewModelProviders.of(this.f57044x).get(ActionSetupViewModel.class);
        jd();
        initView();
        sd();
        return this.f57030c;
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_done && this.B != null) {
            SmartInfo smartInfoZ = this.f57045y.Z();
            SmartTrigger triggerSetting = smartInfoZ.getTriggerSetting();
            if (triggerSetting == null) {
                triggerSetting = new SmartTrigger();
            }
            List<SmartScheduleSetting> schedules = triggerSetting.getSchedules();
            if (schedules == null) {
                schedules = new ArrayList<>();
            }
            SmartScheduleSetting smartScheduleSetting = new SmartScheduleSetting(this.f57038p, (byte) this.f57034g.getWeekDay());
            int i11 = this.f57038p;
            if (i11 == 0) {
                smartScheduleSetting.setTime(Integer.valueOf(this.f57040r));
            } else {
                smartScheduleSetting.setOffsetMins(Integer.valueOf(i11 == 1 ? this.f57041s : this.f57042v));
            }
            if (this.A) {
                schedules.add(0, smartScheduleSetting);
            } else if (this.f57045y.F0() < schedules.size()) {
                schedules.set(this.f57045y.F0(), smartScheduleSetting);
            }
            triggerSetting.setSchedules(schedules);
            triggerSetting.setManual(false);
            smartInfoZ.setTriggerSetting(triggerSetting);
            this.f57045y.N1(smartInfoZ);
            this.B.a();
        }
        return false;
    }

    public void qd(b bVar) {
        this.B = bVar;
    }
}
