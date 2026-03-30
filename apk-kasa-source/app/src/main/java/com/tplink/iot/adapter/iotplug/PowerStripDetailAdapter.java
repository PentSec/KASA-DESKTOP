package com.tplink.iot.adapter.iotplug;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.iot.devices.powerstrip.view.PowerStripChildBulbFragment;
import com.tplink.iot.devices.powerstrip.view.PowerStripChildPlugFragment;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripDetailAdapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<BaseALIoTDevice> f24410a;

    public PowerStripDetailAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.f24410a = new ArrayList();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i11) {
        BaseALIoTDevice baseALIoTDevice = this.f24410a.get(i11);
        return baseALIoTDevice.isBulb() ? PowerStripChildBulbFragment.Tc(baseALIoTDevice.getDeviceIdMD5(), baseALIoTDevice.getOriginalDeviceIdMD5()) : PowerStripChildPlugFragment.Uc(baseALIoTDevice.getDeviceIdMD5(), baseALIoTDevice.getOriginalDeviceIdMD5());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24410a.size();
    }

    public void m(List<BaseALIoTDevice> list) {
        this.f24410a.clear();
        this.f24410a.addAll(list);
        notifyDataSetChanged();
    }
}
