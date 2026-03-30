package com.tplink.iot.aclauth.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bg0.d;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.databinding.ItemAclAuthDeviceBinding;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import fg0.j;
import g80.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import n7.b;

/* JADX INFO: compiled from: AclAuthDeviceAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0016\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/aclauth/adapter/AclAuthDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/aclauth/adapter/AclAuthDeviceAdapter$AclAuthDeviceViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "o", "getItemCount", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "items", "q", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "a", "Lbg0/d;", "n", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "", "b", "Ljava/util/List;", "mItems", "<init>", "()V", "AclAuthDeviceViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AclAuthDeviceAdapter extends RecyclerView.Adapter<AclAuthDeviceViewHolder> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f23606c = {m.h(new PropertyReference1Impl(AclAuthDeviceAdapter.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d mTPIoTClientManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<ThingInfo> mItems;

    /* JADX INFO: compiled from: AclAuthDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/aclauth/adapter/AclAuthDeviceAdapter$AclAuthDeviceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "thingInfo", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemAclAuthDeviceBinding;", "a", "Lcom/tplink/iot/databinding/ItemAclAuthDeviceBinding;", "getBinding", "()Lcom/tplink/iot/databinding/ItemAclAuthDeviceBinding;", "binding", "<init>", "(Lcom/tplink/iot/aclauth/adapter/AclAuthDeviceAdapter;Lcom/tplink/iot/databinding/ItemAclAuthDeviceBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class AclAuthDeviceViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemAclAuthDeviceBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AclAuthDeviceAdapter f23610b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AclAuthDeviceViewHolder(AclAuthDeviceAdapter aclAuthDeviceAdapter, ItemAclAuthDeviceBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f23610b = aclAuthDeviceAdapter;
            this.binding = binding;
        }

        public final void k(ThingInfo thingInfo) {
            kotlin.jvm.internal.j.h(thingInfo, "thingInfo");
            BaseALIoTDevice baseALIoTDeviceS1 = this.f23610b.n().s1(w.a(thingInfo.getThingName()));
            if (baseALIoTDeviceS1 == null) {
                baseALIoTDeviceS1 = r.a(thingInfo);
            }
            kotlin.jvm.internal.j.g(baseALIoTDeviceS1, "mTPIoTClientManager.getI…eFromThingInfo(thingInfo)");
            this.binding.f36119b.setText(q.f(this.itemView.getContext(), baseALIoTDeviceS1));
            q.t(this.itemView.getContext(), baseALIoTDeviceS1, this.binding.f36118a);
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/aclauth/adapter/AclAuthDeviceAdapter$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<Object, TPIoTClientManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TPIoTClientManager mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager, java.lang.Object, s7.a] */
        public a(b bVar) {
            ?? A = s7.b.a(bVar, TPIoTClientManager.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TPIoTClientManager getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    public AclAuthDeviceAdapter() {
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mTPIoTClientManager = new a(aVarG);
        this.mItems = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TPIoTClientManager n() {
        return (TPIoTClientManager) this.mTPIoTClientManager.getValue(this, f23606c[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AclAuthDeviceViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.k(this.mItems.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AclAuthDeviceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemAclAuthDeviceBinding itemAclAuthDeviceBindingD = ItemAclAuthDeviceBinding.d(LayoutInflater.from(parent.getContext()), parent, false);
        kotlin.jvm.internal.j.g(itemAclAuthDeviceBindingD, "inflate(\n            Lay…          false\n        )");
        return new AclAuthDeviceViewHolder(this, itemAclAuthDeviceBindingD);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void q(List<? extends ThingInfo> items) {
        kotlin.jvm.internal.j.h(items, "items");
        this.mItems.clear();
        this.mItems.addAll(items);
        notifyDataSetChanged();
    }
}
