package com.tplink.iot.devices.iothub.view;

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
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.LayoutHubConnectedDevicesBubbleBinding;
import kotlin.Metadata;

/* JADX INFO: compiled from: HubConnectedDevicesBubbleLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0002\u001c!B\u000f\u0012\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0014\u0010\u0016\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0005R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010#\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010.R\u001e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00100R\u0014\u00103\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00102R\u0014\u00104\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00102R\u0018\u00107\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00106R\u0016\u00109\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00108¨\u0006>"}, d2 = {"Lcom/tplink/iot/devices/iothub/view/HubConnectedDevicesBubbleLayout;", "", "Landroid/view/View;", "anchorView", "triangleAnchorView", "Lpf0/j;", "n", "m", "", "e", "f", "g", "t", "u", "", "l", "r", "", "k", "s", "Lkotlin/Function0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "p", "model", "q", "h", "i", "Landroid/view/ViewGroup;", "a", "Landroid/view/ViewGroup;", "mContentView", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "mLayoutInflater", "Lcom/tplink/iot/databinding/LayoutHubConnectedDevicesBubbleBinding;", "c", "Lpf0/f;", "j", "()Lcom/tplink/iot/databinding/LayoutHubConnectedDevicesBubbleBinding;", "mBinding", "d", "Z", "mIsShown", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "mConnectedDeviceViewRect", "Lyf0/a;", "mConnectedDeviceViewOnClickListener", "I", "mHintTvMinMarginHorizontal", "mTriangleMinMarginHorizontal", "Landroid/animation/ObjectAnimator;", "Landroid/animation/ObjectAnimator;", "mAnimator", "Ljava/lang/String;", "mDeviceModel", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubConnectedDevicesBubbleLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup mContentView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShown;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Rect mConnectedDeviceViewRect;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> mConnectedDeviceViewOnClickListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int mHintTvMinMarginHorizontal;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int mTriangleMinMarginHorizontal;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ObjectAnimator mAnimator;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel;

    /* JADX INFO: compiled from: HubConnectedDevicesBubbleLayout.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0017R\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/devices/iothub/view/HubConnectedDevicesBubbleLayout$b;", "Landroid/view/View$OnTouchListener;", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "a", "Z", "mMoved", "", "b", "I", "mTouchSlop", "", "c", "F", "mLastX", "d", "mLastY", "view", "<init>", "(Lcom/tplink/iot/devices/iothub/view/HubConnectedDevicesBubbleLayout;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
        final /* synthetic */ HubConnectedDevicesBubbleLayout f40084e;

        public b(HubConnectedDevicesBubbleLayout hubConnectedDevicesBubbleLayout, View view) {
            kotlin.jvm.internal.j.h(view, "view");
            this.f40084e = hubConnectedDevicesBubbleLayout;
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
                com.tplink.iot.devices.iothub.view.HubConnectedDevicesBubbleLayout r4 = r3.f40084e
                android.graphics.Rect r4 = com.tplink.iot.devices.iothub.view.HubConnectedDevicesBubbleLayout.c(r4)
                float r2 = r5.getRawX()
                int r2 = (int) r2
                float r5 = r5.getRawY()
                int r5 = (int) r5
                boolean r4 = r4.contains(r2, r5)
                if (r4 == 0) goto L68
                com.tplink.iot.devices.iothub.view.HubConnectedDevicesBubbleLayout r4 = r3.f40084e
                yf0.a r4 = com.tplink.iot.devices.iothub.view.HubConnectedDevicesBubbleLayout.b(r4)
                if (r4 == 0) goto L6d
                r4.invoke()
                goto L6d
            L68:
                com.tplink.iot.devices.iothub.view.HubConnectedDevicesBubbleLayout r4 = r3.f40084e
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
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.iothub.view.HubConnectedDevicesBubbleLayout.b.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    public HubConnectedDevicesBubbleLayout(AppCompatActivity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id.content);
        kotlin.jvm.internal.j.g(viewFindViewById, "activity.findViewById(android.R.id.content)");
        this.mContentView = (ViewGroup) viewFindViewById;
        this.mLayoutInflater = LayoutInflater.from(activity);
        this.mBinding = kotlin.b.b(new yf0.a<LayoutHubConnectedDevicesBubbleBinding>() { // from class: com.tplink.iot.devices.iothub.view.HubConnectedDevicesBubbleLayout$mBinding$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LayoutHubConnectedDevicesBubbleBinding invoke() {
                LayoutHubConnectedDevicesBubbleBinding layoutHubConnectedDevicesBubbleBindingD = LayoutHubConnectedDevicesBubbleBinding.d(this.this$0.mLayoutInflater, null, false);
                kotlin.jvm.internal.j.g(layoutHubConnectedDevicesBubbleBindingD, "inflate(mLayoutInflater, null, false)");
                return layoutHubConnectedDevicesBubbleBindingD;
            }
        });
        this.mConnectedDeviceViewRect = new Rect();
        this.mHintTvMinMarginHorizontal = com.tplink.libbaseui.base.utils.e.a(activity, 8.0f);
        this.mTriangleMinMarginHorizontal = com.tplink.libbaseui.base.utils.e.a(activity, 24.0f);
        this.mDeviceModel = "Hub";
    }

    private final int e(View anchorView) {
        Rect rect = new Rect();
        anchorView.getGlobalVisibleRect(rect);
        return j().getRoot().getHeight() - rect.top;
    }

    private final int f(View triangleAnchorView) {
        Rect rect = new Rect();
        triangleAnchorView.getGlobalVisibleRect(rect);
        int width = j().getRoot().getWidth() - j().f37219c.getWidth();
        int i11 = this.mHintTvMinMarginHorizontal;
        int iMin = Math.min(Math.max(i11, (int) ((rect.left + (triangleAnchorView.getWidth() / 2.0f)) - (j().f37219c.getWidth() / 2.0f))), width - i11);
        qb0.a.q("Hub", "calcTriangleViewMarginStart global visible rect: " + rect + ". realMarginStart: " + iMin);
        return iMin;
    }

    private final int g(View triangleAnchorView) {
        Rect rect = new Rect();
        triangleAnchorView.getGlobalVisibleRect(rect);
        int width = j().getRoot().getWidth() - j().f37218b.getWidth();
        int i11 = this.mTriangleMinMarginHorizontal;
        int iMin = Math.min(Math.max(i11, (int) ((rect.left + (triangleAnchorView.getWidth() / 2.0f)) - (j().f37218b.getWidth() / 2.0f))), width - i11);
        qb0.a.q("Hub", "calcTriangleViewMarginStart global visible rect: " + rect + ". realMarginStart: " + iMin);
        return iMin;
    }

    private final LayoutHubConnectedDevicesBubbleBinding j() {
        return (LayoutHubConnectedDevicesBubbleBinding) this.mBinding.getValue();
    }

    private final String k() {
        return "sp_hub_show_connect_device_bubble" + this.mDeviceModel + w10.c.k();
    }

    private final boolean l() {
        return r10.d.H0().c(k(), false);
    }

    private final void m() {
        LayoutHubConnectedDevicesBubbleBinding layoutHubConnectedDevicesBubbleBindingJ = j();
        View root = layoutHubConnectedDevicesBubbleBindingJ.getRoot();
        View root2 = layoutHubConnectedDevicesBubbleBindingJ.getRoot();
        kotlin.jvm.internal.j.g(root2, "root");
        root.setOnTouchListener(new b(this, root2));
    }

    private final void n(final View view, final View view2) {
        view.getGlobalVisibleRect(this.mConnectedDeviceViewRect);
        view.post(new Runnable() { // from class: com.tplink.iot.devices.iothub.view.a
            @Override // java.lang.Runnable
            public final void run() {
                HubConnectedDevicesBubbleLayout.o(this.f40095a, view, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(HubConnectedDevicesBubbleLayout this$0, View anchorView, View triangleAnchorView) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(anchorView, "$anchorView");
        kotlin.jvm.internal.j.h(triangleAnchorView, "$triangleAnchorView");
        int iE = this$0.e(anchorView);
        LinearLayout linearLayout = this$0.j().f37217a;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.bubbleRoot");
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, iE);
        linearLayout.setLayoutParams(marginLayoutParams);
        int iF = this$0.f(triangleAnchorView);
        TextView textView = this$0.j().f37219c;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvHint");
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.setMargins(iF, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
        textView.setLayoutParams(marginLayoutParams2);
        int iG = this$0.g(triangleAnchorView);
        View view = this$0.j().f37218b;
        kotlin.jvm.internal.j.g(view, "mBinding.triangleView");
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
        marginLayoutParams3.setMargins(iG, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
        view.setLayoutParams(marginLayoutParams3);
        LinearLayout linearLayout2 = this$0.j().f37217a;
        kotlin.jvm.internal.j.g(linearLayout2, "mBinding.bubbleRoot");
        linearLayout2.setVisibility(0);
        this$0.t();
    }

    private final void r() {
        r10.d.H0().h(k(), true);
    }

    private final void t() {
        ObjectAnimator objectAnimator = this.mAnimator;
        if (objectAnimator != null) {
            if (objectAnimator.isRunning()) {
                return;
            }
            objectAnimator.start();
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(j().f37217a, "translationY", 0.0f, -36.0f);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.start();
            this.mAnimator = objectAnimatorOfFloat;
        }
    }

    private final void u() {
        ObjectAnimator objectAnimator = this.mAnimator;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        j().f37217a.setTranslationY(0.0f);
    }

    public final void h() {
        if (this.mIsShown) {
            this.mIsShown = false;
            u();
            this.mContentView.removeView(j().getRoot());
        }
    }

    public final void i() {
        h();
        r();
    }

    public final void p(yf0.a<pf0.j> listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mConnectedDeviceViewOnClickListener = listener;
    }

    public final void q(String model) {
        kotlin.jvm.internal.j.h(model, "model");
        this.mDeviceModel = model;
    }

    public final void s(View anchorView, View triangleAnchorView) {
        kotlin.jvm.internal.j.h(anchorView, "anchorView");
        kotlin.jvm.internal.j.h(triangleAnchorView, "triangleAnchorView");
        if (this.mIsShown || l()) {
            return;
        }
        this.mIsShown = true;
        m();
        this.mContentView.addView(j().getRoot(), new ViewGroup.LayoutParams(-1, -1));
        n(anchorView, triangleAnchorView);
    }
}
