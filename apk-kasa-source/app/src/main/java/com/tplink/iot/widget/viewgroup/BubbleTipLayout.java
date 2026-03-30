package com.tplink.iot.widget.viewgroup;

import android.R;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import com.tplink.iot.databinding.LayoutBubbleTipBinding;
import kotlin.Metadata;

/* JADX INFO: compiled from: BubbleTipLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\bJ\u001a\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0011J\u0006\u0010\u0015\u001a\u00020\u0005R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001e\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010(R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010+R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u0014\u00100\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010(R\u0014\u00101\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u0016\u00102\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010&R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00104¨\u0006:"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "", "Landroid/view/View;", "anchorView", "triangleAnchorView", "Lpf0/j;", "l", "k", "", "e", "f", "g", "p", "q", "o", "px", "n", "Lkotlin/Function1;", "Lcom/tplink/iot/databinding/LayoutBubbleTipBinding;", "config", "h", "i", "Landroid/view/ViewGroup;", "a", "Landroid/view/ViewGroup;", "mContentView", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "mLayoutInflater", "c", "Lpf0/f;", "j", "()Lcom/tplink/iot/databinding/LayoutBubbleTipBinding;", "mBinding", "", "d", "Z", "mIsShown", "I", "mBubbleMarginBottomOffset", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "mAnchorViewRect", "Lkotlin/Function0;", "Lyf0/a;", "mAnchorViewAreaOnClickListener", "mHintTvMinMarginHorizontal", "mTriangleMinMarginHorizontal", "mIsAnim", "Landroid/animation/ObjectAnimator;", "Landroid/animation/ObjectAnimator;", "mAnimator", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BubbleTipLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup mContentView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShown;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mBubbleMarginBottomOffset;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Rect mAnchorViewRect;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> mAnchorViewAreaOnClickListener;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int mHintTvMinMarginHorizontal;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int mTriangleMinMarginHorizontal;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean mIsAnim;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator mAnimator;

    /* JADX INFO: compiled from: BubbleTipLayout.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017R\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout$a;", "Landroid/view/View$OnTouchListener;", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "a", "Z", "mMoved", "", "b", "I", "mTouchSlop", "", "c", "F", "mLastX", "d", "mLastY", "view", "<init>", "(Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean mMoved;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int mTouchSlop;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private float mLastX;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private float mLastY;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BubbleTipLayout f63927e;

        public a(BubbleTipLayout bubbleTipLayout, View view) {
            kotlin.jvm.internal.j.h(view, "view");
            this.f63927e = bubbleTipLayout;
            this.mTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
        @Override // android.view.View.OnTouchListener
        @android.annotation.SuppressLint({"ClickableViewAccessibility"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r5, android.view.MotionEvent r6) {
            /*
                r4 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.j.h(r5, r0)
                java.lang.String r5 = "event"
                kotlin.jvm.internal.j.h(r6, r5)
                int r5 = r6.getAction()
                r0 = 0
                r1 = 1
                if (r5 == 0) goto L76
                if (r5 == r1) goto L42
                r2 = 2
                if (r5 == r2) goto L1b
                r2 = 3
                if (r5 == r2) goto L42
                goto L84
            L1b:
                float r5 = r4.mLastX
                float r0 = r6.getX()
                float r5 = r5 - r0
                float r5 = java.lang.Math.abs(r5)
                int r0 = r4.mTouchSlop
                float r0 = (float) r0
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 > 0) goto L3f
                float r5 = r4.mLastY
                float r6 = r6.getY()
                float r5 = r5 - r6
                float r5 = java.lang.Math.abs(r5)
                int r6 = r4.mTouchSlop
                float r6 = (float) r6
                int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                if (r5 <= 0) goto L84
            L3f:
                r4.mMoved = r1
                goto L84
            L42:
                boolean r5 = r4.mMoved
                if (r5 != 0) goto L84
                com.tplink.iot.widget.viewgroup.BubbleTipLayout r5 = r4.f63927e
                yf0.a r5 = com.tplink.iot.widget.viewgroup.BubbleTipLayout.b(r5)
                if (r5 == 0) goto L6e
                com.tplink.iot.widget.viewgroup.BubbleTipLayout r2 = r4.f63927e
                android.graphics.Rect r2 = com.tplink.iot.widget.viewgroup.BubbleTipLayout.c(r2)
                float r3 = r6.getRawX()
                int r3 = (int) r3
                float r6 = r6.getRawY()
                int r6 = (int) r6
                boolean r6 = r2.contains(r3, r6)
                if (r6 == 0) goto L68
                r5.invoke()
                goto L73
            L68:
                com.tplink.iot.widget.viewgroup.BubbleTipLayout r5 = r4.f63927e
                r5.i()
                goto L73
            L6e:
                com.tplink.iot.widget.viewgroup.BubbleTipLayout r5 = r4.f63927e
                r5.i()
            L73:
                r4.mMoved = r0
                goto L84
            L76:
                r4.mMoved = r0
                float r5 = r6.getX()
                r4.mLastX = r5
                float r5 = r6.getY()
                r4.mLastY = r5
            L84:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.widget.viewgroup.BubbleTipLayout.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    public BubbleTipLayout(AppCompatActivity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id.content);
        kotlin.jvm.internal.j.g(viewFindViewById, "activity.findViewById(android.R.id.content)");
        this.mContentView = (ViewGroup) viewFindViewById;
        this.mLayoutInflater = LayoutInflater.from(activity);
        this.mBinding = kotlin.b.b(new yf0.a<LayoutBubbleTipBinding>() { // from class: com.tplink.iot.widget.viewgroup.BubbleTipLayout$mBinding$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LayoutBubbleTipBinding invoke() {
                LayoutBubbleTipBinding layoutBubbleTipBindingD = LayoutBubbleTipBinding.d(this.this$0.mLayoutInflater, null, false);
                kotlin.jvm.internal.j.g(layoutBubbleTipBindingD, "inflate(mLayoutInflater, null, false)");
                return layoutBubbleTipBindingD;
            }
        });
        this.mAnchorViewRect = new Rect();
        this.mHintTvMinMarginHorizontal = com.tplink.libbaseui.base.utils.e.a(activity, 16.0f);
        this.mTriangleMinMarginHorizontal = com.tplink.libbaseui.base.utils.e.a(activity, 32.0f);
    }

    private final int e(View anchorView) {
        Rect rect = new Rect();
        anchorView.getGlobalVisibleRect(rect);
        return (j().getRoot().getHeight() - rect.top) + this.mBubbleMarginBottomOffset;
    }

    private final int f(View triangleAnchorView) {
        int width = j().f36870c.getWidth();
        TextView textView = j().f36870c;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvHint");
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (width + (layoutParams instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams) : 0) >= j().getRoot().getWidth()) {
            return this.mHintTvMinMarginHorizontal;
        }
        Rect rect = new Rect();
        triangleAnchorView.getGlobalVisibleRect(rect);
        int width2 = j().getRoot().getWidth() - j().f36870c.getWidth();
        int i11 = this.mHintTvMinMarginHorizontal;
        int iMin = Math.min(Math.max(i11, (int) ((rect.left + (triangleAnchorView.getWidth() / 2.0f)) - (j().f36870c.getWidth() / 2.0f))), width2 - i11);
        qb0.a.q("Hub", "calcTriangleViewMarginStart global visible rect: " + rect + ". realMarginStart: " + iMin);
        return iMin;
    }

    private final int g(View triangleAnchorView) {
        Rect rect = new Rect();
        triangleAnchorView.getGlobalVisibleRect(rect);
        int width = j().getRoot().getWidth() - j().f36869b.getWidth();
        int i11 = this.mTriangleMinMarginHorizontal;
        int iMin = Math.min(Math.max(i11, (int) ((rect.left + (triangleAnchorView.getWidth() / 2.0f)) - (j().f36869b.getWidth() / 2.0f))), width - i11);
        qb0.a.q("Hub", "calcTriangleViewMarginStart global visible rect: " + rect + ". realMarginStart: " + iMin);
        return iMin;
    }

    private final LayoutBubbleTipBinding j() {
        return (LayoutBubbleTipBinding) this.mBinding.getValue();
    }

    private final void k() {
        LayoutBubbleTipBinding layoutBubbleTipBindingJ = j();
        View root = layoutBubbleTipBindingJ.getRoot();
        View root2 = layoutBubbleTipBindingJ.getRoot();
        kotlin.jvm.internal.j.g(root2, "root");
        root.setOnTouchListener(new a(this, root2));
    }

    private final void l(final View view, final View view2) {
        view.getGlobalVisibleRect(this.mAnchorViewRect);
        view.post(new Runnable() { // from class: com.tplink.iot.widget.viewgroup.h
            @Override // java.lang.Runnable
            public final void run() {
                BubbleTipLayout.m(this.f64048a, view, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(BubbleTipLayout this$0, View anchorView, View triangleAnchorView) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(anchorView, "$anchorView");
        kotlin.jvm.internal.j.h(triangleAnchorView, "$triangleAnchorView");
        int iE = this$0.e(anchorView);
        LinearLayout linearLayout = this$0.j().f36868a;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.bubbleRoot");
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, iE);
        linearLayout.setLayoutParams(marginLayoutParams);
        int iF = this$0.f(triangleAnchorView);
        TextView textView = this$0.j().f36870c;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvHint");
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.setMargins(iF, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
        textView.setLayoutParams(marginLayoutParams2);
        int iG = this$0.g(triangleAnchorView);
        View view = this$0.j().f36869b;
        kotlin.jvm.internal.j.g(view, "mBinding.triangleView");
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams3.setMargins(iG, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
        view.setLayoutParams(marginLayoutParams3);
        LinearLayout linearLayout2 = this$0.j().f36868a;
        kotlin.jvm.internal.j.g(linearLayout2, "mBinding.bubbleRoot");
        linearLayout2.setVisibility(0);
        if (this$0.mIsAnim) {
            this$0.p();
        }
    }

    private final void p() {
        ObjectAnimator objectAnimator = this.mAnimator;
        if (objectAnimator != null) {
            if (objectAnimator.isRunning()) {
                return;
            }
            objectAnimator.start();
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(j().f36868a, "translationY", 0.0f, -36.0f);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.start();
            this.mAnimator = objectAnimatorOfFloat;
        }
    }

    private final void q() {
        ObjectAnimator objectAnimator = this.mAnimator;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
    }

    public final void h(yf0.l<? super LayoutBubbleTipBinding, pf0.j> config) {
        kotlin.jvm.internal.j.h(config, "config");
        config.invoke(j());
    }

    public final void i() {
        if (this.mIsShown) {
            this.mIsShown = false;
            q();
            this.mContentView.removeView(j().getRoot());
        }
    }

    public final void n(int i11) {
        this.mBubbleMarginBottomOffset = i11;
    }

    public final void o(View anchorView, View triangleAnchorView) {
        kotlin.jvm.internal.j.h(anchorView, "anchorView");
        kotlin.jvm.internal.j.h(triangleAnchorView, "triangleAnchorView");
        if (this.mIsShown) {
            return;
        }
        this.mIsShown = true;
        k();
        this.mContentView.addView(j().getRoot(), new ViewGroup.LayoutParams(-1, -1));
        l(anchorView, triangleAnchorView);
    }
}
