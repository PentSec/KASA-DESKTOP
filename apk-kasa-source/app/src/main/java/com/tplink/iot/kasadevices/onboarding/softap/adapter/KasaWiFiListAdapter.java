package com.tplink.iot.kasadevices.onboarding.softap.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class KasaWiFiListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f44362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<WirelessScanInfoBean> f44363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f44364c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f44365a;

        a(int i11) {
            this.f44365a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaWiFiListAdapter.this.f44364c != null) {
                KasaWiFiListAdapter.this.f44364c.c(view, this.f44365a);
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f44367a;

        b(int i11) {
            this.f44367a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaWiFiListAdapter.this.f44364c != null) {
                KasaWiFiListAdapter.this.f44364c.c(view, this.f44367a);
            }
        }
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f44369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f44370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f44371c;

        c(View view) {
            super(view);
            this.f44369a = (TextView) view.findViewById(R.id.tv_SSid);
            this.f44370b = (ImageView) view.findViewById(R.id.img_type);
            this.f44371c = (ImageView) view.findViewById(R.id.img_signal);
        }
    }

    public KasaWiFiListAdapter(Context context, List<WirelessScanInfoBean> list) {
        this.f44362a = context;
        this.f44363b = list;
    }

    private boolean n(int i11) {
        List<WirelessScanInfoBean> list = this.f44363b;
        return list == null || i11 >= list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WirelessScanInfoBean> list = this.f44363b;
        if (list == null) {
            return 1;
        }
        return 1 + list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return n(i11) ? 1 : 0;
    }

    public void o(e eVar) {
        this.f44364c = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        c cVar = (c) viewHolder;
        if (n(i11)) {
            cVar.itemView.setAlpha(1.0f);
            cVar.itemView.setClickable(true);
            cVar.itemView.setOnClickListener(new b(i11));
            return;
        }
        WirelessScanInfoBean wirelessScanInfoBean = this.f44363b.get(i11);
        cVar.f44369a.setText(wirelessScanInfoBean.getSsid());
        if ("wep".equalsIgnoreCase(wirelessScanInfoBean.getKeyType())) {
            cVar.f44370b.setVisibility(4);
            cVar.f44371c.setImageResource(R.mipmap.wep);
            cVar.itemView.setAlpha(0.6f);
            cVar.itemView.setClickable(false);
            return;
        }
        cVar.f44370b.setVisibility("none".equalsIgnoreCase(wirelessScanInfoBean.getKeyType()) ? 4 : 0);
        cVar.f44371c.setImageResource(ns.b.a(wirelessScanInfoBean.getSignalLevel()));
        cVar.itemView.setAlpha(1.0f);
        cVar.itemView.setClickable(true);
        cVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(i11 == 0 ? LayoutInflater.from(this.f44362a).inflate(R.layout.layout_kasa_wifi_item, viewGroup, false) : LayoutInflater.from(this.f44362a).inflate(R.layout.layout_kasa_wifi_add_item, viewGroup, false));
    }
}
