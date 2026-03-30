package com.tplink.hellotp.features.onboarding.hubsetup.selecthub;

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
public class SelectHubAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AddDeviceViewType f18959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ij.a> f18960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceImageResolver f18961c;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ImageView f18962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f18963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f18964c;

        public a(View view) {
            super(view);
            this.f18962a = (ImageView) view.findViewById(i.image_device);
            this.f18963b = (TextView) view.findViewById(i.text_title);
            this.f18964c = (TextView) view.findViewById(i.text_subtitle);
        }

        public void k(ij.a aVar) {
            this.f18963b.setText(aVar.c());
            this.f18964c.setText(aVar.b());
            StateListDrawable stateListDrawableA = SelectHubAdapter.this.f18961c.a(aVar.a());
            this.f18962a.setActivated(true);
            this.f18962a.setImageDrawable(stateListDrawableA);
        }
    }

    public SelectHubAdapter(Context context, AddDeviceViewType addDeviceViewType, List<ij.a> list) {
        this.f18959a = addDeviceViewType;
        this.f18961c = new DeviceImageResolver(PortraitManager.D(context), context.getResources(), context);
        this.f18960b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18960b.size();
    }

    public ij.a n(int i11) {
        return this.f18960b.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i11) {
        aVar.k(this.f18960b.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(j.item_softap_select_device, viewGroup, false));
    }
}
