package com.tplink.iot.Utils;

import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.IdRes;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextSizeUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\u001a \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u001a7\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\b\"\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a<\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\u00022\f\b\u0001\u0010\u0011\u001a\u00020\u0010\"\u00020\u0002H\u0007¨\u0006\u0013"}, d2 = {"", "isAllCaps", "", "maxLineCount", "Landroid/widget/TextView;", "textView", "", "e", "", "textViews", "Lpf0/j;", "d", "(ZI[Landroid/widget/TextView;)V", "Landroid/view/View;", "parent", "lastInflatedViewId", "", "otherTextViewIds", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class h1 {

    /* JADX INFO: compiled from: TextSizeUtil.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JP\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¨\u0006\u000f"}, d2 = {"com/tplink/iot/Utils/h1$a", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "v", "", MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Lpf0/j;", "onLayoutChange", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int[] f23262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f23263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f23264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f23265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f23266e;

        a(int[] iArr, TextView textView, View view, boolean z11, int i11) {
            this.f23262a = iArr;
            this.f23263b = textView;
            this.f23264c = view;
            this.f23265d = z11;
            this.f23266e = i11;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v11, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            kotlin.jvm.internal.j.h(v11, "v");
            int[] iArr = this.f23262a;
            View view = this.f23264c;
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i19 : iArr) {
                arrayList.add((TextView) view.findViewById(i19));
            }
            kotlin.jvm.internal.o oVar = new kotlin.jvm.internal.o(2);
            oVar.a(this.f23263b);
            oVar.b(arrayList.toArray(new TextView[0]));
            TextView[] textViewArr = (TextView[]) oVar.d(new TextView[oVar.c()]);
            int length = this.f23262a.length;
            for (int i21 = 0; i21 < length; i21++) {
                textViewArr[i21] = (TextView) this.f23264c.findViewById(this.f23262a[i21]);
            }
            h1.d(this.f23265d, this.f23266e, (TextView[]) Arrays.copyOf(textViewArr, textViewArr.length));
            this.f23263b.removeOnLayoutChangeListener(this);
        }
    }

    public static final void a(boolean z11, int i11, View parent, @IdRes int i12, @IdRes int... otherTextViewIds) {
        kotlin.jvm.internal.j.h(parent, "parent");
        kotlin.jvm.internal.j.h(otherTextViewIds, "otherTextViewIds");
        TextView textView = (TextView) parent.findViewById(i12);
        textView.addOnLayoutChangeListener(new a(otherTextViewIds, textView, parent, z11, i11));
    }

    public static final void b(boolean z11, View parent, @IdRes int i11, @IdRes int... otherTextViewIds) {
        kotlin.jvm.internal.j.h(parent, "parent");
        kotlin.jvm.internal.j.h(otherTextViewIds, "otherTextViewIds");
        c(z11, 0, parent, i11, otherTextViewIds, 2, null);
    }

    public static /* synthetic */ void c(boolean z11, int i11, View view, int i12, int[] iArr, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z11 = false;
        }
        if ((i13 & 2) != 0) {
            i11 = 1;
        }
        a(z11, i11, view, i12, iArr);
    }

    public static final void d(boolean z11, int i11, TextView... textViews) {
        kotlin.jvm.internal.j.h(textViews, "textViews");
        float textSize = textViews[0].getTextSize();
        float f11 = textSize;
        for (TextView textView : textViews) {
            float fE = e(z11, i11, textView);
            if (fE < f11) {
                f11 = fE;
            }
        }
        if (f11 == textSize) {
            return;
        }
        for (TextView textView2 : textViews) {
            textView2.setTextSize(0, f11);
        }
    }

    private static final float e(boolean z11, int i11, TextView textView) {
        TextPaint paint = textView.getPaint();
        float textSize = paint.getTextSize();
        if (textView.getLineCount() <= i11) {
            return textSize;
        }
        int width = ((textView.getWidth() - textView.getTotalPaddingStart()) - textView.getTotalPaddingEnd()) * i11;
        String string = textView.getText().toString();
        if (z11) {
            string = string.toUpperCase();
            kotlin.jvm.internal.j.g(string, "this as java.lang.String).toUpperCase()");
        }
        float f11 = textSize;
        for (float fMeasureText = paint.measureText(string); fMeasureText > width; fMeasureText = paint.measureText(string)) {
            if (f11 < 10.0f) {
                return textSize;
            }
            f11 -= 1.0f;
            paint.setTextSize(f11);
        }
        return f11 - 1.0f;
    }
}
