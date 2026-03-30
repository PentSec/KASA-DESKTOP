package com.tplink.hellotp.features.onboarding.wifisetup.networklist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bl.e;
import com.tplinkra.iot.devices.common.AccessPoint;
import java.util.List;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f19892c = j.row_item_support_open_network;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f19893d = j.row_item_unsupport_open_network;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f19894e = j.row_item_regular_network;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f19895f = j.row_item_wpa3_network;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f19896g = j.row_item_other_network;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<bl.d> f19897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f19898b;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19899a;

        a(int i11) {
            this.f19899a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iB = ((bl.d) NetworkListAdapter.this.f19897a.get(this.f19899a)).b();
            if (iB == NetworkListAdapter.f19894e) {
                NetworkListAdapter.this.f19898b.e((AccessPoint) ((bl.d) NetworkListAdapter.this.f19897a.get(this.f19899a)).getData());
                return;
            }
            if (iB == NetworkListAdapter.f19893d) {
                NetworkListAdapter.this.f19898b.a();
                return;
            }
            if (iB == NetworkListAdapter.f19892c) {
                NetworkListAdapter.this.f19898b.b((AccessPoint) ((bl.d) NetworkListAdapter.this.f19897a.get(this.f19899a)).getData());
            } else if (iB == NetworkListAdapter.f19895f) {
                NetworkListAdapter.this.f19898b.c();
            } else {
                NetworkListAdapter.this.f19898b.d();
            }
        }
    }

    public NetworkListAdapter(List<bl.d> list, e eVar) {
        this.f19897a = list;
        this.f19898b = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f19897a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f19897a.get(i11).b();
    }

    public void o(List<bl.d> list) {
        this.f19897a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        ((AbstractNetworkViewHolder) viewHolder).k(this.f19897a.get(i11));
        viewHolder.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
        return i11 == f19892c ? new OpenNetworkViewHolder(viewInflate) : i11 == f19893d ? new OpenNetworkUnsupportViewHolder(viewInflate) : i11 == f19894e ? new RegularNetworkViewHolder(viewInflate) : i11 == f19895f ? new Wpa3NetworkViewHolder(viewInflate) : new OtherNetworkViewHolder(viewInflate);
    }
}
