package com.tplink.iot.view.ipcamera.widget.topsnackbar;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.c;
import rz.k;

/* JADX INFO: loaded from: classes5.dex */
public final class TSnackbar {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Handler f55229h = new Handler(Looper.getMainLooper(), new b());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f55231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f55232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SnackbarLayout f55233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AccessibilityManager f55235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c.b f55236g;

    public static class SnackbarLayout extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f55237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f55238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f55239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f55240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b f55241e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private a f55242f;

        interface a {
            void onViewAttachedToWindow(View view);

            void onViewDetachedFromWindow(View view);
        }

        interface b {
            void onLayoutChange(View view, int i11, int i12, int i13, int i14);
        }

        public SnackbarLayout(Context context) {
            this(context, null);
        }

        TextView getActionView() {
            return this.f55238b;
        }

        TextView getMessageView() {
            return this.f55237a;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            a aVar = this.f55242f;
            if (aVar != null) {
                aVar.onViewAttachedToWindow(this);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            a aVar = this.f55242f;
            if (aVar != null) {
                aVar.onViewDetachedFromWindow(this);
            }
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            this.f55237a = (TextView) findViewById(rz.f.snackbar_text);
            this.f55238b = (TextView) findViewById(rz.f.snackbar_action);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
            b bVar;
            super.onLayout(z11, i11, i12, i13, i14);
            if (!z11 || (bVar = this.f55241e) == null) {
                return;
            }
            bVar.onLayoutChange(this, i11, i12, i13, i14);
        }

        void setOnAttachStateChangeListener(a aVar) {
            this.f55242f = aVar;
        }

        void setOnLayoutChangeListener(b bVar) {
            this.f55241e = bVar;
        }

        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.SnackbarLayout);
            this.f55239c = typedArrayObtainStyledAttributes.getDimensionPixelSize(k.SnackbarLayout_android_maxWidth, -1);
            this.f55240d = typedArrayObtainStyledAttributes.getDimensionPixelSize(k.SnackbarLayout_maxActionInlineWidth, -1);
            if (typedArrayObtainStyledAttributes.hasValue(k.SnackbarLayout_elevation)) {
                ViewCompat.setElevation(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(r0, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
            setClickable(true);
            LayoutInflater.from(context).inflate(rz.g.view_tsnackbar_layout_include, this);
            ViewCompat.setAccessibilityLiveRegion(this, 1);
            ViewCompat.setImportantForAccessibility(this, 1);
        }
    }

    class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 0) {
                ((TSnackbar) message.obj).P();
                return true;
            }
            if (i11 != 1) {
                return false;
            }
            ((TSnackbar) message.obj).u(message.arg1);
            return true;
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View.OnClickListener f55245a;

        c(View.OnClickListener onClickListener) {
            this.f55245a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f55245a.onClick(view);
            TSnackbar.this.m(1);
        }
    }

    class d implements c.b {
        d() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.c.b
        public String content() {
            return TSnackbar.this.f55233d.f55237a.getText().toString();
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.c.b
        public void dismiss(int i11) {
            TSnackbar.f55229h.sendMessage(TSnackbar.f55229h.obtainMessage(1, i11, 0, TSnackbar.this));
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.c.b
        public View getParentView() {
            return TSnackbar.this.f55231b;
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.c.b
        public void show() {
            TSnackbar.f55229h.sendMessage(TSnackbar.f55229h.obtainMessage(0, TSnackbar.this));
        }
    }

    class e implements SwipeDismissBehavior.OnDismissListener {
        e() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.OnDismissListener
        public void onDismiss(View view) {
            view.setVisibility(8);
            TSnackbar.this.m(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.OnDismissListener
        public void onDragStateChanged(int i11) {
            if (i11 == 0) {
                com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().n(TSnackbar.this.f55236g);
            } else if (i11 == 1 || i11 == 2) {
                com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().c(TSnackbar.this.f55236g);
            }
        }
    }

    class f implements SnackbarLayout.b {
        f() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar.SnackbarLayout.b
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14) {
            TSnackbar.this.k();
            TSnackbar.this.f55233d.setOnLayoutChangeListener(null);
        }
    }

    class h implements SnackbarLayout.b {
        h() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar.SnackbarLayout.b
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14) {
            TSnackbar.this.f55233d.setOnLayoutChangeListener(null);
            if (TSnackbar.this.N()) {
                TSnackbar.this.k();
            } else {
                TSnackbar.this.F();
            }
        }
    }

    final class j extends SwipeDismissBehavior<SnackbarLayout> {
        j() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, SnackbarLayout snackbarLayout, MotionEvent motionEvent) {
            if (coordinatorLayout.isPointInChildBounds(snackbarLayout, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().c(TSnackbar.this.f55236g);
                } else if (actionMasked == 1 || actionMasked == 3) {
                    com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().n(TSnackbar.this.f55236g);
                }
            }
            return super.onInterceptTouchEvent(coordinatorLayout, snackbarLayout, motionEvent);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean canSwipeDismissView(View view) {
            return view instanceof SnackbarLayout;
        }
    }

    private TSnackbar(ViewGroup viewGroup, int i11) {
        this(viewGroup, i11, 0);
    }

    @NonNull
    public static TSnackbar A(@NonNull View view, @NonNull CharSequence charSequence, int i11) {
        TSnackbar tSnackbar = new TSnackbar(n(view), 0);
        tSnackbar.M(charSequence);
        tSnackbar.L(i11);
        return tSnackbar;
    }

    @NonNull
    public static TSnackbar B(@NonNull Fragment fragment, @StringRes int i11, int i12) {
        return A(t(fragment), fragment.getResources().getText(i11), i12);
    }

    public static TSnackbar C(@NonNull Fragment fragment, @NonNull CharSequence charSequence, int i11) {
        return A(t(fragment), charSequence, i11);
    }

    @NonNull
    public static TSnackbar D(@NonNull View view, @NonNull CharSequence charSequence, int i11, int i12) {
        TSnackbar tSnackbar = new TSnackbar(n(view), 0, i12);
        tSnackbar.M(charSequence);
        tSnackbar.L(i11);
        return tSnackbar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(int i11) {
        com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().l(this.f55236g);
        ViewParent parent = this.f55233d.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f55233d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().m(this.f55236g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N() {
        return !this.f55235f.isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        Animation animationP = this.f55230a == 0 ? p() : o();
        animationP.setInterpolator(com.tplink.iot.view.ipcamera.widget.topsnackbar.a.f55256b);
        animationP.setDuration(250L);
        animationP.setAnimationListener(new i());
        this.f55233d.startAnimation(animationP);
    }

    private void l(int i11) {
        Animation animationR = this.f55230a == 0 ? r() : q();
        animationR.setInterpolator(com.tplink.iot.view.ipcamera.widget.topsnackbar.a.f55256b);
        animationR.setDuration(250L);
        animationR.setAnimationListener(new a(i11));
        this.f55233d.startAnimation(animationR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i11) {
        com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().d(this.f55236g, i11);
    }

    private static ViewGroup n(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    private Animation o() {
        return AnimationUtils.loadAnimation(this.f55233d.getContext(), rz.b.design_snackbar_in);
    }

    private Animation p() {
        return AnimationUtils.loadAnimation(this.f55233d.getContext(), rz.b.snackbar_top_in);
    }

    private Animation q() {
        return AnimationUtils.loadAnimation(this.f55233d.getContext(), rz.b.design_snackbar_out);
    }

    private Animation r() {
        return AnimationUtils.loadAnimation(this.f55233d.getContext(), rz.b.snackbar_top_out);
    }

    public static ViewGroup s(Activity activity) {
        return (ViewGroup) activity.findViewById(R.id.content).getRootView();
    }

    public static ViewGroup t(Fragment fragment) {
        return s(fragment.getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(View.OnClickListener onClickListener, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        m(1);
    }

    @NonNull
    public static TSnackbar x(@NonNull Activity activity, @StringRes int i11, int i12) {
        return A(s(activity), activity.getResources().getText(i11), i12);
    }

    public static TSnackbar y(@NonNull Activity activity, @NonNull CharSequence charSequence, int i11) {
        return A(s(activity), charSequence, i11);
    }

    @NonNull
    public static TSnackbar z(@NonNull View view, @StringRes int i11, int i12) {
        return A(view, view.getResources().getText(i11), i12);
    }

    @NonNull
    public TSnackbar G(@StringRes int i11, View.OnClickListener onClickListener) {
        return I(this.f55232c.getText(i11), onClickListener);
    }

    @NonNull
    public TSnackbar H(Drawable drawable, final View.OnClickListener onClickListener) {
        TextView actionView = this.f55233d.getActionView();
        if (drawable == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
        } else {
            actionView.setVisibility(0);
            actionView.setBackground(drawable);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.widget.topsnackbar.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f55269a.w(onClickListener, view);
                }
            });
        }
        return this;
    }

    @NonNull
    public TSnackbar I(CharSequence charSequence, View.OnClickListener onClickListener) {
        TextView actionView = this.f55233d.getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
        } else {
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new c(onClickListener));
        }
        return this;
    }

    @NonNull
    public TSnackbar J(@ColorInt int i11) {
        this.f55233d.getActionView().setTextColor(i11);
        return this;
    }

    public TSnackbar K(@ColorInt int i11) {
        this.f55233d.setBackgroundColor(i11);
        return this;
    }

    @NonNull
    public TSnackbar L(int i11) {
        this.f55234e = i11;
        return this;
    }

    @NonNull
    public TSnackbar M(@NonNull CharSequence charSequence) {
        this.f55233d.getMessageView().setText(charSequence);
        return this;
    }

    public void O() {
        com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().p(this.f55234e, this.f55236g);
    }

    final void P() {
        if (this.f55233d.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f55233d.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                j jVar = new j();
                jVar.setStartAlphaSwipeDistance(0.1f);
                jVar.setEndAlphaSwipeDistance(0.6f);
                jVar.setSwipeDirection(0);
                jVar.setListener(new e());
                CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                layoutParams2.setBehavior(jVar);
                layoutParams2.setMargins(0, -30, 0, 0);
            }
            this.f55231b.addView(this.f55233d);
        }
        if (ViewCompat.isLaidOut(this.f55233d)) {
            k();
        } else {
            this.f55233d.setOnLayoutChangeListener(new f());
        }
        this.f55233d.setOnAttachStateChangeListener(new g());
        if (!ViewCompat.isLaidOut(this.f55233d)) {
            this.f55233d.setOnLayoutChangeListener(new h());
        } else if (N()) {
            k();
        } else {
            F();
        }
    }

    final void u(int i11) {
        if (N() && this.f55233d.getVisibility() == 0) {
            l(i11);
        } else {
            E(i11);
        }
    }

    public boolean v() {
        return com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().h(this.f55236g);
    }

    private TSnackbar(ViewGroup viewGroup, int i11, int i12) {
        this.f55230a = 0;
        this.f55236g = new d();
        this.f55230a = i11;
        this.f55231b = viewGroup;
        Context context = viewGroup.getContext();
        this.f55232c = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (i11 == 1) {
            this.f55233d = (SnackbarLayout) layoutInflaterFrom.inflate(rz.g.view_bsnackbar_layout, this.f55231b, false);
        } else {
            this.f55233d = (SnackbarLayout) layoutInflaterFrom.inflate(rz.g.view_tsnackbar_layout, this.f55231b, false);
        }
        this.f55235f = (AccessibilityManager) this.f55232c.getSystemService("accessibility");
        if (i11 != 0) {
            this.f55233d.setPadding(0, i12, 0, 0);
            return;
        }
        if (this.f55232c.getResources().getConfiguration().orientation != 2) {
            this.f55233d.setPadding(0, com.tplink.iot.view.ipcamera.widget.topsnackbar.b.b(this.f55232c), 0, i12);
            this.f55233d.setMinimumHeight((com.tplink.iot.view.ipcamera.widget.topsnackbar.b.a(this.f55232c) / 2) + com.tplink.iot.view.ipcamera.widget.topsnackbar.b.b(this.f55232c));
        } else {
            this.f55233d.setMinimumHeight(com.tplink.iot.view.ipcamera.widget.topsnackbar.b.a(this.f55232c));
            this.f55233d.f55237a.setGravity(17);
            this.f55233d.setPadding(0, com.tplink.iot.view.ipcamera.widget.topsnackbar.b.b(this.f55232c), 0, i12);
        }
    }

    class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f55243a;

        a(int i11) {
            this.f55243a = i11;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            TSnackbar.this.E(this.f55243a);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class g implements SnackbarLayout.a {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TSnackbar.this.E(3);
            }
        }

        g() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar.SnackbarLayout.a
        public void onViewDetachedFromWindow(View view) {
            if (TSnackbar.this.v()) {
                TSnackbar.f55229h.post(new a());
            }
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar.SnackbarLayout.a
        public void onViewAttachedToWindow(View view) {
        }
    }

    class i implements Animation.AnimationListener {
        i() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            TSnackbar.this.F();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
