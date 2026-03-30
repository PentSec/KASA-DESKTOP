package s7;

import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AbstractCloudRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends p7.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f88747c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final io.reactivex.subjects.c<Boolean> f88748d = PublishSubject.x1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected n7.b f88749b;

    public a(n7.b bVar) {
        super(bVar.i());
        this.f88749b = bVar;
    }
}
