package b7;

import a7.i;
import android.graphics.PointF;
import android.view.View;
import c7.b;

/* JADX INFO: compiled from: SimpleBoundaryDecider.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PointF f1071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f1072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1073c = true;

    @Override // a7.i
    public boolean a(View view) {
        i iVar = this.f1072b;
        return iVar != null ? iVar.a(view) : b.a(view, this.f1071a, this.f1073c);
    }

    @Override // a7.i
    public boolean b(View view) {
        i iVar = this.f1072b;
        return iVar != null ? iVar.b(view) : b.b(view, this.f1071a);
    }
}
