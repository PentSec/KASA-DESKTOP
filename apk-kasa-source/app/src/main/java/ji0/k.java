package ji0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f80135a;

    protected abstract j a();

    public synchronized j b() {
        if (this.f80135a == null) {
            this.f80135a = a();
        }
        return this.f80135a;
    }
}
