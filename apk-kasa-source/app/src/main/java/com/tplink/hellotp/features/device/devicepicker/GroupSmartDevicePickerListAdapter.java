package com.tplink.hellotp.features.device.devicepicker;

import android.app.Activity;
import java.util.List;
import wd.a;

/* JADX INFO: loaded from: classes3.dex */
public class GroupSmartDevicePickerListAdapter extends AbstractDevicePickerAdapter {
    public GroupSmartDevicePickerListAdapter(Activity activity, List<a> list, String str) {
        super(activity, list, str);
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerAdapter
    protected a o() {
        int i11 = this.f15234c;
        return (i11 < 0 || this.f15232a.get(i11).i() == null) ? super.o() : this.f15232a.get(this.f15234c);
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
        if (aVar.f() == null || p(aVar.f())) {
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
