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
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import oo.b;

/* JADX INFO: compiled from: KasaBulletPointTextView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/widget/KasaBulletPointTextView;", "Landroid/widget/FrameLayout;", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Lpf0/j;", "setTitle", "", "textId", FirebaseAnalytics.Param.CONTENT, "setContent", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "mIconImageView", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mTitleTextView", "c", "mContentTextView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaBulletPointTextView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ImageView mIconImageView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView mTitleTextView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView mContentTextView;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f44736d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KasaBulletPointTextView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    public final void setContent(String str) {
        this.mContentTextView.setText(str);
    }

    public final void setTitle(String str) {
        this.mTitleTextView.setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KasaBulletPointTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    public final void setContent(@StringRes int i11) {
        this.mContentTextView.setText(i11);
    }

    public final void setTitle(@StringRes int i11) {
        this.mTitleTextView.setText(i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaBulletPointTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f44736d = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.view_kasa_bullet_point_text, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.image_bullet_one_icon);
        j.g(viewFindViewById, "findViewById(R.id.image_bullet_one_icon)");
        this.mIconImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.text_bullet_one_title);
        j.g(viewFindViewById2, "findViewById(R.id.text_bullet_one_title)");
        this.mTitleTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.text_bullet_one_text);
        j.g(viewFindViewById3, "findViewById(R.id.text_bullet_one_text)");
        this.mContentTextView = (TextView) viewFindViewById3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.KasaBulletPointTextView);
        setTitle(typedArrayObtainStyledAttributes.getString(1));
        setContent(typedArrayObtainStyledAttributes.getString(0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ KasaBulletPointTextView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
