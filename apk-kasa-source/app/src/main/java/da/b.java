package da;

import com.tplink.hellotp.util.r;
import com.tplinkra.activitycenter.impl.ListActivitiesRequest;
import com.tplinkra.activitycenter.impl.ListActivitiesResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iotclient.CloudClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import td0.c;

/* JADX INFO: compiled from: ActivityEventRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f74539d = "b";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f74540e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CloudClient f74541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f74542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Activity> f74543c = new ConcurrentHashMap();

    /* JADX INFO: compiled from: ActivityEventRepository.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IOTRequest f74544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f74545b;

        a(IOTRequest iOTRequest, AndroidResponseHandler androidResponseHandler) {
            this.f74544a = iOTRequest;
            this.f74545b = androidResponseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<Activity> listing;
            synchronized (b.f74540e) {
                IOTResponse iOTResponseInvoke = b.this.f74541a.invoke(this.f74544a);
                if (c.c(iOTResponseInvoke, ListActivitiesResponse.class) && (listing = ((ListActivitiesResponse) iOTResponseInvoke.getData()).getListing()) != null) {
                    for (Activity activity : listing) {
                        b.this.f74543c.put(activity.getId(), activity);
                    }
                }
                this.f74545b.handle(iOTResponseInvoke);
            }
        }
    }

    public b(CloudClient cloudClient, ExecutorService executorService) {
        this.f74541a = cloudClient;
        this.f74542b = executorService;
    }

    public void d() {
        this.f74543c.clear();
    }

    public List<Activity> e() {
        return new ArrayList(this.f74543c.values());
    }

    public void f(IOTRequest<ListActivitiesRequest> iOTRequest, AndroidResponseHandler androidResponseHandler) {
        try {
            this.f74542b.submit(new a(iOTRequest, androidResponseHandler));
        } catch (Exception e11) {
            r.c(f74539d, "Get notifications failed", e11);
            androidResponseHandler.handle(iOTRequest.clone(e11));
        }
    }

    public void g(List<String> list) {
        if (list == null || this.f74543c == null) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f74543c.remove(it.next());
        }
    }

    public void h(String str) {
        Map<String, Activity> map;
        if (str == null || (map = this.f74543c) == null) {
            return;
        }
        map.remove(str);
    }
}
