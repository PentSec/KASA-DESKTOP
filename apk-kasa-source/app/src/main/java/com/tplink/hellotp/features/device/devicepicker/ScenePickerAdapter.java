package com.tplink.hellotp.features.device.devicepicker;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import u7.j;
import zl.c;

/* JADX INFO: loaded from: classes3.dex */
public class ScenePickerAdapter extends AbstractDevicePickerAdapter {
    public ScenePickerAdapter(Activity activity, List<wd.a> list, String str) {
        super(activity, list, str);
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerAdapter
    protected wd.a o() {
        int i11 = this.f15234c;
        if (i11 < 0 || this.f15232a.get(i11).k() == null) {
            return null;
        }
        return this.f15232a.get(this.f15234c);
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q */
    public void onBindViewHolder(DevicePickerListViewHolder devicePickerListViewHolder, int i11) {
        super.onBindViewHolder(devicePickerListViewHolder, i11);
        this.f15232a.get(i11);
        devicePickerListViewHolder.r().setOnClickListener(new a());
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r */
    public DevicePickerListViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new DevicePickerListViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(j.view_scene_picker_item, viewGroup, false));
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerAdapter
    void t(DevicePickerListViewHolder devicePickerListViewHolder, wd.a aVar) {
        boolean zO = aVar.o();
        if (zO) {
            devicePickerListViewHolder.k().setAlpha(1.0f);
            devicePickerListViewHolder.q().setAlpha(1.0f);
            devicePickerListViewHolder.p().setAlpha(1.0f);
        } else {
            devicePickerListViewHolder.k().setAlpha(0.5f);
            devicePickerListViewHolder.q().setAlpha(0.5f);
            devicePickerListViewHolder.p().setAlpha(0.5f);
        }
        devicePickerListViewHolder.k().setImageDrawable(aVar.g());
        devicePickerListViewHolder.p().setText(c.b(this.f15233b, aVar.h()));
        devicePickerListViewHolder.m().setChecked(zO);
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
