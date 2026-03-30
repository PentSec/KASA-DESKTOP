package com.tplink.libbaseui.base.widget.calendar;

/* JADX INFO: compiled from: OneDayInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f64880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f64881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f64882c;

    public a(int i11, int i12, int i13) {
        this.f64880a = i11;
        this.f64881b = i12;
        this.f64882c = i13;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a(this.f64880a, this.f64881b, this.f64882c);
    }

    public int b(a aVar) {
        if (this.f64880a < aVar.e()) {
            return -1;
        }
        if (this.f64880a > aVar.e()) {
            return 1;
        }
        if (this.f64881b < aVar.d()) {
            return -1;
        }
        if (this.f64881b > aVar.d()) {
            return 1;
        }
        if (this.f64882c < aVar.c()) {
            return -1;
        }
        return this.f64882c > aVar.c() ? 1 : 0;
    }

    public int c() {
        return this.f64882c;
    }

    public int d() {
        return this.f64881b;
    }

    public int e() {
        return this.f64880a;
    }

    public void f() {
        int i11 = this.f64881b;
        if (i11 == 1) {
            this.f64880a--;
            this.f64881b = 12;
        } else {
            this.f64881b = i11 - 1;
        }
        this.f64882c = 1;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f64880a);
        stringBuffer.append("-");
        if (this.f64881b < 10) {
            stringBuffer.append("0");
        }
        stringBuffer.append(this.f64881b);
        stringBuffer.append("-");
        if (this.f64882c < 10) {
            stringBuffer.append("0");
        }
        stringBuffer.append(this.f64882c);
        return stringBuffer.toString();
    }
}
