package vt;

import android.view.View;

/* JADX INFO: compiled from: OnLimitClickHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f91820a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f91821b;

    public c(d dVar) {
        this.f91821b = dVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f91820a > 1000) {
            this.f91820a = jCurrentTimeMillis;
            d dVar = this.f91821b;
            if (dVar != null) {
                dVar.onClick(view);
            }
        }
    }
}
