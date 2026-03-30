package com.tplink.iot.view.ipcamera.onboardingv2;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemCameraSsidLayoutBinding;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSSIDAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<ScanResult> f51958a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f51959b;

    public interface a {
        void a(String str);
    }

    static class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ItemCameraSsidLayoutBinding f51960a;

        b(View view) {
            super(view);
        }

        void l(ItemCameraSsidLayoutBinding itemCameraSsidLayoutBinding) {
            this.f51960a = itemCameraSsidLayoutBinding;
        }

        void m(View.OnClickListener onClickListener) {
            this.f51960a.d(onClickListener);
        }

        void n(String str) {
            this.f51960a.e(str);
        }
    }

    public CameraSSIDAdapter(a aVar) {
        this.f51959b = aVar;
    }

    private int n(int i11) {
        int iCalculateSignalLevel = WifiManager.calculateSignalLevel(i11, 100);
        if (iCalculateSignalLevel < 35) {
            return 1;
        }
        return iCalculateSignalLevel < 70 ? 2 : 3;
    }

    private int o(int i11) {
        return com.tplink.iot.view.quicksetup.base.f.f(n(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(int i11, View view) {
        this.f51959b.a(this.f51958a.get(i11).SSID);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f51958a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i11) {
        b bVar = (b) viewHolder;
        ScanResult scanResult = this.f51958a.get(i11);
        bVar.n(scanResult.SSID);
        bVar.f51960a.f36238a.setImageResource(o(scanResult.level));
        bVar.m(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52129a.p(i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        ItemCameraSsidLayoutBinding itemCameraSsidLayoutBinding = (ItemCameraSsidLayoutBinding) DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.item_camera_ssid_layout, viewGroup, false);
        b bVar = new b(itemCameraSsidLayoutBinding.getRoot());
        bVar.l(itemCameraSsidLayoutBinding);
        return bVar;
    }

    public void q(List<ScanResult> list) {
        this.f51958a = list;
    }
}
