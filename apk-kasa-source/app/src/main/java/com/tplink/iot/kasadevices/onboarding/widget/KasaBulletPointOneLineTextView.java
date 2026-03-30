package com.tplink.iot.kasadevices.onboarding.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.StringRes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import oo.b;

/* JADX INFO: compiled from: KasaBulletPointOneLineTextView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/widget/KasaBulletPointOneLineTextView;", "Landroid/widget/FrameLayout;", "", FirebaseAnalytics.Param.CONTENT, "Lpf0/j;", "setContent", "", "textId", "setNoPoint", "colorId", "setTextColor", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "mIconImageView", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mContentTextView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaBulletPointOneLineTextView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ImageView mIconImageView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView mContentTextView;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f44732c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KasaBulletPointOneLineTextView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    public final void setContent(String str) {
        this.mContentTextView.setText(str);
    }

    public final void setNoPoint() {
        this.mIconImageView.setVisibility(4);
    }

    public final void setTextColor(int i11) {
        this.mContentTextView.setTextColor(i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KasaBulletPointOneLineTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    public final void setContent(@StringRes int i11) {
        this.mContentTextView.setText(i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaBulletPointOneLineTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f44732c = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.view_kasa_bullet_point_text_one_line, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.image_bullet_one_icon);
        j.g(viewFindViewById, "findViewById(R.id.image_bullet_one_icon)");
        this.mIconImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.text_bullet_one_text);
        j.g(viewFindViewById2, "findViewById(R.id.text_bullet_one_text)");
        this.mContentTextView = (TextView) viewFindViewById2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.KasaBulletPointOneLineTextView);
        setContent(typedArrayObtainStyledAttributes.getString(0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ KasaBulletPointOneLineTextView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
