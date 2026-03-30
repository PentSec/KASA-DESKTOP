package c80;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Pmt.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1796i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1797j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1798k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1800m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f1801n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1802o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    List<h> f1803p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1804q;

    public void A(int sectionLength) {
        this.f1792e = sectionLength & 4095;
    }

    public void B(int sectionNumber) {
        this.f1797j = sectionNumber & 255;
    }

    public void C(int sectionSyntaxIndicator) {
        this.f1789b = sectionSyntaxIndicator & 1;
    }

    public void D(int tableId) {
        this.f1788a = tableId & 255;
    }

    public void E(int versionNumber) {
        this.f1795h = versionNumber & 31;
    }

    public void F(int zero) {
        this.f1790c = zero & 1;
    }

    public int a() {
        return this.f1796i & 1;
    }

    public int b() {
        return this.f1798k & 255;
    }

    public int c() {
        return this.f1800m & 8191;
    }

    public int d() {
        return this.f1802o & 4095;
    }

    public int e() {
        return this.f1793f & 65535;
    }

    public int f() {
        return this.f1791d & 3;
    }

    public int g() {
        return this.f1794g & 3;
    }

    public int h() {
        return this.f1799l & 7;
    }

    public int i() {
        return this.f1801n & 15;
    }

    public int j() {
        return this.f1792e & 4095;
    }

    public int k() {
        return this.f1797j & 255;
    }

    public int l() {
        return this.f1789b & 1;
    }

    public int m() {
        return this.f1788a & 255;
    }

    public int n() {
        return this.f1795h & 31;
    }

    public int o() {
        return this.f1790c & 1;
    }

    public void p(int crc32) {
        this.f1804q = crc32 & (-1);
    }

    public void q(int currentNextIndicator) {
        this.f1796i = currentNextIndicator & 1;
    }

    public void r(int lastSectionNumber) {
        this.f1798k = lastSectionNumber & 255;
    }

    public void s(int pcrPID) {
        this.f1800m = pcrPID & 8191;
    }

    public void t(List<h> pmtStreamList) {
        this.f1803p = pmtStreamList;
    }

    public void u(int programInfoLength) {
        this.f1802o = programInfoLength & 4095;
    }

    public void v(int programNumber) {
        this.f1793f = programNumber & 65535;
    }

    public void w(int reserved1) {
        this.f1791d = reserved1 & 3;
    }

    public void x(int reserved2) {
        this.f1794g = reserved2 & 3;
    }

    public void y(int reserved3) {
        this.f1799l = reserved3 & 7;
    }

    public void z(int reserved4) {
        this.f1801n = reserved4 & 15;
    }
}
