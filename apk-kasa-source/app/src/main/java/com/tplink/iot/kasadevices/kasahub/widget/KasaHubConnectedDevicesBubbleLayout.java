package com.tplink.iot.kasadevices.kasahub.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.LayoutKasaHubConnectedDevicesBubbleBinding;
import com.tplink.libbaseui.base.utils.e;
import kotlin.Metadata;
import pf0.f;
import pf0.j;
import r10.d;
import w10.c;

/* JADX INFO: compiled from: KasaHubConnectedDevicesBubbleLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0002\u0018\u001dB\u000f\u0012\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u0016\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0014\u0010\u0014\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012J\u0006\u0010\u0015\u001a\u00020\u0005J\u0006\u0010\u0016\u001a\u00020\u0005R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010*R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u0010/\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u0014\u00100\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00102¨\u00068"}, d2 = {"Lcom/tplink/iot/kasadevices/kasahub/widget/KasaHubConnectedDevicesBubbleLayout;", "", "Landroid/view/View;", "anchorView", "triangleAnchorView", "Lpf0/j;", "m", "l", "", "e", "f", "g", "r", "s", "", "k", "p", "q", "Lkotlin/Function0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "o", "h", "i", "Landroid/view/ViewGroup;", "a", "Landroid/view/ViewGroup;", "mContentView", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "mLayoutInflater", "Lcom/tplink/iot/databinding/LayoutKasaHubConnectedDevicesBubbleBinding;", "c", "Lpf0/f;", "j", "()Lcom/tplink/iot/databinding/LayoutKasaHubConnectedDevicesBubbleBinding;", "mBinding", "d", "Z", "mIsShown", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "mConnectedDeviceViewRect", "Lyf0/a;", "mConnectedDeviceViewOnClickListener", "I", "mHintTvMinMarginHorizontal", "mTriangleMinMarginHorizontal", "Landroid/animation/ObjectAnimator;", "Landroid/animation/ObjectAnimator;", "mAnimator", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaHubConnectedDevicesBubbleLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup mContentView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShown;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Rect mConnectedDeviceViewRect;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private yf0.a<j> mConnectedDeviceViewOnClickListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int mHintTvMinMarginHorizontal;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int mTriangleMinMarginHorizontal;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator mAnimator;

    /* JADX INFO: compiled from: KasaHubConnectedDevicesBubbleLayout.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017R\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/kasadevices/kasahub/widget/KasaHubConnectedDevicesBubbleLayout$b;", "Landroid/view/View$OnTouchListener;", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "a", "Z", "mMoved", "", "b", "I", "mTouchSlop", "", "c", "F", "mLastX", "d", "mLastY", "view", "<init>", "(Lcom/tplink/iot/kasadevices/kasahub/widget/KasaHubConnectedDevicesBubbleLayout;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class b implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean mMoved;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int mTouchSlop;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float mLastX;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private float mLastY;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ KasaHubConnectedDevicesBubbleLayout f42633e;

        public b(KasaHubConnectedDevicesBubbleLayout kasaHubConnectedDevicesBubbleLayout, View view) {
            kotlin.jvm.internal.j.h(view, "view");
            this.f42633e = kasaHubConnectedDevicesBubbleLayout;
            this.mTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
        @Override // android.view.View.OnTouchListener
        @android.annotation.SuppressLint({"ClickableViewAccessibility"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r4, android.view.MotionEvent r5) {
            /*
                r3 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.j.h(r4, r0)
                java.lang.String r4 = "event"
                kotlin.jvm.internal.j.h(r5, r4)
                int r4 = r5.getAction()
                r0 = 0
                r1 = 1
                if (r4 == 0) goto L70
                if (r4 == r1) goto L42
                r2 = 2
                if (r4 == r2) goto L1b
                r2 = 3
                if (r4 == r2) goto L42
                goto L7e
            L1b:
                float r4 = r3.mLastX
                float r0 = r5.getX()
                float r4 = r4 - r0
                float r4 = java.lang.Math.abs(r4)
                int r0 = r3.mTouchSlop
                float r0 = (float) r0
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 > 0) goto L3f
                float r4 = r3.mLastY
                float r5 = r5.getY()
                float r4 = r4 - r5
                float r4 = java.lang.Math.abs(r4)
                int r5 = r3.mTouchSlop
                float r5 = (float) r5
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 <= 0) goto L7e
            L3f:
                r3.mMoved = r1
                goto L7e
            L42:
                boolean r4 = r3.mMoved
                if (r4 != 0) goto L7e
                com.tplink.iot.kasadevices.kasahub.widget.KasaHubConnectedDevicesBubbleLayout r4 = r3.f42633e
                android.graphics.Rect r4 = com.tplink.iot.kasadevices.kasahub.widget.KasaHubConnectedDevicesBubbleLayout.c(r4)
                float r2 = r5.getRawX()
                int r2 = (int) r2
                float r5 = r5.getRawY()
                int r5 = (int) r5
                boolean r4 = r4.contains(r2, r5)
                if (r4 == 0) goto L68
                com.tplink.iot.kasadevices.kasahub.widget.KasaHubConnectedDevicesBubbleLayout r4 = r3.f42633e
                yf0.a r4 = com.tplink.iot.kasadevices.kasahub.widget.KasaHubConnectedDevicesBubbleLayout.b(r4)
                if (r4 == 0) goto L6d
                r4.invoke()
                goto L6d
            L68:
                com.tplink.iot.kasadevices.kasahub.widget.KasaHubConnectedDevicesBubbleLayout r4 = r3.f42633e
                r4.i()
            L6d:
                r3.mMoved = r0
                goto L7e
            L70:
                r3.mMoved = r0
                float r4 = r5.getX()
                r3.mLastX = r4
                float r4 = r5.getY()
                r3.mLastY = r4
            L7e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasahub.widget.KasaHubConnectedDevicesBubbleLayout.b.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    public KasaHubConnectedDevicesBubbleLayout(AppCompatActivity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id.content);
        kotlin.jvm.internal.j.g(viewFindViewById, "activity.findViewById(android.R.id.content)");
        this.mContentView = (ViewGroup) viewFindViewById;
        this.mLayoutInflater = LayoutInflater.from(activity);
        this.mBinding = kotlin.b.b(new yf0.a<LayoutKasaHubConnectedDevicesBubbleBinding>() { // from class: com.tplink.iot.kasadevices.kasahub.widget.KasaHubConnectedDevicesBubbleLayout$mBinding$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LayoutKasaHubConnectedDevicesBubbleBinding invoke() {
                LayoutKasaHubConnectedDevicesBubbleBinding layoutKasaHubConnectedDevicesBubbleBindingD = LayoutKasaHubConnectedDevicesBubbleBinding.d(this.this$0.mLayoutInflater, null, false);
                kotlin.jvm.internal.j.g(layoutKasaHubConnectedDevicesBubbleBindingD, "inflate(mLayoutInflater, null, false)");
                return layoutKasaHubConnectedDevicesBubbleBindingD;
            }
        });
        this.mConnectedDeviceViewRect = new Rect();
        this.mHintTvMinMarginHorizontal = e.a(activity, 8.0f);
        this.mTriangleMinMarginHorizontal = e.a(activity, 24.0f);
    }

    private final int e(View anchorView) {
        Rect rect = new Rect();
        anchorView.getGlobalVisibleRect(rect);
        return j().getRoot().getHeight() - rect.top;
    }

    private final int f(View triangleAnchorView) {
        Rect rect = new Rect();
        triangleAnchorView.getGlobalVisibleRect(rect);
        int width = j().getRoot().getWidth() - j().f37355c.getWidth();
        int i11 = this.mHintTvMinMarginHorizontal;
        int iMin = Math.min(Math.max(i11, (int) ((rect.left + (triangleAnchorView.getWidth() / 2.0f)) - (j().f37355c.getWidth() / 2.0f))), width - i11);
        qb0.a.q("Hub", "calcTriangleViewMarginStart global visible rect: " + rect + ". realMarginStart: " + iMin);
        return iMin;
    }

    private final int g(View triangleAnchorView) {
        Rect rect = new Rect();
        triangleAnchorView.getGlobalVisibleRect(rect);
        int width = j().getRoot().getWidth() - j().f37354b.getWidth();
        int i11 = this.mTriangleMinMarginHorizontal;
        int iMin = Math.min(Math.max(i11, (int) ((rect.left + (triangleAnchorView.getWidth() / 2.0f)) - (j().f37354b.getWidth() / 2.0f))), width - i11);
        qb0.a.q("Hub", "calcTriangleViewMarginStart global visible rect: " + rect + ". realMarginStart: " + iMin);
        return iMin;
    }

    private final LayoutKasaHubConnectedDevicesBubbleBinding j() {
        return (LayoutKasaHubConnectedDevicesBubbleBinding) this.mBinding.getValue();
    }

    private final boolean k() {
        return d.H0().c("sp_kasa_hub_show_connect_device_bubble" + c.k(), false);
    }

    private final void l() {
        LayoutKasaHubConnectedDevicesBubbleBinding layoutKasaHubConnectedDevicesBubbleBindingJ = j();
        View root = layoutKasaHubConnectedDevicesBubbleBindingJ.getRoot();
        View root2 = layoutKasaHubConnectedDevicesBubbleBindingJ.getRoot();
        kotlin.jvm.internal.j.g(root2, "root");
        root.setOnTouchListener(new b(this, root2));
    }

    private final void m(final View view, final View view2) {
        view.getGlobalVisibleRect(this.mConnectedDeviceViewRect);
        view.post(new Runnable() { // from class: com.tplink.iot.kasadevices.kasahub.widget.a
            @Override // java.lang.Runnable
            public final void run() {
                KasaHubConnectedDevicesBubbleLayout.n(this.f42650a, view, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(KasaHubConnectedDevicesBubbleLayout this$0, View anchorView, View triangleAnchorView) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(anchorView, "$anchorView");
        kotlin.jvm.internal.j.h(triangleAnchorView, "$triangleAnchorView");
        int iE = this$0.e(anchorView);
        LinearLayout linearLayout = this$0.j().f37353a;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.bubbleRoot");
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, iE);
        linearLayout.setLayoutParams(marginLayoutParams);
        int iF = this$0.f(triangleAnchorView);
        TextViewPlus textViewPlus = this$0.j().f37355c;
        kotlin.jvm.internal.j.g(textViewPlus, "mBinding.tvHint");
        ViewGroup.LayoutParams layoutParams2 = textViewPlus.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.setMargins(iF, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
        textViewPlus.setLayoutParams(marginLayoutParams2);
        int iG = this$0.g(triangleAnchorView);
        View view = this$0.j().f37354b;
        kotlin.jvm.internal.j.g(view, "mBinding.triangleView");
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams3.setMargins(iG, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
        view.setLayoutParams(marginLayoutParams3);
        LinearLayout linearLayout2 = this$0.j().f37353a;
        kotlin.jvm.internal.j.g(linearLayout2, "mBinding.bubbleRoot");
        linearLayout2.setVisibility(0);
        this$0.r();
    }

    private final void p() {
        d.H0().h("sp_kasa_hub_show_connect_device_bubble" + c.k(), true);
    }

    private final void r() {
        ObjectAnimator objectAnimator = this.mAnimator;
        if (objectAnimator != null) {
            if (objectAnimator.isRunning()) {
                return;
            }
            objectAnimator.start();
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(j().f37353a, "translationY", 0.0f, -36.0f);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.start();
            this.mAnimator = objectAnimatorOfFloat;
        }
    }

    private final void s() {
        ObjectAnimator objectAnimator = this.mAnimator;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
    }

    public final void h() {
        if (this.mIsShown) {
            this.mIsShown = false;
            s();
            this.mContentView.removeView(j().getRoot());
        }
    }

    public final void i() {
        h();
        p();
    }

    public final void o(yf0.a<j> listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mConnectedDeviceViewOnClickListener = listener;
    }

    public final void q(View anchorView, View triangleAnchorView) {
        kotlin.jvm.internal.j.h(anchorView, "anchorView");
        kotlin.jvm.internal.j.h(triangleAnchorView, "triangleAnchorView");
        if (this.mIsShown || k()) {
            return;
        }
        this.mIsShown = true;
        l();
        this.mContentView.addView(j().getRoot(), new ViewGroup.LayoutParams(-1, -1));
        m(anchorView, triangleAnchorView);
    }
}
