package com.tplink.iot.debug.floatingwindow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemDebugSettingCardBinding;
import com.tplink.iot.debug.floatingwindow.DebugInfoItemManager;
import com.tplink.iot.debug.floatingwindow.DebugSettingCardAdapter;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugSettingCardAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0015!B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001c\u0010\u0012\u001a\u00020\u00062\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter$DebugSettingCardVH;", "", "Lcom/tplink/iot/debug/floatingwindow/j;", "newData", "Lpf0/j;", "q", "Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter$a;", "callback", "p", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "holder", "position", "n", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "", "b", "Ljava/util/List;", "mData", "c", "Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter$a;", "mCallback", "<init>", "(Landroid/content/Context;)V", "DebugSettingCardVH", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DebugSettingCardAdapter extends RecyclerView.Adapter<DebugSettingCardVH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<j> mData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: compiled from: DebugSettingCardAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter$DebugSettingCardVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/debug/floatingwindow/j;", "item", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/ItemDebugSettingCardBinding;", "a", "Lcom/tplink/iot/databinding/ItemDebugSettingCardBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter;Lcom/tplink/iot/databinding/ItemDebugSettingCardBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class DebugSettingCardVH extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemDebugSettingCardBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DebugSettingCardAdapter f38953b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DebugSettingCardVH(DebugSettingCardAdapter debugSettingCardAdapter, ItemDebugSettingCardBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f38953b = debugSettingCardAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(DebugSettingCardAdapter this$0, j item, CompoundButton compoundButton, boolean z11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(item, "$item");
            a aVar = this$0.mCallback;
            if (aVar != null) {
                aVar.a(item.getItemType(), z11);
            }
        }

        public final void l(final j item) {
            kotlin.jvm.internal.j.h(item, "item");
            ItemDebugSettingCardBinding itemDebugSettingCardBinding = this.mBinding;
            itemDebugSettingCardBinding.f36300b.setText(item.getCom.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE java.lang.String());
            itemDebugSettingCardBinding.f(item.getCom.tplinkra.iot.events.EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED java.lang.String());
            itemDebugSettingCardBinding.executePendingBindings();
            SwitchCompat switchCompat = this.mBinding.f36299a;
            final DebugSettingCardAdapter debugSettingCardAdapter = this.f38953b;
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.debug.floatingwindow.i
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    DebugSettingCardAdapter.DebugSettingCardVH.m(debugSettingCardAdapter, item, compoundButton, z11);
                }
            });
        }
    }

    /* JADX INFO: compiled from: DebugSettingCardAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter$a;", "", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;", "itemType", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(DebugInfoItemManager.ItemType itemType, boolean z11);
    }

    public DebugSettingCardAdapter(Context mContext) {
        kotlin.jvm.internal.j.h(mContext, "mContext");
        this.mContext = mContext;
        this.mData = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(DebugSettingCardVH holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.l(this.mData.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public DebugSettingCardVH onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemDebugSettingCardBinding itemDebugSettingCardBindingD = ItemDebugSettingCardBinding.d(LayoutInflater.from(this.mContext), parent, false);
        kotlin.jvm.internal.j.g(itemDebugSettingCardBindingD, "inflate(LayoutInflater.f…mContext), parent, false)");
        return new DebugSettingCardVH(this, itemDebugSettingCardBindingD);
    }

    public final void p(a callback) {
        kotlin.jvm.internal.j.h(callback, "callback");
        this.mCallback = callback;
    }

    public final void q(List<j> newData) {
        kotlin.jvm.internal.j.h(newData, "newData");
        this.mData.clear();
        this.mData.addAll(newData);
        notifyDataSetChanged();
    }
}
