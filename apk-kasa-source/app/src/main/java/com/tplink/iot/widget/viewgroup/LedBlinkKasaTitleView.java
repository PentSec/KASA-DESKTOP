package com.tplink.iot.widget.viewgroup;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LedBlinkKasaTitleView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u00108\u001a\u000207\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u000109\u0012\b\b\u0002\u0010;\u001a\u00020\u0006¢\u0006\u0004\b<\u0010=J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\u0006H\u0002J\u0006\u0010\f\u001a\u00020\u0002J\u0010\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u000f\u001a\u00020\u00022\b\b\u0001\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u0006J\u0010\u0010\u0013\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0002J\u0006\u0010\u0015\u001a\u00020\u0002J-\u0010\u0018\u001a\u00020\u00022\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u001a\u001a\u00020\u0002H\u0014J\b\u0010\u001b\u001a\u00020\u0002H\u0014R\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0014\u0010#\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010&R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u0006>"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/LedBlinkKasaTitleView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "d", "Landroid/view/View;", "view", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "b", "color", "Landroid/graphics/drawable/ShapeDrawable;", "a", "setupLedColorAnimation", "", "s", "setTitleText", "resId", "setAnimDuration", "setStaticLedColor", "setDynamicLedColor", "e", "f", "staticLedColor", "dynamicLedColor", "c", "(Ljava/lang/Integer;Ljava/lang/Integer;I)V", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mTitleTextView", "Landroid/view/View;", "mStaticLedColorView", "mDynamicLedColorView", "Landroid/widget/FrameLayout;", "mSecondLedView", "Ljava/lang/String;", "mTitleText", "I", "mStaticLedColor", "g", "Ljava/lang/Integer;", "mDynamicLedColor", "i", "mAnimDuration", "Landroid/animation/ObjectAnimator;", "k", "Landroid/animation/ObjectAnimator;", "mLedAlphaAnimation", "o", "mSecondLedAlphaAnimation", "", "p", "Z", "mIsAnimInit", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LedBlinkKasaTitleView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextView mTitleTextView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final View mStaticLedColorView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View mDynamicLedColorView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final FrameLayout mSecondLedView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mTitleText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @ColorInt
    private int mStaticLedColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @ColorInt
    private Integer mDynamicLedColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mAnimDuration;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator mLedAlphaAnimation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator mSecondLedAlphaAnimation;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mIsAnimInit;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f63953q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LedBlinkKasaTitleView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final ShapeDrawable a(@ColorInt int color) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(color);
        return shapeDrawable;
    }

    private final void b(View view, int i11) {
        if (this.mSecondLedAlphaAnimation == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, AppEnvironment.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setDuration(((long) i11) / ((long) 2));
            objectAnimatorOfFloat.start();
            this.mSecondLedAlphaAnimation = objectAnimatorOfFloat;
        }
    }

    private final void d() {
        if (this.mIsAnimInit) {
            return;
        }
        this.mIsAnimInit = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mDynamicLedColorView, AppEnvironment.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setDuration(((long) this.mAnimDuration) / ((long) 2));
        this.mLedAlphaAnimation = objectAnimatorOfFloat;
    }

    public final void c(@ColorInt Integer staticLedColor, @ColorInt Integer dynamicLedColor, int duration) {
        this.mSecondLedView.setVisibility(0);
        View viewFindViewById = this.mSecondLedView.findViewById(R.id.view_led_bg_second);
        View dynamicLedView = this.mSecondLedView.findViewById(R.id.view_led_color_second);
        if (dynamicLedColor == null && staticLedColor != null) {
            dynamicLedView.setVisibility(4);
            viewFindViewById.setBackground(a(staticLedColor.intValue()));
        } else if (dynamicLedColor != null) {
            dynamicLedView.setVisibility(0);
            viewFindViewById.setBackground(a(getContext().getResources().getColor(R.color.led_gray)));
            dynamicLedView.setBackground(a(dynamicLedColor.intValue()));
            kotlin.jvm.internal.j.g(dynamicLedView, "dynamicLedView");
            b(dynamicLedView, duration);
        }
    }

    public final void e() {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = this.mLedAlphaAnimation;
        boolean z11 = false;
        if (objectAnimator2 != null && !objectAnimator2.isRunning()) {
            z11 = true;
        }
        if (!z11 || (objectAnimator = this.mLedAlphaAnimation) == null) {
            return;
        }
        objectAnimator.start();
    }

    public final void f() {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        ObjectAnimator objectAnimator3 = this.mLedAlphaAnimation;
        if ((objectAnimator3 != null && objectAnimator3.isRunning()) && (objectAnimator2 = this.mLedAlphaAnimation) != null) {
            objectAnimator2.cancel();
        }
        ObjectAnimator objectAnimator4 = this.mSecondLedAlphaAnimation;
        if (!(objectAnimator4 != null && objectAnimator4.isRunning()) || (objectAnimator = this.mSecondLedAlphaAnimation) == null) {
            return;
        }
        objectAnimator.cancel();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    public final void setAnimDuration(int i11) {
        this.mAnimDuration = i11;
        ObjectAnimator objectAnimator = this.mLedAlphaAnimation;
        if (objectAnimator == null) {
            return;
        }
        objectAnimator.setDuration(((long) i11) / ((long) 2));
    }

    public final void setDynamicLedColor(@ColorInt int i11) {
        this.mDynamicLedColor = Integer.valueOf(i11);
        this.mDynamicLedColorView.setVisibility(0);
        this.mStaticLedColorView.setBackground(a(getContext().getResources().getColor(R.color.led_gray)));
        this.mDynamicLedColorView.setBackground(a(i11));
    }

    public final void setStaticLedColor(@ColorInt int i11) {
        this.mStaticLedColor = i11;
        this.mDynamicLedColorView.setVisibility(4);
        this.mStaticLedColorView.setBackground(a(i11));
    }

    public final void setTitleText(String str) {
        this.mTitleText = str;
        TextView textView = this.mTitleTextView;
        if (str == null || str.length() == 0) {
            str = "";
        }
        textView.setText(str);
    }

    public final void setupLedColorAnimation() {
        Integer num = this.mDynamicLedColor;
        if (num == null) {
            setStaticLedColor(this.mStaticLedColor);
        } else {
            setDynamicLedColor(num.intValue());
            d();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LedBlinkKasaTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LedBlinkKasaTitleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63953q = new LinkedHashMap();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_led_blink_kasa_title, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.tv_text);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.tv_text)");
        this.mTitleTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.view_led_bg);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.view_led_bg)");
        this.mStaticLedColorView = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.view_led_color);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.view_led_color)");
        this.mDynamicLedColorView = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.fl_led_second);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.fl_led_second)");
        this.mSecondLedView = (FrameLayout) viewFindViewById4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.LedBlinkTitleView);
        kotlin.jvm.internal.j.g(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…leable.LedBlinkTitleView)");
        this.mTitleText = typedArrayObtainStyledAttributes.getString(3);
        this.mStaticLedColor = typedArrayObtainStyledAttributes.getColor(2, context.getResources().getColor(R.color.led_gray));
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.mDynamicLedColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(0, context.getResources().getColor(R.color.led_green)));
        }
        this.mAnimDuration = typedArrayObtainStyledAttributes.getInteger(1, 1000);
        typedArrayObtainStyledAttributes.recycle();
        setTitleText(this.mTitleText);
        setupLedColorAnimation();
    }

    public final void setTitleText(@StringRes int i11) {
        this.mTitleTextView.setText(i11);
        CharSequence text = this.mTitleTextView.getText();
        this.mTitleText = text != null ? text.toString() : null;
    }

    public /* synthetic */ LedBlinkKasaTitleView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
