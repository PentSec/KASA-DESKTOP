package w6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: FunctionExpressionParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0011"}, d2 = {"Lw6/b;", "", "", "expressionStr", "", "endIndex", "d", "parameters", "", "e", "Lw6/a;", "c", "", "b", "a", "<init>", "()V", "jmustache"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Regex f92020b = new Regex(",(?![^()]*\\))");

    private final String d(String expressionStr, int endIndex) {
        String strSubstring = expressionStr.substring(0, endIndex);
        j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    private final List<String> e(String parameters) {
        List<String> listSplit = f92020b.split(parameters, 0);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listSplit.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringsKt.F0(it.next()).toString());
        }
        return arrayList;
    }

    public final boolean a(String expressionStr) {
        int iU;
        j.h(expressionStr, "expressionStr");
        return b(expressionStr) && (iU = StringsKt__StringsKt.U(expressionStr, ')', 0, false, 6, null)) != expressionStr.length() - 1 && '.' == expressionStr.charAt(iU + 1);
    }

    public final boolean b(String expressionStr) {
        j.h(expressionStr, "expressionStr");
        return (StringsKt__StringsKt.P(expressionStr, '(', 0, false, 6, null) == -1 || StringsKt__StringsKt.U(expressionStr, ')', 0, false, 6, null) == -1) ? false : true;
    }

    public final FunctionExpression c(String expressionStr) {
        j.h(expressionStr, "expressionStr");
        if (!b(expressionStr)) {
            return null;
        }
        int iP = StringsKt__StringsKt.P(expressionStr, '(', 0, false, 6, null);
        int iU = StringsKt__StringsKt.U(expressionStr, ')', 0, false, 6, null);
        String strD = d(expressionStr, iP);
        String strSubstring = expressionStr.substring(iP + 1, iU);
        j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        ArrayList arrayList = new ArrayList();
        for (String str : e(strSubstring)) {
            if (b(str)) {
                FunctionExpression functionExpressionC = c(str);
                if (functionExpressionC != null) {
                    arrayList.add(functionExpressionC);
                }
            } else {
                arrayList.add(str);
            }
        }
        return new FunctionExpression(strD, arrayList);
    }
}
