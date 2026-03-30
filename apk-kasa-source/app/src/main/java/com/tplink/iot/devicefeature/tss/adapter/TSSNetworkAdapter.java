package com.tplink.iot.devicefeature.tss.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.databinding.ItemTssProvisionerNetworkBinding;
import com.tplink.iot.devicefeature.tss.adapter.TSSNetworkAdapter;
import gp.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TSSNetworkAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0016\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/adapter/TSSNetworkAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/devicefeature/tss/adapter/TSSNetworkAdapter$TSSNetworkViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "holder", "position", "Lpf0/j;", "n", "getItemCount", "", "", "items", "q", "Lgp/d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "p", "", "a", "Ljava/util/List;", "mItems", "b", "Lgp/d;", "mItemClickListener", "<init>", "()V", "TSSNetworkViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSNetworkAdapter extends RecyclerView.Adapter<TSSNetworkViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<String> mItems = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private d mItemClickListener;

    /* JADX INFO: compiled from: TSSNetworkAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/adapter/TSSNetworkAdapter$TSSNetworkViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/ItemTssProvisionerNetworkBinding;", "a", "Lcom/tplink/iot/databinding/ItemTssProvisionerNetworkBinding;", "getBinding", "()Lcom/tplink/iot/databinding/ItemTssProvisionerNetworkBinding;", "binding", "<init>", "(Lcom/tplink/iot/devicefeature/tss/adapter/TSSNetworkAdapter;Lcom/tplink/iot/databinding/ItemTssProvisionerNetworkBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class TSSNetworkViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemTssProvisionerNetworkBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TSSNetworkAdapter f39504b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TSSNetworkViewHolder(TSSNetworkAdapter tSSNetworkAdapter, ItemTssProvisionerNetworkBinding binding) {
            super(binding.getRoot());
            j.h(binding, "binding");
            this.f39504b = tSSNetworkAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(TSSNetworkAdapter this$0, TSSNetworkViewHolder this$1, View view) {
            j.h(this$0, "this$0");
            j.h(this$1, "this$1");
            d dVar = this$0.mItemClickListener;
            if (dVar != null) {
                dVar.c(this$1.itemView, this$1.getBindingAdapterPosition());
            }
        }

        public final void l(String name) {
            j.h(name, "name");
            this.binding.f36824b.setText(name);
            View view = this.itemView;
            final TSSNetworkAdapter tSSNetworkAdapter = this.f39504b;
            view.setOnClickListener(new View.OnClickListener() { // from class: sq.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TSSNetworkAdapter.TSSNetworkViewHolder.m(tSSNetworkAdapter, this, view2);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(TSSNetworkViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.l(this.mItems.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public TSSNetworkViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemTssProvisionerNetworkBinding itemTssProvisionerNetworkBindingD = ItemTssProvisionerNetworkBinding.d(LayoutInflater.from(parent.getContext()), parent, false);
        j.g(itemTssProvisionerNetworkBindingD, "inflate(\n            Lay…          false\n        )");
        return new TSSNetworkViewHolder(this, itemTssProvisionerNetworkBindingD);
    }

    public final void p(d listener) {
        j.h(listener, "listener");
        this.mItemClickListener = listener;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void q(List<String> items) {
        j.h(items, "items");
        this.mItems.clear();
        this.mItems.addAll(items);
        notifyDataSetChanged();
    }
}
