package l3;

import android.text.Spannable;

/* JADX INFO: compiled from: SpanUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static void a(Spannable spannable, Object span, int start, int end, int spanFlags) {
        for (Object obj : spannable.getSpans(start, end, span.getClass())) {
            if (spannable.getSpanStart(obj) == start && spannable.getSpanEnd(obj) == end && spannable.getSpanFlags(obj) == spanFlags) {
                spannable.removeSpan(obj);
            }
        }
        spannable.setSpan(span, start, end, spanFlags);
    }
}
