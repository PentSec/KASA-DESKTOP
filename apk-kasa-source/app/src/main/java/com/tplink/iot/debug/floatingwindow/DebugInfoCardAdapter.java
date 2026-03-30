package com.tplink.iot.debug.floatingwindow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemDebugInfoCardBinding;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugInfoCardAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u0014\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugInfoCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoCardAdapter$DebugInfoCardVH;", "", "Lcom/tplink/iot/debug/floatingwindow/h;", "newData", "Lpf0/j;", "o", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "holder", "position", "m", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "", "b", "Ljava/util/List;", "mData", "<init>", "(Landroid/content/Context;)V", "DebugInfoCardVH", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DebugInfoCardAdapter extends RecyclerView.Adapter<DebugInfoCardVH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<h> mData;

    /* JADX INFO: compiled from: DebugInfoCardAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugInfoCardAdapter$DebugInfoCardVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/debug/floatingwindow/h;", "item", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemDebugInfoCardBinding;", "a", "Lcom/tplink/iot/databinding/ItemDebugInfoCardBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/databinding/ItemDebugInfoCardBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class DebugInfoCardVH extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemDebugInfoCardBinding mBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DebugInfoCardVH(ItemDebugInfoCardBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.mBinding = mBinding;
        }

        public final void k(h item) {
            kotlin.jvm.internal.j.h(item, "item");
            this.mBinding.f36289d.setText(item.getCom.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE java.lang.String());
            FrameLayout frameLayout = this.mBinding.f36287b;
            frameLayout.removeAllViews();
            item.d();
            frameLayout.addView(item.a(), new ViewGroup.LayoutParams(-2, -2));
        }
    }

    public DebugInfoCardAdapter(Context mContext) {
        kotlin.jvm.internal.j.h(mContext, "mContext");
        this.mContext = mContext;
        this.mData = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(DebugInfoCardVH holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.k(this.mData.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public DebugInfoCardVH onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemDebugInfoCardBinding itemDebugInfoCardBindingD = ItemDebugInfoCardBinding.d(LayoutInflater.from(this.mContext), parent, false);
        kotlin.jvm.internal.j.g(itemDebugInfoCardBindingD, "inflate(LayoutInflater.f…mContext), parent, false)");
        return new DebugInfoCardVH(itemDebugInfoCardBindingD);
    }

    public final void o(List<? extends h> newData) {
        kotlin.jvm.internal.j.h(newData, "newData");
        this.mData.clear();
        this.mData.addAll(newData);
        notifyDataSetChanged();
    }
}
