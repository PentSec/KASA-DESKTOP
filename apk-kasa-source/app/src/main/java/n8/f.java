package n8;

import android.content.Context;

/* JADX INFO: compiled from: SecurityVersionMigrator.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f83221a;

    public f(Context context) {
        this.f83221a = context;
    }

    private void a(zd0.a aVar) {
        aVar.I0(3);
        aVar.q0();
    }

    public static int b() {
        return 3;
    }

    private boolean c(int i11, Context context) {
        a aVarA = b.a(i11);
        boolean zA = aVarA != null ? aVarA.a(context) : false;
        if (!zA) {
            a(zd0.a.s(context));
        }
        return zA;
    }

    public void d() {
        int iT = zd0.a.s(this.f83221a).T();
        if (iT < 3) {
            boolean zC = true;
            while (iT < 3 && zC) {
                zC = c(iT, this.f83221a);
                iT++;
            }
        }
    }
}
