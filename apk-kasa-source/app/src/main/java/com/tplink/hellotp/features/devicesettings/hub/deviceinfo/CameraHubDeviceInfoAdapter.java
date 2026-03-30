package com.tplink.hellotp.features.devicesettings.hub.deviceinfo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import org.apache.commons.lang.b;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubDeviceInfoAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<DeviceContext> f17020a;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f17021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f17022b;

        public a(View view) {
            super(view);
            this.f17021a = (TextView) view.findViewById(i.tv_alias);
            this.f17022b = (TextView) view.findViewById(i.tv_online_state);
        }

        public void k(DeviceContext deviceContext) {
            this.f17021a.setText(deviceContext.getDeviceAlias());
            this.f17022b.setVisibility(b.a(deviceContext.isLocal()) && b.a(deviceContext.isRemote()) ? 0 : 4);
        }
    }

    public CameraHubDeviceInfoAdapter(List<DeviceContext> list) {
        this.f17020a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f17020a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i11) {
        aVar.k(this.f17020a.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(j.item_hub_info_camera_list, viewGroup, false));
    }
}
