package com.tplink.iot.Utils;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.x0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: compiled from: SpanUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class w0 {

    /* JADX INFO: compiled from: SpanUtils.java */
    class a extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f23578a;

        a(i iVar) {
            this.f23578a = iVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            i iVar = this.f23578a;
            if (iVar != null) {
                iVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: SpanUtils.java */
    class b extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f23579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f23580b;

        b(i iVar, int i11) {
            this.f23579a = iVar;
            this.f23580b = i11;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            i iVar = this.f23579a;
            if (iVar != null) {
                iVar.d();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f23580b);
            textPaint.setUnderlineText(true);
        }
    }

    /* JADX INFO: compiled from: SpanUtils.java */
    class c extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f23581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f23582b;

        c(i iVar, int i11) {
            this.f23581a = iVar;
            this.f23582b = i11;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            i iVar = this.f23581a;
            if (iVar != null) {
                iVar.d();
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f23582b);
            textPaint.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: SpanUtils.java */
    class d extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f23583a;

        d(i iVar) {
            this.f23583a = iVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            i iVar = this.f23583a;
            if (iVar != null) {
                iVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: SpanUtils.java */
    class e implements x0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f23584a;

        e(i iVar) {
            this.f23584a = iVar;
        }

        @Override // com.tplink.iot.Utils.x0.f
        public void a(View view) {
            i iVar = this.f23584a;
            if (iVar != null) {
                iVar.d();
            }
        }

        @Override // com.tplink.iot.Utils.x0.f
        public void b(View view) {
            i iVar = this.f23584a;
            if (iVar != null) {
                iVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: SpanUtils.java */
    class f extends x0.h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ i f23585e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i11, int i12, boolean z11, i iVar) {
            super(i11, i12, z11);
            this.f23585e = iVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            i iVar = this.f23585e;
            if (iVar != null) {
                iVar.d();
            }
        }
    }

    /* JADX INFO: compiled from: SpanUtils.java */
    class g implements x0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f23586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f23587b;

        g(i iVar, h hVar) {
            this.f23586a = iVar;
            this.f23587b = hVar;
        }

        @Override // com.tplink.iot.Utils.x0.f
        public void a(View view) {
            i iVar = this.f23586a;
            if (iVar != null) {
                iVar.d();
            }
        }

        @Override // com.tplink.iot.Utils.x0.f
        public void b(View view) {
            h hVar = this.f23587b;
            if (hVar != null) {
                hVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: SpanUtils.java */
    public interface h {
        void a();
    }

    /* JADX INFO: compiled from: SpanUtils.java */
    public interface i {
        void d();
    }

    public static void a(TextView textView, String str, String str2) {
        if (textView != null) {
            int iIndexOf = str.indexOf(str2);
            int length = str2.length() + iIndexOf;
            SpannableString spannableString = new SpannableString(str);
            if (iIndexOf >= 0 && iIndexOf < length) {
                spannableString.setSpan(new StyleSpan(1), iIndexOf, length, 33);
            }
            textView.setText(spannableString);
        }
    }

    public static void b(TextView textView, String str, String str2, float f11) {
        if (textView != null) {
            int iIndexOf = str.indexOf(str2);
            int length = str2.length() + iIndexOf;
            SpannableString spannableString = new SpannableString(str);
            if (iIndexOf >= 0 && iIndexOf < length) {
                spannableString.setSpan(new StyleSpan(1), iIndexOf, length, 33);
                spannableString.setSpan(new RelativeSizeSpan(f11), iIndexOf, length, 33);
            }
            textView.setText(spannableString);
        }
    }

    public static void c(TextView textView, String str, int i11, i iVar) {
        if (textView == null || TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new c(iVar, i11), 0, str.length(), 33);
        textView.setHighlightColor(0);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void d(TextView textView, String str, String str2, int i11) {
        if (textView != null) {
            int iIndexOf = str.indexOf(str2);
            int iIndexOf2 = str.indexOf(str2) + str2.length();
            SpannableString spannableString = new SpannableString(str);
            if (iIndexOf >= 0 && iIndexOf < iIndexOf2) {
                spannableString.setSpan(new ForegroundColorSpan(i11), iIndexOf, iIndexOf2, 33);
            }
            textView.setText(spannableString);
        }
    }

    public static void e(PointTextView pointTextView, String str, String str2, int i11) {
        if (pointTextView != null) {
            int iIndexOf = str.indexOf(str2);
            int iIndexOf2 = str.indexOf(str2) + str2.length();
            SpannableString spannableString = new SpannableString(str);
            if (iIndexOf >= 0 && iIndexOf < iIndexOf2) {
                spannableString.setSpan(new ForegroundColorSpan(i11), iIndexOf, iIndexOf2, 33);
            }
            pointTextView.setContent(spannableString);
        }
    }

    public static void f(@Nullable View view, String str, String str2, @ColorInt int i11) {
        int iIndexOf = str.indexOf(str2);
        int iIndexOf2 = str.indexOf(str2) + str2.length();
        SpannableString spannableString = new SpannableString(str);
        if (iIndexOf >= 0 && iIndexOf < iIndexOf2) {
            spannableString.setSpan(new ForegroundColorSpan(i11), iIndexOf, iIndexOf2, 33);
            spannableString.setSpan(new StyleSpan(1), iIndexOf, iIndexOf2, 33);
        }
        com.tplink.iot.Utils.extension.w.c(view, spannableString);
    }

    public static void g(TextView textView, String str, String str2, int i11, i iVar) {
        if (textView != null) {
            int iIndexOf = str.indexOf(str2);
            int iIndexOf2 = str.indexOf(str2) + str2.length();
            if (iIndexOf == -1) {
                iIndexOf2 = str.length();
                iIndexOf = 0;
            }
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new d(iVar), iIndexOf, iIndexOf2, 33);
            spannableString.setSpan(new ForegroundColorSpan(i11), iIndexOf, iIndexOf2, 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static void h(Context context, TextView textView, int i11, String str, i iVar) {
        if (textView != null) {
            int i12 = com.tplink.libbaseui.base.core.m.i() ? R.color.common_iot_main_blue : R.color.common_iot_purple;
            textView.setText(x0.d().b(context, i11, str, true, ContextCompat.getColor(context, i12), ContextCompat.getColor(context, i12), new e(iVar)));
            textView.setClickable(true);
            textView.setMovementMethod(x0.d().e());
        }
    }

    public static void i(Context context, TextView textView, String str, String str2, boolean z11, i iVar) {
        if (textView != null) {
            int iIndexOf = str.indexOf(str2);
            int length = str2.length() + iIndexOf;
            SpannableString spannableString = new SpannableString(str);
            if (iIndexOf < 0 || iIndexOf >= length) {
                return;
            }
            spannableString.setSpan(new f(ContextCompat.getColor(context, g1.a()), ContextCompat.getColor(context, g1.a()), z11, iVar), iIndexOf, length, 33);
            spannableString.setSpan(new StyleSpan(1), iIndexOf, length, 33);
            textView.setText(spannableString);
            textView.setClickable(true);
            textView.setMovementMethod(x0.d().e());
        }
    }

    public static void j(TextView textView, String str, String str2, int i11, i iVar) {
        if (textView != null) {
            int i12 = 0;
            String str3 = String.format(str, str2);
            SpannableString spannableString = new SpannableString(str3);
            int iIndexOf = str3.indexOf(str2);
            int iIndexOf2 = str3.indexOf(str2) + str2.length();
            if (iIndexOf == -1) {
                iIndexOf2 = str3.length();
            } else {
                i12 = iIndexOf;
            }
            spannableString.setSpan(new a(iVar), i12, iIndexOf2, 33);
            spannableString.setSpan(new UnderlineSpan(), i12, iIndexOf2, 33);
            spannableString.setSpan(new ForegroundColorSpan(i11), i12, iIndexOf2, 33);
            textView.setText(spannableString);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static void k(Context context, TextView textView, int i11, String str, String str2, int i12, int i13, i iVar, h hVar) {
        if (textView != null) {
            textView.setText(x0.d().c(context, i11, str, str2, true, i12, i13, new g(iVar, hVar)));
            textView.setClickable(true);
            textView.setMovementMethod(x0.d().e());
        }
    }

    public static void l(Context context, TextView textView, int i11, String str, String str2, int i12, i iVar, h hVar) {
        if (context == null || textView == null) {
            return;
        }
        k(context, textView, i11, str, str2, ContextCompat.getColor(context, i12), ContextCompat.getColor(context, i12), iVar, hVar);
    }

    public static void m(Context context, TextView textView, int i11, String str, String str2, i iVar, h hVar) {
        if (context == null || textView == null) {
            return;
        }
        k(context, textView, i11, str, str2, ContextCompat.getColor(context, R.color.privacy_policy_dialog_link_text_color), ContextCompat.getColor(context, R.color.common_tplink_teal_pressed), iVar, hVar);
    }

    public static void n(TextView textView, String str) {
        if (textView == null || TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new UnderlineSpan(), 0, str.length(), 33);
        textView.setText(spannableString);
    }

    public static void o(TextView textView, String str, int i11, i iVar) {
        if (textView == null || TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new b(iVar, i11), 0, str.length(), 33);
        textView.setHighlightColor(0);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
