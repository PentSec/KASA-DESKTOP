package com.tplink.iot.kasadevices.kasatrv.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DayHistoryDataFragment;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110MonthYearHistoryFragment;
import kotlin.Metadata;

/* JADX INFO: compiled from: Ke110HistoryDataFragmentAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/Ke110HistoryDataFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "", "a", "Ljava/lang/String;", "getMDeviceIdMD5", "()Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/fragment/app/FragmentActivity;", "activity", "deviceIdMD5", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class Ke110HistoryDataFragmentAdapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ke110HistoryDataFragmentAdapter(FragmentActivity activity, String deviceIdMD5) {
        super(activity);
        kotlin.jvm.internal.j.h(activity, "activity");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        return position == 0 ? KasaTRVKe110DayHistoryDataFragment.INSTANCE.a(this.mDeviceIdMD5) : KasaTRVKe110MonthYearHistoryFragment.INSTANCE.a(position, this.mDeviceIdMD5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 3;
    }
}
