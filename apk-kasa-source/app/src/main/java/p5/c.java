package p5;

import android.R;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import androidx.core.app.NotificationCompat;
import androidx.core.view.GravityCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.badge.BadgeDrawable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzf.easyfloat.data.FloatConfig;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.widget.ParentFrameLayout;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import t5.g;

/* JADX INFO: compiled from: FloatingWindowHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010#\u001a\u00020\u001e\u0012\u0006\u0010+\u001a\u00020$¢\u0006\u0004\bP\u0010QJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0002J\u0006\u0010\u001b\u001a\u00020\u0004J\u0010\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0002R\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010C\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010M¨\u0006R"}, d2 = {"Lp5/c;", "", "", "m", "Lpf0/j;", "x", "Landroid/app/Activity;", "p", "Landroid/os/IBinder;", "u", "i", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "w", "Landroid/view/View;", "view", "H", "j", "C", "floatingView", "n", "Lp5/c$a;", "callback", "k", "", "visible", "needShow", ExifInterface.LONGITUDE_EAST, "o", "force", "y", "Landroid/content/Context;", "a", "Landroid/content/Context;", "r", "()Landroid/content/Context;", "context", "Lcom/lzf/easyfloat/data/FloatConfig;", "b", "Lcom/lzf/easyfloat/data/FloatConfig;", "q", "()Lcom/lzf/easyfloat/data/FloatConfig;", "setConfig", "(Lcom/lzf/easyfloat/data/FloatConfig;)V", "config", "Landroid/view/WindowManager;", "c", "Landroid/view/WindowManager;", "v", "()Landroid/view/WindowManager;", "G", "(Landroid/view/WindowManager;)V", "windowManager", "Landroid/view/WindowManager$LayoutParams;", "d", "Landroid/view/WindowManager$LayoutParams;", "t", "()Landroid/view/WindowManager$LayoutParams;", "D", "(Landroid/view/WindowManager$LayoutParams;)V", "params", "Lcom/lzf/easyfloat/widget/ParentFrameLayout;", "e", "Lcom/lzf/easyfloat/widget/ParentFrameLayout;", "s", "()Lcom/lzf/easyfloat/widget/ParentFrameLayout;", "setFrameLayout", "(Lcom/lzf/easyfloat/widget/ParentFrameLayout;)V", "frameLayout", "Lp5/f;", "f", "Lp5/f;", "touchUtils", "Landroid/animation/Animator;", "g", "Landroid/animation/Animator;", "enterAnimator", "h", "I", "lastLayoutMeasureWidth", "lastLayoutMeasureHeight", "<init>", "(Landroid/content/Context;Lcom/lzf/easyfloat/data/FloatConfig;)V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private FloatConfig config;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public WindowManager windowManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public WindowManager.LayoutParams params;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ParentFrameLayout frameLayout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private f touchUtils;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Animator enterAnimator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int lastLayoutMeasureWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int lastLayoutMeasureHeight;

    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lp5/c$a;", "", "", FirebaseAnalytics.Param.SUCCESS, "Lpf0/j;", "a", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
    public interface a {
        void a(boolean z11);
    }

    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"p5/c$b", "Lq5/e;", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "a", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
    public static final class b implements q5.e {
        b() {
        }

        @Override // q5.e
        public void a(MotionEvent event) {
            j.h(event, "event");
            f fVar = c.this.touchUtils;
            if (fVar == null) {
                j.y("touchUtils");
                fVar = null;
            }
            ParentFrameLayout frameLayout = c.this.getFrameLayout();
            j.e(frameLayout);
            fVar.j(frameLayout, event, c.this.v(), c.this.t());
        }
    }

    /* JADX INFO: renamed from: p5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"p5/c$c", "Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "Lpf0/j;", "a", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
    public static final class C0674c implements ParentFrameLayout.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f86273b;

        C0674c(View view) {
            this.f86273b = view;
        }

        @Override // com.lzf.easyfloat.widget.ParentFrameLayout.a
        public void a() {
            c cVar = c.this;
            cVar.C(cVar.getFrameLayout());
            c cVar2 = c.this;
            ParentFrameLayout frameLayout = cVar2.getFrameLayout();
            cVar2.lastLayoutMeasureWidth = frameLayout == null ? -1 : frameLayout.getMeasuredWidth();
            c cVar3 = c.this;
            ParentFrameLayout frameLayout2 = cVar3.getFrameLayout();
            cVar3.lastLayoutMeasureHeight = frameLayout2 != null ? frameLayout2.getMeasuredHeight() : -1;
            FloatConfig config = c.this.getConfig();
            c cVar4 = c.this;
            View floatingView = this.f86273b;
            if (config.getFilterSelf$easyfloat_release() || ((config.getShowPattern() == ShowPattern.BACKGROUND && t5.f.f89917a.j()) || (config.getShowPattern() == ShowPattern.FOREGROUND && !t5.f.f89917a.j()))) {
                c.F(cVar4, 8, false, 2, null);
                cVar4.w();
            } else {
                j.g(floatingView, "floatingView");
                cVar4.n(floatingView);
            }
            config.setLayoutView(floatingView);
            config.getInvokeView();
            q5.d callbacks = config.getCallbacks();
            if (callbacks != null) {
                callbacks.c(true, null, floatingView);
            }
            config.getFloatCallbacks();
        }
    }

    public c(Context context, FloatConfig config) {
        j.h(context, "context");
        j.h(config, "config");
        this.context = context;
        this.config = config;
        this.lastLayoutMeasureWidth = -1;
        this.lastLayoutMeasureHeight = -1;
    }

    private final void A() {
        ViewTreeObserver viewTreeObserver;
        final ParentFrameLayout parentFrameLayout = this.frameLayout;
        if (parentFrameLayout == null || (viewTreeObserver = parentFrameLayout.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: p5.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                c.B(this.f86260a, parentFrameLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(c this$0, ParentFrameLayout this_apply) {
        j.h(this$0, "this$0");
        j.h(this_apply, "$this_apply");
        int i11 = this$0.lastLayoutMeasureWidth;
        boolean z11 = false;
        boolean z12 = i11 == -1 || this$0.lastLayoutMeasureHeight == -1;
        if (i11 == this_apply.getMeasuredWidth() && this$0.lastLayoutMeasureHeight == this_apply.getMeasuredHeight()) {
            z11 = true;
        }
        if (z12 || z11) {
            return;
        }
        if ((this$0.getConfig().getLayoutChangedGravity() & GravityCompat.START) != 8388611) {
            if ((this$0.getConfig().getLayoutChangedGravity() & GravityCompat.END) == 8388613) {
                this$0.t().x -= this_apply.getMeasuredWidth() - this$0.lastLayoutMeasureWidth;
            } else if ((this$0.getConfig().getLayoutChangedGravity() & 1) == 1 || (this$0.getConfig().getLayoutChangedGravity() & 17) == 17) {
                this$0.t().x += (this$0.lastLayoutMeasureWidth / 2) - (this_apply.getMeasuredWidth() / 2);
            }
        }
        if ((this$0.getConfig().getLayoutChangedGravity() & 48) != 48) {
            if ((this$0.getConfig().getLayoutChangedGravity() & 80) == 80) {
                this$0.t().y -= this_apply.getMeasuredHeight() - this$0.lastLayoutMeasureHeight;
            } else if ((this$0.getConfig().getLayoutChangedGravity() & 16) == 16 || (this$0.getConfig().getLayoutChangedGravity() & 17) == 17) {
                this$0.t().y += (this$0.lastLayoutMeasureHeight / 2) - (this_apply.getMeasuredHeight() / 2);
            }
        }
        this$0.lastLayoutMeasureWidth = this_apply.getMeasuredWidth();
        this$0.lastLayoutMeasureHeight = this_apply.getMeasuredHeight();
        this$0.v().updateViewLayout(this$0.getFrameLayout(), this$0.t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"RtlHardcoded"})
    public final void C(View view) {
        if (!j.c(this.config.getLocationPair(), new Pair(0, 0)) || view == null) {
            return;
        }
        Rect rect = new Rect();
        v().getDefaultDisplay().getRectSize(rect);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int iN = iArr[1] > t().y ? t5.b.f89912a.n(view) : 0;
        int iA = this.config.getDisplayHeight().a(this.context) - iN;
        switch (this.config.getGravity()) {
            case 1:
            case 49:
                t().x = (rect.right - view.getWidth()) >> 1;
                break;
            case 5:
            case 53:
            case GravityCompat.END /* 8388613 */:
            case BadgeDrawable.TOP_END /* 8388661 */:
                t().x = rect.right - view.getWidth();
                break;
            case 16:
            case 19:
            case 8388627:
                t().y = (iA - view.getHeight()) >> 1;
                break;
            case 17:
                t().x = (rect.right - view.getWidth()) >> 1;
                t().y = (iA - view.getHeight()) >> 1;
                break;
            case 21:
            case 8388629:
                t().x = rect.right - view.getWidth();
                t().y = (iA - view.getHeight()) >> 1;
                break;
            case 80:
            case 83:
            case BadgeDrawable.BOTTOM_START /* 8388691 */:
                t().y = iA - view.getHeight();
                break;
            case 81:
                t().x = (rect.right - view.getWidth()) >> 1;
                t().y = iA - view.getHeight();
                break;
            case 85:
            case BadgeDrawable.BOTTOM_END /* 8388693 */:
                t().x = rect.right - view.getWidth();
                t().y = iA - view.getHeight();
                break;
        }
        t().x += this.config.getOffsetPair().getFirst().intValue();
        t().y += this.config.getOffsetPair().getSecond().intValue();
        if (this.config.getImmersionStatusBar()) {
            if (this.config.getShowPattern() != ShowPattern.CURRENT_ACTIVITY) {
                t().y -= iN;
            }
        } else if (this.config.getShowPattern() == ShowPattern.CURRENT_ACTIVITY) {
            t().y += iN;
        }
        v().updateViewLayout(view, t());
    }

    public static /* synthetic */ void F(c cVar, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = true;
        }
        cVar.E(i11, z11);
    }

    private final void H(View view) {
        if (view == null) {
            return;
        }
        if (!(view instanceof ViewGroup)) {
            j(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            View child = viewGroup.getChildAt(i11);
            if (child instanceof ViewGroup) {
                H(child);
            } else {
                j.g(child, "child");
                j(child);
            }
            if (i12 >= childCount) {
                return;
            } else {
                i11 = i12;
            }
        }
    }

    private final void i() {
        ParentFrameLayout parentFrameLayout = new ParentFrameLayout(this.context, this.config, null, 0, 12, null);
        this.frameLayout = parentFrameLayout;
        parentFrameLayout.setTag(this.config.getFloatTag());
        View layoutView = this.config.getLayoutView();
        if (layoutView == null) {
            layoutView = null;
        } else {
            ParentFrameLayout frameLayout = getFrameLayout();
            if (frameLayout != null) {
                frameLayout.addView(layoutView);
            }
        }
        if (layoutView == null) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
            Integer layoutId = this.config.getLayoutId();
            j.e(layoutId);
            layoutView = layoutInflaterFrom.inflate(layoutId.intValue(), (ViewGroup) this.frameLayout, true);
        }
        layoutView.setVisibility(4);
        v().addView(this.frameLayout, t());
        ParentFrameLayout parentFrameLayout2 = this.frameLayout;
        if (parentFrameLayout2 != null) {
            parentFrameLayout2.setTouchListener(new b());
        }
        ParentFrameLayout parentFrameLayout3 = this.frameLayout;
        if (parentFrameLayout3 != null) {
            parentFrameLayout3.setLayoutListener(new C0674c(layoutView));
        }
        A();
    }

    private final void j(View view) {
        if (view instanceof EditText) {
            t5.e.f89916a.d((EditText) view, this.config.getFloatTag());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(a callback, c this$0) {
        j.h(callback, "$callback");
        j.h(this$0, "this$0");
        callback.a(this$0.m());
    }

    private final boolean m() {
        try {
            this.touchUtils = new f(this.context, this.config);
            x();
            i();
            this.config.setShow(true);
            return true;
        } catch (Exception e11) {
            q5.d callbacks = this.config.getCallbacks();
            if (callbacks != null) {
                callbacks.c(false, String.valueOf(e11), null);
            }
            this.config.getFloatCallbacks();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(View view) {
        if (this.frameLayout == null || this.config.isAnim()) {
            return;
        }
        ParentFrameLayout parentFrameLayout = this.frameLayout;
        j.e(parentFrameLayout);
        Animator animatorA = new o5.a(parentFrameLayout, t(), v(), this.config).a();
        if (animatorA == null) {
            animatorA = null;
        } else {
            t().flags = 552;
            animatorA.addListener(new d(view));
            animatorA.start();
            pf0.j jVar = pf0.j.f86523a;
        }
        this.enterAnimator = animatorA;
        if (animatorA == null) {
            view.setVisibility(0);
            v().updateViewLayout(this.frameLayout, t());
        }
    }

    private final Activity p() {
        Context context = this.context;
        return context instanceof Activity ? (Activity) context : t5.f.f89917a.i();
    }

    private final IBinder u() {
        Window window;
        View decorView;
        Activity activityP = p();
        if (activityP == null || (window = activityP.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return null;
        }
        return decorView.getWindowToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        ParentFrameLayout parentFrameLayout;
        if (!this.config.getHasEditText() || (parentFrameLayout = this.frameLayout) == null) {
            return;
        }
        H(parentFrameLayout);
    }

    private final void x() {
        Object systemService = this.context.getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        G((WindowManager) systemService);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (getConfig().getShowPattern() == ShowPattern.CURRENT_ACTIVITY) {
            layoutParams.type = 1000;
            layoutParams.token = u();
        } else {
            layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
        }
        layoutParams.format = 1;
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.flags = getConfig().getImmersionStatusBar() ? 552 : 40;
        layoutParams.width = getConfig().getWidthMatch() ? -1 : -2;
        layoutParams.height = getConfig().getHeightMatch() ? -1 : -2;
        if (getConfig().getImmersionStatusBar() && getConfig().getHeightMatch()) {
            layoutParams.height = t5.b.f89912a.d(getContext());
        }
        if (!j.c(getConfig().getLocationPair(), new Pair(0, 0))) {
            layoutParams.x = getConfig().getLocationPair().getFirst().intValue();
            layoutParams.y = getConfig().getLocationPair().getSecond().intValue();
        }
        pf0.j jVar = pf0.j.f86523a;
        D(layoutParams);
    }

    public static /* synthetic */ void z(c cVar, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        cVar.y(z11);
    }

    public final void D(WindowManager.LayoutParams layoutParams) {
        j.h(layoutParams, "<set-?>");
        this.params = layoutParams;
    }

    public final void E(int i11, boolean z11) {
        ParentFrameLayout parentFrameLayout = this.frameLayout;
        if (parentFrameLayout != null) {
            j.e(parentFrameLayout);
            if (parentFrameLayout.getChildCount() < 1) {
                return;
            }
            this.config.setNeedShow$easyfloat_release(z11);
            ParentFrameLayout parentFrameLayout2 = this.frameLayout;
            j.e(parentFrameLayout2);
            parentFrameLayout2.setVisibility(i11);
            ParentFrameLayout parentFrameLayout3 = this.frameLayout;
            j.e(parentFrameLayout3);
            View view = parentFrameLayout3.getChildAt(0);
            if (i11 == 0) {
                this.config.setShow(true);
                q5.d callbacks = this.config.getCallbacks();
                if (callbacks != null) {
                    j.g(view, "view");
                    callbacks.h(view);
                }
                this.config.getFloatCallbacks();
                return;
            }
            this.config.setShow(false);
            q5.d callbacks2 = this.config.getCallbacks();
            if (callbacks2 != null) {
                j.g(view, "view");
                callbacks2.b(view);
            }
            this.config.getFloatCallbacks();
        }
    }

    public final void G(WindowManager windowManager) {
        j.h(windowManager, "<set-?>");
        this.windowManager = windowManager;
    }

    public final void k(final a callback) {
        View viewFindViewById;
        j.h(callback, "callback");
        if (this.config.getShowPattern() != ShowPattern.CURRENT_ACTIVITY || u() != null) {
            callback.a(m());
            return;
        }
        Activity activityP = p();
        if (activityP != null && (viewFindViewById = activityP.findViewById(R.id.content)) != null) {
            viewFindViewById.post(new Runnable() { // from class: p5.a
                @Override // java.lang.Runnable
                public final void run() {
                    c.l(callback, this);
                }
            });
            return;
        }
        callback.a(false);
        q5.d callbacks = this.config.getCallbacks();
        if (callbacks != null) {
            callbacks.c(false, "Activity is null.", null);
        }
        this.config.getFloatCallbacks();
    }

    public final void o() {
        if (this.frameLayout != null) {
            if (this.config.isAnim() && this.enterAnimator == null) {
                return;
            }
            Animator animator = this.enterAnimator;
            if (animator != null) {
                animator.cancel();
            }
            ParentFrameLayout parentFrameLayout = this.frameLayout;
            j.e(parentFrameLayout);
            Animator animatorB = new o5.a(parentFrameLayout, t(), v(), this.config).b();
            if (animatorB == null) {
                z(this, false, 1, null);
            } else {
                if (this.config.isAnim()) {
                    return;
                }
                this.config.setAnim(true);
                t().flags = 552;
                animatorB.addListener(new e());
                animatorB.start();
            }
        }
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final FloatConfig getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final ParentFrameLayout getFrameLayout() {
        return this.frameLayout;
    }

    public final WindowManager.LayoutParams t() {
        WindowManager.LayoutParams layoutParams = this.params;
        if (layoutParams != null) {
            return layoutParams;
        }
        j.y("params");
        return null;
    }

    public final WindowManager v() {
        WindowManager windowManager = this.windowManager;
        if (windowManager != null) {
            return windowManager;
        }
        j.y("windowManager");
        return null;
    }

    public final void y(boolean z11) {
        try {
            this.config.setAnim(false);
            p5.d.f86277a.g(this.config.getFloatTag());
            WindowManager windowManagerV = v();
            if (z11) {
                windowManagerV.removeViewImmediate(getFrameLayout());
            } else {
                windowManagerV.removeView(getFrameLayout());
            }
        } catch (Exception e11) {
            g.f89921a.a(j.p("浮窗关闭出现异常：", e11));
        }
    }

    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"p5/c$d", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
    public static final class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f86275b;

        d(View view) {
            this.f86275b = view;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c.this.getConfig().setAnim(false);
            if (!c.this.getConfig().getImmersionStatusBar()) {
                c.this.t().flags = 40;
            }
            c.this.w();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f86275b.setVisibility(0);
            c.this.getConfig().setAnim(true);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: FloatingWindowHelper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"p5/c$e", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
    public static final class e implements Animator.AnimatorListener {
        e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c.z(c.this, false, 1, null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
