package com.tplink.hellotp.features.rules.builder.schedulepickers.fragments;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.TpTime;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class TimeWheelPickerFragment extends TPFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ScheduleWheelView f20387g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduleWheelView f20388i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ScheduleWheelView f20389k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TpTime f20390o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f20391p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f20386f = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f20392q = false;

    class a implements am.a {
        a() {
        }

        @Override // am.a
        public void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
            if (TimeWheelPickerFragment.this.Cd() >= 0) {
                TimeWheelPickerFragment.this.f20386f.b2(TimeWheelPickerFragment.this.f20391p, TimeWheelPickerFragment.this.Cd());
            }
        }
    }

    class b implements am.a {
        b() {
        }

        @Override // am.a
        public void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
            if (TimeWheelPickerFragment.this.Cd() >= 0) {
                TimeWheelPickerFragment.this.f20386f.b2(TimeWheelPickerFragment.this.f20391p, TimeWheelPickerFragment.this.Cd());
            }
        }
    }

    class c implements am.a {
        c() {
        }

        @Override // am.a
        public void a6(ScheduleWheelView scheduleWheelView, int i11, int i12) {
            if (TimeWheelPickerFragment.this.Cd() >= 0) {
                TimeWheelPickerFragment.this.f20386f.b2(TimeWheelPickerFragment.this.f20391p, TimeWheelPickerFragment.this.Cd());
            }
            if (i12 == 0) {
                TimeWheelPickerFragment.this.f20389k.setCurrentItem(1, false);
            }
            if (i12 == 3 || i12 == 4) {
                TimeWheelPickerFragment.this.f20389k.setCurrentItem(2, false);
            }
        }
    }

    public interface d {
        void b2(String str, long j11);
    }

    private String[] Ad(int i11, int i12, String str) {
        String[] strArr = new String[i11 - i12];
        for (int i13 = i12; i13 < i11; i13++) {
            strArr[i13 - i12] = String.format(str, Integer.valueOf(i13)).replace("", SSLClient.WHITE_SPACE).trim();
        }
        return strArr;
    }

    private void Ed() {
        this.f20387g = (ScheduleWheelView) this.f21518b.findViewById(i.timepicker_hour);
        this.f20388i = (ScheduleWheelView) this.f21518b.findViewById(i.timepicker_min);
        this.f20389k = (ScheduleWheelView) this.f21518b.findViewById(i.timepicker_period);
        String[] strArrAd = !this.f20392q ? Ad(13, 1, "%01d") : Ad(24, 0, "%01d");
        String[] strArrAd2 = Ad(60, 0, TimeModel.ZERO_LEADING_NUMBER_FORMAT);
        if (!this.f20392q) {
            this.f20389k.setAdapter(new wd0.a(new String[]{"", "AM", "PM", "", ""}));
        }
        this.f20387g.setCyclic(true);
        this.f20388i.setCyclic(true);
        this.f20387g.setValueTextSize(20.0f);
        this.f20387g.setItemTextSize(20.0f);
        this.f20388i.setValueTextSize(20.0f);
        this.f20388i.setItemTextSize(20.0f);
        this.f20389k.setValueTextSize(20.0f);
        this.f20389k.setItemTextSize(20.0f);
        ScheduleWheelView scheduleWheelView = this.f20387g;
        Resources resources = getResources();
        int i11 = h.rule_wheel_time_picker_center;
        scheduleWheelView.setCenterDrawable(resources.getDrawable(i11));
        this.f20388i.setCenterDrawable(getResources().getDrawable(i11));
        this.f20389k.setCenterDrawable(getResources().getDrawable(i11));
        this.f20387g.setAdapter(new wd0.a(strArrAd));
        this.f20388i.setAdapter(new wd0.a(strArrAd2));
        Gd();
        this.f20387g.o(new a());
        this.f20388i.o(new b());
        this.f20389k.o(new c());
    }

    public int Cd() {
        int currentItem;
        int currentItem2;
        if (this.f21518b == null) {
            return -1;
        }
        if (this.f20392q) {
            currentItem = this.f20387g.getCurrentItem() * 60;
            currentItem2 = this.f20388i.getCurrentItem();
        } else {
            int currentItem3 = (this.f20389k.getCurrentItem() == 1 && this.f20387g.getCurrentItem() == 11) ? 0 : this.f20387g.getCurrentItem() + 1;
            if (this.f20389k.getCurrentItem() == 2 && this.f20387g.getCurrentItem() != 11) {
                currentItem3 += 12;
            }
            currentItem = currentItem3 * 60;
            currentItem2 = this.f20388i.getCurrentItem();
        }
        return currentItem + currentItem2;
    }

    public void Dd(d dVar) {
        this.f20386f = dVar;
    }

    public void Gd() {
        TpTime tpTime;
        int i11;
        if (this.f21518b == null || (tpTime = this.f20390o) == null) {
            return;
        }
        if (!this.f20392q) {
            if (tpTime.f71900c == 2) {
                this.f20389k.setCurrentItem(2, false);
            } else {
                this.f20389k.setCurrentItem(1, false);
            }
            this.f20387g.setCurrentItem(this.f20390o.f71898a - 1, false);
            this.f20388i.setCurrentItem(this.f20390o.f71899b, false);
            return;
        }
        int i12 = tpTime.f71898a;
        if (i12 == 12 || (i11 = tpTime.f71900c) != 2) {
            this.f20387g.setCurrentItem(i12, false);
        } else {
            this.f20387g.setCurrentItem(i12 + ((i11 - 1) * 12), false);
        }
        this.f20388i.setCurrentItem(this.f20390o.f71899b, false);
    }

    public void Ld(TpTime tpTime) {
        this.f20390o = tpTime;
        Gd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof d) {
            this.f20386f = (d) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_rule_schedule_wheel_picker, viewGroup, false);
        this.f20392q = DateFormat.is24HourFormat(x7.i.e());
        if (getArguments() != null && this.f20390o == null) {
            this.f20390o = TpTime.c(getArguments().getLong("ScheduleTimePickerFragment.ARGS_TIME"), getActivity().getApplicationContext());
            this.f20391p = getArguments().getString("ScheduleTimePickerFragment.ARGS_TAG");
        }
        Ed();
        return this.f21518b;
    }
}
