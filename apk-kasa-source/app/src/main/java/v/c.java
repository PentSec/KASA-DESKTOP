package v;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.collection.ArrayMap;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ViewPropertyObjectAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f91005a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Interpolator f91009e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private v.b f91014j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f91006b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f91007c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f91008d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<Animator.AnimatorListener> f91010f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<ValueAnimator.AnimatorUpdateListener> f91011g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<Animator.AnimatorPauseListener> f91012h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayMap<Property<View, Float>, PropertyValuesHolder> f91013i = new ArrayMap<>();

    /* JADX INFO: compiled from: ViewPropertyObjectAnimator.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f91015a;

        a(Runnable runnable) {
            this.f91015a = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f91015a.run();
            c.this.l(this);
        }
    }

    /* JADX INFO: compiled from: ViewPropertyObjectAnimator.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f91017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f91018b;

        b(Runnable runnable) {
            this.f91018b = runnable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f91017a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f91017a) {
                this.f91018b.run();
            }
            c.this.l(this);
        }
    }

    /* JADX INFO: renamed from: v.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewPropertyObjectAnimator.java */
    class C0757c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f91020a = 0;

        C0757c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (c.this.i()) {
                ((View) c.this.f91005a.get()).setLayerType(this.f91020a, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (c.this.i()) {
                View view = (View) c.this.f91005a.get();
                this.f91020a = view.getLayerType();
                view.setLayerType(2, null);
                if (ViewCompat.isAttachedToWindow(view)) {
                    view.buildLayer();
                }
            }
        }
    }

    private c(View view) {
        this.f91005a = new WeakReference<>(view);
    }

    public static c e(View view) {
        return new c(view);
    }

    private void f(Property<View, Float> property, float f11) {
        if (i()) {
            g(property, property.get(this.f91005a.get()).floatValue(), f11);
        }
    }

    private void g(Property<View, Float> property, float f11, float f12) {
        this.f91013i.remove(property);
        this.f91013i.put(property, PropertyValuesHolder.ofFloat(property, f11, f12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        return this.f91005a.get() != null;
    }

    private boolean k() {
        if (this.f91014j != null) {
            return true;
        }
        if (!i()) {
            return false;
        }
        this.f91014j = new v.b(this.f91005a.get());
        return true;
    }

    public c c(Animator.AnimatorListener animatorListener) {
        this.f91010f.add(animatorListener);
        return this;
    }

    public c d(float f11) {
        f(View.ALPHA, f11);
        return this;
    }

    @SuppressLint({"NewApi"})
    public ObjectAnimator h() {
        if (!i()) {
            return ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) View.ALPHA, 1.0f, 1.0f);
        }
        Collection<PropertyValuesHolder> collectionValues = this.f91013i.values();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f91005a.get(), (PropertyValuesHolder[]) collectionValues.toArray(new PropertyValuesHolder[collectionValues.size()]));
        if (this.f91008d) {
            objectAnimatorOfPropertyValuesHolder.addListener(new C0757c());
        }
        long j11 = this.f91007c;
        if (j11 != -1) {
            objectAnimatorOfPropertyValuesHolder.setStartDelay(j11);
        }
        long j12 = this.f91006b;
        if (j12 != -1) {
            objectAnimatorOfPropertyValuesHolder.setDuration(j12);
        }
        Interpolator interpolator = this.f91009e;
        if (interpolator != null) {
            objectAnimatorOfPropertyValuesHolder.setInterpolator(interpolator);
        }
        Iterator<Animator.AnimatorListener> it = this.f91010f.iterator();
        while (it.hasNext()) {
            objectAnimatorOfPropertyValuesHolder.addListener(it.next());
        }
        v.b bVar = this.f91014j;
        if (bVar != null) {
            objectAnimatorOfPropertyValuesHolder.addUpdateListener(bVar);
        }
        Iterator<ValueAnimator.AnimatorUpdateListener> it2 = this.f91011g.iterator();
        while (it2.hasNext()) {
            objectAnimatorOfPropertyValuesHolder.addUpdateListener(it2.next());
        }
        Iterator<Animator.AnimatorPauseListener> it3 = this.f91012h.iterator();
        while (it3.hasNext()) {
            objectAnimatorOfPropertyValuesHolder.addPauseListener(it3.next());
        }
        return objectAnimatorOfPropertyValuesHolder;
    }

    public c j(int i11) {
        if (k()) {
            this.f91014j.e(i11);
        }
        return this;
    }

    public c l(Animator.AnimatorListener animatorListener) {
        this.f91010f.remove(animatorListener);
        return this;
    }

    public c m(float f11) {
        f(View.SCALE_X, f11);
        return this;
    }

    public c n(float f11) {
        f(View.SCALE_Y, f11);
        return this;
    }

    public c o(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("duration cannot be < 0");
        }
        this.f91006b = j11;
        return this;
    }

    public c p(Interpolator interpolator) {
        this.f91009e = interpolator;
        return this;
    }

    public void q() {
        h().start();
    }

    public c r(int i11) {
        if (k()) {
            this.f91014j.f(i11);
        }
        return this;
    }

    public c s(Runnable runnable) {
        return c(new b(runnable));
    }

    public c t(Runnable runnable) {
        return c(new a(runnable));
    }
}
