package com.tplink.hellotp.ui.bulletpointtips;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import hn.BulletPointTipItemViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: BulletPointTipsItemViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/ui/bulletpointtips/BulletPointTipsItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lhn/a;", "viewModel", "Lpf0/j;", "k", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "iconView", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "titleView", "c", "contentTextView", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BulletPointTipsItemViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ImageView iconView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextView titleView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextView contentTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletPointTipsItemViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        this.iconView = (ImageView) itemView.findViewById(i.tip_icon);
        this.titleView = (TextView) itemView.findViewById(i.title_view);
        this.contentTextView = (TextView) itemView.findViewById(i.content_text);
    }

    public final void k(BulletPointTipItemViewModel viewModel) {
        j.h(viewModel, "viewModel");
        ImageView imageView = this.iconView;
        if (imageView != null) {
            imageView.setImageResource(viewModel.getIconRes());
        }
        if (viewModel.getTitle() == null) {
            TextView textView = this.titleView;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = this.titleView;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.titleView;
            if (textView3 != null) {
                textView3.setText(viewModel.getTitle());
            }
        }
        if (viewModel.getContent() == null) {
            TextView textView4 = this.contentTextView;
            if (textView4 == null) {
                return;
            }
            textView4.setVisibility(8);
            return;
        }
        TextView textView5 = this.contentTextView;
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        TextView textView6 = this.contentTextView;
        if (textView6 == null) {
            return;
        }
        textView6.setText(viewModel.getContent());
    }
}
