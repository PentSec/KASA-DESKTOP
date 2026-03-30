package wb;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: CVREventInstance.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableLiveData<p20.a<String>> f92048a;

    /* JADX INFO: compiled from: CVREventInstance.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f92049a = new a();
    }

    public static a a() {
        return b.f92049a;
    }

    public LiveData<p20.a<String>> b() {
        return this.f92048a;
    }

    public void c(String str) {
        this.f92048a.postValue(new p20.a<>(str));
    }

    private a() {
        this.f92048a = new MutableLiveData<>();
    }
}
