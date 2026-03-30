package com.tplink.iot.dailysummary.view.viewhodlder;

import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.dailysummary.model.SummaryClipItem;
import com.tplink.iot.databinding.ItemSummaryClipVideoBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummaryClipVideoViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/tplink/iot/dailysummary/view/viewhodlder/SummaryClipVideoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/dailysummary/model/SummaryClipItem;", "clipItem", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemSummaryClipVideoBinding;", "a", "Lcom/tplink/iot/databinding/ItemSummaryClipVideoBinding;", "mBinding", "binding", "<init>", "(Lcom/tplink/iot/databinding/ItemSummaryClipVideoBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryClipVideoViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ItemSummaryClipVideoBinding mBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryClipVideoViewHolder(ItemSummaryClipVideoBinding binding) {
        super(binding.getRoot());
        j.h(binding, "binding");
        this.mBinding = binding;
    }

    public final void k(SummaryClipItem clipItem) {
        j.h(clipItem, "clipItem");
        ItemSummaryClipVideoBinding itemSummaryClipVideoBinding = this.mBinding;
        itemSummaryClipVideoBinding.d(clipItem);
        itemSummaryClipVideoBinding.executePendingBindings();
    }
}
