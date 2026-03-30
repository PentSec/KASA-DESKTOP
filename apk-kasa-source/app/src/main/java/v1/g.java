package v1;

import android.content.Context;

/* JADX INFO: compiled from: CreationContextFactory.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f91041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.a f91042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f2.a f91043c;

    g(Context context, f2.a aVar, f2.a aVar2) {
        this.f91041a = context;
        this.f91042b = aVar;
        this.f91043c = aVar2;
    }

    f a(String str) {
        return f.a(this.f91041a, this.f91042b, this.f91043c, str);
    }
}
