package com.tplink.iot.adapter.quicksetup;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbaseui.base.core.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DiscoveryDevicesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<qp.c> f24546a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f24547b;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f24548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f24549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TextView f24550c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ImageView f24551d;

        public a(@NonNull View view) {
            super(view);
            this.f24548a = (ImageView) view.findViewById(R.id.iv_device_image);
            this.f24549b = (TextView) view.findViewById(R.id.tv_device_category);
            this.f24550c = (TextView) view.findViewById(R.id.tv_device_of_room);
            ImageView imageView = (ImageView) view.findViewById(R.id.iv_device_select);
            this.f24551d = imageView;
            imageView.setImageResource(m.i() ? R.mipmap.ic_add_gray : R.mipmap.ic_blue_add);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(qp.c cVar, View view) {
            if (DiscoveryDevicesAdapter.this.f24547b != null) {
                DiscoveryDevicesAdapter.this.f24547b.Ma(cVar.a());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void l(final qp.c r5) {
            /*
                r4 = this;
                com.tplink.libbasenetwork.bean.TPDiscoverDevice r0 = r5.a()
                if (r0 == 0) goto L33
                com.tplink.libbasenetwork.bean.TPDiscoverDevice r0 = r5.a()
                com.tplink.libtdp.bean.TDPIoTDevice r0 = r0.getTdpIoTDevice()
                com.tplink.libbasenetwork.bean.TPDiscoverDevice r1 = r5.a()
                com.tplinkra.iot.context.DeviceContextImpl r1 = r1.getKasaUdpDevice()
                boolean r2 = r0 instanceof com.tplink.libtdp.bean.TDPCameraDevice
                if (r2 == 0) goto L22
                com.tplink.libtapocameranetwork.bean.ALCameraDevice r1 = new com.tplink.libtapocameranetwork.bean.ALCameraDevice
                com.tplink.libtdp.bean.TDPCameraDevice r0 = (com.tplink.libtdp.bean.TDPCameraDevice) r0
                r1.<init>(r0)
                goto L34
            L22:
                if (r0 == 0) goto L2a
                com.tplink.libtapoiotnetwork.common.ALIoTDevice r1 = new com.tplink.libtapoiotnetwork.common.ALIoTDevice
                r1.<init>(r0)
                goto L34
            L2a:
                if (r1 == 0) goto L33
                com.tplink.libkasanetwork.bean.ALKasaDevice r0 = new com.tplink.libkasanetwork.bean.ALKasaDevice
                r0.<init>(r1)
                r1 = r0
                goto L34
            L33:
                r1 = 0
            L34:
                android.widget.ImageView r0 = r4.f24548a
                android.content.Context r0 = r0.getContext()
                android.widget.ImageView r2 = r4.f24548a
                com.tplink.iot.Utils.iot.q.s(r0, r1, r2)
                com.tplink.libbasenetwork.bean.TPDiscoverDevice r0 = r5.a()
                if (r0 == 0) goto L6f
                java.lang.String r1 = r0.getDeviceModel()
                java.lang.String r1 = com.tplink.iot.Utils.iot.r.g(r1)
                android.widget.TextView r2 = r4.f24549b
                r2.setText(r1)
                android.widget.TextView r1 = r4.f24549b
                android.content.Context r1 = r1.getContext()
                r2 = 1
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r3 = 0
                java.lang.String r0 = r0.getMac()
                r2[r3] = r0
                r0 = 2131957354(0x7f13166a, float:1.955129E38)
                java.lang.String r0 = r1.getString(r0, r2)
                android.widget.TextView r1 = r4.f24550c
                r1.setText(r0)
                goto L7b
            L6f:
                android.widget.TextView r0 = r4.f24549b
                java.lang.String r1 = ""
                r0.setText(r1)
                android.widget.TextView r0 = r4.f24550c
                r0.setText(r1)
            L7b:
                com.tplink.libbasenetwork.bean.TPDiscoverDevice r0 = r5.a()
                if (r0 == 0) goto L8b
                android.widget.ImageView r0 = r4.f24551d
                com.tplink.iot.adapter.quicksetup.a r1 = new com.tplink.iot.adapter.quicksetup.a
                r1.<init>()
                r0.setOnClickListener(r1)
            L8b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.adapter.quicksetup.DiscoveryDevicesAdapter.a.l(qp.c):void");
        }
    }

    public interface b {
        void Ma(@NonNull TPDiscoverDevice tPDiscoverDevice);
    }

    class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f24553a;

        public c(@NonNull View view) {
            super(view);
            this.f24553a = (TextView) view.findViewById(R.id.tv_title);
        }

        public void k(qp.c cVar) {
            this.f24553a.setText(cVar.b());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24546a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f24546a.get(i11).c();
    }

    public void n(b bVar) {
        this.f24547b = bVar;
    }

    public void o(@NonNull List<qp.c> list) {
        this.f24546a.clear();
        this.f24546a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        if (viewHolder instanceof c) {
            ((c) viewHolder).k(this.f24546a.get(i11));
        } else if (viewHolder instanceof a) {
            ((a) viewHolder).l(this.f24546a.get(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 1 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_device, viewGroup, false)) : new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_list_title, viewGroup, false));
    }
}
