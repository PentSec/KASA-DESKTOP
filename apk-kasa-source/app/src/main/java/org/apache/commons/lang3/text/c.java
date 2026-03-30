package org.apache.commons.lang3.text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import org.apache.commons.lang3.e;

/* JADX INFO: compiled from: StrTokenizer.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class c implements ListIterator<String>, Cloneable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final c f84790o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final c f84791p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f84793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f84794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f84795d = b.f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f84796e = b.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f84797f = b.e();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f84798g = b.e();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f84799i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f84800k = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char[] f84792a = null;

    static {
        c cVar = new c();
        f84790o = cVar;
        cVar.A(b.a());
        cVar.E(b.b());
        cVar.D(b.e());
        cVar.F(b.h());
        cVar.B(false);
        cVar.C(false);
        c cVar2 = new c();
        f84791p = cVar2;
        cVar2.A(b.g());
        cVar2.E(b.b());
        cVar2.D(b.e());
        cVar2.F(b.h());
        cVar2.B(false);
        cVar2.C(false);
    }

    private void e(List<String> list, String str) {
        if (e.d(str)) {
            if (r()) {
                return;
            }
            if (o()) {
                str = null;
            }
        }
        list.add(str);
    }

    private void f() {
        if (this.f84793b == null) {
            char[] cArr = this.f84792a;
            if (cArr == null) {
                List<String> listG = G(null, 0, 0);
                this.f84793b = (String[]) listG.toArray(new String[listG.size()]);
            } else {
                List<String> listG2 = G(cArr, 0, cArr.length);
                this.f84793b = (String[]) listG2.toArray(new String[listG2.size()]);
            }
        }
    }

    private boolean s(char[] cArr, int i11, int i12, int i13, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = i11 + i15;
            if (i16 >= i12 || cArr[i16] != cArr[i13 + i15]) {
                return false;
            }
        }
        return true;
    }

    private int w(char[] cArr, int i11, int i12, StrBuilder strBuilder, List<String> list) {
        while (i11 < i12) {
            int iMax = Math.max(j().d(cArr, i11, i11, i12), n().d(cArr, i11, i11, i12));
            if (iMax == 0 || h().d(cArr, i11, i11, i12) > 0 || k().d(cArr, i11, i11, i12) > 0) {
                break;
            }
            i11 += iMax;
        }
        if (i11 >= i12) {
            e(list, "");
            return -1;
        }
        int iD = h().d(cArr, i11, i11, i12);
        if (iD > 0) {
            e(list, "");
            return i11 + iD;
        }
        int iD2 = k().d(cArr, i11, i11, i12);
        return iD2 > 0 ? x(cArr, i11 + iD2, i12, strBuilder, list, i11, iD2) : x(cArr, i11, i12, strBuilder, list, 0, 0);
    }

    private int x(char[] cArr, int i11, int i12, StrBuilder strBuilder, List<String> list, int i13, int i14) {
        strBuilder.clear();
        boolean z11 = i14 > 0;
        int i15 = i11;
        int size = 0;
        while (i15 < i12) {
            if (z11) {
                int i16 = size;
                int i17 = i15;
                if (s(cArr, i15, i12, i13, i14)) {
                    int i18 = i17 + i14;
                    if (s(cArr, i18, i12, i13, i14)) {
                        strBuilder.append(cArr, i17, i14);
                        i15 = i17 + (i14 * 2);
                        size = strBuilder.size();
                    } else {
                        size = i16;
                        i15 = i18;
                        z11 = false;
                    }
                } else {
                    i15 = i17 + 1;
                    strBuilder.append(cArr[i17]);
                    size = strBuilder.size();
                }
            } else {
                int i19 = size;
                int i21 = i15;
                int iD = h().d(cArr, i21, i11, i12);
                if (iD > 0) {
                    e(list, strBuilder.substring(0, i19));
                    return i21 + iD;
                }
                if (i14 <= 0 || !s(cArr, i21, i12, i13, i14)) {
                    int iD2 = j().d(cArr, i21, i11, i12);
                    if (iD2 <= 0) {
                        iD2 = n().d(cArr, i21, i11, i12);
                        if (iD2 > 0) {
                            strBuilder.append(cArr, i21, iD2);
                        } else {
                            i15 = i21 + 1;
                            strBuilder.append(cArr[i21]);
                            size = strBuilder.size();
                        }
                    }
                    i15 = i21 + iD2;
                    size = i19;
                } else {
                    i15 = i21 + i14;
                    size = i19;
                    z11 = true;
                }
            }
        }
        e(list, strBuilder.substring(0, size));
        return -1;
    }

    public c A(b bVar) {
        if (bVar == null) {
            this.f84795d = b.e();
        } else {
            this.f84795d = bVar;
        }
        return this;
    }

    public c B(boolean z11) {
        this.f84799i = z11;
        return this;
    }

    public c C(boolean z11) {
        this.f84800k = z11;
        return this;
    }

    public c D(b bVar) {
        if (bVar != null) {
            this.f84797f = bVar;
        }
        return this;
    }

    public c E(b bVar) {
        if (bVar != null) {
            this.f84796e = bVar;
        }
        return this;
    }

    public c F(b bVar) {
        if (bVar != null) {
            this.f84798g = bVar;
        }
        return this;
    }

    protected List<String> G(char[] cArr, int i11, int i12) {
        if (cArr == null || i12 == 0) {
            return Collections.emptyList();
        }
        StrBuilder strBuilder = new StrBuilder();
        ArrayList arrayList = new ArrayList();
        int iW = i11;
        while (iW >= 0 && iW < i12) {
            iW = w(cArr, iW, i12, strBuilder, arrayList);
            if (iW >= i12) {
                e(arrayList, "");
            }
        }
        return arrayList;
    }

    public Object clone() {
        try {
            return g();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Override // java.util.ListIterator
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void add(String str) {
        throw new UnsupportedOperationException("add() is unsupported");
    }

    Object g() throws CloneNotSupportedException {
        c cVar = (c) super.clone();
        char[] cArr = cVar.f84792a;
        if (cArr != null) {
            cVar.f84792a = (char[]) cArr.clone();
        }
        cVar.y();
        return cVar;
    }

    public b h() {
        return this.f84795d;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        f();
        return this.f84794c < this.f84793b.length;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        f();
        return this.f84794c > 0;
    }

    public b j() {
        return this.f84797f;
    }

    public b k() {
        return this.f84796e;
    }

    public List<String> m() {
        f();
        ArrayList arrayList = new ArrayList(this.f84793b.length);
        arrayList.addAll(Arrays.asList(this.f84793b));
        return arrayList;
    }

    public b n() {
        return this.f84798g;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f84794c;
    }

    public boolean o() {
        return this.f84799i;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f84794c - 1;
    }

    public boolean r() {
        return this.f84800k;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() is unsupported");
    }

    public String toString() {
        if (this.f84793b == null) {
            return "StrTokenizer[not tokenized yet]";
        }
        return "StrTokenizer" + m();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String[] strArr = this.f84793b;
        int i11 = this.f84794c;
        this.f84794c = i11 + 1;
        return strArr[i11];
    }

    @Override // java.util.ListIterator
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public String previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        String[] strArr = this.f84793b;
        int i11 = this.f84794c - 1;
        this.f84794c = i11;
        return strArr[i11];
    }

    public c y() {
        this.f84794c = 0;
        this.f84793b = null;
        return this;
    }

    @Override // java.util.ListIterator
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void set(String str) {
        throw new UnsupportedOperationException("set() is unsupported");
    }
}
