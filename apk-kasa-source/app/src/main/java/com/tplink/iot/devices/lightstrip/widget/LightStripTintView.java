package com.tplink.iot.devices.lightstrip.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.widget.ImageViewCompat;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightStripTintView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/LightStripTintView;", "Landroid/widget/FrameLayout;", "", "color", "Lpf0/j;", "setTintColor", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "mTintBottomIv", "b", "mTintTopIv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripTintView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ImageView mTintBottomIv;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ImageView mTintTopIv;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f40646c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightStripTintView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    public final void setTintColor(int i11) {
        ImageViewCompat.setImageTintList(this.mTintTopIv, ColorStateList.valueOf(i11));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightStripTintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripTintView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f40646c = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.view_light_strip_tint, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.iv_tint_bottom);
        j.g(viewFindViewById, "findViewById(R.id.iv_tint_bottom)");
        this.mTintBottomIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.iv_tint_top);
        j.g(viewFindViewById2, "findViewById(R.id.iv_tint_top)");
        this.mTintTopIv = (ImageView) viewFindViewById2;
    }

    public /* synthetic */ LightStripTintView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
