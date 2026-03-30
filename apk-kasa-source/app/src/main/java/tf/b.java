package tf;

import android.content.res.Resources;

/* JADX INFO: compiled from: PresetLayoverDurationListItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements xn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f90095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f90096b;

    public b(Resources resources, int i11) {
        this.f90096b = i11;
        this.f90095a = a.a(resources, i11);
    }

    @Override // xn.b
    public String getTitle() {
        return this.f90095a;
    }
}
