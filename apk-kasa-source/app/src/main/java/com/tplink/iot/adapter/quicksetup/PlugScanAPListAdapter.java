package com.tplink.iot.adapter.quicksetup;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.view.quicksetup.base.f;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class PlugScanAPListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<WirelessScanInfoBean> f24575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f24576c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24577a;

        a(int i11) {
            this.f24577a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlugScanAPListAdapter.this.f24576c != null) {
                PlugScanAPListAdapter.this.f24576c.c(view, this.f24577a);
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24579a;

        b(int i11) {
            this.f24579a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PlugScanAPListAdapter.this.f24576c != null) {
                PlugScanAPListAdapter.this.f24576c.c(view, this.f24579a);
            }
        }
    }

    private class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f24583c;

        c(View view) {
            super(view);
            this.f24581a = (TextView) view.findViewById(R.id.tv_SSid);
            this.f24582b = (ImageView) view.findViewById(R.id.img_type);
            this.f24583c = (ImageView) view.findViewById(R.id.img_signal);
        }
    }

    public PlugScanAPListAdapter(Context context, List<WirelessScanInfoBean> list) {
        this.f24574a = context;
        this.f24575b = list;
    }

    private boolean n(int i11) {
        List<WirelessScanInfoBean> list = this.f24575b;
        return list == null || i11 >= list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WirelessScanInfoBean> list = this.f24575b;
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
        this.f24576c = eVar;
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
        WirelessScanInfoBean wirelessScanInfoBean = this.f24575b.get(i11);
        cVar.f24581a.setText(wirelessScanInfoBean.getSsid());
        if ("wep".equalsIgnoreCase(wirelessScanInfoBean.getKeyType())) {
            cVar.f24582b.setVisibility(4);
            cVar.f24583c.setImageResource(R.mipmap.wep);
            cVar.itemView.setAlpha(0.6f);
            cVar.itemView.setClickable(false);
            return;
        }
        cVar.f24582b.setVisibility("none".equalsIgnoreCase(wirelessScanInfoBean.getKeyType()) ? 4 : 0);
        cVar.f24583c.setImageResource(f.f(wirelessScanInfoBean.getSignalLevel()));
        cVar.itemView.setAlpha(1.0f);
        cVar.itemView.setClickable(true);
        cVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new c(i11 == 0 ? LayoutInflater.from(this.f24574a).inflate(R.layout.layout_plug_scan_ap_item, viewGroup, false) : LayoutInflater.from(this.f24574a).inflate(R.layout.layout_plug_scan_ap_add_item, viewGroup, false));
    }
}
