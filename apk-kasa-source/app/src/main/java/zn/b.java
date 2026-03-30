package zn;

import android.content.Context;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.UnderlineSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: SpannableStringInstance.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    class a extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f93955e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, int i12, boolean z11, d dVar) {
            super(i11, i12, z11);
            this.f93955e = dVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.f93955e.a(view);
        }
    }

    /* JADX INFO: renamed from: zn.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SpannableStringInstance.java */
    class C0829b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f93957e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0829b(int i11, int i12, boolean z11, d dVar) {
            super(i11, i12, z11);
            this.f93957e = dVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.f93957e.b(view);
        }
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    public class c extends LinkMovementMethod {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f93959a;

        public c() {
        }

        public f a(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            int totalPaddingLeft = x11 - textView.getTotalPaddingLeft();
            int totalPaddingTop = y11 - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int scrollY = totalPaddingTop + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            f[] fVarArr = (f[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, f.class);
            if (fVarArr.length > 0) {
                return fVarArr[0];
            }
            return null;
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                f fVarA = a(textView, spannable, motionEvent);
                this.f93959a = fVarA;
                if (fVarA != null) {
                    fVarA.a(true);
                    Selection.setSelection(spannable, spannable.getSpanStart(this.f93959a), spannable.getSpanEnd(this.f93959a));
                }
            } else if (motionEvent.getAction() == 2) {
                f fVarA2 = a(textView, spannable, motionEvent);
                f fVar = this.f93959a;
                if (fVar != null && fVarA2 != fVar) {
                    fVar.a(false);
                    this.f93959a = null;
                    Selection.removeSelection(spannable);
                }
            } else {
                f fVar2 = this.f93959a;
                if (fVar2 != null) {
                    fVar2.a(false);
                    super.onTouchEvent(textView, spannable, motionEvent);
                }
                this.f93959a = null;
                Selection.removeSelection(spannable);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    public interface d {
        void a(View view);

        void b(View view);
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f93961a = new b();
    }

    /* JADX INFO: compiled from: SpannableStringInstance.java */
    public static abstract class f extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f93962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f93963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f93964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f93965d;

        public f(int i11, int i12, boolean z11) {
            this.f93964c = i11;
            this.f93965d = i12;
            this.f93963b = z11;
        }

        public void a(boolean z11) {
            this.f93962a = z11;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f93962a ? this.f93965d : this.f93964c);
            textPaint.setUnderlineText(this.f93963b);
        }
    }

    public static b b() {
        return e.f93961a;
    }

    public SpannableString a(Context context, int i11, String str, String str2, boolean z11, int i12, int i13, d dVar) {
        String string = context.getString(i11, str, str2);
        int iIndexOf = string.indexOf(str);
        int length = str.length() + iIndexOf;
        int iIndexOf2 = string.indexOf(str2);
        int length2 = str2.length() + iIndexOf2;
        SpannableString spannableString = new SpannableString(string);
        if (dVar != null) {
            spannableString.setSpan(new a(i12, i13, z11, dVar), iIndexOf, length, 33);
            spannableString.setSpan(new C0829b(i12, i13, z11, dVar), iIndexOf2, length2, 33);
        } else if (z11) {
            spannableString.setSpan(new UnderlineSpan(), iIndexOf, length, 33);
            spannableString.setSpan(new UnderlineSpan(), iIndexOf2, length2, 33);
        }
        return spannableString;
    }

    public LinkMovementMethod c() {
        return new c();
    }
}
