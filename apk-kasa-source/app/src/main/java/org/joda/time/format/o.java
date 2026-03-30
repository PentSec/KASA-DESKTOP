package org.joda.time.format;

import androidx.core.location.LocationRequestCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import org.joda.time.DurationFieldType;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: PeriodFormatterBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ConcurrentMap<String, Pattern> f85733j = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f85736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f85737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f85738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<Object> f85739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f85740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f85741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c[] f85742i;

    /* JADX INFO: compiled from: PeriodFormatterBuilder.java */
    static class a implements q, p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q[] f85743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p[] f85744b;

        a(List<Object> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            f(list, arrayList, arrayList2);
            if (arrayList.size() <= 0) {
                this.f85743a = null;
            } else {
                this.f85743a = (q[]) arrayList.toArray(new q[arrayList.size()]);
            }
            if (arrayList2.size() <= 0) {
                this.f85744b = null;
            } else {
                this.f85744b = (p[]) arrayList2.toArray(new p[arrayList2.size()]);
            }
        }

        private void e(List<Object> list, Object[] objArr) {
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }

        private void f(List<Object> list, List<Object> list2, List<Object> list3) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11 += 2) {
                Object obj = list.get(i11);
                if (obj instanceof q) {
                    if (obj instanceof a) {
                        e(list2, ((a) obj).f85743a);
                    } else {
                        list2.add(obj);
                    }
                }
                Object obj2 = list.get(i11 + 1);
                if (obj2 instanceof p) {
                    if (obj2 instanceof a) {
                        e(list3, ((a) obj2).f85744b);
                    } else {
                        list3.add(obj2);
                    }
                }
            }
        }

        @Override // org.joda.time.format.q
        public int a(org.joda.time.l lVar, int i11, Locale locale) {
            q[] qVarArr = this.f85743a;
            int length = qVarArr.length;
            int iA = 0;
            while (iA < i11) {
                length--;
                if (length < 0) {
                    break;
                }
                iA += qVarArr[length].a(lVar, Integer.MAX_VALUE, locale);
            }
            return iA;
        }

        @Override // org.joda.time.format.q
        public void b(StringBuffer stringBuffer, org.joda.time.l lVar, Locale locale) {
            for (q qVar : this.f85743a) {
                qVar.b(stringBuffer, lVar, locale);
            }
        }

        @Override // org.joda.time.format.p
        public int c(org.joda.time.f fVar, String str, int i11, Locale locale) {
            p[] pVarArr = this.f85744b;
            if (pVarArr == null) {
                throw new UnsupportedOperationException();
            }
            int length = pVarArr.length;
            for (int i12 = 0; i12 < length && i11 >= 0; i12++) {
                i11 = pVarArr[i12].c(fVar, str, i11, locale);
            }
            return i11;
        }

        @Override // org.joda.time.format.q
        public int d(org.joda.time.l lVar, Locale locale) {
            q[] qVarArr = this.f85743a;
            int length = qVarArr.length;
            int iD = 0;
            while (true) {
                length--;
                if (length < 0) {
                    return iD;
                }
                iD += qVarArr[length].d(lVar, locale);
            }
        }
    }

    /* JADX INFO: compiled from: PeriodFormatterBuilder.java */
    static class b extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f85745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f f85746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String[] f85747d;

        b(f fVar, f fVar2) {
            this.f85745b = fVar;
            this.f85746c = fVar2;
            HashSet hashSet = new HashSet();
            for (String str : fVar.e()) {
                for (String str2 : this.f85746c.e()) {
                    hashSet.add(str + str2);
                }
            }
            this.f85747d = (String[]) hashSet.toArray(new String[hashSet.size()]);
        }

        @Override // org.joda.time.format.o.f
        public int a(String str, int i11) {
            int iA;
            int iA2 = this.f85745b.a(str, i11);
            return (iA2 < 0 || ((iA = this.f85746c.a(str, this.f85745b.b(str, iA2))) >= 0 && g(this.f85746c.b(str, iA) - iA2, str, i11))) ? ~i11 : iA2 > 0 ? iA2 : iA;
        }

        @Override // org.joda.time.format.o.f
        public int b(String str, int i11) {
            int iB = this.f85745b.b(str, i11);
            return (iB < 0 || (iB = this.f85746c.b(str, iB)) < 0 || !g(b(str, iB) - iB, str, i11)) ? iB : ~i11;
        }

        @Override // org.joda.time.format.o.f
        public void c(StringBuffer stringBuffer, int i11) {
            this.f85745b.c(stringBuffer, i11);
            this.f85746c.c(stringBuffer, i11);
        }

        @Override // org.joda.time.format.o.f
        public int d(int i11) {
            return this.f85745b.d(i11) + this.f85746c.d(i11);
        }

        @Override // org.joda.time.format.o.f
        public String[] e() {
            return (String[]) this.f85747d.clone();
        }
    }

    /* JADX INFO: compiled from: PeriodFormatterBuilder.java */
    static abstract class d implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile String[] f85756a;

        d() {
        }

        @Override // org.joda.time.format.o.f
        public void f(Set<f> set) {
            if (this.f85756a == null) {
                int length = Integer.MAX_VALUE;
                String str = null;
                for (String str2 : e()) {
                    if (str2.length() < length) {
                        length = str2.length();
                        str = str2;
                    }
                }
                HashSet hashSet = new HashSet();
                for (f fVar : set) {
                    if (fVar != null) {
                        for (String str3 : fVar.e()) {
                            if (str3.length() > length || (str3.equalsIgnoreCase(str) && !str3.equals(str))) {
                                hashSet.add(str3);
                            }
                        }
                    }
                }
                this.f85756a = (String[]) hashSet.toArray(new String[hashSet.size()]);
            }
        }

        protected boolean g(int i11, String str, int i12) {
            if (this.f85756a != null) {
                for (String str2 : this.f85756a) {
                    int length = str2.length();
                    if (i11 < length && str.regionMatches(true, i12, str2, 0, length)) {
                        return true;
                    }
                    if (i11 == length && str.regionMatches(false, i12, str2, 0, length)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: PeriodFormatterBuilder.java */
    static class e implements q, p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final e f85757b = new e("");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85758a;

        e(String str) {
            this.f85758a = str;
        }

        @Override // org.joda.time.format.q
        public int a(org.joda.time.l lVar, int i11, Locale locale) {
            return 0;
        }

        @Override // org.joda.time.format.q
        public void b(StringBuffer stringBuffer, org.joda.time.l lVar, Locale locale) {
            stringBuffer.append(this.f85758a);
        }

        @Override // org.joda.time.format.p
        public int c(org.joda.time.f fVar, String str, int i11, Locale locale) {
            String str2 = this.f85758a;
            return str.regionMatches(true, i11, str2, 0, str2.length()) ? i11 + this.f85758a.length() : ~i11;
        }

        @Override // org.joda.time.format.q
        public int d(org.joda.time.l lVar, Locale locale) {
            return this.f85758a.length();
        }
    }

    /* JADX INFO: compiled from: PeriodFormatterBuilder.java */
    interface f {
        int a(String str, int i11);

        int b(String str, int i11);

        void c(StringBuffer stringBuffer, int i11);

        int d(int i11);

        String[] e();

        void f(Set<f> set);
    }

    /* JADX INFO: compiled from: PeriodFormatterBuilder.java */
    static class g implements q, p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f85759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f85760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f85761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f85762d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f85763e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final q f85764f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private volatile q f85765g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final p f85766h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile p f85767i;

        g(String str, String str2, String[] strArr, q qVar, p pVar, boolean z11, boolean z12) {
            this.f85759a = str;
            this.f85760b = str2;
            if ((str2 == null || str.equals(str2)) && (strArr == null || strArr.length == 0)) {
                this.f85761c = new String[]{str};
            } else {
                TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                treeSet.add(str);
                treeSet.add(str2);
                if (strArr != null) {
                    int length = strArr.length;
                    while (true) {
                        length--;
                        if (length < 0) {
                            break;
                        } else {
                            treeSet.add(strArr[length]);
                        }
                    }
                }
                ArrayList arrayList = new ArrayList(treeSet);
                Collections.reverse(arrayList);
                this.f85761c = (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
            this.f85764f = qVar;
            this.f85766h = pVar;
            this.f85762d = z11;
            this.f85763e = z12;
        }

        @Override // org.joda.time.format.q
        public int a(org.joda.time.l lVar, int i11, Locale locale) {
            int iA = this.f85764f.a(lVar, i11, locale);
            return iA < i11 ? iA + this.f85765g.a(lVar, i11, locale) : iA;
        }

        @Override // org.joda.time.format.q
        public void b(StringBuffer stringBuffer, org.joda.time.l lVar, Locale locale) {
            q qVar = this.f85764f;
            q qVar2 = this.f85765g;
            qVar.b(stringBuffer, lVar, locale);
            if (this.f85762d) {
                if (qVar.a(lVar, 1, locale) > 0) {
                    if (this.f85763e) {
                        int iA = qVar2.a(lVar, 2, locale);
                        if (iA > 0) {
                            stringBuffer.append(iA > 1 ? this.f85759a : this.f85760b);
                        }
                    } else {
                        stringBuffer.append(this.f85759a);
                    }
                }
            } else if (this.f85763e && qVar2.a(lVar, 1, locale) > 0) {
                stringBuffer.append(this.f85759a);
            }
            qVar2.b(stringBuffer, lVar, locale);
        }

        @Override // org.joda.time.format.p
        public int c(org.joda.time.f fVar, String str, int i11, Locale locale) {
            int i12;
            int iC = this.f85766h.c(fVar, str, i11, locale);
            if (iC < 0) {
                return iC;
            }
            if (iC > i11) {
                String[] strArr = this.f85761c;
                int length = strArr.length;
                for (int i13 = 0; i13 < length; i13++) {
                    String str2 = strArr[i13];
                    if (str2 == null || str2.length() == 0 || str.regionMatches(true, iC, str2, 0, str2.length())) {
                        length = str2 != null ? str2.length() : 0;
                        iC += length;
                        int i14 = length;
                        length = 1;
                        i12 = i14;
                    }
                }
                i12 = -1;
            } else {
                i12 = -1;
            }
            int iC2 = this.f85767i.c(fVar, str, iC, locale);
            return iC2 < 0 ? iC2 : (length == 0 || iC2 != iC || i12 <= 0) ? (iC2 <= iC || length != 0 || this.f85762d) ? iC2 : ~iC : ~iC;
        }

        @Override // org.joda.time.format.q
        public int d(org.joda.time.l lVar, Locale locale) {
            int length;
            q qVar = this.f85764f;
            q qVar2 = this.f85765g;
            int iD = qVar.d(lVar, locale) + qVar2.d(lVar, locale);
            if (this.f85762d) {
                if (qVar.a(lVar, 1, locale) <= 0) {
                    return iD;
                }
                if (this.f85763e) {
                    int iA = qVar2.a(lVar, 2, locale);
                    if (iA <= 0) {
                        return iD;
                    }
                    length = (iA > 1 ? this.f85759a : this.f85760b).length();
                } else {
                    length = this.f85759a.length();
                }
            } else {
                if (!this.f85763e || qVar2.a(lVar, 1, locale) <= 0) {
                    return iD;
                }
                length = this.f85759a.length();
            }
            return iD + length;
        }

        g g(q qVar, p pVar) {
            this.f85765g = qVar;
            this.f85767i = pVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: PeriodFormatterBuilder.java */
    static class h extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f85768b;

        h(String str) {
            this.f85768b = str;
        }

        @Override // org.joda.time.format.o.f
        public int a(String str, int i11) {
            String str2 = this.f85768b;
            int length = str2.length();
            int length2 = str.length();
            for (int i12 = i11; i12 < length2; i12++) {
                if (str.regionMatches(true, i12, str2, 0, length) && !g(length, str, i12)) {
                    return i12;
                }
                switch (str.charAt(i12)) {
                    case '+':
                    case ',':
                    case '-':
                    case '.':
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        break;
                }
                return ~i11;
            }
            return ~i11;
        }

        @Override // org.joda.time.format.o.f
        public int b(String str, int i11) {
            String str2 = this.f85768b;
            int length = str2.length();
            return (!str.regionMatches(true, i11, str2, 0, length) || g(length, str, i11)) ? ~i11 : i11 + length;
        }

        @Override // org.joda.time.format.o.f
        public void c(StringBuffer stringBuffer, int i11) {
            stringBuffer.append(this.f85768b);
        }

        @Override // org.joda.time.format.o.f
        public int d(int i11) {
            return this.f85768b.length();
        }

        @Override // org.joda.time.format.o.f
        public String[] e() {
            return new String[]{this.f85768b};
        }
    }

    public o() {
        p();
    }

    private o a(q qVar, p pVar) {
        this.f85739f.add(qVar);
        this.f85739f.add(pVar);
        this.f85740g = (qVar == null) | this.f85740g;
        this.f85741h |= pVar == null;
        return this;
    }

    private void c(int i11) {
        d(i11, this.f85734a);
    }

    private void d(int i11, int i12) {
        c cVar = new c(i12, this.f85735b, this.f85736c, this.f85737d, i11, this.f85742i, this.f85738e, null);
        a(cVar, cVar);
        this.f85742i[i11] = cVar;
        this.f85738e = null;
    }

    private o j(String str, String str2, String[] strArr, boolean z11, boolean z12) {
        g gVar;
        if (str == null || str2 == null) {
            throw new IllegalArgumentException();
        }
        q();
        List<Object> listSubList = this.f85739f;
        if (listSubList.size() == 0) {
            if (z12 && !z11) {
                e eVar = e.f85757b;
                g gVar2 = new g(str, str2, strArr, eVar, eVar, z11, z12);
                a(gVar2, gVar2);
            }
            return this;
        }
        int size = listSubList.size();
        while (true) {
            int i11 = size - 1;
            if (i11 < 0) {
                gVar = null;
                break;
            }
            if (listSubList.get(i11) instanceof g) {
                gVar = (g) listSubList.get(i11);
                listSubList = listSubList.subList(i11 + 1, listSubList.size());
                break;
            }
            size = i11 - 1;
        }
        List<Object> list = listSubList;
        if (gVar != null && list.size() == 0) {
            throw new IllegalStateException("Cannot have two adjacent separators");
        }
        Object[] objArrR = r(list);
        list.clear();
        g gVar3 = new g(str, str2, strArr, (q) objArrR[0], (p) objArrR[1], z11, z12);
        list.add(gVar3);
        list.add(gVar3);
        return this;
    }

    private o m(f fVar) {
        Object obj;
        Object obj2;
        if (this.f85739f.size() > 0) {
            obj = this.f85739f.get(r0.size() - 2);
            obj2 = this.f85739f.get(r1.size() - 1);
        } else {
            obj = null;
            obj2 = null;
        }
        if (obj == null || obj2 == null || obj != obj2 || !(obj instanceof c)) {
            throw new IllegalStateException("No field to apply suffix to");
        }
        q();
        c cVar = new c((c) obj, fVar);
        this.f85739f.set(r4.size() - 2, cVar);
        this.f85739f.set(r4.size() - 1, cVar);
        this.f85742i[cVar.f()] = cVar;
        return this;
    }

    private void q() throws IllegalStateException {
        if (this.f85738e != null) {
            throw new IllegalStateException("Prefix not followed by field");
        }
        this.f85738e = null;
    }

    private static Object[] r(List<Object> list) {
        int size = list.size();
        if (size == 0) {
            e eVar = e.f85757b;
            return new Object[]{eVar, eVar};
        }
        if (size == 1) {
            return new Object[]{list.get(0), list.get(1)};
        }
        a aVar = new a(list);
        return new Object[]{aVar, aVar};
    }

    private static n t(List<Object> list, boolean z11, boolean z12) {
        if (z11 && z12) {
            throw new IllegalStateException("Builder has created neither a printer nor a parser");
        }
        int size = list.size();
        if (size >= 2 && (list.get(0) instanceof g)) {
            g gVar = (g) list.get(0);
            if (gVar.f85767i == null && gVar.f85765g == null) {
                n nVarT = t(list.subList(2, size), z11, z12);
                g gVarG = gVar.g(nVarT.e(), nVarT.d());
                return new n(gVarG, gVarG);
            }
        }
        Object[] objArrR = r(list);
        return z11 ? new n(null, (p) objArrR[1]) : z12 ? new n((q) objArrR[0], null) : new n((q) objArrR[0], (p) objArrR[1]);
    }

    public o b() {
        c(3);
        return this;
    }

    public o e() {
        c(4);
        return this;
    }

    public o f(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Literal must not be null");
        }
        q();
        e eVar = new e(str);
        a(eVar, eVar);
        return this;
    }

    public o g() {
        c(5);
        return this;
    }

    public o h() {
        c(1);
        return this;
    }

    public o i() {
        c(9);
        return this;
    }

    public o k(String str) {
        return j(str, str, null, false, true);
    }

    public o l(String str) {
        if (str != null) {
            return m(new h(str));
        }
        throw new IllegalArgumentException();
    }

    public o n() {
        c(2);
        return this;
    }

    public o o() {
        c(0);
        return this;
    }

    public void p() {
        this.f85734a = 1;
        this.f85735b = 2;
        this.f85736c = 10;
        this.f85737d = false;
        this.f85738e = null;
        List<Object> list = this.f85739f;
        if (list == null) {
            this.f85739f = new ArrayList();
        } else {
            list.clear();
        }
        this.f85740g = false;
        this.f85741h = false;
        this.f85742i = new c[10];
    }

    public n s() {
        n nVarT = t(this.f85739f, this.f85740g, this.f85741h);
        for (c cVar : this.f85742i) {
            if (cVar != null) {
                cVar.e(this.f85742i);
            }
        }
        this.f85742i = (c[]) this.f85742i.clone();
        return nVarT;
    }

    /* JADX INFO: compiled from: PeriodFormatterBuilder.java */
    static class c implements q, p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f85748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f85749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f85750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f85751d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f85752e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c[] f85753f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final f f85754g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final f f85755h;

        c(int i11, int i12, int i13, boolean z11, int i14, c[] cVarArr, f fVar, f fVar2) {
            this.f85748a = i11;
            this.f85749b = i12;
            this.f85750c = i13;
            this.f85751d = z11;
            this.f85752e = i14;
            this.f85753f = cVarArr;
            this.f85754g = fVar;
            this.f85755h = fVar2;
        }

        private int j(String str, int i11, int i12) {
            if (i12 >= 10) {
                return Integer.parseInt(str.substring(i11, i12 + i11));
            }
            boolean z11 = false;
            if (i12 <= 0) {
                return 0;
            }
            int i13 = i11 + 1;
            char cCharAt = str.charAt(i11);
            int i14 = i12 - 1;
            if (cCharAt == '-') {
                i14--;
                if (i14 < 0) {
                    return 0;
                }
                char cCharAt2 = str.charAt(i13);
                i13++;
                cCharAt = cCharAt2;
                z11 = true;
            }
            int i15 = cCharAt - '0';
            while (true) {
                int i16 = i14 - 1;
                if (i14 <= 0) {
                    break;
                }
                int iCharAt = (((i15 << 3) + (i15 << 1)) + str.charAt(i13)) - 48;
                i13++;
                i15 = iCharAt;
                i14 = i16;
            }
            return z11 ? -i15 : i15;
        }

        @Override // org.joda.time.format.q
        public int a(org.joda.time.l lVar, int i11, Locale locale) {
            if (i11 <= 0) {
                return 0;
            }
            return (this.f85749b == 4 || g(lVar) != LocationRequestCompat.PASSIVE_INTERVAL) ? 1 : 0;
        }

        @Override // org.joda.time.format.q
        public void b(StringBuffer stringBuffer, org.joda.time.l lVar, Locale locale) {
            long jG = g(lVar);
            if (jG == LocationRequestCompat.PASSIVE_INTERVAL) {
                return;
            }
            int i11 = (int) jG;
            if (this.f85752e >= 8) {
                i11 = (int) (jG / 1000);
            }
            f fVar = this.f85754g;
            if (fVar != null) {
                fVar.c(stringBuffer, i11);
            }
            int length = stringBuffer.length();
            int i12 = this.f85748a;
            if (i12 <= 1) {
                org.joda.time.format.h.e(stringBuffer, i11);
            } else {
                org.joda.time.format.h.b(stringBuffer, i11, i12);
            }
            if (this.f85752e >= 8) {
                int iAbs = (int) (Math.abs(jG) % 1000);
                if (this.f85752e == 8 || iAbs > 0) {
                    if (jG < 0 && jG > -1000) {
                        stringBuffer.insert(length, '-');
                    }
                    stringBuffer.append('.');
                    org.joda.time.format.h.b(stringBuffer, iAbs, 3);
                }
            }
            f fVar2 = this.f85755h;
            if (fVar2 != null) {
                fVar2.c(stringBuffer, i11);
            }
        }

        @Override // org.joda.time.format.p
        public int c(org.joda.time.f fVar, String str, int i11, Locale locale) {
            int iA;
            f fVar2;
            int i12;
            char cCharAt;
            int iB = i11;
            boolean z11 = this.f85749b == 4;
            if (iB >= str.length()) {
                return z11 ? ~iB : iB;
            }
            f fVar3 = this.f85754g;
            if (fVar3 != null) {
                iB = fVar3.b(str, iB);
                if (iB < 0) {
                    return !z11 ? ~iB : iB;
                }
                z11 = true;
            }
            f fVar4 = this.f85755h;
            int i13 = -1;
            if (fVar4 == null || z11) {
                iA = -1;
            } else {
                iA = fVar4.a(str, iB);
                if (iA < 0) {
                    return !z11 ? ~iA : iA;
                }
                z11 = true;
            }
            if (!z11 && !h(fVar.getPeriodType(), this.f85752e)) {
                return iB;
            }
            int iMin = iA > 0 ? Math.min(this.f85750c, iA - iB) : Math.min(this.f85750c, str.length() - iB);
            int i14 = 0;
            boolean z12 = false;
            boolean z13 = false;
            while (i14 < iMin) {
                int i15 = iB + i14;
                char cCharAt2 = str.charAt(i15);
                if (i14 != 0 || (!(cCharAt2 == '-' || cCharAt2 == '+') || this.f85751d)) {
                    if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                        z12 = true;
                    } else {
                        if ((cCharAt2 != '.' && cCharAt2 != ',') || (((i12 = this.f85752e) != 8 && i12 != 9) || i13 >= 0)) {
                            break;
                        }
                        iMin = Math.min(iMin + 1, str.length() - iB);
                        i13 = i15 + 1;
                    }
                    i14++;
                } else {
                    z13 = cCharAt2 == '-';
                    int i16 = i14 + 1;
                    if (i16 >= iMin || (cCharAt = str.charAt(i15 + 1)) < '0' || cCharAt > '9') {
                        break;
                    }
                    if (z13) {
                        i14 = i16;
                    } else {
                        iB++;
                    }
                    iMin = Math.min(iMin + 1, str.length() - iB);
                }
            }
            if (!z12) {
                return ~iB;
            }
            if (iA >= 0 && iB + i14 != iA) {
                return iB;
            }
            int i17 = this.f85752e;
            if (i17 != 8 && i17 != 9) {
                k(fVar, i17, j(str, iB, i14));
            } else if (i13 < 0) {
                k(fVar, 6, j(str, iB, i14));
                k(fVar, 7, 0);
            } else {
                int iJ = 0;
                int iJ2 = j(str, iB, (i13 - iB) - 1);
                k(fVar, 6, iJ2);
                int i18 = (iB + i14) - i13;
                if (i18 > 0) {
                    if (i18 >= 3) {
                        iJ = j(str, i13, 3);
                    } else {
                        int iJ3 = j(str, i13, i18);
                        iJ = i18 == 1 ? iJ3 * 100 : iJ3 * 10;
                    }
                    if (z13 || iJ2 < 0) {
                        iJ = -iJ;
                    }
                }
                k(fVar, 7, iJ);
            }
            int i19 = iB + i14;
            return (i19 < 0 || (fVar2 = this.f85755h) == null) ? i19 : fVar2.b(str, i19);
        }

        @Override // org.joda.time.format.q
        public int d(org.joda.time.l lVar, Locale locale) {
            long jG = g(lVar);
            if (jG == LocationRequestCompat.PASSIVE_INTERVAL) {
                return 0;
            }
            int iMax = Math.max(org.joda.time.format.h.g(jG), this.f85748a);
            if (this.f85752e >= 8) {
                iMax = Math.max(iMax, jG < 0 ? 5 : 4) + 1;
                if (this.f85752e == 9 && Math.abs(jG) % 1000 == 0) {
                    iMax -= 4;
                }
                jG /= 1000;
            }
            int i11 = (int) jG;
            f fVar = this.f85754g;
            if (fVar != null) {
                iMax += fVar.d(i11);
            }
            f fVar2 = this.f85755h;
            return fVar2 != null ? iMax + fVar2.d(i11) : iMax;
        }

        public void e(c[] cVarArr) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (c cVar : cVarArr) {
                if (cVar != null && !equals(cVar)) {
                    hashSet.add(cVar.f85754g);
                    hashSet2.add(cVar.f85755h);
                }
            }
            f fVar = this.f85754g;
            if (fVar != null) {
                fVar.f(hashSet);
            }
            f fVar2 = this.f85755h;
            if (fVar2 != null) {
                fVar2.f(hashSet2);
            }
        }

        int f() {
            return this.f85752e;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        long g(org.joda.time.l r10) {
            /*
                Method dump skipped, instruction units count: 248
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: org.joda.time.format.o.c.g(org.joda.time.l):long");
        }

        boolean h(PeriodType periodType, int i11) {
            switch (i11) {
                case 0:
                    return periodType.isSupported(DurationFieldType.years());
                case 1:
                    return periodType.isSupported(DurationFieldType.months());
                case 2:
                    return periodType.isSupported(DurationFieldType.weeks());
                case 3:
                    return periodType.isSupported(DurationFieldType.days());
                case 4:
                    return periodType.isSupported(DurationFieldType.hours());
                case 5:
                    return periodType.isSupported(DurationFieldType.minutes());
                case 6:
                    return periodType.isSupported(DurationFieldType.seconds());
                case 7:
                    return periodType.isSupported(DurationFieldType.millis());
                case 8:
                case 9:
                    return periodType.isSupported(DurationFieldType.seconds()) || periodType.isSupported(DurationFieldType.millis());
                default:
                    return false;
            }
        }

        boolean i(org.joda.time.l lVar) {
            int size = lVar.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (lVar.getValue(i11) != 0) {
                    return false;
                }
            }
            return true;
        }

        void k(org.joda.time.f fVar, int i11, int i12) {
            switch (i11) {
                case 0:
                    fVar.setYears(i12);
                    break;
                case 1:
                    fVar.setMonths(i12);
                    break;
                case 2:
                    fVar.setWeeks(i12);
                    break;
                case 3:
                    fVar.setDays(i12);
                    break;
                case 4:
                    fVar.setHours(i12);
                    break;
                case 5:
                    fVar.setMinutes(i12);
                    break;
                case 6:
                    fVar.setSeconds(i12);
                    break;
                case 7:
                    fVar.setMillis(i12);
                    break;
            }
        }

        c(c cVar, f fVar) {
            this.f85748a = cVar.f85748a;
            this.f85749b = cVar.f85749b;
            this.f85750c = cVar.f85750c;
            this.f85751d = cVar.f85751d;
            this.f85752e = cVar.f85752e;
            this.f85753f = cVar.f85753f;
            this.f85754g = cVar.f85754g;
            f fVar2 = cVar.f85755h;
            this.f85755h = fVar2 != null ? new b(fVar2, fVar) : fVar;
        }
    }
}
