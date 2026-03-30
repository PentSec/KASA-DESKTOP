package com.tplink.iot.view.ipcamera.widget.topsnackbar;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.SwipeDismissBehavior2;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.c;

/* JADX INFO: loaded from: classes5.dex */
public final class TNotificationSnackbar {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Handler f55193j = new Handler(Looper.getMainLooper(), new c());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f55194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f55195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f55196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SnackbarLayout f55197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l f55199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CoordinatorLayout f55200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AccessibilityManager f55201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c.b f55202i = new f();

    public static class SnackbarLayout extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f55203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f55204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f55205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private TextView f55206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f55207e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f55208f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f55209g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f55210i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f55211k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private c f55212o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f55213p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private b f55214q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private a f55215r;

        interface a {
            void onViewAttachedToWindow(View view);

            void onViewDetachedFromWindow(View view);
        }

        interface b {
            void onLayoutChange(View view, int i11, int i12, int i13, int i14);
        }

        interface c {
            void a();
        }

        public SnackbarLayout(Context context) {
            this(context, null);
        }

        TextView getContentView() {
            return this.f55204b;
        }

        ImageView getImageView() {
            return this.f55205c;
        }

        TextView getMessageView() {
            return this.f55203a;
        }

        TextView getTimeView() {
            return this.f55206d;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            a aVar = this.f55215r;
            if (aVar != null) {
                aVar.onViewAttachedToWindow(this);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            a aVar = this.f55215r;
            if (aVar != null) {
                aVar.onViewDetachedFromWindow(this);
            }
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            this.f55203a = (TextView) findViewById(rz.f.snackbar_text);
            this.f55204b = (TextView) findViewById(rz.f.snackbar_content);
            this.f55205c = (ImageView) findViewById(rz.f.snackbar_image);
            this.f55206d = (TextView) findViewById(rz.f.snackbar_time);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
            b bVar;
            super.onLayout(z11, i11, i12, i13, i14);
            if (!z11 || (bVar = this.f55214q) == null) {
                return;
            }
            bVar.onLayoutChange(this, i11, i12, i13, i14);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            c cVar;
            c cVar2;
            int action = motionEvent.getAction();
            if (action == 0) {
                float y11 = motionEvent.getY();
                this.f55209g = y11;
                this.f55210i = y11;
                this.f55211k = false;
            } else if (action != 1) {
                if (action == 2) {
                    float y12 = motionEvent.getY();
                    this.f55210i = y12;
                    if (this.f55209g - y12 > 20.0f) {
                        if (!this.f55211k && (cVar2 = this.f55212o) != null) {
                            this.f55211k = true;
                            cVar2.a();
                        }
                        return true;
                    }
                }
            } else if (this.f55209g - this.f55210i > 20.0f) {
                if (!this.f55211k && (cVar = this.f55212o) != null) {
                    this.f55211k = true;
                    cVar.a();
                }
                return true;
            }
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.View
        protected void onWindowVisibilityChanged(int i11) {
            a aVar;
            super.onWindowVisibilityChanged(i11);
            if (i11 == 4 || (aVar = this.f55215r) == null) {
                return;
            }
            aVar.onViewDetachedFromWindow(this);
        }

        void setOnAttachStateChangeListener(a aVar) {
            this.f55215r = aVar;
        }

        void setOnLayoutChangeListener(b bVar) {
            this.f55214q = bVar;
        }

        public void setOnSwipeListener(c cVar) {
            this.f55212o = cVar;
        }

        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f55211k = false;
            this.f55213p = 20;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.SnackbarLayout);
            this.f55207e = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.SnackbarLayout_android_maxWidth, -1);
            this.f55208f = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.SnackbarLayout_maxActionInlineWidth, -1);
            if (typedArrayObtainStyledAttributes.hasValue(rz.k.SnackbarLayout_elevation)) {
                ViewCompat.setElevation(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(r1, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
            setClickable(true);
            LayoutInflater.from(context).inflate(rz.g.view_tsnackbar_notification_layout_include, this);
            ViewCompat.setAccessibilityLiveRegion(this, 1);
            ViewCompat.setImportantForAccessibility(this, 1);
        }

        View getCardView() {
            return this;
        }
    }

    class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 0) {
                ((TNotificationSnackbar) message.obj).H();
                return true;
            }
            if (i11 != 1) {
                return false;
            }
            ((TNotificationSnackbar) message.obj).s(message.arg1);
            return true;
        }
    }

    class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View.OnClickListener f55219a;

        d(View.OnClickListener onClickListener) {
            this.f55219a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = this.f55219a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            TNotificationSnackbar.this.l(1);
        }
    }

    class e implements SnackbarLayout.c {
        e() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TNotificationSnackbar.SnackbarLayout.c
        public void a() {
            TNotificationSnackbar.this.l(0);
        }
    }

    class f implements c.b {
        f() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.c.b
        public String content() {
            return TNotificationSnackbar.this.f55197d.f55203a.getText().toString();
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.c.b
        public void dismiss(int i11) {
            TNotificationSnackbar.f55193j.sendMessage(TNotificationSnackbar.f55193j.obtainMessage(1, i11, 0, TNotificationSnackbar.this));
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.c.b
        public View getParentView() {
            return TNotificationSnackbar.this.f55195b;
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.c.b
        public void show() {
            TNotificationSnackbar.f55193j.sendMessage(TNotificationSnackbar.f55193j.obtainMessage(0, TNotificationSnackbar.this));
        }
    }

    class g implements SwipeDismissBehavior2.c {
        g() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.SwipeDismissBehavior2.c
        public void onDismiss(View view) {
            view.setVisibility(8);
            TNotificationSnackbar.this.l(0);
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.SwipeDismissBehavior2.c
        public void onDragStateChanged(int i11) {
            if (i11 == 0) {
                com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().n(TNotificationSnackbar.this.f55202i);
            } else if (i11 == 1 || i11 == 2) {
                com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().c(TNotificationSnackbar.this.f55202i);
            }
        }
    }

    class h implements SnackbarLayout.b {
        h() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TNotificationSnackbar.SnackbarLayout.b
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14) {
            TNotificationSnackbar.this.j();
            TNotificationSnackbar.this.f55197d.setOnLayoutChangeListener(null);
        }
    }

    class j implements SnackbarLayout.b {
        j() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TNotificationSnackbar.SnackbarLayout.b
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14) {
            TNotificationSnackbar.this.f55197d.setOnLayoutChangeListener(null);
            if (TNotificationSnackbar.this.F()) {
                TNotificationSnackbar.this.j();
            } else {
                TNotificationSnackbar.this.x();
            }
        }
    }

    final class k extends SwipeDismissBehavior2<SnackbarLayout> {
        k() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.SwipeDismissBehavior2, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, SnackbarLayout snackbarLayout, MotionEvent motionEvent) {
            if (coordinatorLayout.isPointInChildBounds(snackbarLayout, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().c(TNotificationSnackbar.this.f55202i);
                } else if (actionMasked == 1 || actionMasked == 3) {
                    com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().n(TNotificationSnackbar.this.f55202i);
                }
            }
            return super.onInterceptTouchEvent(coordinatorLayout, snackbarLayout, motionEvent);
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.SwipeDismissBehavior2
        public boolean canSwipeDismissView(View view) {
            return view instanceof SnackbarLayout;
        }
    }

    private TNotificationSnackbar(ViewGroup viewGroup, int i11) {
        this.f55194a = 0;
        this.f55194a = i11;
        this.f55195b = viewGroup;
        Context context = viewGroup.getContext();
        this.f55196c = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (i11 == 1) {
            this.f55197d = (SnackbarLayout) layoutInflaterFrom.inflate(rz.g.view_bsnackbar_notification_layout, this.f55195b, false);
        } else {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) layoutInflaterFrom.inflate(rz.g.view_tsnackbar_notification_layout, this.f55195b, false);
            this.f55200g = coordinatorLayout;
            this.f55197d = (SnackbarLayout) coordinatorLayout.findViewById(rz.f.snackbar);
        }
        this.f55201h = (AccessibilityManager) this.f55196c.getSystemService("accessibility");
        if (i11 == 0) {
            if (this.f55196c.getResources().getConfiguration().orientation == 2) {
                this.f55197d.setMinimumHeight(com.tplink.iot.view.ipcamera.widget.topsnackbar.b.a(this.f55196c));
                this.f55197d.f55203a.setGravity(17);
            } else {
                this.f55197d.setPadding(0, com.tplink.iot.view.ipcamera.widget.topsnackbar.b.b(this.f55196c), 0, 0);
                this.f55197d.setMinimumHeight((com.tplink.iot.view.ipcamera.widget.topsnackbar.b.a(this.f55196c) / 2) + com.tplink.iot.view.ipcamera.widget.topsnackbar.b.b(this.f55196c));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F() {
        return !this.f55201h.isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        Animation animationO = this.f55194a == 0 ? o() : n();
        animationO.setInterpolator(com.tplink.iot.view.ipcamera.widget.topsnackbar.a.f55256b);
        animationO.setDuration(250L);
        animationO.setAnimationListener(new a());
        this.f55197d.startAnimation(animationO);
    }

    private void k(int i11) {
        Animation animationQ = this.f55194a == 0 ? q() : p();
        animationQ.setInterpolator(com.tplink.iot.view.ipcamera.widget.topsnackbar.a.f55256b);
        animationQ.setDuration(250L);
        animationQ.setAnimationListener(new b(i11));
        this.f55197d.startAnimation(animationQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i11) {
        com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().d(this.f55202i, i11);
    }

    private static ViewGroup m(View view) {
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

    private Animation n() {
        return AnimationUtils.loadAnimation(this.f55197d.getContext(), rz.b.design_snackbar_in);
    }

    private Animation o() {
        return AnimationUtils.loadAnimation(this.f55197d.getContext(), rz.b.snackbar_top_in);
    }

    private Animation p() {
        return AnimationUtils.loadAnimation(this.f55197d.getContext(), rz.b.design_snackbar_out);
    }

    private Animation q() {
        return AnimationUtils.loadAnimation(this.f55197d.getContext(), rz.b.snackbar_top_out);
    }

    public static ViewGroup r(Activity activity) {
        return (ViewGroup) activity.findViewById(R.id.content).getRootView();
    }

    public static TNotificationSnackbar u(@NonNull Activity activity, @NonNull CharSequence charSequence, int i11) {
        return v(r(activity), charSequence, i11);
    }

    @NonNull
    public static TNotificationSnackbar v(@NonNull View view, @NonNull CharSequence charSequence, int i11) {
        TNotificationSnackbar tNotificationSnackbar = new TNotificationSnackbar(m(view), 0);
        tNotificationSnackbar.E(charSequence);
        tNotificationSnackbar.B(i11);
        return tNotificationSnackbar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(int i11) {
        com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().l(this.f55202i);
        l lVar = this.f55199f;
        if (lVar != null) {
            lVar.a(this, i11);
        }
        ViewParent parent = this.f55197d.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f55197d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().m(this.f55202i);
        l lVar = this.f55199f;
        if (lVar != null) {
            lVar.b(this);
        }
    }

    @NonNull
    public TNotificationSnackbar A(@NonNull CharSequence charSequence) {
        this.f55197d.getContentView().setText(charSequence);
        return this;
    }

    @NonNull
    public TNotificationSnackbar B(int i11) {
        this.f55198e = i11;
        return this;
    }

    @NonNull
    public TNotificationSnackbar C(Bitmap bitmap) {
        ImageView imageView = this.f55197d.getImageView();
        if (bitmap != null) {
            imageView.setVisibility(0);
            imageView.setImageBitmap(bitmap);
        } else {
            imageView.setVisibility(8);
        }
        return this;
    }

    public TNotificationSnackbar D(boolean z11) {
        if (z11) {
            this.f55197d.setOnSwipeListener(new e());
        }
        return this;
    }

    @NonNull
    public TNotificationSnackbar E(@NonNull CharSequence charSequence) {
        this.f55197d.getMessageView().setText(charSequence);
        return this;
    }

    public void G() {
        com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().p(this.f55198e, this.f55202i);
    }

    final void H() {
        if (this.f55197d.getParent() != null) {
            ViewGroup.LayoutParams layoutParams = this.f55197d.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                k kVar = new k();
                kVar.setStartAlphaSwipeDistance(0.1f);
                kVar.setEndAlphaSwipeDistance(0.6f);
                kVar.setSwipeDirection(2);
                kVar.a(new g());
                CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                layoutParams2.setBehavior(kVar);
                layoutParams2.setMargins(0, 0, 0, 0);
            }
            this.f55195b.addView(this.f55200g);
        }
        if (ViewCompat.isLaidOut(this.f55197d)) {
            j();
        } else {
            this.f55197d.setOnLayoutChangeListener(new h());
        }
        this.f55197d.setOnAttachStateChangeListener(new i());
        if (!ViewCompat.isLaidOut(this.f55197d)) {
            this.f55197d.setOnLayoutChangeListener(new j());
        } else if (F()) {
            j();
        } else {
            x();
        }
    }

    final void s(int i11) {
        if (F() && this.f55197d.getVisibility() == 0) {
            k(i11);
        } else {
            w(i11);
        }
    }

    public boolean t() {
        return com.tplink.iot.view.ipcamera.widget.topsnackbar.c.e().h(this.f55202i);
    }

    @NonNull
    public TNotificationSnackbar y(l lVar) {
        this.f55199f = lVar;
        return this;
    }

    @NonNull
    public TNotificationSnackbar z(View.OnClickListener onClickListener) {
        this.f55197d.getCardView().setOnClickListener(new d(onClickListener));
        return this;
    }

    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            TNotificationSnackbar.this.x();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f55217a;

        b(int i11) {
            this.f55217a = i11;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            TNotificationSnackbar.this.w(this.f55217a);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class i implements SnackbarLayout.a {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TNotificationSnackbar.this.w(3);
            }
        }

        i() {
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TNotificationSnackbar.SnackbarLayout.a
        public void onViewDetachedFromWindow(View view) {
            if (TNotificationSnackbar.this.t()) {
                TNotificationSnackbar.f55193j.post(new a());
            }
        }

        @Override // com.tplink.iot.view.ipcamera.widget.topsnackbar.TNotificationSnackbar.SnackbarLayout.a
        public void onViewAttachedToWindow(View view) {
        }
    }

    public static abstract class l {
        public void b(TNotificationSnackbar tNotificationSnackbar) {
        }

        public void a(TNotificationSnackbar tNotificationSnackbar, int i11) {
        }
    }
}
