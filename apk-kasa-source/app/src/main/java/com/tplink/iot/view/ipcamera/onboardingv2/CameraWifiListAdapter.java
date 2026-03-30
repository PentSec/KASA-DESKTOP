package com.tplink.iot.view.ipcamera.onboardingv2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemCameraSsidLayoutBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.Wifi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraWifiListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Wifi> f51972a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f51973b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f51974c;

    public interface a {
        void a(Wifi wifi);
    }

    static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ItemCameraSsidLayoutBinding f51975a;

        b(View view) {
            super(view);
        }

        void l(ItemCameraSsidLayoutBinding itemCameraSsidLayoutBinding) {
            this.f51975a = itemCameraSsidLayoutBinding;
        }

        void m(View.OnClickListener onClickListener) {
            this.f51975a.d(onClickListener);
        }

        void n(String str) {
            this.f51975a.e(str);
        }
    }

    public CameraWifiListAdapter(a aVar) {
        this.f51974c = aVar;
    }

    private int o(int i11) {
        return com.tplink.iot.view.quicksetup.base.f.f(i11);
    }

    private boolean p(int i11) {
        List<Wifi> list = this.f51972a;
        return list == null || i11 >= list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(int i11, View view) {
        this.f51974c.a(this.f51972a.get(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(View view) {
        a aVar = this.f51974c;
        if (aVar != null) {
            aVar.a(null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Wifi> list = this.f51972a;
        if (list == null) {
            return 1;
        }
        return 1 + list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return p(i11) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i11) {
        b bVar = (b) viewHolder;
        if (p(i11)) {
            bVar.itemView.setAlpha(1.0f);
            bVar.itemView.setClickable(true);
            bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.k1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f52067a.r(view);
                }
            });
            return;
        }
        Wifi wifi = this.f51972a.get(i11);
        bVar.n(wifi.getSsid());
        boolean z11 = !this.f51973b ? (wifi.isWEP() || wifi.isWPA3()) ? false : true : !wifi.isWEP();
        bVar.f51975a.f36241d.setEnabled(z11);
        bVar.f51975a.f36241d.setAlpha(z11 ? 1.0f : 0.3f);
        bVar.f51975a.f36238a.setImageResource(z11 ? o(wifi.getRssi()) : wifi.isWEP() ? R.mipmap.wep : R.mipmap.icon_wpa3_disabled);
        bVar.f51975a.f36239b.setVisibility((wifi.getAuth() == 0 || wifi.getAuth() == 1) ? 4 : 0);
        bVar.itemView.setClickable(true);
        bVar.m(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52063a.q(i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i11 != 0) {
            return new b(layoutInflaterFrom.inflate(R.layout.layout_plug_scan_ap_add_item, viewGroup, false));
        }
        ItemCameraSsidLayoutBinding itemCameraSsidLayoutBinding = (ItemCameraSsidLayoutBinding) DataBindingUtil.inflate(layoutInflaterFrom, R.layout.item_camera_ssid_layout, viewGroup, false);
        b bVar = new b(itemCameraSsidLayoutBinding.getRoot());
        bVar.l(itemCameraSsidLayoutBinding);
        return bVar;
    }

    public void s(List<Wifi> list) {
        this.f51972a = list;
    }

    public void t(boolean z11) {
        this.f51973b = z11;
    }
}
