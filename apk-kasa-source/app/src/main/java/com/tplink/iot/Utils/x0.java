package com.tplink.iot.Utils;

import android.content.Context;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: SpannableStringInstance.java */
/* JADX INFO: loaded from: classes3.dex */
public class x0 {

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    class a extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f23589e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, int i12, boolean z11, f fVar) {
            super(i11, i12, z11);
            this.f23589e = fVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.f23589e.a(view);
        }
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    class b extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f23591e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i11, int i12, boolean z11, f fVar) {
            super(i11, i12, z11);
            this.f23591e = fVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.f23591e.a(view);
        }
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    class c extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f23593e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i11, int i12, boolean z11, f fVar) {
            super(i11, i12, z11);
            this.f23593e = fVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.f23593e.b(view);
        }
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    class d extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f23595e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i11, int i12, boolean z11, f fVar) {
            super(i11, i12, z11);
            this.f23595e = fVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.f23595e.a(view);
        }
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    public class e extends LinkMovementMethod {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private h f23597a;

        public e() {
        }

        public h a(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            int totalPaddingLeft = x11 - textView.getTotalPaddingLeft();
            int totalPaddingTop = y11 - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int scrollY = totalPaddingTop + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            h[] hVarArr = (h[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, h.class);
            if (hVarArr.length > 0) {
                return hVarArr[0];
            }
            return null;
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                h hVarA = a(textView, spannable, motionEvent);
                this.f23597a = hVarA;
                if (hVarA != null) {
                    hVarA.a(true);
                    Selection.setSelection(spannable, spannable.getSpanStart(this.f23597a), spannable.getSpanEnd(this.f23597a));
                }
            } else if (motionEvent.getAction() == 2) {
                h hVarA2 = a(textView, spannable, motionEvent);
                h hVar = this.f23597a;
                if (hVar != null && hVarA2 != hVar) {
                    hVar.a(false);
                    this.f23597a = null;
                    Selection.removeSelection(spannable);
                }
            } else {
                h hVar2 = this.f23597a;
                if (hVar2 != null) {
                    hVar2.a(false);
                    super.onTouchEvent(textView, spannable, motionEvent);
                }
                this.f23597a = null;
                Selection.removeSelection(spannable);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    public interface f {
        void a(View view);

        void b(View view);
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final x0 f23599a = new x0();
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    public static abstract class h extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f23600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f23603d;

        public h(int i11, int i12, boolean z11) {
            this.f23602c = i11;
            this.f23603d = i12;
            this.f23601b = z11;
        }

        public void a(boolean z11) {
            this.f23600a = z11;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f23600a ? this.f23603d : this.f23602c);
            textPaint.setUnderlineText(this.f23601b);
        }
    }

    public static x0 d() {
        return g.f23599a;
    }

    public SpannableString a(Context context, int i11, String str, String str2, boolean z11, int i12, int i13, f fVar) {
        int iIndexOf = context.getString(i11, "deco_m6_divider-span-symbol").indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + iIndexOf;
        SpannableString spannableString = new SpannableString(context.getString(i11, str));
        if (!TextUtils.isEmpty(str2)) {
            spannableString.setSpan(new TypefaceSpan(str2), iIndexOf, length, 33);
        }
        if (fVar != null) {
            spannableString.setSpan(new d(i12, i13, z11, fVar), iIndexOf, length, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), iIndexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString b(Context context, int i11, String str, boolean z11, int i12, int i13, f fVar) {
        int iIndexOf = context.getString(i11, "deco_m6_divider-span-symbol").indexOf("deco_m6_divider-span-symbol");
        int length = str.length() + iIndexOf;
        SpannableString spannableString = new SpannableString(context.getString(i11, str));
        if (fVar != null) {
            spannableString.setSpan(new a(i12, i13, z11, fVar), iIndexOf, length, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), iIndexOf, length, 33);
        }
        return spannableString;
    }

    public SpannableString c(Context context, int i11, String str, String str2, boolean z11, int i12, int i13, f fVar) {
        String string = context.getString(i11, str, str2);
        int iIndexOf = string.indexOf(str);
        int length = str.length() + iIndexOf;
        int iIndexOf2 = string.indexOf(str2);
        int length2 = str2.length() + iIndexOf2;
        SpannableString spannableString = new SpannableString(string);
        if (fVar != null) {
            spannableString.setSpan(new b(i12, i13, z11, fVar), iIndexOf, length, 33);
            spannableString.setSpan(new c(i12, i13, z11, fVar), iIndexOf2, length2, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), iIndexOf, length, 33);
            spannableString.setSpan(new UnderlineSpan(), iIndexOf2, length2, 33);
        }
        return spannableString;
    }

    public LinkMovementMethod e() {
        return new e();
    }
}
