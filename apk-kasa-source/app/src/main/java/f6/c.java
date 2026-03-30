package f6;

import w5.e;

/* JADX INFO: compiled from: EncounterUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: compiled from: EncounterUtils.java */
    static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f75696a;

        a(b bVar) {
            this.f75696a = bVar;
        }

        @Override // f6.b
        public synchronized long a(Object obj) {
            return this.f75696a.a(obj);
        }
    }

    public static b a(e eVar) {
        return new d(new w5.d(eVar));
    }

    public static b b(b bVar) {
        return new a(bVar);
    }
}
