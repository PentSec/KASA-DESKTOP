package com.tplink.iot.devicecommon.adapter;

import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SingleCheckMarkAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", ExifInterface.GPS_DIRECTION_TRUE, "", "id", "getView", "(I)Landroid/view/View;", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "l", "()Landroid/widget/TextView;", "titleView", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "k", "()Landroid/widget/ImageView;", "checkIcon", "Landroid/util/SparseArray;", "c", "Landroid/util/SparseArray;", "views", "view", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SingleCheckMarkViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextView titleView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ImageView checkIcon;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final SparseArray<View> views;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleCheckMarkViewHolder(View view) {
        super(view);
        j.h(view, "view");
        View viewFindViewById = this.itemView.findViewById(R.id.tv_title);
        j.g(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
        this.titleView = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.iv_check);
        j.g(viewFindViewById2, "itemView.findViewById(R.id.iv_check)");
        this.checkIcon = (ImageView) viewFindViewById2;
        this.views = new SparseArray<>();
    }

    public final <T extends View> T getView(int id2) {
        View viewFindViewById = this.views.get(id2);
        if (viewFindViewById == null) {
            viewFindViewById = this.itemView.findViewById(id2);
            if (viewFindViewById != null) {
                this.views.put(id2, viewFindViewById);
            } else {
                viewFindViewById = null;
            }
        }
        if (viewFindViewById instanceof View) {
            return (T) viewFindViewById;
        }
        return null;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ImageView getCheckIcon() {
        return this.checkIcon;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final TextView getTitleView() {
        return this.titleView;
    }
}
