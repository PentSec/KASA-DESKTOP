package a60;

import a60.a;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;

/* JADX INFO: compiled from: AnimatorCompatV11.java */
/* JADX INFO: loaded from: classes6.dex */
@TargetApi(11)
public class b extends a60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ValueAnimator f119a;

    /* JADX INFO: compiled from: AnimatorCompatV11.java */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a.InterfaceC0003a f120a;

        a(a.InterfaceC0003a interfaceC0003a) {
            this.f120a = interfaceC0003a;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f120a.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public b(float f11, float f12, a.InterfaceC0003a interfaceC0003a) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f12);
        this.f119a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new a(interfaceC0003a));
    }

    @Override // a60.a
    public void a() {
        this.f119a.cancel();
    }

    @Override // a60.a
    public boolean c() {
        return this.f119a.isRunning();
    }

    @Override // a60.a
    public void d(int i11) {
        this.f119a.setDuration(i11);
    }

    @Override // a60.a
    public void e() {
        this.f119a.start();
    }
}
