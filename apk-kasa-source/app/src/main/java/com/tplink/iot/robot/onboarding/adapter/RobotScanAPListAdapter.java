package com.tplink.iot.robot.onboarding.adapter;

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

/* JADX INFO: loaded from: classes5.dex */
public class RobotScanAPListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<WirelessScanInfoBean> f47628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f47629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f47630c;

    public interface a {
        void a(WirelessScanInfoBean wirelessScanInfoBean);
    }

    private static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f47631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f47632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f47633c;

        b(View view) {
            super(view);
            this.f47631a = (TextView) view.findViewById(R.id.tv_SSid);
            this.f47632b = (ImageView) view.findViewById(R.id.img_type);
            this.f47633c = (ImageView) view.findViewById(R.id.img_signal);
        }
    }

    public RobotScanAPListAdapter(List<WirelessScanInfoBean> list, boolean z11, a aVar) {
        this.f47628a = list;
        this.f47629b = z11;
        this.f47630c = aVar;
    }

    private boolean o(int i11) {
        List<WirelessScanInfoBean> list = this.f47628a;
        return list == null || i11 >= list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(int i11, View view) {
        a aVar = this.f47630c;
        if (aVar != null) {
            aVar.a(this.f47628a.get(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(int i11, View view) {
        if (this.f47630c != null) {
            List<WirelessScanInfoBean> list = this.f47628a;
            if (list == null || i11 >= list.size()) {
                this.f47630c.a(null);
            } else {
                this.f47630c.a(this.f47628a.get(i11));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WirelessScanInfoBean> list = this.f47628a;
        if (list == null) {
            return 1;
        }
        return 1 + list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return o(i11) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i11) {
        b bVar = (b) viewHolder;
        if (o(i11)) {
            bVar.itemView.setAlpha(1.0f);
            bVar.itemView.setClickable(true);
            bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: gu.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f76770a.q(i11, view);
                }
            });
            return;
        }
        WirelessScanInfoBean wirelessScanInfoBean = this.f47628a.get(i11);
        bVar.f47631a.setText(wirelessScanInfoBean.getSsid());
        if ("wep".equalsIgnoreCase(wirelessScanInfoBean.getKeyType()) && !this.f47629b) {
            bVar.f47632b.setVisibility(4);
            bVar.f47633c.setImageResource(R.mipmap.wep);
            bVar.itemView.setAlpha(0.6f);
            bVar.itemView.setClickable(false);
            return;
        }
        bVar.f47632b.setVisibility("none".equalsIgnoreCase(wirelessScanInfoBean.getKeyType()) ? 4 : 0);
        bVar.f47633c.setImageResource(f.f(wirelessScanInfoBean.getSignalLevel()));
        bVar.itemView.setAlpha(1.0f);
        bVar.itemView.setClickable(true);
        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: gu.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76768a.p(i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(i11 == 0 ? LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_plug_scan_ap_item, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_plug_scan_ap_add_item, viewGroup, false));
    }

    public void r(List<WirelessScanInfoBean> list) {
        this.f47628a = list;
        notifyDataSetChanged();
    }
}
