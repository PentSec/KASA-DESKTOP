package com.tplink.iot.view.smart.actionsetup;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.base.LocationPrepareActivity;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartPeriodSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTimeSetting;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.smart.actionsetup.SelectCustomTimeFragment;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes5.dex */
public class EffectiveTimeFragment extends BaseFragment implements View.OnClickListener, SelectCustomTimeFragment.b {
    private TextView A;
    private TextView B;
    private TextView H;
    private TextView I;
    private TextView L;
    private TextView M;
    private TextView P;
    private TextView Q;
    private WeekdayPickerView W;
    private LinearLayout X;
    private ActionSetupViewModel Y;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private SmartActionDetailActivity f57048b1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f57051e;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f57064w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f57065x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f57066y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f57067z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f57049c = "tag_start_time";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f57050d = "tag_end_time";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57052f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f57053g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57054i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f57056k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f57057o = 1439;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57058p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f57060q = 1439;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f57061r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f57062s = BR.liveTagVisible;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f57063v = BR.liveTagVisible;
    private String Z = "ALL_DAY";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private String f57059p0 = "ALL_DAY";

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f57055i1 = false;

    private boolean Ad() {
        return this.f57056k == 0 && this.f57061r == 0 && this.f57054i > this.f57060q;
    }

    private void Cd() {
        TSnackbar.B(this, R.string.smart_effect_time_tip, -1).O();
    }

    private void Dd(@SmartPeriodSetting.TimeType int i11, int i12, int i13) {
        SelectCustomTimeFragment selectCustomTimeFragmentZc = SelectCustomTimeFragment.Zc(i11, i12, i13);
        selectCustomTimeFragmentZc.gd(this);
        selectCustomTimeFragmentZc.jd(getChildFragmentManager());
    }

    private void Ed() {
        String strA;
        String strS;
        int i11 = this.f57061r;
        if (i11 == 1) {
            strA = getString(R.string.sunrise);
            strS = com.tplink.libbaseui.base.utils.y.s(this.f57048b1, this.f57060q);
        } else if (i11 == 2) {
            strA = getString(R.string.sunset);
            strS = com.tplink.libbaseui.base.utils.y.s(this.f57048b1, this.f57060q);
        } else {
            strA = com.tplink.libbaseui.base.utils.y.a(getActivity(), this.f57060q);
            strS = "";
        }
        this.A.setText(strA);
        if (TextUtils.isEmpty(strS)) {
            this.Q.setVisibility(8);
        } else {
            this.Q.setText(strS);
            this.Q.setVisibility(0);
        }
    }

    private void Gd() {
        this.B.setVisibility(Ad() ? 0 : 8);
    }

    private void Ld() {
        String strA;
        String strS;
        int i11 = this.f57056k;
        if (i11 == 1) {
            strA = getString(R.string.sunrise);
            strS = com.tplink.libbaseui.base.utils.y.s(this.f57048b1, this.f57054i);
        } else if (i11 == 2) {
            strA = getString(R.string.sunset);
            strS = com.tplink.libbaseui.base.utils.y.s(this.f57048b1, this.f57054i);
        } else {
            strA = com.tplink.libbaseui.base.utils.y.a(getActivity(), this.f57054i);
            strS = "";
        }
        this.f57067z.setText(strA);
        if (TextUtils.isEmpty(strS)) {
            this.P.setVisibility(8);
        } else {
            this.P.setText(strS);
            this.P.setVisibility(0);
        }
    }

    private void Od() {
        if (this.f57059p0.equals("ALL_DAY")) {
            this.I.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            this.H.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.ic_selected_enable, 0);
            this.X.setVisibility(8);
        } else {
            this.H.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            this.I.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.ic_selected_enable, 0);
            this.X.setVisibility(0);
            Ld();
            Ed();
            Gd();
        }
    }

    private void Zc() {
        if (!m00.a.a(this.f57048b1)) {
            startActivity(new Intent(this.f57048b1, (Class<?>) LocationPrepareActivity.class));
            return;
        }
        com.tplink.libbaseui.base.utils.f0.w(getActivity());
        this.Y.C1(this.Y.Z(), true);
    }

    private void cd() {
        int i11 = this.f57066y;
        if (i11 == 1) {
            this.f57056k = this.f57064w;
            this.f57054i = this.f57065x;
            Ld();
        } else if (i11 == 2) {
            this.f57061r = this.f57064w;
            this.f57060q = this.f57065x;
            Ed();
        }
        Gd();
    }

    private void gd() {
        if (qd()) {
            TSnackbar.B(this, R.string.Mode_edit_time_pick_equal, -1).O();
            return;
        }
        if (this.W.getWeekDay() == 0) {
            Cd();
            return;
        }
        SmartPeriodSetting smartPeriodSetting = new SmartPeriodSetting();
        SmartTimeSetting smartTimeSetting = new SmartTimeSetting();
        if (this.f57059p0.equals("CUSTOM")) {
            smartPeriodSetting.setStartType(this.f57056k);
            smartTimeSetting.setStartTime(this.f57054i);
            smartPeriodSetting.setEndType(this.f57061r);
            smartTimeSetting.setEndTime(this.f57060q);
            smartPeriodSetting.setCustomTime(smartTimeSetting);
            smartPeriodSetting.setDaysOfWeek((byte) this.W.getWeekDay());
        } else {
            smartPeriodSetting.setStartType(0);
            smartTimeSetting.setStartTime(0);
            smartPeriodSetting.setEndType(0);
            smartTimeSetting.setEndTime(1439);
            smartPeriodSetting.setDaysOfWeek((byte) 127);
        }
        smartPeriodSetting.setPeriodType(this.f57059p0);
        SmartInfo smartInfoZ = this.Y.Z();
        smartInfoZ.setEffectivePeriod(smartPeriodSetting);
        this.Y.N1(smartInfoZ);
        Lc();
    }

    private void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this.f57048b1, this.f57051e.findViewById(R.id.tool_bar));
        setHasOptionsMenu(true);
        this.f57067z = (TextView) this.f57051e.findViewById(R.id.start_time);
        this.P = (TextView) this.f57051e.findViewById(R.id.tv_start_offset);
        this.A = (TextView) this.f57051e.findViewById(R.id.end_time);
        this.Q = (TextView) this.f57051e.findViewById(R.id.tv_end_offset);
        this.B = (TextView) this.f57051e.findViewById(R.id.item_schedule_next_day_tv);
        this.W = (WeekdayPickerView) this.f57051e.findViewById(R.id.weekday_picker_view);
        this.H = (TextView) this.f57051e.findViewById(R.id.tv_all_day);
        this.I = (TextView) this.f57051e.findViewById(R.id.tv_custom_time);
        this.X = (LinearLayout) this.f57051e.findViewById(R.id.ll_custom_time);
        this.L = (TextView) this.f57051e.findViewById(R.id.tv_back);
        this.M = (TextView) this.f57051e.findViewById(R.id.tv_save);
        this.f57067z.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.B.setOnClickListener(this);
        this.H.setOnClickListener(this);
        this.I.setOnClickListener(this);
        this.L.setOnClickListener(this);
        this.M.setOnClickListener(this);
        yd();
        this.W.setWeekDay(this.f57063v);
        Od();
    }

    private boolean jd() {
        return (this.f57053g == this.f57056k && this.f57052f == this.f57054i && this.f57058p == this.f57061r && this.f57057o == this.f57060q && this.f57062s == this.W.getWeekDay() && this.Z.equals(this.f57059p0)) ? false : true;
    }

    private void kd() {
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) getActivity();
        this.f57048b1 = smartActionDetailActivity;
        if (smartActionDetailActivity == null) {
            Lc();
        }
        this.Y = (ActionSetupViewModel) ViewModelProviders.of(this.f57048b1).get(ActionSetupViewModel.class);
    }

    private void m() {
        if (jd()) {
            new TPMaterialDialogV3.Builder(requireContext()).setMessage(R.string.camera_alarm_leave_message).n(R.string.camera_alarm_stay, R.color.common_iot_main_blue, null).k(R.string.camera_alarm_leave, R.color.common_iot_light_black, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.view.smart.actionsetup.k0
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
                public final void onClick(View view) {
                    this.f57387a.rd(view);
                }
            }).show();
        } else {
            Lc();
        }
    }

    private void pd() {
        this.Y.y0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57390a.sd((SmartInfo) obj);
            }
        });
        this.Y.v0().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f57393a.td((Boolean) obj);
            }
        });
    }

    private boolean qd() {
        return this.f57056k == this.f57061r && this.f57054i == this.f57060q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rd(View view) {
        Lc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(SmartInfo smartInfo) {
        if (smartInfo != null && !this.f57055i1) {
            this.f57055i1 = true;
            SmartPeriodSetting effectivePeriod = smartInfo.getEffectivePeriod();
            if (effectivePeriod != null) {
                String periodType = effectivePeriod.getPeriodType();
                this.f57059p0 = periodType;
                this.Z = periodType;
                if (periodType.equals("CUSTOM")) {
                    if (effectivePeriod.getCustomTime() != null) {
                        int startTime = effectivePeriod.getCustomTime().getStartTime();
                        this.f57054i = startTime;
                        this.f57052f = startTime;
                        int endTime = effectivePeriod.getCustomTime().getEndTime();
                        this.f57060q = endTime;
                        this.f57057o = endTime;
                    }
                    int startType = effectivePeriod.getStartType();
                    this.f57056k = startType;
                    this.f57053g = startType;
                    int endType = effectivePeriod.getEndType();
                    this.f57061r = endType;
                    this.f57058p = endType;
                    byte daysOfWeek = effectivePeriod.getDaysOfWeek();
                    this.f57063v = daysOfWeek;
                    this.f57062s = daysOfWeek;
                    this.W.setWeekDay(daysOfWeek);
                }
            }
        }
        Od();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void td(Boolean bool) {
        com.tplink.libbaseui.base.utils.f0.j();
        if (bool == null || bool.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.A(this.f57048b1, R.string.tapo_request_permission_once);
        } else {
            cd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ud(int i11) {
        if (this.W.getWeekDay() == 0) {
            this.W.setWeekDay(1 << i11);
            Cd();
        }
    }

    private void yd() {
        this.W.setOnWeekPickClick(new WeekdayPickerView.a() { // from class: com.tplink.iot.view.smart.actionsetup.j0
            @Override // com.tplink.libbaseui.base.widget.WeekdayPickerView.a
            public final void a(int i11) {
                this.f57385a.ud(i11);
            }
        });
    }

    @Override // com.tplink.iot.view.smart.actionsetup.SelectCustomTimeFragment.b
    public void da(int i11, int i12, int i13) {
        this.f57064w = i11;
        this.f57065x = i12;
        this.f57066y = i13;
        if (i11 != 0) {
            Zc();
        } else {
            cd();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        m();
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.end_time /* 2131363878 */:
            case R.id.item_schedule_next_day_tv /* 2131364831 */:
                Dd(this.f57061r, this.f57060q, 2);
                break;
            case R.id.start_time /* 2131368248 */:
                Dd(this.f57056k, this.f57054i, 1);
                break;
            case R.id.tv_all_day /* 2131368936 */:
                this.f57059p0 = "ALL_DAY";
                Od();
                break;
            case R.id.tv_back /* 2131368973 */:
                m();
                break;
            case R.id.tv_custom_time /* 2131369123 */:
                this.f57059p0 = "CUSTOM";
                Od();
                break;
            case R.id.tv_save /* 2131369910 */:
                gd();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f57051e = layoutInflater.inflate(R.layout.fragment_smart_effctive_time_card_ui, viewGroup, false);
        kd();
        initView();
        pd();
        return this.f57051e;
    }
}
