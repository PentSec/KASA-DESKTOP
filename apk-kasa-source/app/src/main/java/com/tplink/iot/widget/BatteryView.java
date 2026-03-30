package com.tplink.iot.widget;

import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.BatteryStatus;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BatteryView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001\u0003B'\b\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0016\u0010\u0010\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0016\u0010\u0013\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006%"}, d2 = {"Lcom/tplink/iot/widget/BatteryView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "a", "", DefaultStatesBean.KEY_STATE, "setState", FirebaseAnalytics.Param.LEVEL, "setLevel", "", "text", "setText", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "clipImageView", "b", "chargeImageView", "c", "Landroid/widget/FrameLayout;", "flContainer", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "tvPercent", "e", "I", "currentState", "f", "currentLevel", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BatteryView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ImageView clipImageView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ImageView chargeImageView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FrameLayout flContainer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TextView tvPercent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int currentState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int currentLevel;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f62446g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BatteryView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void a() {
        int i11 = this.currentState;
        if (i11 == 1) {
            this.chargeImageView.setVisibility(8);
            this.clipImageView.setVisibility(0);
            this.flContainer.setBackground(ContextCompat.getDrawable(getContext(), 2131234137));
            if (BatteryStatus.INSTANCE.isLowBattery(this.currentLevel)) {
                this.clipImageView.setImageResource(R.drawable.clip_battery_red);
            } else {
                this.clipImageView.setImageResource(R.drawable.clip_battery_white);
            }
            Drawable drawable = this.clipImageView.getDrawable();
            kotlin.jvm.internal.j.f(drawable, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
            ((ClipDrawable) drawable).setLevel(this.currentLevel * 100);
            return;
        }
        if (i11 == 2) {
            this.chargeImageView.setVisibility(0);
            this.clipImageView.setVisibility(0);
            this.flContainer.setBackground(ContextCompat.getDrawable(getContext(), 2131234137));
            this.clipImageView.setImageResource(R.drawable.clip_battery_green);
            Drawable drawable2 = this.clipImageView.getDrawable();
            kotlin.jvm.internal.j.f(drawable2, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
            ((ClipDrawable) drawable2).setLevel(this.currentLevel * 100);
            return;
        }
        if (i11 == 3) {
            this.chargeImageView.setVisibility(0);
            this.clipImageView.setVisibility(0);
            this.flContainer.setBackground(ContextCompat.getDrawable(getContext(), 2131234137));
            this.clipImageView.setImageResource(R.drawable.clip_battery_green);
            Drawable drawable3 = this.clipImageView.getDrawable();
            kotlin.jvm.internal.j.f(drawable3, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
            ((ClipDrawable) drawable3).setLevel(10000);
            return;
        }
        if (i11 == 4) {
            this.chargeImageView.setVisibility(8);
            this.clipImageView.setVisibility(8);
            this.flContainer.setBackground(ContextCompat.getDrawable(getContext(), 2131233127));
        } else {
            if (i11 != 5) {
                return;
            }
            this.chargeImageView.setVisibility(8);
            this.clipImageView.setVisibility(0);
            this.flContainer.setBackground(ContextCompat.getDrawable(getContext(), 2131234137));
            this.clipImageView.setImageResource(R.drawable.clip_battery_yellow);
            Drawable drawable4 = this.clipImageView.getDrawable();
            kotlin.jvm.internal.j.f(drawable4, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
            ((ClipDrawable) drawable4).setLevel(this.currentLevel * 100);
        }
    }

    public final void setLevel(int i11) {
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 > 100) {
            i11 = 100;
        }
        this.currentLevel = i11;
        a();
    }

    public final void setState(int i11) {
        this.currentState = i11;
        a();
    }

    public final void setText(String str) {
        this.tvPercent.setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BatteryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62446g = new LinkedHashMap();
        this.currentState = 1;
        this.currentLevel = 50;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_battery, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.iv_clip);
        kotlin.jvm.internal.j.g(viewFindViewById, "layout.findViewById(R.id.iv_clip)");
        this.clipImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.iv_charge);
        kotlin.jvm.internal.j.g(viewFindViewById2, "layout.findViewById(R.id.iv_charge)");
        this.chargeImageView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.fl_container);
        kotlin.jvm.internal.j.g(viewFindViewById3, "layout.findViewById(R.id.fl_container)");
        this.flContainer = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.tv_percent);
        kotlin.jvm.internal.j.g(viewFindViewById4, "layout.findViewById(R.id.tv_percent)");
        this.tvPercent = (TextView) viewFindViewById4;
        a();
    }

    public /* synthetic */ BatteryView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
