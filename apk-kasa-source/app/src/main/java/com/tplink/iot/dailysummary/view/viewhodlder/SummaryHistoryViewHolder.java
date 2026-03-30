package com.tplink.iot.dailysummary.view.viewhodlder;

import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.dailysummary.viewmodel.SummaryHistoryViewModel;
import com.tplink.iot.databinding.ItemSummaryHistoryBinding;
import eq.SummaryItem;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummaryHistoryViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/dailysummary/view/viewhodlder/SummaryHistoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Leq/a;", "summary", "Lcom/tplink/iot/dailysummary/viewmodel/SummaryHistoryViewModel;", "viewModel", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemSummaryHistoryBinding;", "a", "Lcom/tplink/iot/databinding/ItemSummaryHistoryBinding;", "mBinding", "binding", "<init>", "(Lcom/tplink/iot/databinding/ItemSummaryHistoryBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryHistoryViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ItemSummaryHistoryBinding mBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryHistoryViewHolder(ItemSummaryHistoryBinding binding) {
        super(binding.getRoot());
        j.h(binding, "binding");
        this.mBinding = binding;
    }

    public final void k(SummaryItem summary, SummaryHistoryViewModel viewModel) {
        j.h(summary, "summary");
        j.h(viewModel, "viewModel");
        ItemSummaryHistoryBinding itemSummaryHistoryBinding = this.mBinding;
        itemSummaryHistoryBinding.d(summary);
        itemSummaryHistoryBinding.e(viewModel);
        itemSummaryHistoryBinding.executePendingBindings();
    }
}
