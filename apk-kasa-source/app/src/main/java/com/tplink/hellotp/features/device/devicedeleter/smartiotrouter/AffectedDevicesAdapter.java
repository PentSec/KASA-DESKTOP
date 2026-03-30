package com.tplink.hellotp.features.device.devicedeleter.smartiotrouter;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
class AffectedDevicesAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceImageResolver f14925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<DeviceContext> f14926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f14927c;

    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f14928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f14929b;

        public ViewHolder(View view) {
            super(view);
            this.f14928a = (TextView) view.findViewById(i.item_main_text);
            this.f14929b = (ImageView) view.findViewById(i.item_image);
        }
    }

    AffectedDevicesAdapter(Context context, List<DeviceContext> list) {
        this.f14927c = context;
        this.f14926b = list;
        this.f14925a = new DeviceImageResolver(PortraitManager.D(context), context.getResources(), context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f14926b.size();
    }

    public List<DeviceContext> m() {
        return this.f14926b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i11) {
        DeviceContext deviceContext = this.f14926b.get(i11);
        viewHolder.f14928a.setText(deviceContext.getDeviceAlias());
        StateListDrawable stateListDrawableA = this.f14925a.a(deviceContext);
        viewHolder.f14929b.setActivated(true);
        viewHolder.f14929b.setImageDrawable(stateListDrawableA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(j.view_common_icon_text_list_item, viewGroup, false));
    }
}
