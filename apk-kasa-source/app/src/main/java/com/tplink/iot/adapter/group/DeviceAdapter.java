package com.tplink.iot.adapter.group;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<BaseALIoTDevice> f24135b = new ArrayList();

    private class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f24137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f24138c;

        a(View view) {
            super(view);
            this.f24136a = (TextView) view.findViewById(R.id.tv_device_name);
            this.f24137b = (TextView) view.findViewById(R.id.tv_home_location);
            this.f24138c = (ImageView) view.findViewById(R.id.iv_home_plug_icon);
        }

        public void k(BaseALIoTDevice baseALIoTDevice, int i11) {
            this.f24136a.setText(q.h(DeviceAdapter.this.f24134a, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel()));
            q.s(DeviceAdapter.this.f24134a, baseALIoTDevice, this.f24138c);
            this.f24137b.setText(q.e(DeviceAdapter.this.f24134a, baseALIoTDevice));
            this.f24136a.setTextColor(DeviceAdapter.this.f24134a.getResources().getColor(R.color.color_home_offline));
            this.f24137b.setTextColor(DeviceAdapter.this.f24134a.getResources().getColor(R.color.color_home_offline));
        }
    }

    public DeviceAdapter(Activity activity) {
        this.f24134a = activity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BaseALIoTDevice> list = this.f24135b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void n(List<BaseALIoTDevice> list) {
        this.f24135b.clear();
        if (list != null) {
            this.f24135b.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        ((a) viewHolder).k(this.f24135b.get(i11), i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(this.f24134a).inflate(R.layout.item_device_info_layout, viewGroup, false));
    }
}
