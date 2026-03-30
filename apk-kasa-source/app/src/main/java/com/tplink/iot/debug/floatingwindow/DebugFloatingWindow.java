package com.tplink.iot.debug.floatingwindow;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.iot.databinding.LayoutDebugFloatingWindowBinding;
import com.tplink.iot.debug.floatingwindow.DebugFloatingWindow;
import com.tplink.iot.debug.floatingwindow.DebugInfoItemManager;
import com.tplink.iot.debug.floatingwindow.DebugSettingCardAdapter;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import z70.t;

/* JADX INFO: compiled from: DebugFloatingWindow.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0002\u0019\u001eB\u0011\b\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\bO\u0010PJ\b\u0010\u0003\u001a\u00020\u0002H\u0003J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0016\u0010\u0010\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0004J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0006H\u0016R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010*\u001a\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010&R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010M¨\u0006Q"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugFloatingWindow;", "Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter$a;", "Landroid/view/View;", "q", "Lpf0/j;", "D", "", "visible", "F", "C", "u", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoCardAdapter;", "o", "", "Lcom/tplink/iot/debug/floatingwindow/h;", "data", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter;", "p", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager;", "y", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;", "itemType", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "a", "Landroid/content/Context;", "Landroid/content/Context;", "mContext", "Landroid/view/WindowManager;", "b", "Landroid/view/WindowManager;", "mWindowManager", "Landroid/view/WindowManager$LayoutParams;", "c", "Landroid/view/WindowManager$LayoutParams;", "mLayoutParams", "d", "Z", "mViewCreated", "Lcom/tplink/iot/databinding/LayoutDebugFloatingWindowBinding;", "e", "Lpf0/f;", "w", "()Lcom/tplink/iot/databinding/LayoutDebugFloatingWindowBinding;", "mBinding", "f", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoCardAdapter;", "mDebugInfoCardAdapter", "g", "Lcom/tplink/iot/debug/floatingwindow/DebugSettingCardAdapter;", "mDebugSettingCardAdapter", "Lcom/tplink/iot/debug/floatingwindow/k;", "h", "Lcom/tplink/iot/debug/floatingwindow/k;", "mDebugSettingSP", "i", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager;", "mDebugInfoItemManager", "", "j", "x", "()I", "mScreenHeight", "k", "mIsShowing", "Landroidx/databinding/ObservableBoolean;", "l", "Landroidx/databinding/ObservableBoolean;", "mIsDebugInfoPanelVisible", "m", "mIsDebugContentVisible", "Ljava/lang/Runnable;", "n", "Ljava/lang/Runnable;", "mWrapContentRunnable", "Landroid/os/Handler;", "Landroid/os/Handler;", "mHandler", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DebugFloatingWindow implements DebugSettingCardAdapter.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static DebugFloatingWindow f38918q;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final WindowManager mWindowManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final WindowManager.LayoutParams mLayoutParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mViewCreated;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBinding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DebugInfoCardAdapter mDebugInfoCardAdapter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private DebugSettingCardAdapter mDebugSettingCardAdapter;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final k mDebugSettingSP;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final DebugInfoItemManager mDebugInfoItemManager;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mScreenHeight;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShowing;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean mIsDebugInfoPanelVisible;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private ObservableBoolean mIsDebugContentVisible;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Runnable mWrapContentRunnable;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Handler mHandler;

    /* JADX INFO: renamed from: com.tplink.iot.debug.floatingwindow.DebugFloatingWindow$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DebugFloatingWindow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u001c\u0010\u000b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bH\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugFloatingWindow$a;", "", "", "e", "Landroid/content/Context;", "context", "Lcom/tplink/iot/debug/floatingwindow/DebugFloatingWindow;", "d", "Lkotlin/Function1;", "Lpf0/j;", "action", "c", "f", "IS_SINGLETON", "Z", "_instance", "Lcom/tplink/iot/debug/floatingwindow/DebugFloatingWindow;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean e() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(DebugFloatingWindow this_apply) {
            kotlin.jvm.internal.j.h(this_apply, "$this_apply");
            this_apply.F(false);
        }

        public final void c(yf0.l<? super DebugFloatingWindow, pf0.j> action) {
            kotlin.jvm.internal.j.h(action, "action");
            DebugFloatingWindow debugFloatingWindow = DebugFloatingWindow.f38918q;
            if (debugFloatingWindow != null && debugFloatingWindow.mIsShowing && e()) {
                action.invoke(debugFloatingWindow);
            }
        }

        public final DebugFloatingWindow d(Context context) {
            kotlin.jvm.internal.j.h(context, "context");
            DebugFloatingWindow debugFloatingWindow = DebugFloatingWindow.f38918q;
            if (debugFloatingWindow != null) {
                return debugFloatingWindow;
            }
            DebugFloatingWindow debugFloatingWindow2 = new DebugFloatingWindow(context, null);
            DebugFloatingWindow.f38918q = debugFloatingWindow2;
            return debugFloatingWindow2;
        }

        public final void f(Context context) {
            kotlin.jvm.internal.j.h(context, "context");
            if (e() && k.INSTANCE.a(context).o()) {
                final DebugFloatingWindow debugFloatingWindowD = d(context);
                debugFloatingWindowD.A();
                debugFloatingWindowD.w().getRoot().post(new Runnable() { // from class: com.tplink.iot.debug.floatingwindow.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        DebugFloatingWindow.Companion.g(debugFloatingWindowD);
                    }
                });
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DebugFloatingWindow.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0019\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010 \u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0013¨\u0006#"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugFloatingWindow$b;", "Landroid/view/View$OnTouchListener;", "Landroid/view/View;", "v", "", "fromScale", "toScale", "Lpf0/j;", "b", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "a", "Landroid/view/View;", "getTargetView", "()Landroid/view/View;", "targetView", "", "I", "x", "c", "y", "d", "Z", "moved", "e", "F", "currentScale", "f", "minScale", "g", "touchSlop", "<init>", "(Lcom/tplink/iot/debug/floatingwindow/DebugFloatingWindow;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    final class b implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final View targetView;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int x;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int y;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean moved;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private float currentScale;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final float minScale;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final int touchSlop;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ DebugFloatingWindow f38941i;

        public b(DebugFloatingWindow debugFloatingWindow, View targetView) {
            kotlin.jvm.internal.j.h(targetView, "targetView");
            this.f38941i = debugFloatingWindow;
            this.targetView = targetView;
            this.currentScale = 1.0f;
            this.minScale = 0.8f;
            this.touchSlop = ViewConfiguration.get(targetView.getContext()).getScaledTouchSlop();
        }

        private final void b(final View view, float f11, float f12) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f12);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new FastOutSlowInInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.debug.floatingwindow.g
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    DebugFloatingWindow.b.c(this.f38962a, view, valueAnimator);
                }
            });
            valueAnimatorOfFloat.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(b this$0, View v11, ValueAnimator it) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(v11, "$v");
            kotlin.jvm.internal.j.h(it, "it");
            Object animatedValue = it.getAnimatedValue();
            kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            this$0.currentScale = fFloatValue;
            v11.setScaleX(fFloatValue);
            v11.setScaleY(this$0.currentScale);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            kotlin.jvm.internal.j.h(v11, "v");
            if (event == null) {
                return false;
            }
            int action = event.getAction();
            if (action == 0) {
                this.x = (int) event.getRawX();
                this.y = (int) event.getRawY();
                this.moved = false;
                b(v11, this.currentScale, this.minScale);
            } else if (action == 1) {
                b(v11, this.currentScale, 1.0f);
                if (!this.moved) {
                    v11.performClick();
                }
            } else if (action == 2) {
                float rawY = event.getRawY() - this.y;
                if (!this.moved && Math.abs(rawY) >= this.touchSlop) {
                    this.moved = true;
                }
                this.x = (int) event.getRawX();
                this.y = (int) event.getRawY();
                this.f38941i.mLayoutParams.y = Math.min(Math.max(0, ((int) rawY) + this.f38941i.mLayoutParams.y), this.f38941i.x());
                this.f38941i.mWindowManager.updateViewLayout(this.targetView, this.f38941i.mLayoutParams);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(((j) t11).getItemType(), ((j) t12).getItemType());
        }
    }

    public /* synthetic */ DebugFloatingWindow(Context context, kotlin.jvm.internal.f fVar) {
        this(context);
    }

    public static final void B(Context context) {
        INSTANCE.f(context);
    }

    private final void C() {
        this.mIsDebugInfoPanelVisible.set(!r0.get());
    }

    private final void D() {
        F(!this.mIsDebugContentVisible.get());
    }

    private final void E(List<? extends h> list) {
        TextView textView = w().f37052i;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvDebugInfoEmptyHint");
        textView.setVisibility(list.isEmpty() ? 0 : 8);
        DebugInfoCardAdapter debugInfoCardAdapter = this.mDebugInfoCardAdapter;
        if (debugInfoCardAdapter != null) {
            debugInfoCardAdapter.o(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(boolean z11) {
        if (!z11) {
            this.mIsDebugContentVisible.set(z11);
            this.mHandler.postDelayed(this.mWrapContentRunnable, 300L);
        } else {
            this.mHandler.removeCallbacks(this.mWrapContentRunnable);
            this.mLayoutParams.width = -1;
            this.mWindowManager.updateViewLayout(w().getRoot(), this.mLayoutParams);
            this.mIsDebugContentVisible.set(z11);
        }
    }

    private final DebugInfoCardAdapter o() {
        DebugInfoCardAdapter debugInfoCardAdapter = new DebugInfoCardAdapter(this.mContext);
        this.mDebugInfoCardAdapter = debugInfoCardAdapter;
        this.mDebugInfoItemManager.d();
        E(this.mDebugInfoItemManager.b(this.mDebugSettingSP));
        return debugInfoCardAdapter;
    }

    private final DebugSettingCardAdapter p() {
        DebugSettingCardAdapter debugSettingCardAdapter = new DebugSettingCardAdapter(this.mContext);
        debugSettingCardAdapter.p(this);
        this.mDebugSettingCardAdapter = debugSettingCardAdapter;
        Map<DebugInfoItemManager.ItemType, Boolean> mapC = this.mDebugSettingSP.c();
        ArrayList arrayList = new ArrayList(mapC.size());
        for (Map.Entry<DebugInfoItemManager.ItemType, Boolean> entry : mapC.entrySet()) {
            arrayList.add(new j(entry.getKey(), entry.getKey().getTitle(), entry.getValue().booleanValue()));
        }
        debugSettingCardAdapter.q(CollectionsKt___CollectionsKt.i0(arrayList, new c()));
        return debugSettingCardAdapter;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final View q() {
        if (this.mViewCreated) {
            View root = w().getRoot();
            kotlin.jvm.internal.j.g(root, "mBinding.root");
            return root;
        }
        this.mViewCreated = true;
        LayoutDebugFloatingWindowBinding layoutDebugFloatingWindowBindingW = w();
        layoutDebugFloatingWindowBindingW.h(this.mIsDebugInfoPanelVisible);
        layoutDebugFloatingWindowBindingW.f(this.mIsDebugContentVisible);
        layoutDebugFloatingWindowBindingW.f37050f.setAdapter(o());
        layoutDebugFloatingWindowBindingW.f37051g.setAdapter(p());
        layoutDebugFloatingWindowBindingW.f37048d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.debug.floatingwindow.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugFloatingWindow.r(this.f38957a, view);
            }
        });
        ImageView imageView = layoutDebugFloatingWindowBindingW.f37048d;
        View root2 = layoutDebugFloatingWindowBindingW.getRoot();
        kotlin.jvm.internal.j.g(root2, "root");
        imageView.setOnTouchListener(new b(this, root2));
        layoutDebugFloatingWindowBindingW.f37049e.setOnTouchListener(new kz.b(0.0f, 0L, null, 7, null));
        layoutDebugFloatingWindowBindingW.f37049e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.debug.floatingwindow.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugFloatingWindow.s(this.f38958a, view);
            }
        });
        layoutDebugFloatingWindowBindingW.f37047c.setOnTouchListener(new kz.b(0.0f, 0L, null, 7, null));
        layoutDebugFloatingWindowBindingW.f37047c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.debug.floatingwindow.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DebugFloatingWindow.t(this.f38959a, view);
            }
        });
        View root3 = w().getRoot();
        kotlin.jvm.internal.j.g(root3, "mBinding.root");
        return root3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(DebugFloatingWindow this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(DebugFloatingWindow this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(DebugFloatingWindow this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.u();
    }

    private final void u() {
        this.mIsShowing = false;
        this.mWindowManager.removeView(w().getRoot());
    }

    public static final void v(yf0.l<? super DebugFloatingWindow, pf0.j> lVar) {
        INSTANCE.c(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LayoutDebugFloatingWindowBinding w() {
        return (LayoutDebugFloatingWindowBinding) this.mBinding.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int x() {
        return ((Number) this.mScreenHeight.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(DebugFloatingWindow this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLayoutParams.width = -2;
        this$0.mWindowManager.updateViewLayout(this$0.w().getRoot(), this$0.mLayoutParams);
    }

    public final void A() {
        if (INSTANCE.e()) {
            if (Settings.canDrawOverlays(this.mContext)) {
                if (this.mIsShowing) {
                    return;
                }
                this.mWindowManager.addView(q(), this.mLayoutParams);
                this.mIsShowing = true;
                return;
            }
            Toast.makeText(this.mContext, "请先开启悬浮窗权限", 0).show();
            Context context = this.mContext;
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + this.mContext.getPackageName()));
            intent.setFlags(268435456);
            context.startActivity(intent);
        }
    }

    @Override // com.tplink.iot.debug.floatingwindow.DebugSettingCardAdapter.a
    public void a(DebugInfoItemManager.ItemType itemType, boolean z11) {
        kotlin.jvm.internal.j.h(itemType, "itemType");
        this.mDebugSettingSP.w(itemType, z11);
        E(this.mDebugInfoItemManager.b(this.mDebugSettingSP));
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final DebugInfoItemManager getMDebugInfoItemManager() {
        return this.mDebugInfoItemManager;
    }

    private DebugFloatingWindow(Context context) {
        this.mContext = context;
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.mWindowManager = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.y = 0;
        layoutParams.windowAnimations = R.style.Animation.Translucent;
        this.mLayoutParams = layoutParams;
        this.mBinding = kotlin.b.b(new yf0.a<LayoutDebugFloatingWindowBinding>() { // from class: com.tplink.iot.debug.floatingwindow.DebugFloatingWindow$mBinding$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final LayoutDebugFloatingWindowBinding invoke() {
                LayoutDebugFloatingWindowBinding layoutDebugFloatingWindowBindingD = LayoutDebugFloatingWindowBinding.d(LayoutInflater.from(this.this$0.mContext));
                kotlin.jvm.internal.j.g(layoutDebugFloatingWindowBindingD, "inflate(LayoutInflater.from(mContext))");
                return layoutDebugFloatingWindowBindingD;
            }
        });
        this.mDebugSettingSP = k.INSTANCE.a(context);
        this.mDebugInfoItemManager = new DebugInfoItemManager(context);
        this.mScreenHeight = kotlin.b.b(new yf0.a<Integer>() { // from class: com.tplink.iot.debug.floatingwindow.DebugFloatingWindow$mScreenHeight$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Integer invoke() {
                return Integer.valueOf(t.c(this.this$0.mContext));
            }
        });
        this.mIsDebugInfoPanelVisible = new ObservableBoolean(true);
        this.mIsDebugContentVisible = new ObservableBoolean(true);
        this.mWrapContentRunnable = new Runnable() { // from class: com.tplink.iot.debug.floatingwindow.e
            @Override // java.lang.Runnable
            public final void run() {
                DebugFloatingWindow.z(this.f38960a);
            }
        };
        this.mHandler = new Handler(Looper.getMainLooper());
    }
}
