package o0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CustomViewTarget.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<T extends View, Z> implements k<Z> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @IdRes
    private static final int f83744f = com.bumptech.glide.g.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f83745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final T f83746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private View.OnAttachStateChangeListener f83747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f83748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f83749e;

    /* JADX INFO: compiled from: CustomViewTarget.java */
    @VisibleForTesting
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        @VisibleForTesting
        static Integer f83750e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f83751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<j> f83752b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f83753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private ViewTreeObserverOnPreDrawListenerC0627a f83754d;

        /* JADX INFO: renamed from: o0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CustomViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0627a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<a> f83755a;

            ViewTreeObserverOnPreDrawListenerC0627a(@NonNull a aVar) {
                this.f83755a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f83755a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(@NonNull View view) {
            this.f83751a = view;
        }

        private static int c(@NonNull Context context) {
            if (f83750e == null) {
                Display defaultDisplay = ((WindowManager) r0.i.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f83750e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f83750e.intValue();
        }

        private int e(int i11, int i12, int i13) {
            int i14 = i12 - i13;
            if (i14 > 0) {
                return i14;
            }
            if (this.f83753c && this.f83751a.isLayoutRequested()) {
                return 0;
            }
            int i15 = i11 - i13;
            if (i15 > 0) {
                return i15;
            }
            if (this.f83751a.isLayoutRequested() || i12 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f83751a.getContext());
        }

        private int f() {
            int paddingTop = this.f83751a.getPaddingTop() + this.f83751a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f83751a.getLayoutParams();
            return e(this.f83751a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f83751a.getPaddingLeft() + this.f83751a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f83751a.getLayoutParams();
            return e(this.f83751a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i11) {
            return i11 > 0 || i11 == Integer.MIN_VALUE;
        }

        private boolean i(int i11, int i12) {
            return h(i11) && h(i12);
        }

        private void j(int i11, int i12) {
            Iterator it = new ArrayList(this.f83752b).iterator();
            while (it.hasNext()) {
                ((j) it.next()).d(i11, i12);
            }
        }

        void a() {
            if (this.f83752b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f83751a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f83754d);
            }
            this.f83754d = null;
            this.f83752b.clear();
        }

        void d(@NonNull j jVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                jVar.d(iG, iF);
                return;
            }
            if (!this.f83752b.contains(jVar)) {
                this.f83752b.add(jVar);
            }
            if (this.f83754d == null) {
                ViewTreeObserver viewTreeObserver = this.f83751a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0627a viewTreeObserverOnPreDrawListenerC0627a = new ViewTreeObserverOnPreDrawListenerC0627a(this);
                this.f83754d = viewTreeObserverOnPreDrawListenerC0627a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0627a);
            }
        }

        void k(@NonNull j jVar) {
            this.f83752b.remove(jVar);
        }
    }

    public d(@NonNull T t11) {
        this.f83746b = (T) r0.i.d(t11);
        this.f83745a = new a(t11);
    }

    @Nullable
    private Object a() {
        return this.f83746b.getTag(f83744f);
    }

    private void c() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f83747c;
        if (onAttachStateChangeListener == null || this.f83749e) {
            return;
        }
        this.f83746b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f83749e = true;
    }

    private void f() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f83747c;
        if (onAttachStateChangeListener == null || !this.f83749e) {
            return;
        }
        this.f83746b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f83749e = false;
    }

    private void m(@Nullable Object obj) {
        this.f83746b.setTag(f83744f, obj);
    }

    @Override // o0.k
    public final void b(@Nullable Drawable drawable) {
        this.f83745a.b();
        j(drawable);
        if (this.f83748d) {
            return;
        }
        f();
    }

    @Override // o0.k
    public final void d(@NonNull j jVar) {
        this.f83745a.k(jVar);
    }

    @Override // o0.k
    public final void e(@Nullable Drawable drawable) {
        c();
        l(drawable);
    }

    @Override // o0.k
    public final void g(@NonNull j jVar) {
        this.f83745a.d(jVar);
    }

    @Override // o0.k
    @Nullable
    public final com.bumptech.glide.request.d getRequest() {
        Object objA = a();
        if (objA == null) {
            return null;
        }
        if (objA instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) objA;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // o0.k
    public final void i(@Nullable com.bumptech.glide.request.d dVar) {
        m(dVar);
    }

    protected abstract void j(@Nullable Drawable drawable);

    public String toString() {
        return "Target for: " + this.f83746b;
    }

    @Override // l0.f
    public void onDestroy() {
    }

    @Override // l0.f
    public void onStart() {
    }

    @Override // l0.f
    public void onStop() {
    }

    protected void l(@Nullable Drawable drawable) {
    }
}
