package da;

import com.tplinkra.iotclient.CloudClient;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: ActivityCenterDependencyInjector.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f74535d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f74536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudClient f74537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ExecutorService f74538c;

    public a(CloudClient cloudClient, ExecutorService executorService) {
        this.f74537b = cloudClient;
        this.f74538c = executorService;
    }

    public CloudClient a() {
        return this.f74537b;
    }

    public b b() {
        if (this.f74536a == null) {
            synchronized (f74535d) {
                this.f74536a = new b(this.f74537b, this.f74538c);
            }
        }
        return this.f74536a;
    }
}
