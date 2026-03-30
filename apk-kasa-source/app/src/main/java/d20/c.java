package d20;

import java.util.Hashtable;
import java.util.Vector;
import org.ksoap2.serialization.PropertyInfo;

/* JADX INFO: compiled from: SOAPObject.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements org.ksoap2.serialization.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Vector<d> f74289a;

    public c(Vector<d> vector) {
        this.f74289a = vector;
    }

    @Override // org.ksoap2.serialization.f
    public void a(int i11, Hashtable hashtable, PropertyInfo propertyInfo) {
        propertyInfo.name = this.f74289a.get(i11).a();
        propertyInfo.type = this.f74289a.get(i11).c();
    }

    @Override // org.ksoap2.serialization.f
    public void e(int i11, Object obj) {
        d dVar = this.f74289a.get(i11);
        dVar.d(obj);
        this.f74289a.set(i11, dVar);
    }

    @Override // org.ksoap2.serialization.f
    public int f() {
        return this.f74289a.size();
    }

    @Override // org.ksoap2.serialization.f
    public Object h(int i11) {
        return this.f74289a.get(i11).b();
    }
}
