package com.tplink.iot.devicefeature.autodiscovery.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.iot.databinding.ItemTssProvisioneeDeviceBinding;
import com.tplink.iot.devicefeature.autodiscovery.adapter.AutoDiscoveryDeviceAdapter;
import com.tplink.iot.devicefeature.tss.utils.TSSUtils;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtdp.bean.TDPIoTDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kq.a;
import kq.b;
import kq.c;
import kq.d;

/* JADX INFO: compiled from: AutoDiscoveryDeviceAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0016\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007J\u0014\u0010\u0013\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/devicefeature/autodiscovery/adapter/AutoDiscoveryDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/devicefeature/autodiscovery/adapter/AutoDiscoveryDeviceAdapter$AutoDiscoveryDeviceDeviceViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "o", "getItemCount", "", "Lkq/a;", "items", "r", "Lrp/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "q", "", "a", "Ljava/util/List;", "mItems", "b", "Lrp/a;", "mItemClickListener", "<init>", "()V", "AutoDiscoveryDeviceDeviceViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoDiscoveryDeviceAdapter extends RecyclerView.Adapter<AutoDiscoveryDeviceDeviceViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<a> mItems = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private rp.a<a> mItemClickListener;

    /* JADX INFO: compiled from: AutoDiscoveryDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006H\u0002J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/devicefeature/autodiscovery/adapter/AutoDiscoveryDeviceAdapter$AutoDiscoveryDeviceDeviceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkq/d;", "item", "Lpf0/j;", "o", "Lkq/c;", "n", "Lkq/a;", "l", "Lcom/tplink/iot/databinding/ItemTssProvisioneeDeviceBinding;", "a", "Lcom/tplink/iot/databinding/ItemTssProvisioneeDeviceBinding;", "getBinding", "()Lcom/tplink/iot/databinding/ItemTssProvisioneeDeviceBinding;", "binding", "<init>", "(Lcom/tplink/iot/devicefeature/autodiscovery/adapter/AutoDiscoveryDeviceAdapter;Lcom/tplink/iot/databinding/ItemTssProvisioneeDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class AutoDiscoveryDeviceDeviceViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemTssProvisioneeDeviceBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AutoDiscoveryDeviceAdapter f39290b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AutoDiscoveryDeviceDeviceViewHolder(AutoDiscoveryDeviceAdapter autoDiscoveryDeviceAdapter, ItemTssProvisioneeDeviceBinding binding) {
            super(binding.getRoot());
            j.h(binding, "binding");
            this.f39290b = autoDiscoveryDeviceAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(AutoDiscoveryDeviceDeviceViewHolder this$0, AutoDiscoveryDeviceAdapter this$1, View view) {
            rp.a aVar;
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

        private final void n(c cVar) {
            TDPIoTDevice tdpIoTDevice = cVar.getTdpIoTDevice();
            BaseALIoTDevice aLCameraDevice = tdpIoTDevice instanceof TDPCameraDevice ? new ALCameraDevice((TDPCameraDevice) tdpIoTDevice) : new ALIoTDevice(tdpIoTDevice);
            this.binding.f36817a.setImageResource(lq.a.c(aLCameraDevice));
            this.binding.f36818b.setText(lq.a.a(aLCameraDevice));
        }

        private final void o(d dVar) {
            DeviceProvisioneeInfoResult provisioneeInfo = dVar.getProvisioneeInfo();
            TSSUtils tSSUtils = TSSUtils.f39511a;
            this.binding.f36817a.setImageResource(tSSUtils.g(provisioneeInfo));
            this.binding.f36818b.setText(tSSUtils.f(provisioneeInfo));
        }

        public final void l(a item) {
            j.h(item, "item");
            if (item instanceof d) {
                o((d) item);
            } else if (item instanceof c) {
                n((c) item);
            }
            View view = this.itemView;
            final AutoDiscoveryDeviceAdapter autoDiscoveryDeviceAdapter = this.f39290b;
            view.setOnClickListener(new View.OnClickListener() { // from class: jq.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AutoDiscoveryDeviceAdapter.AutoDiscoveryDeviceDeviceViewHolder.m(this.f80262a, autoDiscoveryDeviceAdapter, view2);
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
    public void onBindViewHolder(AutoDiscoveryDeviceDeviceViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.l(this.mItems.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AutoDiscoveryDeviceDeviceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemTssProvisioneeDeviceBinding itemTssProvisioneeDeviceBindingD = ItemTssProvisioneeDeviceBinding.d(LayoutInflater.from(parent.getContext()), parent, false);
        j.g(itemTssProvisioneeDeviceBindingD, "inflate(\n            Lay…          false\n        )");
        return new AutoDiscoveryDeviceDeviceViewHolder(this, itemTssProvisioneeDeviceBindingD);
    }

    public final void q(rp.a<a> listener) {
        j.h(listener, "listener");
        this.mItemClickListener = listener;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void r(List<? extends a> items) {
        j.h(items, "items");
        List listQ0 = CollectionsKt___CollectionsKt.q0(items);
        ArrayList arrayList = new ArrayList();
        Iterator<a> it = this.mItems.iterator();
        while (true) {
            int i11 = 0;
            if (!it.hasNext()) {
                arrayList.addAll(0, listQ0);
                this.mItems.clear();
                this.mItems.addAll(arrayList);
                notifyDataSetChanged();
                return;
            }
            a next = it.next();
            Iterator it2 = listQ0.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i11 = -1;
                    break;
                } else if (b.a((a) it2.next(), next)) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0) {
                arrayList.add((a) listQ0.remove(i11));
            }
        }
    }
}
