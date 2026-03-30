package com.tplink.iot.adapter.timezone;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TimeZoneAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/adapter/timezone/TimeZoneHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "m", "()Landroid/widget/TextView;", "tvUtc", "b", "l", "tvTimeZoneName", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "k", "()Landroid/widget/ImageView;", "ivCheck", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TimeZoneHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextView tvUtc;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView tvTimeZoneName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivCheck;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeZoneHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.tv_utc);
        j.g(viewFindViewById, "itemView.findViewById(R.id.tv_utc)");
        this.tvUtc = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.tv_time_zone_name);
        j.g(viewFindViewById2, "itemView.findViewById(R.id.tv_time_zone_name)");
        this.tvTimeZoneName = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.iv_check);
        j.g(viewFindViewById3, "itemView.findViewById(R.id.iv_check)");
        this.ivCheck = (ImageView) viewFindViewById3;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ImageView getIvCheck() {
        return this.ivCheck;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final TextView getTvTimeZoneName() {
        return this.tvTimeZoneName;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final TextView getTvUtc() {
        return this.tvUtc;
    }
}
