package com.tplink.iot.view.group.common;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemGroupFuncFailedDeviceBinding;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: FailedDeviceAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/view/group/common/FailedDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/group/common/FailedDeviceAdapter$FailedDeviceViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "holder", "position", "Lpf0/j;", "m", "getItemCount", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "failedDeviceList", "o", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "b", "Ljava/util/List;", "<init>", "(Landroid/content/Context;)V", "FailedDeviceViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FailedDeviceAdapter extends RecyclerView.Adapter<FailedDeviceViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends BaseALIoTDevice> failedDeviceList;

    /* JADX INFO: compiled from: FailedDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/group/common/FailedDeviceAdapter$FailedDeviceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemGroupFuncFailedDeviceBinding;", "a", "Lcom/tplink/iot/databinding/ItemGroupFuncFailedDeviceBinding;", "itemBinding", "<init>", "(Lcom/tplink/iot/databinding/ItemGroupFuncFailedDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class FailedDeviceViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemGroupFuncFailedDeviceBinding itemBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedDeviceViewHolder(ItemGroupFuncFailedDeviceBinding itemBinding) {
            super(itemBinding.getRoot());
            j.h(itemBinding, "itemBinding");
            this.itemBinding = itemBinding;
        }

        public final void k(BaseALIoTDevice baseALIoTDevice) {
            j.h(baseALIoTDevice, "baseALIoTDevice");
            this.itemBinding.f36348a.setContent(baseALIoTDevice.getDeviceName());
        }
    }

    public FailedDeviceAdapter(Context context) {
        j.h(context, "context");
        this.context = context;
        this.failedDeviceList = r.i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.failedDeviceList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(FailedDeviceViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.k(this.failedDeviceList.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public FailedDeviceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemGroupFuncFailedDeviceBinding itemGroupFuncFailedDeviceBindingD = ItemGroupFuncFailedDeviceBinding.d(LayoutInflater.from(this.context), parent, false);
        j.g(itemGroupFuncFailedDeviceBindingD, "inflate(\n               …(context), parent, false)");
        return new FailedDeviceViewHolder(itemGroupFuncFailedDeviceBindingD);
    }

    public final void o(List<? extends BaseALIoTDevice> failedDeviceList) {
        j.h(failedDeviceList, "failedDeviceList");
        this.failedDeviceList = failedDeviceList;
        notifyDataSetChanged();
    }
}
