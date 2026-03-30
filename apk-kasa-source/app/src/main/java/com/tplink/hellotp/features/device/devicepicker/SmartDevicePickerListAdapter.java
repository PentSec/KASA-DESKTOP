package com.tplink.hellotp.features.device.devicepicker;

import android.app.Activity;
import java.util.List;
import wd.a;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDevicePickerListAdapter extends AbstractDevicePickerAdapter {
    public SmartDevicePickerListAdapter(Activity activity, List<a> list, String str) {
        super(activity, list, str);
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerAdapter
    void t(DevicePickerListViewHolder devicePickerListViewHolder, a aVar) {
        boolean zO = aVar.o();
        if (zO) {
            devicePickerListViewHolder.n().setAlpha(1.0f);
            devicePickerListViewHolder.l().setVisibility(0);
        } else {
            devicePickerListViewHolder.n().setAlpha(0.5f);
            devicePickerListViewHolder.l().setVisibility(8);
        }
        if (p(aVar.f())) {
            devicePickerListViewHolder.m().setError(false);
            devicePickerListViewHolder.m().setChecked(zO);
        } else {
            devicePickerListViewHolder.m().setError(true);
        }
        devicePickerListViewHolder.o().setActivated(zO);
        devicePickerListViewHolder.o().setTriggered(zO);
        devicePickerListViewHolder.k().setImageDrawable(aVar.g());
        devicePickerListViewHolder.r().setText(aVar.n());
    }
}
