package v0;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AlphaInAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\u0006B\u0013\b\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000e"}, d2 = {"Lv0/a;", "Lv0/b;", "Landroid/view/View;", "view", "", "Landroid/animation/Animator;", "a", "(Landroid/view/View;)[Landroid/animation/Animator;", "", "F", "mFrom", "<init>", "(F)V", "b", "com.github.CymChad.brvah"}, k = 1, mv = {1, 5, 1})
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float mFrom;

    public a(float f11) {
        this.mFrom = f11;
    }

    @Override // v0.b
    public Animator[] a(View view) {
        j.h(view, "view");
        ObjectAnimator animator = ObjectAnimator.ofFloat(view, AppEnvironment.ALPHA, this.mFrom, 1.0f);
        animator.setDuration(300L);
        animator.setInterpolator(new LinearInterpolator());
        j.g(animator, "animator");
        return new Animator[]{animator};
    }

    public /* synthetic */ a(float f11, int i11, f fVar) {
        this((i11 & 1) != 0 ? 0.0f : f11);
    }
}
