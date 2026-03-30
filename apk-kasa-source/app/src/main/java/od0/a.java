package od0;

import com.tplink.nbu.AbstractNbuCloudRepository;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import pd0.s;

/* JADX INFO: compiled from: NbuCloudEnvironment.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<AbstractNbuCloudRepository, s> f84083a;

    /* JADX INFO: compiled from: NbuCloudEnvironment.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f84084a = new a();
    }

    public static a a() {
        return b.f84084a;
    }

    public Map<AbstractNbuCloudRepository, s> b() {
        return this.f84083a;
    }

    public void c(AbstractNbuCloudRepository abstractNbuCloudRepository) {
        this.f84083a.remove(abstractNbuCloudRepository);
    }

    private a() {
        this.f84083a = new ConcurrentHashMap();
    }
}
