package com.caverock.androidsvg;

import android.util.Log;
import com.caverock.androidsvg.SVG;
import com.caverock.androidsvg.SVGParser;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.simpleframework.xml.strategy.Name;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class CSSParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaType f3210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3211b = false;

    private enum AttribOp {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    private enum Combinator {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    public enum MediaType {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        tty,
        tv
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3215a;

        static {
            int[] iArr = new int[AttribOp.values().length];
            f3215a = iArr;
            try {
                iArr[AttribOp.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3215a[AttribOp.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3215a[AttribOp.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public AttribOp f3217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f3218c;

        public b(String str, AttribOp attribOp, String str2) {
            this.f3216a = str;
            this.f3217b = attribOp;
            this.f3218c = str2;
        }
    }

    private static class c extends SVGParser.b {
        public c(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        private int B() {
            int i11;
            if (g()) {
                return this.f3452b;
            }
            int i12 = this.f3452b;
            int iCharAt = this.f3451a.charAt(i12);
            if (iCharAt == 45) {
                iCharAt = a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i11 = i12;
            } else {
                int iA = a();
                while (true) {
                    if ((iA < 65 || iA > 90) && ((iA < 97 || iA > 122) && !((iA >= 48 && iA <= 57) || iA == 45 || iA == 95))) {
                        break;
                    }
                    iA = a();
                }
                i11 = this.f3452b;
            }
            this.f3452b = i12;
            return i11;
        }

        private String x() {
            if (g()) {
                return null;
            }
            String strP = p();
            return strP != null ? strP : y();
        }

        /* JADX WARN: Code restructure failed: missing block: B:85:0x0154, code lost:
        
            if (r4 == null) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0156, code lost:
        
            r11.a(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x0159, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x015a, code lost:
        
            r10.f3452b = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x015c, code lost:
        
            return false;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0146  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean A(com.caverock.androidsvg.CSSParser.f r11) throws org.xml.sax.SAXException {
            /*
                Method dump skipped, instruction units count: 349
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.CSSParser.c.A(com.caverock.androidsvg.CSSParser$f):boolean");
        }

        public String y() {
            int iB = B();
            int i11 = this.f3452b;
            if (iB == i11) {
                return null;
            }
            String strSubstring = this.f3451a.substring(i11, iB);
            this.f3452b = iB;
            return strSubstring;
        }

        public String z() {
            if (g()) {
                return null;
            }
            int i11 = this.f3452b;
            int iCharAt = this.f3451a.charAt(i11);
            int i12 = i11;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !i(iCharAt)) {
                if (!j(iCharAt)) {
                    i12 = this.f3452b + 1;
                }
                iCharAt = a();
            }
            if (this.f3452b > i11) {
                return this.f3451a.substring(i11, i12);
            }
            this.f3452b = i11;
            return null;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f3219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SVG.Style f3220b;

        public d(f fVar, SVG.Style style) {
            this.f3219a = fVar;
            this.f3220b = style;
        }

        public String toString() {
            return this.f3219a + " {}";
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<d> f3221a = null;

        public void a(d dVar) {
            if (this.f3221a == null) {
                this.f3221a = new ArrayList();
            }
            for (int i11 = 0; i11 < this.f3221a.size(); i11++) {
                if (this.f3221a.get(i11).f3219a.f3223b > dVar.f3219a.f3223b) {
                    this.f3221a.add(i11, dVar);
                    return;
                }
            }
            this.f3221a.add(dVar);
        }

        public void b(e eVar) {
            if (eVar.f3221a == null) {
                return;
            }
            if (this.f3221a == null) {
                this.f3221a = new ArrayList(eVar.f3221a.size());
            }
            Iterator<d> it = eVar.f3221a.iterator();
            while (it.hasNext()) {
                this.f3221a.add(it.next());
            }
        }

        public List<d> c() {
            return this.f3221a;
        }

        public boolean d() {
            List<d> list = this.f3221a;
            return list == null || list.isEmpty();
        }

        public String toString() {
            if (this.f3221a == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<d> it = this.f3221a.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().toString());
                sb2.append('\n');
            }
            return sb2.toString();
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<g> f3222a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3223b = 0;

        public void a(g gVar) {
            if (this.f3222a == null) {
                this.f3222a = new ArrayList();
            }
            this.f3222a.add(gVar);
        }

        public void b() {
            this.f3223b += 100;
        }

        public void c() {
            this.f3223b++;
        }

        public void d() {
            this.f3223b += 10000;
        }

        public g e(int i11) {
            return this.f3222a.get(i11);
        }

        public boolean f() {
            List<g> list = this.f3222a;
            if (list == null) {
                return true;
            }
            return list.isEmpty();
        }

        public int g() {
            List<g> list = this.f3222a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<g> it = this.f3222a.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(' ');
            }
            sb2.append('(');
            sb2.append(this.f3223b);
            sb2.append(')');
            return sb2.toString();
        }
    }

    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Combinator f3224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<b> f3226c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<String> f3227d = null;

        public g(Combinator combinator, String str) {
            this.f3224a = null;
            this.f3225b = null;
            this.f3224a = combinator == null ? Combinator.DESCENDANT : combinator;
            this.f3225b = str;
        }

        public void a(String str, AttribOp attribOp, String str2) {
            if (this.f3226c == null) {
                this.f3226c = new ArrayList();
            }
            this.f3226c.add(new b(str, attribOp, str2));
        }

        public void b(String str) {
            if (this.f3227d == null) {
                this.f3227d = new ArrayList();
            }
            this.f3227d.add(str);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Combinator combinator = this.f3224a;
            if (combinator == Combinator.CHILD) {
                sb2.append("> ");
            } else if (combinator == Combinator.FOLLOWS) {
                sb2.append("+ ");
            }
            String str = this.f3225b;
            if (str == null) {
                str = "*";
            }
            sb2.append(str);
            List<b> list = this.f3226c;
            if (list != null) {
                for (b bVar : list) {
                    sb2.append('[');
                    sb2.append(bVar.f3216a);
                    int i11 = a.f3215a[bVar.f3217b.ordinal()];
                    if (i11 == 1) {
                        sb2.append('=');
                        sb2.append(bVar.f3218c);
                    } else if (i11 == 2) {
                        sb2.append("~=");
                        sb2.append(bVar.f3218c);
                    } else if (i11 == 3) {
                        sb2.append("|=");
                        sb2.append(bVar.f3218c);
                    }
                    sb2.append(']');
                }
            }
            List<String> list2 = this.f3227d;
            if (list2 != null) {
                for (String str2 : list2) {
                    sb2.append(':');
                    sb2.append(str2);
                }
            }
            return sb2.toString();
        }
    }

    public CSSParser(MediaType mediaType) {
        this.f3210a = mediaType;
    }

    private static int a(List<SVG.h0> list, int i11, SVG.j0 j0Var) {
        if (i11 < 0) {
            return -1;
        }
        SVG.h0 h0Var = list.get(i11);
        SVG.h0 h0Var2 = j0Var.f3350b;
        if (h0Var != h0Var2) {
            return -1;
        }
        Iterator<SVG.l0> it = h0Var2.a().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            if (it.next() == j0Var) {
                return i12;
            }
            i12++;
        }
        return -1;
    }

    public static boolean b(String str, MediaType mediaType) throws SAXException {
        c cVar = new c(str);
        cVar.w();
        List<MediaType> listH = h(cVar);
        if (cVar.g()) {
            return c(listH, mediaType);
        }
        throw new SAXException("Invalid @media type list");
    }

    private static boolean c(List<MediaType> list, MediaType mediaType) {
        for (MediaType mediaType2 : list) {
            if (mediaType2 == MediaType.all || mediaType2 == mediaType) {
                return true;
            }
        }
        return false;
    }

    private void e(e eVar, c cVar) throws SAXException {
        String strY = cVar.y();
        cVar.w();
        if (strY == null) {
            throw new SAXException("Invalid '@' rule in <style> element");
        }
        if (this.f3211b || !strY.equals("media")) {
            q("Ignoring @%s rule", strY);
            p(cVar);
        } else {
            List<MediaType> listH = h(cVar);
            if (!cVar.e('{')) {
                throw new SAXException("Invalid @media rule: missing rule set");
            }
            cVar.w();
            if (c(listH, this.f3210a)) {
                this.f3211b = true;
                eVar.b(j(cVar));
                this.f3211b = false;
            } else {
                j(cVar);
            }
            if (!cVar.e('}')) {
                throw new SAXException("Invalid @media rule: expected '}' at end of rule set");
            }
        }
        cVar.w();
    }

    protected static List<String> f(String str) throws SAXException {
        c cVar = new c(str);
        ArrayList arrayList = null;
        while (!cVar.g()) {
            String strY = cVar.y();
            if (strY == null) {
                throw new SAXException("Invalid value for \"class\" attribute: " + str);
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strY);
            cVar.w();
        }
        return arrayList;
    }

    private SVG.Style g(c cVar) throws SAXException {
        SVG.Style style = new SVG.Style();
        do {
            String strY = cVar.y();
            cVar.w();
            if (!cVar.e(':')) {
                break;
            }
            cVar.w();
            String strZ = cVar.z();
            if (strZ == null) {
                break;
            }
            cVar.w();
            if (cVar.e('!')) {
                cVar.w();
                if (!cVar.f("important")) {
                    throw new SAXException("Malformed rule set in <style> element: found unexpected '!'");
                }
                cVar.w();
            }
            cVar.e(';');
            SVGParser.F0(style, strY, strZ);
            cVar.w();
            if (cVar.e('}')) {
                return style;
            }
        } while (!cVar.g());
        throw new SAXException("Malformed rule set in <style> element");
    }

    private static List<MediaType> h(c cVar) throws SAXException {
        ArrayList arrayList = new ArrayList();
        while (!cVar.g()) {
            try {
                arrayList.add(MediaType.valueOf(cVar.r(StringUtil.COMMA)));
                if (!cVar.v()) {
                    break;
                }
            } catch (IllegalArgumentException unused) {
                throw new SAXException("Invalid @media type list");
            }
        }
        return arrayList;
    }

    private boolean i(e eVar, c cVar) throws SAXException {
        List<f> listK = k(cVar);
        if (listK == null || listK.isEmpty()) {
            return false;
        }
        if (!cVar.e('{')) {
            throw new SAXException("Malformed rule block in <style> element: missing '{'");
        }
        cVar.w();
        SVG.Style styleG = g(cVar);
        cVar.w();
        Iterator<f> it = listK.iterator();
        while (it.hasNext()) {
            eVar.a(new d(it.next(), styleG));
        }
        return true;
    }

    private e j(c cVar) throws SAXException {
        e eVar = new e();
        while (!cVar.g()) {
            if (!cVar.f("<!--") && !cVar.f("-->")) {
                if (!cVar.e('@')) {
                    if (!i(eVar, cVar)) {
                        break;
                    }
                } else {
                    e(eVar, cVar);
                }
            }
        }
        return eVar;
    }

    private List<f> k(c cVar) throws SAXException {
        if (cVar.g()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        f fVar = new f();
        while (!cVar.g() && cVar.A(fVar)) {
            if (cVar.v()) {
                arrayList.add(fVar);
                fVar = new f();
            }
        }
        if (!fVar.f()) {
            arrayList.add(fVar);
        }
        return arrayList;
    }

    private static boolean l(f fVar, int i11, List<SVG.h0> list, int i12, SVG.j0 j0Var) {
        g gVarE = fVar.e(i11);
        if (!o(gVarE, list, i12, j0Var)) {
            return false;
        }
        Combinator combinator = gVarE.f3224a;
        if (combinator == Combinator.DESCENDANT) {
            if (i11 == 0) {
                return true;
            }
            while (i12 >= 0) {
                if (n(fVar, i11 - 1, list, i12)) {
                    return true;
                }
                i12--;
            }
            return false;
        }
        if (combinator == Combinator.CHILD) {
            return n(fVar, i11 - 1, list, i12);
        }
        int iA = a(list, i12, j0Var);
        if (iA <= 0) {
            return false;
        }
        return l(fVar, i11 - 1, list, i12, (SVG.j0) j0Var.f3350b.a().get(iA - 1));
    }

    protected static boolean m(f fVar, SVG.j0 j0Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = j0Var.f3350b; obj != null; obj = ((SVG.l0) obj).f3350b) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return fVar.g() == 1 ? o(fVar.e(0), arrayList, size, j0Var) : l(fVar, fVar.g() - 1, arrayList, size, j0Var);
    }

    private static boolean n(f fVar, int i11, List<SVG.h0> list, int i12) {
        g gVarE = fVar.e(i11);
        SVG.j0 j0Var = (SVG.j0) list.get(i12);
        if (!o(gVarE, list, i12, j0Var)) {
            return false;
        }
        Combinator combinator = gVarE.f3224a;
        if (combinator == Combinator.DESCENDANT) {
            if (i11 == 0) {
                return true;
            }
            while (i12 > 0) {
                i12--;
                if (n(fVar, i11 - 1, list, i12)) {
                    return true;
                }
            }
            return false;
        }
        if (combinator == Combinator.CHILD) {
            return n(fVar, i11 - 1, list, i12 - 1);
        }
        int iA = a(list, i12, j0Var);
        if (iA <= 0) {
            return false;
        }
        return l(fVar, i11 - 1, list, i12, (SVG.j0) j0Var.f3350b.a().get(iA - 1));
    }

    private static boolean o(g gVar, List<SVG.h0> list, int i11, SVG.j0 j0Var) {
        List<String> list2;
        String str = gVar.f3225b;
        if (str != null) {
            if (str.equalsIgnoreCase("G")) {
                if (!(j0Var instanceof SVG.l)) {
                    return false;
                }
            } else if (!gVar.f3225b.equals(j0Var.getClass().getSimpleName().toLowerCase(Locale.US))) {
                return false;
            }
        }
        List<b> list3 = gVar.f3226c;
        if (list3 != null) {
            for (b bVar : list3) {
                String str2 = bVar.f3216a;
                if (str2 == "id") {
                    if (!bVar.f3218c.equals(j0Var.f3338c)) {
                        return false;
                    }
                } else if (str2 != Name.LABEL || (list2 = j0Var.f3342g) == null || !list2.contains(bVar.f3218c)) {
                    return false;
                }
            }
        }
        List<String> list4 = gVar.f3227d;
        if (list4 == null) {
            return true;
        }
        Iterator<String> it = list4.iterator();
        while (it.hasNext()) {
            if (!it.next().equals("first-child") || a(list, i11, j0Var) != 0) {
                return false;
            }
        }
        return true;
    }

    private void p(c cVar) {
        int i11 = 0;
        while (!cVar.g()) {
            int iIntValue = cVar.k().intValue();
            if (iIntValue == 59 && i11 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i11++;
            } else if (iIntValue == 125 && i11 > 0 && i11 - 1 == 0) {
                return;
            }
        }
    }

    private static void q(String str, Object... objArr) {
        Log.w("AndroidSVG CSSParser", String.format(str, objArr));
    }

    public e d(String str) throws SAXException {
        c cVar = new c(str);
        cVar.w();
        return j(cVar);
    }
}
