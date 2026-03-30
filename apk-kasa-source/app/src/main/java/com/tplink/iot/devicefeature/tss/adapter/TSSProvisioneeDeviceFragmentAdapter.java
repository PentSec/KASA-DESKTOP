package com.tplink.iot.devicefeature.tss.adapter;

import android.annotation.SuppressLint;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.devicefeature.tss.view.TSSProvisioneeDeviceCardFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import rp.a;

/* JADX INFO: compiled from: TSSProvisioneeDeviceFragmentAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0016\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011J\u0014\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\t\u001a\u00020\u0007*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/adapter/TSSProvisioneeDeviceFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "", "getItemId", "itemId", "", "containsItem", "", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "items", "Lpf0/j;", "p", "", "deviceId", "n", "Lrp/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "o", "", "a", "Ljava/util/List;", "mProvisioneeInfoList", "b", "Lrp/a;", "mItemClickListener", "m", "(Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;)J", "fragment", "<init>", "(Landroidx/fragment/app/Fragment;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSProvisioneeDeviceFragmentAdapter extends FragmentStateAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<DeviceProvisioneeInfoResult> mProvisioneeInfoList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a<DeviceProvisioneeInfoResult> mItemClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TSSProvisioneeDeviceFragmentAdapter(Fragment fragment) {
        super(fragment);
        j.h(fragment, "fragment");
        this.mProvisioneeInfoList = new ArrayList();
    }

    private final long m(DeviceProvisioneeInfoResult deviceProvisioneeInfoResult) {
        return deviceProvisioneeInfoResult.getDeviceId().hashCode();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public boolean containsItem(long itemId) {
        Object next;
        Iterator<T> it = this.mProvisioneeInfoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (m((DeviceProvisioneeInfoResult) next) == itemId) {
                break;
            }
        }
        return next != null;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        TSSProvisioneeDeviceCardFragment tSSProvisioneeDeviceCardFragmentA = TSSProvisioneeDeviceCardFragment.INSTANCE.a(this.mProvisioneeInfoList.get(position).getDeviceId());
        a<DeviceProvisioneeInfoResult> aVar = this.mItemClickListener;
        if (aVar != null) {
            tSSProvisioneeDeviceCardFragmentA.Wc(aVar);
        }
        return tSSProvisioneeDeviceCardFragmentA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mProvisioneeInfoList.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return m(this.mProvisioneeInfoList.get(position));
    }

    public final void n(String deviceId) {
        j.h(deviceId, "deviceId");
        Iterator<DeviceProvisioneeInfoResult> it = this.mProvisioneeInfoList.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (j.c(it.next().getDeviceId(), deviceId)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 != -1) {
            this.mProvisioneeInfoList.remove(i11);
            notifyItemRemoved(i11);
        }
    }

    public final void o(a<DeviceProvisioneeInfoResult> listener) {
        j.h(listener, "listener");
        this.mItemClickListener = listener;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void p(List<? extends DeviceProvisioneeInfoResult> items) {
        j.h(items, "items");
        List listQ0 = CollectionsKt___CollectionsKt.q0(items);
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceProvisioneeInfoResult> it = this.mProvisioneeInfoList.iterator();
        while (true) {
            int i11 = 0;
            if (!it.hasNext()) {
                arrayList.addAll(0, listQ0);
                this.mProvisioneeInfoList.clear();
                this.mProvisioneeInfoList.addAll(arrayList);
                notifyDataSetChanged();
                return;
            }
            DeviceProvisioneeInfoResult next = it.next();
            Iterator it2 = listQ0.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i11 = -1;
                    break;
                } else if (j.c(((DeviceProvisioneeInfoResult) it2.next()).getDeviceId(), next.getDeviceId())) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0) {
                arrayList.add((DeviceProvisioneeInfoResult) listQ0.remove(i11));
            }
        }
    }
}
