package com.tplink.hellotp.ui;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: PatternEditableBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<c> f22587a = new ArrayList<>();

    /* JADX INFO: compiled from: PatternEditableBuilder.java */
    class a extends d {
        a(int i11) {
            super(i11);
        }

        @Override // com.tplink.hellotp.ui.j.d
        public void a(TextPaint textPaint) {
            textPaint.linkColor = this.f22593a;
        }
    }

    /* JADX INFO: compiled from: PatternEditableBuilder.java */
    public interface b {
        void a(String str);
    }

    /* JADX INFO: compiled from: PatternEditableBuilder.java */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f22589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Pattern f22590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f22591c;

        public c(Pattern pattern, d dVar, b bVar) {
            this.f22590b = pattern;
            this.f22589a = dVar;
            this.f22591c = bVar;
        }
    }

    /* JADX INFO: compiled from: PatternEditableBuilder.java */
    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22593a;

        public d(int i11) {
            this.f22593a = i11;
        }

        abstract void a(TextPaint textPaint);
    }

    /* JADX INFO: compiled from: PatternEditableBuilder.java */
    public class e extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f22594a;

        public e(c cVar) {
            this.f22594a = cVar;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (this.f22594a.f22591c != null) {
                Spanned spanned = (Spanned) ((TextView) view).getText();
                this.f22594a.f22591c.a(spanned.subSequence(spanned.getSpanStart(this), spanned.getSpanEnd(this)).toString());
            }
            view.invalidate();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            d dVar = this.f22594a.f22589a;
            if (dVar != null) {
                dVar.a(textPaint);
            }
            super.updateDrawState(textPaint);
        }
    }

    public j a(Pattern pattern, int i11, b bVar) {
        b(pattern, new a(i11), bVar);
        return this;
    }

    public j b(Pattern pattern, d dVar, b bVar) {
        this.f22587a.add(new c(pattern, dVar, bVar));
        return this;
    }

    public SpannableStringBuilder c(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (c cVar : this.f22587a) {
            Matcher matcher = cVar.f22590b.matcher(spannableStringBuilder);
            while (matcher.find()) {
                spannableStringBuilder.setSpan(new e(cVar), matcher.start(), matcher.end(), 0);
            }
        }
        return spannableStringBuilder;
    }

    public void d(TextView textView) {
        textView.setText(c(textView.getText()));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
