package t5;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import kotlin.Metadata;
import pf0.j;

/* JADX INFO: compiled from: InputMethodUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001d\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ#\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lt5/e;", "", "Landroid/widget/EditText;", "editText", "", "tag", "Lpf0/j;", "f", "c", "(Ljava/lang/String;)Lpf0/j;", "d", "(Landroid/widget/EditText;Ljava/lang/String;)V", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f89916a = new e();

    private e() {
    }

    public static final j c(String tag) {
        p5.c cVarD = p5.d.f86277a.d(tag);
        if (cVarD == null) {
            return null;
        }
        cVarD.t().flags = 40;
        cVarD.v().updateViewLayout(cVarD.getFrameLayout(), cVarD.t());
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(EditText editText, String str, View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.j.h(editText, "$editText");
        if (motionEvent.getAction() != 0) {
            return false;
        }
        f(editText, str);
        return false;
    }

    public static final void f(final EditText editText, String str) {
        kotlin.jvm.internal.j.h(editText, "editText");
        p5.c cVarD = p5.d.f86277a.d(str);
        if (cVarD != null) {
            cVarD.t().flags = 32;
            cVarD.v().updateViewLayout(cVarD.getFrameLayout(), cVarD.t());
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: t5.d
            @Override // java.lang.Runnable
            public final void run() {
                e.g(editText);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(EditText editText) {
        kotlin.jvm.internal.j.h(editText, "$editText");
        InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.showSoftInput(editText, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void d(final EditText editText, final String tag) {
        kotlin.jvm.internal.j.h(editText, "editText");
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: t5.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return e.e(editText, tag, view, motionEvent);
            }
        });
    }
}
