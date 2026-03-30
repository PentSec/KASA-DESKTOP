package com.tplink.hellotp.features.device.devicepicker;

import android.app.Activity;
import java.util.List;
import wd.a;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationDevicePickerAdapter extends AbstractDevicePickerAdapter {
    public NotificationDevicePickerAdapter(Activity activity, List<a> list, String str) {
        super(activity, list, str);
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerAdapter
    void t(DevicePickerListViewHolder devicePickerListViewHolder, a aVar) {
        boolean zO = aVar.o();
        if (zO) {
            devicePickerListViewHolder.n().setAlpha(1.0f);
            devicePickerListViewHolder.r().setVisibility(0);
        } else {
            devicePickerListViewHolder.n().setAlpha(0.5f);
            devicePickerListViewHolder.r().setVisibility(8);
        }
        if (p(aVar.f())) {
            devicePickerListViewHolder.m().setError(false);
            devicePickerListViewHolder.m().setChecked(zO);
            devicePickerListViewHolder.o().setActivated(true);
        } else {
            devicePickerListViewHolder.m().setError(true);
            devicePickerListViewHolder.o().setActivated(false);
        }
        devicePickerListViewHolder.k().setImageDrawable(aVar.g());
        devicePickerListViewHolder.r().setText(aVar.n());
    }
}
