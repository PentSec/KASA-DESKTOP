package com.tplink.iot.devicefeature.tss.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.databinding.ItemTssProvisioneeDeviceBinding;
import com.tplink.iot.devicefeature.tss.adapter.TSSProvisioneeDeviceAdapter;
import com.tplink.iot.devicefeature.tss.utils.TSSUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import rp.a;

/* JADX INFO: compiled from: TSSProvisioneeDeviceAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/adapter/TSSProvisioneeDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/devicefeature/tss/adapter/TSSProvisioneeDeviceAdapter$TSSProvisioneeDeviceViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "o", "getItemCount", "", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "a", "Ljava/util/List;", "mItems", "Lrp/a;", "b", "Lrp/a;", "mItemClickListener", "<init>", "()V", "TSSProvisioneeDeviceViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSProvisioneeDeviceAdapter extends RecyclerView.Adapter<TSSProvisioneeDeviceViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<DeviceProvisioneeInfoResult> mItems = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a<DeviceProvisioneeInfoResult> mItemClickListener;

    /* JADX INFO: compiled from: TSSProvisioneeDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/adapter/TSSProvisioneeDeviceAdapter$TSSProvisioneeDeviceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "item", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/ItemTssProvisioneeDeviceBinding;", "a", "Lcom/tplink/iot/databinding/ItemTssProvisioneeDeviceBinding;", "getBinding", "()Lcom/tplink/iot/databinding/ItemTssProvisioneeDeviceBinding;", "binding", "<init>", "(Lcom/tplink/iot/devicefeature/tss/adapter/TSSProvisioneeDeviceAdapter;Lcom/tplink/iot/databinding/ItemTssProvisioneeDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class TSSProvisioneeDeviceViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemTssProvisioneeDeviceBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TSSProvisioneeDeviceAdapter f39508b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TSSProvisioneeDeviceViewHolder(TSSProvisioneeDeviceAdapter tSSProvisioneeDeviceAdapter, ItemTssProvisioneeDeviceBinding binding) {
            super(binding.getRoot());
            j.h(binding, "binding");
            this.f39508b = tSSProvisioneeDeviceAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(TSSProvisioneeDeviceViewHolder this$0, TSSProvisioneeDeviceAdapter this$1, View view) {
            a aVar;
            j.h(this$0, "this$0");
            j.h(this$1, "this$1");
            int bindingAdapterPosition = this$0.getBindingAdapterPosition();
            boolean z11 = false;
            if (bindingAdapterPosition >= 0 && bindingAdapterPosition < this$1.mItems.size()) {
                z11 = true;
            }
            if (!z11 || (aVar = this$1.mItemClickListener) == null) {
                return;
            }
            aVar.T4(this$1.mItems.get(bindingAdapterPosition));
        }

        public final void l(DeviceProvisioneeInfoResult item) {
            j.h(item, "item");
            TSSUtils tSSUtils = TSSUtils.f39511a;
            this.binding.f36817a.setImageResource(tSSUtils.g(item));
            this.binding.f36818b.setText(tSSUtils.f(item));
            View view = this.itemView;
            final TSSProvisioneeDeviceAdapter tSSProvisioneeDeviceAdapter = this.f39508b;
            view.setOnClickListener(new View.OnClickListener() { // from class: sq.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TSSProvisioneeDeviceAdapter.TSSProvisioneeDeviceViewHolder.m(this.f89433a, tSSProvisioneeDeviceAdapter, view2);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(TSSProvisioneeDeviceViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.l(this.mItems.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public TSSProvisioneeDeviceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemTssProvisioneeDeviceBinding itemTssProvisioneeDeviceBindingD = ItemTssProvisioneeDeviceBinding.d(LayoutInflater.from(parent.getContext()), parent, false);
        j.g(itemTssProvisioneeDeviceBindingD, "inflate(\n            Lay…          false\n        )");
        return new TSSProvisioneeDeviceViewHolder(this, itemTssProvisioneeDeviceBindingD);
    }
}
