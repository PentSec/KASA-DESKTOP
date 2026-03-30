package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: BindProcessAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u0012¨\u0006$"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "status", "Landroid/content/Context;", "context", "Lpf0/j;", "p", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "l", "()Landroid/widget/ImageView;", "ivAvatar", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "m", "()Landroid/widget/TextView;", "tvDeviceName", "c", "n", "tvLocation", "Landroidx/cardview/widget/CardView;", "d", "Landroidx/cardview/widget/CardView;", "k", "()Landroidx/cardview/widget/CardView;", "cvOffline", "e", "o", "tvStatus", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BindViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivAvatar;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView tvDeviceName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView tvLocation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final CardView cvOffline;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextView tvStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindViewHolder(View itemView) {
        super(itemView);
        kotlin.jvm.internal.j.h(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.iv_device_avatar);
        kotlin.jvm.internal.j.g(viewFindViewById, "itemView.findViewById(R.id.iv_device_avatar)");
        this.ivAvatar = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.tv_device_name);
        kotlin.jvm.internal.j.g(viewFindViewById2, "itemView.findViewById(R.id.tv_device_name)");
        this.tvDeviceName = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.tv_location);
        kotlin.jvm.internal.j.g(viewFindViewById3, "itemView.findViewById(R.id.tv_location)");
        this.tvLocation = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.cv_offline);
        kotlin.jvm.internal.j.g(viewFindViewById4, "itemView.findViewById(R.id.cv_offline)");
        this.cvOffline = (CardView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.tv_bind_status);
        kotlin.jvm.internal.j.g(viewFindViewById5, "itemView.findViewById(R.id.tv_bind_status)");
        this.tvStatus = (TextView) viewFindViewById5;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final CardView getCvOffline() {
        return this.cvOffline;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final ImageView getIvAvatar() {
        return this.ivAvatar;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final TextView getTvDeviceName() {
        return this.tvDeviceName;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final TextView getTvLocation() {
        return this.tvLocation;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final TextView getTvStatus() {
        return this.tvStatus;
    }

    public final void p(int i11, Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        if (i11 == 0) {
            this.tvStatus.setVisibility(0);
            this.tvStatus.setText(R.string.bound);
            this.tvStatus.setTextColor(context.getColor(R.color.common_iot_main_blue));
        } else if (i11 == 1) {
            this.tvStatus.setVisibility(8);
        } else {
            if (i11 != 2) {
                return;
            }
            this.tvStatus.setVisibility(0);
            this.tvStatus.setText(R.string.msg_failed_auto);
            this.tvStatus.setTextColor(context.getColor(R.color.common_iot_red));
        }
    }
}
