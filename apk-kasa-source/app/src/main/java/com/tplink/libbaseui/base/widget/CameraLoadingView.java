package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraLoadingView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u000b\u001a\u00020\bJ\u0006\u0010\f\u001a\u00020\bR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006%"}, d2 = {"Lcom/tplink/libbaseui/base/widget/CameraLoadingView;", "Landroid/widget/RelativeLayout;", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "", FirebaseAnalytics.Param.CONTENT, "Lpf0/j;", "setMessage", "setMessageAutoAdjust", "b", "a", "Landroid/view/View;", "Landroid/view/View;", "block", "Lcom/tplink/libtpcontrols/tppulltorefresh/TPCircleProgressBar;", "Lcom/tplink/libtpcontrols/tppulltorefresh/TPCircleProgressBar;", "mProgress", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "textView", "", "d", "F", "blockHeight", "e", "blockWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraLoadingView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View block;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TPCircleProgressBar mProgress;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView textView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float blockHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float blockWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f64425f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraLoadingView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final void a() {
        if (getVisibility() != 0) {
            return;
        }
        this.mProgress.i();
        setVisibility(8);
    }

    public final void b() {
        if (getVisibility() == 0) {
            return;
        }
        this.mProgress.h();
        setVisibility(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        super.onTouchEvent(event);
        return true;
    }

    public final void setMessage(String str) {
        if (str != null) {
            if (str.length() > 0) {
                this.textView.setText(str);
                this.textView.setVisibility(0);
                return;
            }
        }
        this.textView.setVisibility(8);
    }

    public final void setMessageAutoAdjust(String str) {
        if (str != null) {
            if (str.length() > 0) {
                float fMeasureText = this.textView.getPaint().measureText(str);
                ViewGroup.LayoutParams layoutParams = this.textView.getLayoutParams();
                float f11 = fMeasureText + ((layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null) != null ? r3.leftMargin : 0);
                ViewGroup.LayoutParams layoutParams2 = this.textView.getLayoutParams();
                float paddingLeft = f11 + ((layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null) != null ? r5.rightMargin : 0) + this.textView.getPaddingLeft() + this.textView.getPaddingRight();
                int iA = a30.d.a(BR.recordDuration, getContext());
                if (paddingLeft >= iA) {
                    iA = eg0.g.d((int) paddingLeft, a30.d.d(getContext())[0]);
                }
                this.textView.setText(str);
                this.textView.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iA, a30.d.a(BR.longClickListener, getContext()));
                layoutParams3.addRule(13);
                this.block.setLayoutParams(layoutParams3);
                return;
            }
        }
        if (this.blockHeight >= 0.0f) {
            this.block.getLayoutParams().height = (int) this.blockHeight;
        }
        if (this.blockHeight >= 0.0f) {
            this.block.getLayoutParams().width = (int) this.blockWidth;
        }
        ViewGroup.LayoutParams layoutParams4 = this.block.getLayoutParams();
        kotlin.jvm.internal.j.f(layoutParams4, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams4).addRule(13);
        this.textView.setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraLoadingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f64425f = new LinkedHashMap();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.j.g(layoutInflaterFrom, "from(context)");
        View viewInflate = layoutInflaterFrom.inflate(rz.g.camera_loading_dialog, (ViewGroup) this, true);
        kotlin.jvm.internal.j.g(viewInflate, "inflater.inflate(R.layou…ading_dialog, this, true)");
        View viewFindViewById = viewInflate.findViewById(rz.f.body);
        kotlin.jvm.internal.j.g(viewFindViewById, "view.findViewById<LinearLayout>(R.id.body)");
        this.block = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(rz.f.progress);
        kotlin.jvm.internal.j.g(viewFindViewById2, "view.findViewById(R.id.progress)");
        TPCircleProgressBar tPCircleProgressBar = (TPCircleProgressBar) viewFindViewById2;
        this.mProgress = tPCircleProgressBar;
        tPCircleProgressBar.setProgressBarColor(ContextCompat.getColor(getContext(), rz.d.white));
        if (getVisibility() == 0) {
            tPCircleProgressBar.h();
        }
        View viewFindViewById3 = viewInflate.findViewById(rz.f.message);
        kotlin.jvm.internal.j.g(viewFindViewById3, "view.findViewById(R.id.message)");
        TextView textView = (TextView) viewFindViewById3;
        this.textView = textView;
        textView.setVisibility(8);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, rz.k.CameraLoadingView);
        kotlin.jvm.internal.j.g(typedArrayObtainStyledAttributes, "getContext().obtainStyle…leable.CameraLoadingView)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(rz.k.CameraLoadingView_loading_block_height, -1.0f);
        this.blockHeight = dimension;
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(rz.k.CameraLoadingView_loading_block_width, -1.0f);
        this.blockWidth = dimension2;
        if (dimension >= 0.0f) {
            ((LinearLayout) viewFindViewById).getLayoutParams().height = (int) dimension;
        }
        if (dimension >= 0.0f) {
            ((LinearLayout) viewFindViewById).getLayoutParams().width = (int) dimension2;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ CameraLoadingView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
