package com.google.android.exoplayer2.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import h3.a;

/* JADX INFO: compiled from: SubtitleViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
final class w0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(Object obj) {
        return !(obj instanceof l3.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static void e(a.b cue) {
        cue.b();
        if (cue.e() instanceof Spanned) {
            if (!(cue.e() instanceof Spannable)) {
                cue.o(SpannableString.valueOf(cue.e()));
            }
            g((Spannable) com.google.android.exoplayer2.util.a.e(cue.e()), new com.google.common.base.m() { // from class: com.google.android.exoplayer2.ui.v0
                @Override // com.google.common.base.m
                public final boolean apply(Object obj) {
                    return w0.c(obj);
                }
            });
        }
        f(cue);
    }

    public static void f(a.b cue) {
        cue.q(-3.4028235E38f, Integer.MIN_VALUE);
        if (cue.e() instanceof Spanned) {
            if (!(cue.e() instanceof Spannable)) {
                cue.o(SpannableString.valueOf(cue.e()));
            }
            g((Spannable) com.google.android.exoplayer2.util.a.e(cue.e()), new com.google.common.base.m() { // from class: com.google.android.exoplayer2.ui.u0
                @Override // com.google.common.base.m
                public final boolean apply(Object obj) {
                    return w0.d(obj);
                }
            });
        }
    }

    private static void g(Spannable spannable, com.google.common.base.m<Object> removeFilter) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (removeFilter.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static float h(int textSizeType, float textSize, int rawViewHeight, int viewHeightMinusPadding) {
        float f11;
        if (textSize == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (textSizeType == 0) {
            f11 = viewHeightMinusPadding;
        } else {
            if (textSizeType != 1) {
                if (textSizeType != 2) {
                    return -3.4028235E38f;
                }
                return textSize;
            }
            f11 = rawViewHeight;
        }
        return textSize * f11;
    }
}
