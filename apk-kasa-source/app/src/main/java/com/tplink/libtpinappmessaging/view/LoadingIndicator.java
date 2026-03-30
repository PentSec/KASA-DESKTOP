package com.tplink.libtpinappmessaging.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;
import androidx.appcompat.content.res.AppCompatResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LoadingIndicatior.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cB\u001b\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001b\u0010\u001fB#\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010!B+\b\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010 \u001a\u00020\u0007\u0012\u0006\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010#J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\fJ\u0012\u0010\u000e\u001a\u00020\u00022\b\b\u0001\u0010\r\u001a\u00020\u0007H\u0007J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/LoadingIndicator;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "a", "b", "onAttachedToWindow", "onDetachedFromWindow", "", "visibility", "setVisibility", "icon", "setLoadingIcon", "Landroid/graphics/drawable/Drawable;", "color", "setLoadingIconTint", "Landroid/content/res/ColorStateList;", "colorStateList", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "loadingIcon", "Landroid/view/animation/Animation;", "Lpf0/f;", "getLoadingAnimation", "()Landroid/view/animation/Animation;", "loadingAnimation", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class LoadingIndicator extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ImageView loadingIcon;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f loadingAnimation;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f69702c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @RequiresApi(21)
    public LoadingIndicator(Context context) {
        this(context, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void a() {
        this.loadingIcon.startAnimation(getLoadingAnimation());
    }

    private final void b() {
        this.loadingIcon.clearAnimation();
        getLoadingAnimation().reset();
    }

    private final Animation getLoadingAnimation() {
        return (Animation) this.loadingAnimation.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        b();
        super.onDetachedFromWindow();
    }

    public final void setLoadingIcon(@DrawableRes int i11) {
        this.loadingIcon.setImageResource(i11);
    }

    @RequiresApi(21)
    public final void setLoadingIconTint(@ColorRes int i11) {
        this.loadingIcon.setImageTintList(AppCompatResources.getColorStateList(getContext(), i11));
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
        if (i11 == 0) {
            a();
        } else {
            b();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @RequiresApi(21)
    public LoadingIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a70.a.loadingIndicatorStyle);
        kotlin.jvm.internal.j.h(context, "context");
    }

    public final void setLoadingIcon(Drawable drawable) {
        this.loadingIcon.setImageDrawable(drawable);
    }

    @RequiresApi(21)
    public final void setLoadingIconTint(ColorStateList colorStateList) {
        this.loadingIcon.setImageTintList(colorStateList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @RequiresApi(21)
    public LoadingIndicator(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, a70.f.Widget_TPDesign_LoadingIndicator);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @RequiresApi(21)
    public LoadingIndicator(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i11, i12), attributeSet, i11, i12);
        kotlin.jvm.internal.j.h(context, "context");
        this.f69702c = new LinkedHashMap();
        this.loadingAnimation = kotlin.b.b(new yf0.a<RotateAnimation>() { // from class: com.tplink.libtpinappmessaging.view.LoadingIndicator$loadingAnimation$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RotateAnimation invoke() {
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setRepeatCount(-1);
                rotateAnimation.setRepeatMode(1);
                rotateAnimation.setInterpolator(new LinearInterpolator());
                return rotateAnimation;
            }
        });
        View viewFindViewById = View.inflate(context, a70.d.layout_loading_indicator, this).findViewById(a70.c.icon);
        kotlin.jvm.internal.j.g(viewFindViewById, "rootView.findViewById(R.id.icon)");
        this.loadingIcon = (ImageView) viewFindViewById;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, a70.g.LoadingIndicator, i11, i12);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a70.g.LoadingIndicator_loadingIcon, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(a70.g.LoadingIndicator_loadingIconTint, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            setLoadingIcon(resourceId);
        }
        if (resourceId2 != 0) {
            setLoadingIconTint(resourceId2);
        }
    }
}
