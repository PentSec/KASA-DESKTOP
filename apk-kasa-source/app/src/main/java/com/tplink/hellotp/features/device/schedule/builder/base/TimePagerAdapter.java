package com.tplink.hellotp.features.device.schedule.builder.base;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.tplink.smarthome.ScheduleSunriseFragment;
import com.tplink.smarthome.ScheduleSunsetFragment;
import com.tplink.smarthome.ScheduleTimePickerFragment;
import com.tplink.smarthome.model.TpTime;

/* JADX INFO: loaded from: classes3.dex */
public class TimePagerAdapter extends FragmentStatePagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TpTime f15509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Fragment f15511c;

    public TimePagerAdapter(FragmentManager fragmentManager, TpTime tpTime, String str) {
        super(fragmentManager);
        this.f15509a = tpTime;
        this.f15510b = str;
    }

    public Fragment a() {
        return this.f15511c;
    }

    public void b(TpTime tpTime) {
        ScheduleTimePickerFragment scheduleTimePickerFragment;
        this.f15509a = tpTime;
        if (tpTime == null || getItem(1) == null || (scheduleTimePickerFragment = (ScheduleTimePickerFragment) getItem(1)) == null) {
            return;
        }
        scheduleTimePickerFragment.le(this.f15509a);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 3;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i11) {
        if (i11 == 0) {
            return new ScheduleSunriseFragment();
        }
        if (i11 != 1) {
            if (i11 != 2) {
                return null;
            }
            return new ScheduleSunsetFragment();
        }
        ScheduleTimePickerFragment scheduleTimePickerFragment = new ScheduleTimePickerFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("ScheduleTimePickerFragment.ARGS_TIME", this.f15509a.getMins());
        bundle.putString("ScheduleTimePickerFragment.ARGS_TAG", this.f15510b);
        scheduleTimePickerFragment.setArguments(bundle);
        return scheduleTimePickerFragment;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i11, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (fragment != this.f15511c) {
            this.f15511c = fragment;
        }
        super.setPrimaryItem(viewGroup, i11, obj);
    }
}
