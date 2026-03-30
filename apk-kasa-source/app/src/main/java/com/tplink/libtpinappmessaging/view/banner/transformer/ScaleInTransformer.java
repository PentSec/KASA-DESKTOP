package com.tplink.libtpinappmessaging.view.banner.transformer;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ScaleInTransformer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\t\b\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/transformer/ScaleInTransformer;", "Lcom/tplink/libtpinappmessaging/view/banner/transformer/BasePageTransformer;", "Landroid/view/View;", "view", "", "position", "Lpf0/j;", "transformPage", "b", "F", "mMinScale", "<init>", "()V", "c", "a", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class ScaleInTransformer extends BasePageTransformer {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float mMinScale = 0.85f;

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(View view, float f11) {
        j.h(view, "view");
        int width = view.getWidth();
        view.setPivotY(view.getHeight() / 2);
        view.setPivotX(width / 2);
        if (f11 < -1.0f) {
            view.setScaleX(this.mMinScale);
            view.setScaleY(this.mMinScale);
            view.setPivotX(width);
            return;
        }
        if (f11 > 1.0f) {
            view.setPivotX(0.0f);
            view.setScaleX(this.mMinScale);
            view.setScaleY(this.mMinScale);
            return;
        }
        if (f11 < 0.0f) {
            float f12 = 1;
            float f13 = this.mMinScale;
            float f14 = ((f12 + f11) * (f12 - f13)) + f13;
            view.setScaleX(f14);
            view.setScaleY(f14);
            view.setPivotX(width * (((-f11) * 0.5f) + 0.5f));
            return;
        }
        float f15 = 1;
        float f16 = f15 - f11;
        float f17 = this.mMinScale;
        float f18 = ((f15 - f17) * f16) + f17;
        view.setScaleX(f18);
        view.setScaleY(f18);
        view.setPivotX(width * f16 * 0.5f);
    }
}
