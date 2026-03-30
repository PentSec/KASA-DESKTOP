package com.tplink.hellotp.features.device.schedule.builder.common;

import android.os.Bundle;
import com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultDeviceScheduleBuilderFragment extends AbstractDeviceScheduleBuilderFragment {
    public static DefaultDeviceScheduleBuilderFragment ff(Bundle bundle) {
        DefaultDeviceScheduleBuilderFragment defaultDeviceScheduleBuilderFragment = new DefaultDeviceScheduleBuilderFragment();
        defaultDeviceScheduleBuilderFragment.setArguments(bundle);
        return defaultDeviceScheduleBuilderFragment;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractDeviceScheduleBuilderFragment
    protected int le() {
        return j.fragment_default_device_schedule_builder;
    }
}
