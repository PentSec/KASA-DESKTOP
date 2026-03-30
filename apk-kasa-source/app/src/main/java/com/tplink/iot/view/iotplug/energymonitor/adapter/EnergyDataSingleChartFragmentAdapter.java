package com.tplink.iot.view.iotplug.energymonitor.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.iot.view.iotplug.energymonitor.EnergyDataSingleChartFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EnergyDataFragmentAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/adapter/EnergyDataSingleChartFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "", "a", "Ljava/lang/String;", "getMTag", "()Ljava/lang/String;", "mTag", "b", "getMDeviceIdMD5", "mDeviceIdMD5", "c", "Ljava/lang/Integer;", "m", "()Ljava/lang/Integer;", "mItemCount", "Landroidx/fragment/app/FragmentActivity;", "activity", "deviceIdMD5", "tag", "itemCount", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnergyDataSingleChartFragmentAdapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mTag;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Integer mItemCount;

    public /* synthetic */ EnergyDataSingleChartFragmentAdapter(FragmentActivity fragmentActivity, String str, String str2, Integer num, int i11, f fVar) {
        this(fragmentActivity, str, str2, (i11 & 8) != 0 ? null : num);
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        EnergyDataSingleChartFragment.Companion companion = EnergyDataSingleChartFragment.INSTANCE;
        String str = this.mDeviceIdMD5;
        String str2 = this.mTag;
        Integer num = this.mItemCount;
        return companion.a(str, position, str2, num != null ? num.intValue() : 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        String str = this.mTag;
        if (j.c(str, "day_energy")) {
            return 7;
        }
        if (j.c(str, "month_energy")) {
            return 3;
        }
        Integer num = this.mItemCount;
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Integer getMItemCount() {
        return this.mItemCount;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnergyDataSingleChartFragmentAdapter(FragmentActivity activity, String deviceIdMD5, String tag, Integer num) {
        super(activity);
        j.h(activity, "activity");
        j.h(deviceIdMD5, "deviceIdMD5");
        j.h(tag, "tag");
        this.mTag = tag;
        this.mDeviceIdMD5 = deviceIdMD5;
        this.mItemCount = num;
    }
}
