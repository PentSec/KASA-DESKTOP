package com.google.android.exoplayer2.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ui.u;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SpannedToHtmlConverter.java */
/* JADX INFO: loaded from: classes.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f6343a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f6344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, String> f6345b;

        private b(String html, Map<String, String> cssRuleSets) {
            this.f6344a = html;
            this.f6345b = cssRuleSets;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Comparator<c> f6346e = new Comparator() { // from class: com.google.android.exoplayer2.ui.v
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return u.c.e((u.c) obj, (u.c) obj2);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Comparator<c> f6347f = new Comparator() { // from class: com.google.android.exoplayer2.ui.w
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return u.c.f((u.c) obj, (u.c) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f6350c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f6351d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int e(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f6349b, cVar.f6349b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar.f6350c.compareTo(cVar2.f6350c);
            return iCompareTo != 0 ? iCompareTo : cVar.f6351d.compareTo(cVar2.f6351d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int f(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f6348a, cVar.f6348a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar2.f6350c.compareTo(cVar.f6350c);
            return iCompareTo != 0 ? iCompareTo : cVar2.f6351d.compareTo(cVar.f6351d);
        }

        private c(int start, int end, String openingTag, String closingTag) {
            this.f6348a = start;
            this.f6349b = end;
            this.f6350c = openingTag;
            this.f6351d = closingTag;
        }
    }

    /* JADX INFO: compiled from: SpannedToHtmlConverter.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<c> f6352a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<c> f6353b = new ArrayList();
    }

    public static b a(@Nullable CharSequence text, float displayDensity) {
        if (text == null) {
            return new b("", ImmutableMap.of());
        }
        if (!(text instanceof Spanned)) {
            return new b(b(text), ImmutableMap.of());
        }
        Spanned spanned = (Spanned) text;
        HashSet hashSet = new HashSet();
        int i11 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            StringBuilder sb2 = new StringBuilder(14);
            sb2.append("bg_");
            sb2.append(iIntValue);
            map.put(f.a(sb2.toString()), com.google.android.exoplayer2.util.s0.B("background-color:%s;", f.b(iIntValue)));
        }
        SparseArray<d> sparseArrayC = c(spanned, displayDensity);
        StringBuilder sb3 = new StringBuilder(spanned.length());
        int i12 = 0;
        while (i11 < sparseArrayC.size()) {
            int iKeyAt = sparseArrayC.keyAt(i11);
            sb3.append(b(spanned.subSequence(i12, iKeyAt)));
            d dVar = sparseArrayC.get(iKeyAt);
            Collections.sort(dVar.f6353b, c.f6347f);
            Iterator it2 = dVar.f6353b.iterator();
            while (it2.hasNext()) {
                sb3.append(((c) it2.next()).f6351d);
            }
            Collections.sort(dVar.f6352a, c.f6346e);
            Iterator it3 = dVar.f6352a.iterator();
            while (it3.hasNext()) {
                sb3.append(((c) it3.next()).f6350c);
            }
            i11++;
            i12 = iKeyAt;
        }
        sb3.append(b(spanned.subSequence(i12, spanned.length())));
        return new b(sb3.toString(), map);
    }

    private static String b(CharSequence text) {
        return f6343a.matcher(Html.escapeHtml(text)).replaceAll("<br>");
    }

    private static SparseArray<d> c(Spanned spanned, float displayDensity) {
        SparseArray<d> sparseArray = new SparseArray<>();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strE = e(obj, displayDensity);
            String strD = d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strE != null) {
                com.google.android.exoplayer2.util.a.e(strD);
                c cVar = new c(spanStart, spanEnd, strE, strD);
                f(sparseArray, spanStart).f6352a.add(cVar);
                f(sparseArray, spanEnd).f6353b.add(cVar);
            }
        }
        return sparseArray;
    }

    @Nullable
    private static String d(Object span) {
        if ((span instanceof StrikethroughSpan) || (span instanceof ForegroundColorSpan) || (span instanceof BackgroundColorSpan) || (span instanceof l3.a) || (span instanceof AbsoluteSizeSpan) || (span instanceof RelativeSizeSpan) || (span instanceof l3.e)) {
            return "</span>";
        }
        if (span instanceof TypefaceSpan) {
            if (((TypefaceSpan) span).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (span instanceof StyleSpan) {
            int style = ((StyleSpan) span).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (span instanceof l3.c) {
                String strB = b(((l3.c) span).f81704a);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strB).length() + 16);
                sb2.append("<rt>");
                sb2.append(strB);
                sb2.append("</rt></ruby>");
                return sb2.toString();
            }
            if (span instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    @Nullable
    private static String e(Object span, float displayDensity) {
        if (span instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (span instanceof ForegroundColorSpan) {
            return com.google.android.exoplayer2.util.s0.B("<span style='color:%s;'>", f.b(((ForegroundColorSpan) span).getForegroundColor()));
        }
        if (span instanceof BackgroundColorSpan) {
            return com.google.android.exoplayer2.util.s0.B("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) span).getBackgroundColor()));
        }
        if (span instanceof l3.a) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (span instanceof AbsoluteSizeSpan) {
            return com.google.android.exoplayer2.util.s0.B("<span style='font-size:%.2fpx;'>", Float.valueOf(((AbsoluteSizeSpan) span).getDip() ? r4.getSize() : r4.getSize() / displayDensity));
        }
        if (span instanceof RelativeSizeSpan) {
            return com.google.android.exoplayer2.util.s0.B("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) span).getSizeChange() * 100.0f));
        }
        if (span instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) span).getFamily();
            if (family != null) {
                return com.google.android.exoplayer2.util.s0.B("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (span instanceof StyleSpan) {
            int style = ((StyleSpan) span).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(span instanceof l3.c)) {
            if (span instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(span instanceof l3.e)) {
                return null;
            }
            l3.e eVar = (l3.e) span;
            return com.google.android.exoplayer2.util.s0.B("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", h(eVar.f81706a, eVar.f81707b), g(eVar.f81708c));
        }
        int i11 = ((l3.c) span).f81705b;
        if (i11 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i11 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i11 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    private static d f(SparseArray<d> transitions, int key) {
        d dVar = transitions.get(key);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        transitions.put(key, dVar2);
        return dVar2;
    }

    private static String g(int position) {
        return position != 2 ? "over right" : "under left";
    }

    private static String h(int shape, int fill) {
        StringBuilder sb2 = new StringBuilder();
        if (fill == 1) {
            sb2.append("filled ");
        } else if (fill == 2) {
            sb2.append("open ");
        }
        if (shape == 0) {
            sb2.append("none");
        } else if (shape == 1) {
            sb2.append("circle");
        } else if (shape == 2) {
            sb2.append("dot");
        } else if (shape != 3) {
            sb2.append("unset");
        } else {
            sb2.append("sesame");
        }
        return sb2.toString();
    }
}
