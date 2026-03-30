package com.tplink.hellotp.features.onboarding.softap.selectdevice;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.smarthome.model.PortraitManager;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SelectDeviceAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AddDeviceViewType f19630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<vk.a> f19632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceImageResolver f19633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayoutInflater f19634e;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f19635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f19636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f19637c;

        public a(View view) {
            super(view);
            this.f19635a = (ImageView) view.findViewById(i.image_device);
            this.f19636b = (TextView) view.findViewById(i.text_title);
            this.f19637c = (TextView) view.findViewById(i.text_subtitle);
        }

        public void k(vk.a aVar) {
            this.f19636b.setText(aVar.d());
            this.f19637c.setText(aVar.c());
            StateListDrawable stateListDrawableH = SelectDeviceAdapter.this.f19633d.h(SelectDeviceAdapter.this.f19630a.getDeviceType(), SelectDeviceAdapter.this.f19631b);
            this.f19635a.setActivated(true);
            this.f19635a.setImageDrawable(stateListDrawableH);
        }
    }

    public SelectDeviceAdapter(Context context, AddDeviceViewType addDeviceViewType, String str) {
        this.f19634e = LayoutInflater.from(context);
        this.f19630a = addDeviceViewType;
        this.f19631b = str;
        this.f19633d = new DeviceImageResolver(PortraitManager.D(context), context.getResources(), context);
        this.f19632c = q(context);
    }

    private List<vk.a> q(Context context) {
        return vk.a.a(x7.i.u().c().C(this.f19630a.getDeviceType(), this.f19631b));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f19632c.size();
    }

    public vk.a p(int i11) {
        return this.f19632c.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i11) {
        aVar.k(this.f19632c.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new a(this.f19634e.inflate(j.item_softap_select_device, viewGroup, false));
    }
}
