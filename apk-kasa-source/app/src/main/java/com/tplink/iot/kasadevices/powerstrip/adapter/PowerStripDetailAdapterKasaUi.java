package com.tplink.iot.kasadevices.powerstrip.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.iot.kasadevices.powerstrip.view.PowerStripChildPlugFragmentKasaUi;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PowerStripDetailAdapterKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0014\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/kasadevices/powerstrip/adapter/PowerStripDetailAdapterKasaUi;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "newData", "Lpf0/j;", "m", "Landroidx/fragment/app/FragmentActivity;", "a", "Landroidx/fragment/app/FragmentActivity;", "getFragmentActivity", "()Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "", "b", "Ljava/util/List;", "mDevices", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerStripDetailAdapterKasaUi extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FragmentActivity fragmentActivity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<BaseALIoTDevice> mDevices;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerStripDetailAdapterKasaUi(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        j.h(fragmentActivity, "fragmentActivity");
        this.fragmentActivity = fragmentActivity;
        this.mDevices = new ArrayList();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        BaseALIoTDevice baseALIoTDevice = this.mDevices.get(position);
        PowerStripChildPlugFragmentKasaUi.Companion companion = PowerStripChildPlugFragmentKasaUi.INSTANCE;
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        j.g(deviceIdMD5, "baseALIoTDevice.deviceIdMD5");
        String originalDeviceIdMD5 = baseALIoTDevice.getOriginalDeviceIdMD5();
        j.g(originalDeviceIdMD5, "baseALIoTDevice.originalDeviceIdMD5");
        return companion.a(deviceIdMD5, originalDeviceIdMD5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDevices.size();
    }

    public final void m(List<? extends BaseALIoTDevice> newData) {
        j.h(newData, "newData");
        this.mDevices.clear();
        this.mDevices.addAll(newData);
        notifyDataSetChanged();
    }
}
