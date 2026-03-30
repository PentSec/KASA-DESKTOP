package com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import u7.f;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceLocationAdapter extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<a> f13756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13757b = -1;

    public class DeviceLocationViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ImageView f13758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f13759b;

        public DeviceLocationViewHolder(@NonNull View view) {
            super(view);
            this.f13758a = (ImageView) view.findViewById(i.iv_device_location);
            this.f13759b = (TextView) view.findViewById(i.tv_device_location);
        }
    }

    public DeviceLocationAdapter(List<a> list) {
        this.f13756a = list;
    }

    public void a(int i11) {
        this.f13757b = i11;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f13756a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return this.f13756a.get(i11);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        DeviceLocationViewHolder deviceLocationViewHolder;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(j.view_device_location_item, viewGroup, false);
            deviceLocationViewHolder = new DeviceLocationViewHolder(view);
            view.setTag(deviceLocationViewHolder);
        } else {
            deviceLocationViewHolder = (DeviceLocationViewHolder) view.getTag();
        }
        a aVar = this.f13756a.get(i11);
        deviceLocationViewHolder.f13759b.setText(aVar.b());
        deviceLocationViewHolder.f13758a.setImageResource(aVar.a());
        if (this.f13757b == i11) {
            deviceLocationViewHolder.f13758a.setBackgroundResource(h.selected_circle_background);
        } else {
            deviceLocationViewHolder.f13758a.setBackgroundResource(f.white);
        }
        return view;
    }
}
