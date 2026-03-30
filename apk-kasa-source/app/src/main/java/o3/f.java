package o3;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: compiled from: TtmlRenderUtil.java */
/* JADX INFO: loaded from: classes.dex */
final class f {
    public static void a(Spannable builder, int start, int end, g style, @Nullable d parent, Map<String, g> globalStyles, int verticalType) {
        d dVarE;
        g gVarF;
        int i11;
        if (style.l() != -1) {
            builder.setSpan(new StyleSpan(style.l()), start, end, 33);
        }
        if (style.s()) {
            builder.setSpan(new StrikethroughSpan(), start, end, 33);
        }
        if (style.t()) {
            builder.setSpan(new UnderlineSpan(), start, end, 33);
        }
        if (style.q()) {
            l3.d.a(builder, new ForegroundColorSpan(style.c()), start, end, 33);
        }
        if (style.p()) {
            l3.d.a(builder, new BackgroundColorSpan(style.b()), start, end, 33);
        }
        if (style.d() != null) {
            l3.d.a(builder, new TypefaceSpan(style.d()), start, end, 33);
        }
        if (style.o() != null) {
            b bVar = (b) com.google.android.exoplayer2.util.a.e(style.o());
            int i12 = bVar.f83855a;
            if (i12 == -1) {
                i12 = (verticalType == 2 || verticalType == 1) ? 3 : 1;
                i11 = 1;
            } else {
                i11 = bVar.f83856b;
            }
            int i13 = bVar.f83857c;
            if (i13 == -2) {
                i13 = 1;
            }
            l3.d.a(builder, new l3.e(i12, i11, i13), start, end, 33);
        }
        int iJ = style.j();
        if (iJ == 2) {
            d dVarD = d(parent, globalStyles);
            if (dVarD != null && (dVarE = e(dVarD, globalStyles)) != null) {
                if (dVarE.g() != 1 || dVarE.f(0).f83876b == null) {
                    s.f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) s0.j(dVarE.f(0).f83876b);
                    g gVarF2 = f(dVarE.f83880f, dVarE.l(), globalStyles);
                    int i14 = gVarF2 != null ? gVarF2.i() : -1;
                    if (i14 == -1 && (gVarF = f(dVarD.f83880f, dVarD.l(), globalStyles)) != null) {
                        i14 = gVarF.i();
                    }
                    builder.setSpan(new l3.c(str, i14), start, end, 33);
                }
            }
        } else if (iJ == 3 || iJ == 4) {
            builder.setSpan(new a(), start, end, 33);
        }
        if (style.n()) {
            l3.d.a(builder, new l3.a(), start, end, 33);
        }
        int iF = style.f();
        if (iF == 1) {
            l3.d.a(builder, new AbsoluteSizeSpan((int) style.e(), true), start, end, 33);
        } else if (iF == 2) {
            l3.d.a(builder, new RelativeSizeSpan(style.e()), start, end, 33);
        } else {
            if (iF != 3) {
                return;
            }
            l3.d.a(builder, new RelativeSizeSpan(style.e() / 100.0f), start, end, 33);
        }
    }

    static String b(String in2) {
        return in2.replaceAll(SSLClient.NEW_LINE, "\n").replaceAll(" *\n *", "\n").replaceAll("\n", SSLClient.WHITE_SPACE).replaceAll("[ \t\\x0B\f\r]+", SSLClient.WHITE_SPACE);
    }

    static void c(SpannableStringBuilder builder) {
        int length = builder.length() - 1;
        while (length >= 0 && builder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || builder.charAt(length) == '\n') {
            return;
        }
        builder.append('\n');
    }

    @Nullable
    private static d d(@Nullable d node, Map<String, g> globalStyles) {
        while (node != null) {
            g gVarF = f(node.f83880f, node.l(), globalStyles);
            if (gVarF != null && gVarF.j() == 1) {
                return node;
            }
            node = node.f83884j;
        }
        return null;
    }

    @Nullable
    private static d e(d rubyContainerNode, Map<String, g> globalStyles) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(rubyContainerNode);
        while (!arrayDeque.isEmpty()) {
            d dVar = (d) arrayDeque.pop();
            g gVarF = f(dVar.f83880f, dVar.l(), globalStyles);
            if (gVarF != null && gVarF.j() == 3) {
                return dVar;
            }
            for (int iG = dVar.g() - 1; iG >= 0; iG--) {
                arrayDeque.push(dVar.f(iG));
            }
        }
        return null;
    }

    @Nullable
    public static g f(@Nullable g style, @Nullable String[] styleIds, Map<String, g> globalStyles) {
        int i11 = 0;
        if (style == null) {
            if (styleIds == null) {
                return null;
            }
            if (styleIds.length == 1) {
                return globalStyles.get(styleIds[0]);
            }
            if (styleIds.length > 1) {
                g gVar = new g();
                int length = styleIds.length;
                while (i11 < length) {
                    gVar.a(globalStyles.get(styleIds[i11]));
                    i11++;
                }
                return gVar;
            }
        } else {
            if (styleIds != null && styleIds.length == 1) {
                return style.a(globalStyles.get(styleIds[0]));
            }
            if (styleIds != null && styleIds.length > 1) {
                int length2 = styleIds.length;
                while (i11 < length2) {
                    style.a(globalStyles.get(styleIds[i11]));
                    i11++;
                }
            }
        }
        return style;
    }
}
