package t3;

/* JADX INFO: compiled from: CacheKeyFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f89878a = new b() { // from class: t3.a
        @Override // t3.b
        public final String a(com.google.android.exoplayer2.upstream.b bVar) {
            return b.b(bVar);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ String b(com.google.android.exoplayer2.upstream.b bVar) {
        String str = bVar.f6420i;
        return str != null ? str : bVar.f6412a.toString();
    }

    String a(com.google.android.exoplayer2.upstream.b dataSpec);
}
