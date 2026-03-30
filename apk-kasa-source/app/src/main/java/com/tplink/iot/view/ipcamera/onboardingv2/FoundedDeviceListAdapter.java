package com.tplink.iot.view.ipcamera.onboardingv2;

import android.app.Application;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ViewFoundedDeviceItemBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtdp.bean.TDPCameraDevice;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FoundedDeviceListAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<TDPCameraDevice> f52004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Application f52006c;

    static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ViewFoundedDeviceItemBinding f52007a;

        public a(View view) {
            super(view);
        }

        void l(ViewFoundedDeviceItemBinding viewFoundedDeviceItemBinding) {
            this.f52007a = viewFoundedDeviceItemBinding;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(TDPCameraDevice tDPCameraDevice, int i11, View view) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f52004a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i11) {
        a aVar = (a) viewHolder;
        final TDPCameraDevice tDPCameraDevice = this.f52004a.get(i11);
        aVar.f52007a.d(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.f2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52050a.n(tDPCameraDevice, i11, view);
            }
        });
        if (this.f52005b == i11) {
            aVar.f52007a.f38695a.setChecked(true);
        } else {
            aVar.f52007a.f38695a.setChecked(false);
        }
        aVar.f52007a.f38697c.setText(String.format("%s%s", this.f52006c.getText(R.string.onboarding_new_ipc_mac_hint), tDPCameraDevice.getMac()));
        aVar.f52007a.f38698d.setText(tDPCameraDevice.getDeviceName());
        aVar.f52007a.f38696b.setImageResource(vv.c.j(DeviceModel.fromValue(tDPCameraDevice.getDeviceModel())));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        ViewFoundedDeviceItemBinding viewFoundedDeviceItemBinding = (ViewFoundedDeviceItemBinding) DataBindingUtil.inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.view_founded_device_item, viewGroup, false);
        a aVar = new a(viewFoundedDeviceItemBinding.getRoot());
        aVar.l(viewFoundedDeviceItemBinding);
        return aVar;
    }
}
