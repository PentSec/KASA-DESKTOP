package r6;

import java.util.ArrayList;

/* JADX INFO: compiled from: Animator.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<InterfaceC0699a> f87661a = null;

    /* JADX INFO: renamed from: r6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Animator.java */
    public interface InterfaceC0699a {
        void a(a aVar);

        void b(a aVar);

        void c(a aVar);

        void d(a aVar);
    }

    public void d(InterfaceC0699a interfaceC0699a) {
        if (this.f87661a == null) {
            this.f87661a = new ArrayList<>();
        }
        this.f87661a.add(interfaceC0699a);
    }

    @Override // 
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            ArrayList<InterfaceC0699a> arrayList = this.f87661a;
            if (arrayList != null) {
                aVar.f87661a = new ArrayList<>();
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    aVar.f87661a.add(arrayList.get(i11));
                }
            }
            return aVar;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public void cancel() {
    }
}
