package dn;

import android.graphics.Rect;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: compiled from: VirtualView.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f74829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f74830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f74831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f74832d = BR.liveTagVisible;

    public b(int i11, Rect rect, String str) {
        this.f74829a = i11;
        this.f74830b = rect;
        this.f74831c = str;
    }

    public int a() {
        return this.f74832d;
    }

    public Rect b() {
        return this.f74830b;
    }

    public int c() {
        return this.f74829a;
    }

    public String d() {
        return this.f74831c;
    }

    public void e(int i11) {
        this.f74832d = i11;
    }
}
