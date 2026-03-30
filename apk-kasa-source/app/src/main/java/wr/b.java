package wr;

import android.view.View;

/* JADX INFO: compiled from: OnLongClickListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f92256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f92257b;

    /* JADX INFO: compiled from: OnLongClickListener.java */
    public interface a {
        boolean c(int i11, View view);
    }

    public b(a aVar, int i11) {
        this.f92256a = aVar;
        this.f92257b = i11;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return this.f92256a.c(this.f92257b, view);
    }
}
