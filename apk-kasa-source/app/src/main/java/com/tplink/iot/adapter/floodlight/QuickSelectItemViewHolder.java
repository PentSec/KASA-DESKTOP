package com.tplink.iot.adapter.floodlight;

import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BrightnessQuickSelectRvAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/adapter/floodlight/QuickSelectItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "k", "()Landroid/widget/TextView;", "titleView", "Landroid/util/SparseArray;", "Landroid/view/View;", "b", "Landroid/util/SparseArray;", "views", "view", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class QuickSelectItemViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextView titleView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<View> views;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickSelectItemViewHolder(View view) {
        super(view);
        j.h(view, "view");
        View viewFindViewById = this.itemView.findViewById(R.id.tv_content);
        j.g(viewFindViewById, "itemView.findViewById(R.id.tv_content)");
        this.titleView = (TextView) viewFindViewById;
        this.views = new SparseArray<>();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final TextView getTitleView() {
        return this.titleView;
    }
}
