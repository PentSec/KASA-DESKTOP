package com.tplink.iot.view.iotplug.energymonitor.adapter;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SyncToOthersAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010&\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010)\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010\u000e\u001a\u0004\b(\u0010\u0010R\u0017\u0010,\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b*\u0010\u0014\u001a\u0004\b+\u0010\u0016R\u001c\u00100\u001a\n .*\u0004\u0018\u00010-0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/¨\u00065"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/adapter/SyncViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "status", "Lpf0/j;", "s", "Lcom/tplink/libtpcontrols/materialnormalcompat/checkbox/TPCheckboxCompat;", "a", "Lcom/tplink/libtpcontrols/materialnormalcompat/checkbox/TPCheckboxCompat;", "k", "()Lcom/tplink/libtpcontrols/materialnormalcompat/checkbox/TPCheckboxCompat;", "checkBox", "Landroid/widget/ImageView;", "b", "Landroid/widget/ImageView;", "m", "()Landroid/widget/ImageView;", "ivAvatar", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "p", "()Landroid/widget/TextView;", "tvDeviceName", "d", "q", "tvLocation", "Landroid/widget/LinearLayout;", "e", "Landroid/widget/LinearLayout;", "o", "()Landroid/widget/LinearLayout;", "llStatus", "Landroidx/cardview/widget/CardView;", "f", "Landroidx/cardview/widget/CardView;", "l", "()Landroidx/cardview/widget/CardView;", "cvOffline", "g", "n", "ivStatus", "i", "r", "tvStatus", "Landroid/view/animation/Animation;", "kotlin.jvm.PlatformType", "Landroid/view/animation/Animation;", "animation", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SyncViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPCheckboxCompat checkBox;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivAvatar;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView tvDeviceName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TextView tvLocation;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LinearLayout llStatus;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final CardView cvOffline;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivStatus;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final TextView tvStatus;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Animation animation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.check_box);
        j.g(viewFindViewById, "itemView.findViewById(R.id.check_box)");
        this.checkBox = (TPCheckboxCompat) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.iv_device_avatar);
        j.g(viewFindViewById2, "itemView.findViewById(R.id.iv_device_avatar)");
        this.ivAvatar = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.tv_device_name);
        j.g(viewFindViewById3, "itemView.findViewById(R.id.tv_device_name)");
        this.tvDeviceName = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.tv_location);
        j.g(viewFindViewById4, "itemView.findViewById(R.id.tv_location)");
        this.tvLocation = (TextView) viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.ll_sync_status);
        j.g(viewFindViewById5, "itemView.findViewById(R.id.ll_sync_status)");
        this.llStatus = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.cv_offline);
        j.g(viewFindViewById6, "itemView.findViewById(R.id.cv_offline)");
        this.cvOffline = (CardView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.iv_sync_status);
        j.g(viewFindViewById7, "itemView.findViewById(R.id.iv_sync_status)");
        this.ivStatus = (ImageView) viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.tv_sync_status);
        j.g(viewFindViewById8, "itemView.findViewById(R.id.tv_sync_status)");
        this.tvStatus = (TextView) viewFindViewById8;
        this.animation = AnimationUtils.loadAnimation(itemView.getContext(), R.anim.anim_common_roate);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final TPCheckboxCompat getCheckBox() {
        return this.checkBox;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final CardView getCvOffline() {
        return this.cvOffline;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ImageView getIvAvatar() {
        return this.ivAvatar;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final ImageView getIvStatus() {
        return this.ivStatus;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final LinearLayout getLlStatus() {
        return this.llStatus;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final TextView getTvDeviceName() {
        return this.tvDeviceName;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final TextView getTvLocation() {
        return this.tvLocation;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final TextView getTvStatus() {
        return this.tvStatus;
    }

    public final void s(int i11) {
        if (i11 == 0) {
            this.ivStatus.clearAnimation();
            this.ivStatus.setImageResource(2131233360);
            this.tvStatus.setVisibility(0);
            this.tvStatus.setText(R.string.common_success);
            return;
        }
        if (i11 == 1) {
            this.ivStatus.setImageResource(R.mipmap.icon_home_loading);
            this.ivStatus.startAnimation(this.animation);
            this.tvStatus.setVisibility(8);
        } else {
            if (i11 != 2) {
                return;
            }
            this.ivStatus.clearAnimation();
            this.ivStatus.setImageResource(R.mipmap.fail_24);
            this.tvStatus.setVisibility(0);
            this.tvStatus.setText(R.string.common_fail);
        }
    }
}
