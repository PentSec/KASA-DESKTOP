package com.tplink.iot.devices.featuredactions.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.ItemFeaturedActionChooseBinding;
import com.tplink.iot.devices.featuredactions.adapter.FeaturedActionChooseAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import xq.e;
import yq.FeaturedActionChooseItem;

/* JADX INFO: compiled from: FeaturedActionChooseAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001$B\u000f\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u001c\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001c\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006%"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionChooseAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionChooseAdapter$FeaturedActionChooseVH;", "", "getItemCount", "Landroid/view/ViewGroup;", "parent", "viewType", "o", "holder", "position", "Lpf0/j;", "n", "", "Lyq/b;", "newData", "q", "Lxq/e;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "p", "", "a", "Ljava/util/List;", "mData", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "mLayoutInflater", "c", "Lxq/e;", "mChooseListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "FeaturedActionChooseVH", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FeaturedActionChooseAdapter extends RecyclerView.Adapter<FeaturedActionChooseVH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<FeaturedActionChooseItem> mData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private e mChooseListener;

    /* JADX INFO: compiled from: FeaturedActionChooseAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionChooseAdapter$FeaturedActionChooseVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lyq/b;", "item", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/ItemFeaturedActionChooseBinding;", "a", "Lcom/tplink/iot/databinding/ItemFeaturedActionChooseBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/devices/featuredactions/adapter/FeaturedActionChooseAdapter;Lcom/tplink/iot/databinding/ItemFeaturedActionChooseBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class FeaturedActionChooseVH extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemFeaturedActionChooseBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FeaturedActionChooseAdapter f39918b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeaturedActionChooseVH(FeaturedActionChooseAdapter featuredActionChooseAdapter, ItemFeaturedActionChooseBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f39918b = featuredActionChooseAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(FeaturedActionChooseAdapter this$0, FeaturedActionChooseItem item, View view) {
            j.h(this$0, "this$0");
            j.h(item, "$item");
            e eVar = this$0.mChooseListener;
            if (eVar != null) {
                eVar.U7(item);
            }
        }

        public final void l(final FeaturedActionChooseItem item) {
            j.h(item, "item");
            this.mBinding.f(item);
            CardView cardView = this.mBinding.f36315b;
            final FeaturedActionChooseAdapter featuredActionChooseAdapter = this.f39918b;
            cardView.setOnClickListener(new View.OnClickListener() { // from class: xq.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeaturedActionChooseAdapter.FeaturedActionChooseVH.m(featuredActionChooseAdapter, item, view);
                }
            });
            this.mBinding.executePendingBindings();
        }
    }

    public FeaturedActionChooseAdapter(Context context) {
        j.h(context, "context");
        this.mData = new ArrayList();
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(FeaturedActionChooseVH holder, int i11) {
        j.h(holder, "holder");
        holder.l(this.mData.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public FeaturedActionChooseVH onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemFeaturedActionChooseBinding itemFeaturedActionChooseBindingD = ItemFeaturedActionChooseBinding.d(this.mLayoutInflater, parent, false);
        j.g(itemFeaturedActionChooseBindingD, "inflate(mLayoutInflater, parent, false)");
        return new FeaturedActionChooseVH(this, itemFeaturedActionChooseBindingD);
    }

    public final void p(e listener) {
        j.h(listener, "listener");
        this.mChooseListener = listener;
    }

    public final void q(List<FeaturedActionChooseItem> newData) {
        j.h(newData, "newData");
        this.mData.clear();
        this.mData.addAll(newData);
        notifyDataSetChanged();
    }
}
