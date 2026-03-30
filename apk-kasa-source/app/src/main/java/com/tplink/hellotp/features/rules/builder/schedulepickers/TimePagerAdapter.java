package com.tplink.hellotp.features.rules.builder.schedulepickers;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.TimeWheelPickerFragment;
import com.tplink.smarthome.ScheduleSunriseFragment;
import com.tplink.smarthome.ScheduleSunsetFragment;
import com.tplink.smarthome.model.TpTime;

/* JADX INFO: loaded from: classes3.dex */
public class TimePagerAdapter extends FragmentStatePagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f20358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TpTime f20359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeWheelPickerFragment f20361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ScheduleSunriseFragment f20362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ScheduleSunsetFragment f20363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f20364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TimeWheelPickerFragment.d f20365h;

    class a implements TimeWheelPickerFragment.d {
        a() {
        }

        @Override // com.tplink.hellotp.features.rules.builder.schedulepickers.fragments.TimeWheelPickerFragment.d
        public void b2(String str, long j11) {
            TimePagerAdapter timePagerAdapter = TimePagerAdapter.this;
            timePagerAdapter.f20359b = TpTime.c(j11, timePagerAdapter.f20358a);
            if (TimePagerAdapter.this.f20364g != null) {
                TimePagerAdapter.this.f20364g.a();
            }
        }
    }

    public interface b {
        void a();
    }

    public TimePagerAdapter(FragmentActivity fragmentActivity, TpTime tpTime, String str) {
        super(fragmentActivity.getSupportFragmentManager());
        this.f20365h = new a();
        this.f20358a = fragmentActivity;
        this.f20359b = tpTime;
        this.f20360c = str;
    }

    private TimeWheelPickerFragment e() {
        TimeWheelPickerFragment timeWheelPickerFragment = new TimeWheelPickerFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("ScheduleTimePickerFragment.ARGS_TIME", this.f20359b.getMins());
        bundle.putString("ScheduleTimePickerFragment.ARGS_TAG", this.f20360c);
        timeWheelPickerFragment.Dd(this.f20365h);
        timeWheelPickerFragment.setArguments(bundle);
        return timeWheelPickerFragment;
    }

    public TpTime d() {
        return this.f20359b;
    }

    public void f(b bVar) {
        this.f20364g = bVar;
    }

    public void g(TpTime tpTime) {
        TimeWheelPickerFragment timeWheelPickerFragment;
        this.f20359b = tpTime;
        if (tpTime == null || getItem(1) == null || (timeWheelPickerFragment = (TimeWheelPickerFragment) getItem(1)) == null) {
            return;
        }
        timeWheelPickerFragment.Ld(this.f20359b);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 3;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i11) {
        if (i11 == 0) {
            if (this.f20362e == null) {
                this.f20362e = new ScheduleSunriseFragment();
            }
            return this.f20362e;
        }
        if (i11 == 1) {
            if (this.f20361d == null) {
                this.f20361d = e();
            }
            return this.f20361d;
        }
        if (i11 != 2) {
            return null;
        }
        if (this.f20363f == null) {
            this.f20363f = new ScheduleSunsetFragment();
        }
        return this.f20363f;
    }
}
