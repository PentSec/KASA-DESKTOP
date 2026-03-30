package fc;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: MotorRectifyInstance.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f75980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<Boolean> f75981b;

    /* JADX INFO: compiled from: MotorRectifyInstance.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f75982a = new a();
    }

    public static a b() {
        return b.f75982a;
    }

    public boolean a() {
        return this.f75980a;
    }

    public MutableLiveData<Boolean> c() {
        return this.f75981b;
    }

    public void d(boolean z11) {
        this.f75980a = z11;
    }

    public void e(Boolean bool) {
        this.f75981b.postValue(bool);
    }

    private a() {
        this.f75981b = new MutableLiveData<>(Boolean.FALSE);
    }
}
