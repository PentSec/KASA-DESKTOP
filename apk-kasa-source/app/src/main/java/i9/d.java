package i9;

import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.features.activityevent.helper.parsers.ActivityParserFactory;
import com.tplinkra.activitycenter.impl.DeleteActivitiesRequest;
import com.tplinkra.activitycenter.impl.DeleteActivitiesResponse;
import com.tplinkra.activitycenter.impl.ListActivitiesRequest;
import com.tplinkra.activitycenter.impl.ListActivitiesResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.NumericFilter;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.iotclient.CloudClient;
import ea.c;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ActivityListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends ea.c<c> implements i9.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<z9.a> f77926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CloudClient f77927g;

    /* JADX INFO: compiled from: ActivityListPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f77928c;

        a(List list) {
            this.f77928c = list;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, DeleteActivitiesResponse.class)) {
                ((ea.c) d.this).f75014c.g(this.f77928c);
                if (d.this.C8()) {
                    ((c) d.this.B8()).df(this.f77928c);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            String strK = td0.c.k(iOTResponse);
            if (d.this.C8()) {
                ((c) d.this.B8()).K0(strK);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            String strJ = td0.c.j(iOTResponse);
            if (d.this.C8()) {
                ((c) d.this.B8()).K0(strJ);
            }
        }
    }

    /* JADX INFO: compiled from: ActivityListPresenter.java */
    class b implements c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Date f77930a;

        b(Date date) {
            this.f77930a = date;
        }

        @Override // ea.c.e
        public void a(List<fa.b> list) {
            if (d.this.C8()) {
                ((c) d.this.B8()).bh(list, this.f77930a);
            }
        }
    }

    public d(zd0.a aVar, da.b bVar, CloudClient cloudClient) {
        super(aVar, bVar);
        this.f77927g = cloudClient;
    }

    private void N8(List<Filter> list) {
        Iterator<Filter> it = list.iterator();
        while (it.hasNext()) {
            if ("event.name".equalsIgnoreCase(it.next().getKey())) {
                return;
            }
        }
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("event.name");
        HashSet hashSet = new HashSet();
        hashSet.add(EventType.DEVICE_MOTION_TRIGGERED.getName());
        hashSet.add(EventType.DEVICE_SOUND_TRIGGERED.getName());
        hashSet.add(EventType.DEVICE_PERSON_DETECTED.getName());
        hashSet.add(EventType.DEVICE_BABY_CRY_DETECTED.getName());
        hashSet.add(EventType.DEVICE_RING.getName());
        hashSet.add(EventType.DEVICE_MOTION_TRIGGERED_STOP.getName());
        hashSet.add(EventType.DEVICE_MANUAL_RECORDING.getName());
        hashSet.add(EventType.DEVICE_BATTERY.getName());
        stringSetFilter.setIn(hashSet);
        list.add(stringSetFilter);
    }

    private void O8(List<Filter> list) {
        N8(list);
    }

    private Filter P8() {
        NumericFilter numericFilter = new NumericFilter();
        numericFilter.setKey(FirebaseAnalytics.Param.LEVEL);
        numericFilter.setGte(50L);
        return numericFilter;
    }

    private List<Filter> Q8() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(P8());
        if (R8() != null) {
            arrayList.addAll(R8());
        }
        O8(arrayList);
        return arrayList;
    }

    @Nullable
    private List<Filter> R8() {
        if (this.f77926f == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (z9.a aVar : this.f77926f) {
            if (aVar != null) {
                arrayList.addAll(aVar.a());
            }
        }
        return arrayList;
    }

    private SortBy S8(boolean z11) {
        SortBy sortBy = new SortBy();
        sortBy.setKey("event.timestamp");
        sortBy.setValue(z11 ? NotificationMsgParam.MessageQueryDirection.ASC : NotificationMsgParam.MessageQueryDirection.DESC);
        return sortBy;
    }

    private void T8(ListActivitiesResponse listActivitiesResponse) {
        if (listActivitiesResponse == null) {
            return;
        }
        listActivitiesResponse.getListing();
    }

    @Override // ea.c
    protected ListActivitiesRequest F8(Date date, Date date2, boolean z11) {
        ListActivitiesRequest listActivitiesRequest = new ListActivitiesRequest();
        Paginator paginator = Paginator.getDefault();
        paginator.setPageSize(10L);
        listActivitiesRequest.setPaginator(paginator);
        DateFilter dateFilterDateRange = DateFilter.dateRange("event.timestamp", Integer.valueOf(h9.b.c()));
        dateFilterDateRange.setLte(Long.valueOf(date2.getTime()));
        dateFilterDateRange.setGte(Long.valueOf(date.getTime()));
        listActivitiesRequest.setDateRange(dateFilterDateRange);
        listActivitiesRequest.setFilters(Q8());
        listActivitiesRequest.setSortBy(S8(z11));
        return listActivitiesRequest;
    }

    @Override // ea.c
    protected List<fa.b> I8(List<Activity> list) {
        ArrayList arrayList = new ArrayList();
        for (Activity activity : list) {
            if (activity != null) {
                boolean zD = ActivityEventHelper.d(activity);
                com.tplink.hellotp.features.activityevent.helper.parsers.b bVarC = zD ? ActivityParserFactory.c(activity) : null;
                if (!zD || bVarC == null || !bVarC.Y(activity) || bVarC.X(activity) == null) {
                    arrayList.add(new fa.a(ActivityEventHelper.b(activity), ActivityEventHelper.c(activity).longValue()));
                } else {
                    bVarC.W(this.f77926f);
                    arrayList.add(bVarC.X(activity));
                }
            }
        }
        return arrayList;
    }

    @Override // ea.c
    protected void K8(ListActivitiesResponse listActivitiesResponse) {
        T8(listActivitiesResponse);
    }

    @Override // i9.b
    public void W(List<z9.a> list) {
        this.f77926f = list;
        this.f75015d = Paginator.getDefault();
    }

    @Override // i9.b
    public void Z7(Date date) {
        if (C8()) {
            List<Activity> listE = this.f75014c.e();
            if (listE.size() == 0) {
                e7(date);
                return;
            }
            List<fa.b> listI8 = I8(listE);
            L8(listI8);
            ((c) B8()).Na(listI8, date);
        }
    }

    @Override // i9.b
    public void b7(Date date) {
        this.f75014c.d();
        D8(F8(G8(), date, false), new b(date));
    }

    @Override // i9.b
    public void x1(List<String> list) {
        DeleteActivitiesRequest deleteActivitiesRequest = new DeleteActivitiesRequest();
        deleteActivitiesRequest.setIds(list);
        deleteActivitiesRequest.setCameraActivityOptions(h9.b.b());
        this.f77927g.invoke(IOTRequest.builder().request(deleteActivitiesRequest).userContext(td0.c.o(this.f75013b)).build(), new a(list));
    }
}
