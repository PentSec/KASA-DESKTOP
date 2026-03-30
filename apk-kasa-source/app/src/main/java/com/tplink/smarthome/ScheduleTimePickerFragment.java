package com.tplink.smarthome;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.shaneui.wheelview.WheelView;
import com.tplink.smarthome.model.TpTime;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes6.dex */
public class ScheduleTimePickerFragment extends TPFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WheelView f71858g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WheelView f71859i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WheelView f71860k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TpTime f71861o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f71862p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f71857f = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f71863q = false;

    class b implements wd0.b {
        b() {
        }

        @Override // wd0.b
        public void a(WheelView wheelView, int i11, int i12) {
            if (ScheduleTimePickerFragment.this.ce() >= 0) {
                ScheduleTimePickerFragment.this.f71857f.b2(ScheduleTimePickerFragment.this.f71862p, ScheduleTimePickerFragment.this.ce());
                if (ScheduleTimePickerFragment.this.de() != null) {
                    ((TPFragment) ScheduleTimePickerFragment.this).f21518b.setContentDescription(ScheduleTimePickerFragment.this.de());
                }
                WheelView wheelView2 = ScheduleTimePickerFragment.this.f71858g;
                Context contextRequireContext = ScheduleTimePickerFragment.this.requireContext();
                int i13 = p.talkback_time_picker_hour;
                ScheduleTimePickerFragment scheduleTimePickerFragment = ScheduleTimePickerFragment.this;
                wheelView2.setContentDescription(String.format("%s %s", contextRequireContext.getString(i13, scheduleTimePickerFragment.Sd(scheduleTimePickerFragment.f71858g.getCurrentValue())), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_double_tap_scroll_tip)));
            }
        }
    }

    class d implements wd0.b {
        d() {
        }

        @Override // wd0.b
        public void a(WheelView wheelView, int i11, int i12) {
            if (ScheduleTimePickerFragment.this.ce() >= 0) {
                ScheduleTimePickerFragment.this.f71857f.b2(ScheduleTimePickerFragment.this.f71862p, ScheduleTimePickerFragment.this.ce());
                if (ScheduleTimePickerFragment.this.de() != null) {
                    ((TPFragment) ScheduleTimePickerFragment.this).f21518b.setContentDescription(ScheduleTimePickerFragment.this.de());
                }
                WheelView wheelView2 = ScheduleTimePickerFragment.this.f71859i;
                Context contextRequireContext = ScheduleTimePickerFragment.this.requireContext();
                int i13 = p.talkback_time_picker_minute;
                ScheduleTimePickerFragment scheduleTimePickerFragment = ScheduleTimePickerFragment.this;
                wheelView2.setContentDescription(String.format("%s %s", contextRequireContext.getString(i13, scheduleTimePickerFragment.Sd(scheduleTimePickerFragment.f71859i.getCurrentValue())), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_double_tap_scroll_tip)));
            }
        }
    }

    class f implements wd0.b {
        f() {
        }

        @Override // wd0.b
        public void a(WheelView wheelView, int i11, int i12) {
            if (ScheduleTimePickerFragment.this.ce() >= 0) {
                ScheduleTimePickerFragment.this.f71857f.b2(ScheduleTimePickerFragment.this.f71862p, ScheduleTimePickerFragment.this.ce());
                if (ScheduleTimePickerFragment.this.de() != null) {
                    ((TPFragment) ScheduleTimePickerFragment.this).f21518b.setContentDescription(ScheduleTimePickerFragment.this.de());
                }
                ScheduleTimePickerFragment.this.f71860k.setContentDescription(String.format("%s, %s %s", ScheduleTimePickerFragment.this.f71860k.getCurrentValue(), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_time_picker_period_only), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_double_tap_scroll_tip)));
            }
            if (i12 == 0) {
                ScheduleTimePickerFragment.this.f71860k.setCurrentItem(1, false);
            }
            if (i12 == 3 || i12 == 4) {
                ScheduleTimePickerFragment.this.f71860k.setCurrentItem(2, false);
            }
        }
    }

    public interface g {
        void b2(String str, long j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Sd(String str) {
        return str == null ? "" : str.replaceAll(SSLClient.WHITE_SPACE, "");
    }

    private String[] Wd(int i11, int i12, String str) {
        String[] strArr = new String[i11 - i12];
        for (int i13 = i12; i13 < i11; i13++) {
            strArr[i13 - i12] = String.format(str, Integer.valueOf(i13)).replace("", SSLClient.WHITE_SPACE).trim();
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String de() {
        if (this.f21518b == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f71863q) {
            sb2.append(Sd(this.f71858g.getCurrentValue()));
            sb2.append(" : ");
            sb2.append(Sd(this.f71859i.getCurrentValue()));
        } else {
            sb2.append(Sd(this.f71858g.getCurrentValue()));
            sb2.append(" : ");
            sb2.append(Sd(this.f71859i.getCurrentValue()));
            sb2.append(SSLClient.WHITE_SPACE);
            sb2.append(this.f71860k.getCurrentValue());
        }
        return sb2.toString();
    }

    private void fe() {
        this.f71858g = (WheelView) this.f21518b.findViewById(i.timepicker_hour);
        this.f71859i = (WheelView) this.f21518b.findViewById(i.timepicker_min);
        this.f71860k = (WheelView) this.f21518b.findViewById(i.timepicker_period);
        String[] strArrWd = !this.f71863q ? Wd(13, 1, "%01d") : Wd(24, 0, "%01d");
        String[] strArrWd2 = Wd(60, 0, TimeModel.ZERO_LEADING_NUMBER_FORMAT);
        if (this.f71863q) {
            this.f71860k.setImportantForAccessibility(2);
        } else {
            this.f71860k.setAdapter(new wd0.a(new String[]{"", "am", "pm", "", ""}));
            this.f71860k.setImportantForAccessibility(1);
        }
        this.f71858g.setCyclic(true);
        this.f71859i.setCyclic(true);
        this.f71858g.setValueTextSize(20.0f);
        this.f71858g.setItemTextSize(20.0f);
        this.f71859i.setValueTextSize(20.0f);
        this.f71859i.setItemTextSize(20.0f);
        this.f71860k.setValueTextSize(20.0f);
        this.f71860k.setItemTextSize(20.0f);
        WheelView wheelView = this.f71858g;
        Resources resources = getResources();
        int i11 = h.timepicker_center_background;
        wheelView.setCenterDrawable(resources.getDrawable(i11));
        this.f71859i.setCenterDrawable(getResources().getDrawable(i11));
        this.f71860k.setCenterDrawable(getResources().getDrawable(i11));
        this.f71858g.setDrawShadow(true);
        this.f71859i.setDrawShadow(true);
        this.f71860k.setDrawShadow(true);
        int[] iArr = {-460552, -1996488705, 16777215};
        this.f71858g.setShadowColor(iArr[0], iArr[1], iArr[2]);
        this.f71859i.setShadowColor(iArr[0], iArr[1], iArr[2]);
        this.f71860k.setShadowColor(iArr[0], iArr[1], iArr[2]);
        this.f71858g.setAdapter(new wd0.a(strArrWd));
        this.f71859i.setAdapter(new wd0.a(strArrWd2));
        this.f71858g.p(new a());
        this.f71858g.o(new b());
        this.f71859i.p(new c());
        this.f71859i.o(new d());
        this.f71860k.p(new e());
        this.f71860k.o(new f());
        je();
    }

    public int ce() {
        int currentItem;
        int currentItem2;
        if (this.f21518b == null) {
            return -1;
        }
        if (this.f71863q) {
            currentItem = this.f71858g.getCurrentItem() * 60;
            currentItem2 = this.f71859i.getCurrentItem();
        } else {
            int currentItem3 = (this.f71860k.getCurrentItem() == 1 && this.f71858g.getCurrentItem() == 11) ? 0 : this.f71858g.getCurrentItem() + 1;
            if (this.f71860k.getCurrentItem() == 2 && this.f71858g.getCurrentItem() != 11) {
                currentItem3 += 12;
            }
            currentItem = currentItem3 * 60;
            currentItem2 = this.f71859i.getCurrentItem();
        }
        return currentItem + currentItem2;
    }

    public void je() {
        TpTime tpTime;
        int i11;
        if (this.f21518b == null || (tpTime = this.f71861o) == null) {
            return;
        }
        if (!this.f71863q) {
            if (tpTime.f71900c == 2) {
                this.f71860k.setCurrentItem(2, false);
            } else {
                this.f71860k.setCurrentItem(1, false);
            }
            this.f71858g.setCurrentItem(this.f71861o.f71898a - 1, false);
            this.f71859i.setCurrentItem(this.f71861o.f71899b, false);
            return;
        }
        int i12 = tpTime.f71898a;
        if (i12 == 12 || (i11 = tpTime.f71900c) != 2) {
            this.f71858g.setCurrentItem(i12, false);
        } else {
            this.f71858g.setCurrentItem(i12 + ((i11 - 1) * 12), false);
        }
        this.f71859i.setCurrentItem(this.f71861o.f71899b, false);
    }

    public void le(TpTime tpTime) {
        this.f71861o = tpTime;
        je();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f71857f = (g) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_schedule_time_picker, viewGroup, false);
        this.f71863q = DateFormat.is24HourFormat(x7.i.e());
        if (getArguments() != null) {
            this.f71861o = TpTime.c(getArguments().getLong("ScheduleTimePickerFragment.ARGS_TIME"), getActivity().getApplicationContext());
            int i11 = getArguments().getInt("ScheduleTimePickerFragment.ARGS_PERIOD", -1);
            if (i11 > -1) {
                this.f71861o.f71900c = i11;
            }
            this.f71862p = getArguments().getString("ScheduleTimePickerFragment.ARGS_TAG");
        }
        fe();
        this.f21518b.setImportantForAccessibility(1);
        return this.f21518b;
    }

    class a implements wd0.c {
        a() {
        }

        @Override // wd0.c
        public void b(WheelView wheelView) {
            if (ScheduleTimePickerFragment.this.de() == null) {
                return;
            }
            ScheduleTimePickerFragment.this.f71858g.announceForAccessibility(String.format("%s, %s %s", ScheduleTimePickerFragment.this.de(), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_time_picker_hour_only), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_double_tap_scroll_tip)));
        }

        @Override // wd0.c
        public void a(WheelView wheelView) {
        }
    }

    class c implements wd0.c {
        c() {
        }

        @Override // wd0.c
        public void b(WheelView wheelView) {
            if (ScheduleTimePickerFragment.this.de() == null) {
                return;
            }
            ScheduleTimePickerFragment.this.f71859i.announceForAccessibility(String.format("%s, %s %s", ScheduleTimePickerFragment.this.de(), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_time_picker_minute_only), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_double_tap_scroll_tip)));
        }

        @Override // wd0.c
        public void a(WheelView wheelView) {
        }
    }

    class e implements wd0.c {
        e() {
        }

        @Override // wd0.c
        public void b(WheelView wheelView) {
            if (ScheduleTimePickerFragment.this.de() == null) {
                return;
            }
            ScheduleTimePickerFragment.this.f71860k.announceForAccessibility(String.format("%s, %s %s", ScheduleTimePickerFragment.this.de(), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_time_picker_period_only), ScheduleTimePickerFragment.this.requireContext().getString(p.talkback_double_tap_scroll_tip)));
        }

        @Override // wd0.c
        public void a(WheelView wheelView) {
        }
    }
}
