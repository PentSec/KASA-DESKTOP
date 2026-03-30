package com.tplink.iot.devices.ths.view.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.iot.devices.ths.view.THSComfortConfigFragment;
import com.tplink.iot.kasadevices.kasasensor.view.ComfortConfigKasaStyleFragment;
import com.tplink.libbaseui.base.core.m;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ComfortConfigFragmentAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/devices/ths/view/adapter/ComfortConfigFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "", "a", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "mDeviceIdMD5", "b", "getMTempUnit", "mTempUnit", "Landroidx/fragment/app/FragmentActivity;", "activity", "deviceIdMD5", "tempUnit", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ComfortConfigFragmentAdapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mTempUnit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComfortConfigFragmentAdapter(FragmentActivity activity, String deviceIdMD5, String tempUnit) {
        super(activity);
        j.h(activity, "activity");
        j.h(deviceIdMD5, "deviceIdMD5");
        j.h(tempUnit, "tempUnit");
        this.mDeviceIdMD5 = deviceIdMD5;
        this.mTempUnit = tempUnit;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        return m.i() ? ComfortConfigKasaStyleFragment.INSTANCE.a(position, this.mDeviceIdMD5, this.mTempUnit) : THSComfortConfigFragment.INSTANCE.a(position, this.mDeviceIdMD5, this.mTempUnit);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 2;
    }
}
