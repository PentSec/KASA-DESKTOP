package com.tplink.iot.dailysummary.view.viewhodlder;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemSummaryClipTitleBinding;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummaryClipTitleViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/dailysummary/view/viewhodlder/SummaryClipTitleViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemSummaryClipTitleBinding;", "a", "Lcom/tplink/iot/databinding/ItemSummaryClipTitleBinding;", "mBinding", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mTitleTv", "bingding", "<init>", "(Lcom/tplink/iot/databinding/ItemSummaryClipTitleBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryClipTitleViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ItemSummaryClipTitleBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView mTitleTv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummaryClipTitleViewHolder(ItemSummaryClipTitleBinding bingding) {
        super(bingding.getRoot());
        j.h(bingding, "bingding");
        this.mBinding = bingding;
        TextView textView = bingding.f36747a;
        j.g(textView, "mBinding.tvTitle");
        this.mTitleTv = textView;
    }

    public final void k(String title) {
        j.h(title, "title");
        this.mTitleTv.setText(title);
    }
}
