package com.tplink.iot.adapter.quicksetup;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.view.quicksetup.base.f;
import com.tplink.kasa_android.R;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class BulbSSIDAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ScanResult> f24539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f24540c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.ViewHolder f24541a;

        a(RecyclerView.ViewHolder viewHolder) {
            this.f24541a = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BulbSSIDAdapter.this.f24540c != null) {
                BulbSSIDAdapter.this.f24540c.c(view, this.f24541a.getAdapterPosition());
            }
        }
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24544b;

        b(View view) {
            super(view);
            this.f24543a = (TextView) view.findViewById(R.id.tv_SSid);
            this.f24544b = (ImageView) view.findViewById(R.id.img_signal);
        }
    }

    public BulbSSIDAdapter(Context context, List<ScanResult> list) {
        this.f24538a = context;
        this.f24539b = list;
    }

    private int n(int i11) {
        return f.f(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ScanResult> list = this.f24539b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void o(e eVar) {
        this.f24540c = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        b bVar = (b) viewHolder;
        ScanResult scanResult = this.f24539b.get(i11);
        bVar.f24543a.setText(scanResult.SSID);
        bVar.f24544b.setImageResource(n(WifiManager.calculateSignalLevel(scanResult.level, 4)));
        bVar.itemView.setOnClickListener(new a(viewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f24538a).inflate(R.layout.item_bulb_ssid_layout, viewGroup, false));
    }
}
