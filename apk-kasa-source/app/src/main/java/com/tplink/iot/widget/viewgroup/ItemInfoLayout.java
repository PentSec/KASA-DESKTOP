package com.tplink.iot.widget.viewgroup;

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
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ItemInfoLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b \u0010!J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\u000b\u001a\u00020\nJ\u0010\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\u000b\u001a\u00020\nR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\""}, d2 = {"Lcom/tplink/iot/widget/viewgroup/ItemInfoLayout;", "Landroid/widget/FrameLayout;", "", "visible", "Lpf0/j;", "setDividerLineVisibility", "setArrowMoreVisibility", "", "text", "setTitleText", "", "resId", "setInfoText", "Landroid/widget/TextView;", "a", "Landroid/widget/TextView;", "mTitleTv", "b", "mInfoTv", "Landroid/view/View;", "c", "Landroid/view/View;", "mDividerView", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "mArrowMore", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ItemInfoLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextView mTitleTv;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView mInfoTv;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View mDividerView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ImageView mArrowMore;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f63941e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemInfoLayout(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final void setArrowMoreVisibility(boolean z11) {
        this.mArrowMore.setVisibility(z11 ? 0 : 8);
    }

    public final void setDividerLineVisibility(boolean z11) {
        this.mDividerView.setVisibility(z11 ? 0 : 8);
    }

    public final void setInfoText(String str) {
        TextView textView = this.mInfoTv;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    public final void setTitleText(String str) {
        TextView textView = this.mTitleTv;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemInfoLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final void setInfoText(@StringRes int i11) {
        this.mInfoTv.setText(i11);
    }

    public final void setTitleText(@StringRes int i11) {
        this.mTitleTv.setText(i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemInfoLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63941e = new LinkedHashMap();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_item_info_layout, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.tv_title);
        kotlin.jvm.internal.j.g(viewFindViewById, "rootView.findViewById(R.id.tv_title)");
        this.mTitleTv = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.tv_info);
        kotlin.jvm.internal.j.g(viewFindViewById2, "rootView.findViewById(R.id.tv_info)");
        this.mInfoTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.divider);
        kotlin.jvm.internal.j.g(viewFindViewById3, "rootView.findViewById(R.id.divider)");
        this.mDividerView = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.arrow_more);
        kotlin.jvm.internal.j.g(viewFindViewById4, "rootView.findViewById(R.id.arrow_more)");
        this.mArrowMore = (ImageView) viewFindViewById4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.ItemInfoLayout);
        setTitleText(typedArrayObtainStyledAttributes.getString(3));
        setInfoText(typedArrayObtainStyledAttributes.getString(2));
        setDividerLineVisibility(typedArrayObtainStyledAttributes.getBoolean(1, true));
        setArrowMoreVisibility(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ ItemInfoLayout(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
