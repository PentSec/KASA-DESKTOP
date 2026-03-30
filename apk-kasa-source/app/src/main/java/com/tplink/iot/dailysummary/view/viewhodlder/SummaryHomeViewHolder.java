package com.tplink.iot.dailysummary.view.viewhodlder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel;
import com.tplink.iot.databinding.ItemSummaryHomeBinding;
import eq.SummaryItem;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummaryHomeViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0012J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/dailysummary/view/viewhodlder/SummaryHomeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemSummaryHomeBinding;", "k", "Leq/a;", "summary", "Lcom/tplink/iot/dailysummary/viewmodel/DailySummaryViewModel;", "viewModel", "Lpf0/j;", "l", "a", "Lcom/tplink/iot/databinding/ItemSummaryHomeBinding;", "mBinding", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "binding", "(Lcom/tplink/iot/databinding/ItemSummaryHomeBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryHomeViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ItemSummaryHomeBinding mBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryHomeViewHolder(View view) {
        super(view);
        j.h(view, "view");
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ItemSummaryHomeBinding getMBinding() {
        return this.mBinding;
    }

    public final void l(SummaryItem summary, DailySummaryViewModel viewModel) {
        j.h(summary, "summary");
        j.h(viewModel, "viewModel");
        ItemSummaryHomeBinding itemSummaryHomeBinding = this.mBinding;
        if (itemSummaryHomeBinding != null) {
            itemSummaryHomeBinding.d(summary);
            itemSummaryHomeBinding.e(viewModel);
            itemSummaryHomeBinding.executePendingBindings();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SummaryHomeViewHolder(ItemSummaryHomeBinding binding) {
        j.h(binding, "binding");
        View root = binding.getRoot();
        j.g(root, "binding.root");
        this(root);
        this.mBinding = binding;
    }
}
