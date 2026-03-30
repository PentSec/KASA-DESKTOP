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
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ViewTarget.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class l<T extends View, Z> extends o0.a<Z> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f83761g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f83762i = com.bumptech.glide.g.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final T f83763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f83764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private View.OnAttachStateChangeListener f83765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f83766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f83767f;

    /* JADX INFO: compiled from: ViewTarget.java */
    @VisibleForTesting
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        @VisibleForTesting
        static Integer f83768e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f83769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<j> f83770b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f83771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private ViewTreeObserverOnPreDrawListenerC0628a f83772d;

        /* JADX INFO: renamed from: o0.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0628a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<a> f83773a;

            ViewTreeObserverOnPreDrawListenerC0628a(@NonNull a aVar) {
                this.f83773a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f83773a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(@NonNull View view) {
            this.f83769a = view;
        }

        private static int c(@NonNull Context context) {
            if (f83768e == null) {
                Display defaultDisplay = ((WindowManager) r0.i.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f83768e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f83768e.intValue();
        }

        private int e(int i11, int i12, int i13) {
            int i14 = i12 - i13;
            if (i14 > 0) {
                return i14;
            }
            if (this.f83771c && this.f83769a.isLayoutRequested()) {
                return 0;
            }
            int i15 = i11 - i13;
            if (i15 > 0) {
                return i15;
            }
            if (this.f83769a.isLayoutRequested() || i12 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.f83769a.getContext());
        }

        private int f() {
            int paddingTop = this.f83769a.getPaddingTop() + this.f83769a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f83769a.getLayoutParams();
            return e(this.f83769a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.f83769a.getPaddingLeft() + this.f83769a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f83769a.getLayoutParams();
            return e(this.f83769a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i11) {
            return i11 > 0 || i11 == Integer.MIN_VALUE;
        }

        private boolean i(int i11, int i12) {
            return h(i11) && h(i12);
        }

        private void j(int i11, int i12) {
            Iterator it = new ArrayList(this.f83770b).iterator();
            while (it.hasNext()) {
                ((j) it.next()).d(i11, i12);
            }
        }

        void a() {
            if (this.f83770b.isEmpty()) {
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
            ViewTreeObserver viewTreeObserver = this.f83769a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f83772d);
            }
            this.f83772d = null;
            this.f83770b.clear();
        }

        void d(@NonNull j jVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                jVar.d(iG, iF);
                return;
            }
            if (!this.f83770b.contains(jVar)) {
                this.f83770b.add(jVar);
            }
            if (this.f83772d == null) {
                ViewTreeObserver viewTreeObserver = this.f83769a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0628a viewTreeObserverOnPreDrawListenerC0628a = new ViewTreeObserverOnPreDrawListenerC0628a(this);
                this.f83772d = viewTreeObserverOnPreDrawListenerC0628a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0628a);
            }
        }

        void k(@NonNull j jVar) {
            this.f83770b.remove(jVar);
        }
    }

    public l(@NonNull T t11) {
        this.f83763b = (T) r0.i.d(t11);
        this.f83764c = new a(t11);
    }

    @Nullable
    private Object f() {
        return this.f83763b.getTag(f83762i);
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f83765d;
        if (onAttachStateChangeListener == null || this.f83767f) {
            return;
        }
        this.f83763b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f83767f = true;
    }

    private void l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f83765d;
        if (onAttachStateChangeListener == null || !this.f83767f) {
            return;
        }
        this.f83763b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f83767f = false;
    }

    private void m(@Nullable Object obj) {
        f83761g = true;
        this.f83763b.setTag(f83762i, obj);
    }

    @Override // o0.a, o0.k
    @CallSuper
    public void b(@Nullable Drawable drawable) {
        super.b(drawable);
        this.f83764c.b();
        if (this.f83766e) {
            return;
        }
        l();
    }

    @Override // o0.k
    @CallSuper
    public void d(@NonNull j jVar) {
        this.f83764c.k(jVar);
    }

    @Override // o0.a, o0.k
    @CallSuper
    public void e(@Nullable Drawable drawable) {
        super.e(drawable);
        j();
    }

    @Override // o0.k
    @CallSuper
    public void g(@NonNull j jVar) {
        this.f83764c.d(jVar);
    }

    @Override // o0.a, o0.k
    @Nullable
    public com.bumptech.glide.request.d getRequest() {
        Object objF = f();
        if (objF == null) {
            return null;
        }
        if (objF instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) objF;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // o0.a, o0.k
    public void i(@Nullable com.bumptech.glide.request.d dVar) {
        m(dVar);
    }

    public String toString() {
        return "Target for: " + this.f83763b;
    }
}
