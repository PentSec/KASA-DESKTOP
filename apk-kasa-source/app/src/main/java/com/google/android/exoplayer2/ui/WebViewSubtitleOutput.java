package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CanvasSubtitleOutput f6236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WebView f6237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<h3.a> f6238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.exoplayer2.ui.b f6239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6242g;

    class a extends WebView {
        a(final WebViewSubtitleOutput this$0, Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent event) {
            super.onTouchEvent(event);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6243a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f6243a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6243a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6243a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    private static int b(int anchorType) {
        if (anchorType != 1) {
            return anchorType != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String c(@Nullable Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i11 = b.f6243a[alignment.ordinal()];
        return i11 != 1 ? i11 != 2 ? "center" : "end" : "start";
    }

    private static String d(com.google.android.exoplayer2.ui.b style) {
        int i11 = style.f6252d;
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "unset" : com.google.android.exoplayer2.util.s0.B("-0.05em -0.05em 0.15em %s", f.b(style.f6253e)) : com.google.android.exoplayer2.util.s0.B("0.06em 0.08em 0.15em %s", f.b(style.f6253e)) : com.google.android.exoplayer2.util.s0.B("0.1em 0.12em 0.15em %s", f.b(style.f6253e)) : com.google.android.exoplayer2.util.s0.B("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", f.b(style.f6253e));
    }

    private String e(int type, float size) {
        float fH = w0.h(type, size, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fH == -3.4028235E38f ? "unset" : com.google.android.exoplayer2.util.s0.B("%.2fpx", Float.valueOf(fH / getContext().getResources().getDisplayMetrics().density));
    }

    private static String f(int verticalType) {
        return verticalType != 1 ? verticalType != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    private static String h(h3.a cue) {
        float f11 = cue.f76998q;
        if (f11 == 0.0f) {
            return "";
        }
        int i11 = cue.f76997p;
        return com.google.android.exoplayer2.util.s0.B("%s(%.2fdeg)", (i11 == 2 || i11 == 1) ? "skewY" : "skewX", Float.valueOf(f11));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i() {
        /*
            Method dump skipped, instruction units count: 699
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.WebViewSubtitleOutput.i():void");
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.a
    public void a(List<h3.a> cues, com.google.android.exoplayer2.ui.b style, float textSize, int textSizeType, float bottomPaddingFraction) {
        this.f6239d = style;
        this.f6240e = textSize;
        this.f6241f = textSizeType;
        this.f6242g = bottomPaddingFraction;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < cues.size(); i11++) {
            h3.a aVar = cues.get(i11);
            if (aVar.f76985d != null) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        if (!this.f6238c.isEmpty() || !arrayList2.isEmpty()) {
            this.f6238c = arrayList2;
            i();
        }
        this.f6236a.a(arrayList, style, textSize, textSizeType, bottomPaddingFraction);
        invalidate();
    }

    public void g() {
        this.f6237b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (!changed || this.f6238c.isEmpty()) {
            return;
        }
        i();
    }

    public WebViewSubtitleOutput(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f6238c = Collections.emptyList();
        this.f6239d = com.google.android.exoplayer2.ui.b.f6248g;
        this.f6240e = 0.0533f;
        this.f6241f = 0;
        this.f6242g = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attrs);
        this.f6236a = canvasSubtitleOutput;
        a aVar = new a(this, context, attrs);
        this.f6237b = aVar;
        aVar.setBackgroundColor(0);
        addView(canvasSubtitleOutput);
        addView(aVar);
    }
}
