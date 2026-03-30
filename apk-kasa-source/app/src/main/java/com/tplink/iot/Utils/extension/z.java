package com.tplink.iot.Utils.extension;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0000H\u0007\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0007\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0005\u001a\u0014\u0010\n\u001a\u00020\u0001*\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\b\u001a\u0012\u0010\u000e\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f\u001a\n\u0010\u000f\u001a\u00020\u0001*\u00020\u000b\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\f\u001a\u001c\u0010\u0012\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f\u001a\u0016\u0010\u0015\u001a\u00020\u0001*\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a\n\u0010\u0017\u001a\u00020\u0001*\u00020\u0016\u001a\u0014\u0010\u0019\u001a\u00020\u0001*\u00020\u000b2\b\b\u0001\u0010\u0018\u001a\u00020\f\u001a\u0016\u0010\u001d\u001a\u00020\u0001*\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u001a\f\u0010\u001e\u001a\u00020\u0001*\u0004\u0018\u00010\u001a\u001a\u0016\u0010!\u001a\u00020\u0001*\u0004\u0018\u00010\u001f2\b\b\u0001\u0010 \u001a\u00020\f\u001a\u0016\u0010%\u001a\u0004\u0018\u00010$*\u00020\"2\b\b\u0001\u0010#\u001a\u00020\f\u001a\f\u0010&\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¨\u0006'"}, d2 = {"Landroid/view/View;", "Lpf0/j;", "x", "v", "w", "Landroidx/recyclerview/widget/RecyclerView;", "m", "Lcom/tplink/libtpcontrols/materialnormalcompat/swicth/TPSwitchCompat;", "", "timeInMs", "e", "Landroid/app/Activity;", "", "flags", "t", "u", "i", "view", "k", "Landroid/widget/ScrollView;", "scrollView", "n", "Landroid/widget/RadioGroup;", "d", "color", "r", "Landroid/widget/TextView;", "", "text", "s", "c", "Lcom/tplink/libtpcontrols/tppulltorefresh/TPCircleProgressBar;", "colorRes", "q", "Landroid/content/Context;", "attrResId", "Landroid/graphics/drawable/Drawable;", "h", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class z {
    public static final void c(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.getPaint().setFlags(8);
    }

    public static final void d(RadioGroup radioGroup) {
        kotlin.jvm.internal.j.h(radioGroup, "<this>");
        for (View view : ViewGroupKt.getChildren(radioGroup)) {
            if (view instanceof RadioButton) {
                if (view.getVisibility() == 0) {
                    radioGroup.check(((RadioButton) view).getId());
                    return;
                }
            }
        }
    }

    public static final void e(final TPSwitchCompat tPSwitchCompat, long j11) {
        kotlin.jvm.internal.j.h(tPSwitchCompat, "<this>");
        tPSwitchCompat.setEnabled(false);
        tPSwitchCompat.postDelayed(new Runnable() { // from class: com.tplink.iot.Utils.extension.y
            @Override // java.lang.Runnable
            public final void run() {
                z.g(tPSwitchCompat);
            }
        }, j11);
    }

    public static /* synthetic */ void f(TPSwitchCompat tPSwitchCompat, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = 800;
        }
        e(tPSwitchCompat, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(TPSwitchCompat this_disableForAWhile) {
        kotlin.jvm.internal.j.h(this_disableForAWhile, "$this_disableForAWhile");
        this_disableForAWhile.setEnabled(true);
    }

    public static final Drawable h(Context context, @AttrRes int i11) {
        kotlin.jvm.internal.j.h(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i11, typedValue, true);
        return ContextCompat.getDrawable(context, typedValue.resourceId);
    }

    public static final void i(Activity activity, int i11) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        Window window = activity.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        if (inputMethodManager == null || decorView == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(decorView.getWindowToken(), i11);
    }

    public static /* synthetic */ void j(Activity activity, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        i(activity, i11);
    }

    public static final void k(Activity activity, View view, int i11) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        kotlin.jvm.internal.j.h(view, "view");
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), i11);
        }
    }

    public static /* synthetic */ void l(Activity activity, View view, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        k(activity, view, i11);
    }

    public static final void m(RecyclerView recyclerView) {
        kotlin.jvm.internal.j.h(recyclerView, "<this>");
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        SimpleItemAnimator simpleItemAnimator = itemAnimator instanceof SimpleItemAnimator ? (SimpleItemAnimator) itemAnimator : null;
        if (simpleItemAnimator == null) {
            return;
        }
        simpleItemAnimator.setSupportsChangeAnimations(false);
    }

    public static final void n(Activity activity, final ScrollView scrollView) {
        View viewFindViewById;
        if (scrollView == null || activity == null || (viewFindViewById = activity.findViewById(R.id.content)) == null) {
            return;
        }
        viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tplink.iot.Utils.extension.x
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                z.o(scrollView, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(ScrollView scrollView, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        if (i14 < i18) {
            scrollView.fullScroll(BR.longClickListener);
        }
    }

    public static final void p(View view) {
        if (view != null) {
            Context context = view.getContext();
            kotlin.jvm.internal.j.g(context, "it.context");
            view.setBackground(h(context, com.tplink.kasa_android.R.attr.actionBarItemBackground));
        }
    }

    public static final void q(TPCircleProgressBar tPCircleProgressBar, @ColorRes int i11) {
        if (tPCircleProgressBar != null) {
            tPCircleProgressBar.setProgressBarColor(ContextCompat.getColor(tPCircleProgressBar.getContext(), i11));
        }
    }

    public static final void r(Activity activity, @ColorInt int i11) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        Window window = activity.getWindow();
        if (window != null) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i11);
        }
        Toolbar toolbar = (Toolbar) activity.findViewById(com.tplink.kasa_android.R.id.toolbar);
        if (toolbar != null) {
            toolbar.setBackgroundColor(i11);
        }
    }

    public static final void s(TextView textView, String str) {
        if (textView != null) {
            textView.setText(str);
            textView.setVisibility(str == null || str.length() == 0 ? 8 : 0);
        }
    }

    public static final void t(Activity activity, int i11) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager == null || activity.getCurrentFocus() == null) {
            return;
        }
        inputMethodManager.showSoftInput(activity.getCurrentFocus(), i11);
    }

    public static final void u(Activity activity) {
        kotlin.jvm.internal.j.h(activity, "<this>");
        t(activity, 1);
    }

    public static final void v(View view) {
        kotlin.jvm.internal.j.h(view, "<this>");
        view.setVisibility(8);
    }

    public static final void w(View view) {
        kotlin.jvm.internal.j.h(view, "<this>");
        view.setVisibility(4);
    }

    public static final void x(View view) {
        kotlin.jvm.internal.j.h(view, "<this>");
        view.setVisibility(0);
    }
}
