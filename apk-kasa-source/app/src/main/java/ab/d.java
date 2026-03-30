package ab;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.hellotp.features.device.camera.mediaplayer.CameraMediaData;
import com.tplink.hellotp.features.device.camera.mediaplayer.NavDirection;
import com.tplink.hellotp.util.c0;
import com.tplink.hellotp.util.r;
import com.tplinkra.activitycenter.impl.CameraActivityOptions;
import com.tplinkra.activitycenter.impl.DeleteActivityRequest;
import com.tplinkra.activitycenter.impl.ListActivitiesRequest;
import com.tplinkra.activitycenter.impl.ListActivitiesResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.media.Media;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.iotclient.CloudClient;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: MediaPlayerPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<ab.c> implements ab.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f211e = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected zd0.a f212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected CloudClient f213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<Filter> f214d;

    /* JADX INFO: compiled from: MediaPlayerPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                d.this.B8().V6();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                d.this.B8().C(d.this.T8(iOTResponse));
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                d.this.B8().C(d.this.T8(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: MediaPlayerPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ NavDirection f216c;

        /* JADX INFO: compiled from: MediaPlayerPresenter.java */
        class a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ NavDirection f218c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f219d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ CameraMediaData f220e;

            a(NavDirection navDirection, boolean z11, CameraMediaData cameraMediaData) {
                this.f218c = navDirection;
                this.f219d = z11;
                this.f220e = cameraMediaData;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                if (!td0.c.c(iOTResponse, ListActivitiesResponse.class)) {
                    if (d.this.C8()) {
                        d.this.B8().C(d.this.T8(iOTResponse));
                        return;
                    }
                    return;
                }
                List listZ8 = d.this.Z8(iOTResponse);
                if (d.this.C8()) {
                    d.this.B8().Q1(this.f218c, listZ8 == null || listZ8.isEmpty());
                }
                if (d.this.C8()) {
                    if (this.f219d) {
                        d.this.B8().O0(this.f220e);
                    } else {
                        d.this.B8().v0(this.f220e);
                    }
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                r.b(d.f211e, r.d(iOTResponse.getException()));
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                r.b(d.f211e, "onFailed to load clip");
            }
        }

        b(NavDirection navDirection) {
            this.f216c = navDirection;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (!td0.c.c(iOTResponse, ListActivitiesResponse.class)) {
                if (d.this.C8()) {
                    d.this.B8().C(d.this.T8(iOTResponse));
                    return;
                }
                return;
            }
            List listZ8 = d.this.Z8(iOTResponse);
            if (listZ8 == null || listZ8.isEmpty()) {
                return;
            }
            boolean z11 = listZ8.size() < 2;
            if (d.this.C8()) {
                d.this.B8().Q1(this.f216c, z11);
            }
            CameraMediaData cameraMediaDataM8 = d.this.M8((Activity) listZ8.get(0));
            boolean zC = com.tplink.hellotp.features.device.camera.mediaplayer.a.c((Activity) listZ8.get(0));
            NavDirection navDirectionU8 = d.this.U8(this.f216c);
            if (navDirectionU8 != null || !d.this.C8()) {
                d.this.X8(d.this.L8(cameraMediaDataM8, navDirectionU8), new a(navDirectionU8, zC, cameraMediaDataM8));
            } else if (zC) {
                d.this.B8().O0(cameraMediaDataM8);
            } else {
                d.this.B8().v0(cameraMediaDataM8);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(d.f211e, r.d(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f211e, "onFailed to load clip");
        }
    }

    /* JADX INFO: compiled from: MediaPlayerPresenter.java */
    class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ NavDirection f222c;

        c(NavDirection navDirection) {
            this.f222c = navDirection;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, ListActivitiesResponse.class) && d.this.C8()) {
                List listZ8 = d.this.Z8(iOTResponse);
                d.this.B8().Q1(this.f222c, listZ8 == null || listZ8.isEmpty());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(d.f211e, r.d(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f211e, "onFailed fetch clip");
        }
    }

    /* JADX INFO: renamed from: ab.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaPlayerPresenter.java */
    class C0007d implements c0.b {
        C0007d() {
        }

        @Override // com.tplink.hellotp.util.c0.b
        public void F() {
            if (d.this.C8()) {
                d.this.B8().Sa();
            }
        }

        @Override // com.tplink.hellotp.util.c0.b
        public void s(String str) {
            if (d.this.C8()) {
                d.this.B8().s(str);
            }
        }
    }

    public d(zd0.a aVar, CloudClient cloudClient, @Nullable List<Filter> list) {
        this.f212b = aVar;
        this.f213c = cloudClient;
        this.f214d = list;
    }

    private ListActivitiesRequest K8(DateFilter dateFilter, boolean z11) {
        ListActivitiesRequest listActivitiesRequest = new ListActivitiesRequest();
        Paginator paginator = Paginator.getDefault();
        paginator.setPageSize(2L);
        listActivitiesRequest.setPaginator(paginator);
        listActivitiesRequest.setDateRange(dateFilter);
        ArrayList arrayList = new ArrayList();
        arrayList.add(N8());
        arrayList.add(R8());
        arrayList.add(O8());
        List<Filter> listW8 = W8();
        if (!listW8.isEmpty()) {
            for (Filter filter : listW8) {
                if (!"date".equalsIgnoreCase(filter.getFilterType())) {
                    arrayList.add(filter);
                }
            }
        }
        listActivitiesRequest.setFilters(arrayList);
        listActivitiesRequest.setSortBy(V8(z11));
        return listActivitiesRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ListActivitiesRequest L8(CameraMediaData cameraMediaData, NavDirection navDirection) {
        NavDirection navDirection2 = NavDirection.PREV;
        return K8(navDirection == navDirection2 ? Q8(cameraMediaData) : P8(cameraMediaData), navDirection != navDirection2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public CameraMediaData M8(Activity activity) {
        return com.tplink.hellotp.features.device.camera.mediaplayer.a.b(activity, this.f212b.Y());
    }

    private Filter N8() {
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("event.name");
        HashSet hashSet = new HashSet();
        hashSet.add(EventType.DEVICE_MOTION_TRIGGERED.getName());
        hashSet.add(EventType.DEVICE_SOUND_TRIGGERED.getName());
        hashSet.add(EventType.DEVICE_MANUAL_RECORDING.getName());
        stringSetFilter.setIn(hashSet);
        return stringSetFilter;
    }

    private Filter O8() {
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("device.deviceType");
        HashSet hashSet = new HashSet();
        hashSet.add(DeviceRegistry.IOT_CAMERA);
        stringSetFilter.setIn(hashSet);
        return stringSetFilter;
    }

    private DateFilter P8(CameraMediaData cameraMediaData) {
        DateFilter dateFilterDateRange = DateFilter.dateRange("event.timestamp", Integer.valueOf(h9.b.c()));
        DateFilter dateFilterS8 = S8();
        long jLongValue = dateFilterS8 != null ? dateFilterS8.getLte().longValue() : DateTime.now().toDate().getTime();
        dateFilterDateRange.setGt(cameraMediaData.h());
        dateFilterDateRange.setLte(Long.valueOf(jLongValue));
        return dateFilterDateRange;
    }

    private DateFilter Q8(CameraMediaData cameraMediaData) {
        DateFilter dateFilterDateRange = DateFilter.dateRange("event.timestamp", Integer.valueOf(h9.b.c()));
        DateFilter dateFilterS8 = S8();
        dateFilterDateRange.setGte(Long.valueOf(dateFilterS8 != null ? dateFilterS8.getGte().longValue() : DateTime.now().minusDays(h9.b.c()).withTimeAtStartOfDay().toDate().getTime()));
        dateFilterDateRange.setLt(cameraMediaData.h());
        return dateFilterDateRange;
    }

    private Filter R8() {
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("event.cameraEventData.video.status");
        HashSet hashSet = new HashSet();
        hashSet.add(Media.Status.expired.name());
        hashSet.add(Media.Status.deleted.name());
        hashSet.add(Media.Status.failed.name());
        hashSet.add(Media.Status.uploading.name());
        stringSetFilter.setNotIn(hashSet);
        return stringSetFilter;
    }

    @Nullable
    private DateFilter S8() {
        List<Filter> listW8 = W8();
        if (listW8.isEmpty()) {
            return null;
        }
        for (Filter filter : listW8) {
            if ("date".equalsIgnoreCase(filter.getFilterType())) {
                return (DateFilter) filter;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String T8(IOTResponse iOTResponse) {
        return IOTResponseStatus.FAILED == iOTResponse.getStatus() ? td0.c.j(iOTResponse) : td0.c.k(iOTResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public NavDirection U8(NavDirection navDirection) {
        NavDirection navDirection2 = NavDirection.PREV;
        if (navDirection == navDirection2) {
            return NavDirection.NEXT;
        }
        if (navDirection == NavDirection.NEXT) {
            return navDirection2;
        }
        return null;
    }

    private SortBy V8(boolean z11) {
        SortBy sortBy = new SortBy();
        sortBy.setKey("event.timestamp");
        sortBy.setValue(z11 ? NotificationMsgParam.MessageQueryDirection.ASC : NotificationMsgParam.MessageQueryDirection.DESC);
        return sortBy;
    }

    @NonNull
    private List<Filter> W8() {
        ArrayList arrayList = new ArrayList();
        List<Filter> list = this.f214d;
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(this.f214d);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X8(ListActivitiesRequest listActivitiesRequest, AndroidResponseHandler androidResponseHandler) {
        this.f213c.invoke(IOTRequest.builder().withRequest(listActivitiesRequest).withUserContext(td0.c.o(this.f212b)).build(), androidResponseHandler);
    }

    private void Y8(ListActivitiesRequest listActivitiesRequest, NavDirection navDirection) {
        X8(listActivitiesRequest, new c(navDirection));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Activity> Z8(IOTResponse iOTResponse) {
        return ((ListActivitiesResponse) iOTResponse.getData()).getListing();
    }

    @Override // ab.b
    public void D0(CameraMediaData cameraMediaData, NavDirection navDirection) {
        X8(L8(cameraMediaData, navDirection), new b(navDirection));
    }

    @Override // ab.b
    public void g1(CameraMediaData cameraMediaData, CameraActivityOptions cameraActivityOptions) {
        DeleteActivityRequest deleteActivityRequest = new DeleteActivityRequest();
        deleteActivityRequest.setId(cameraMediaData.b());
        deleteActivityRequest.setEventId(cameraMediaData.e());
        deleteActivityRequest.setCameraActivityOptions(cameraActivityOptions);
        this.f213c.invoke(IOTRequest.builder().withUserContext(td0.c.o(this.f212b)).withRequest(deleteActivityRequest).build(), new a());
    }

    @Override // ab.b
    public void s0(CameraMediaData cameraMediaData) {
        NavDirection navDirection = NavDirection.PREV;
        Y8(L8(cameraMediaData, navDirection), navDirection);
        NavDirection navDirection2 = NavDirection.NEXT;
        Y8(L8(cameraMediaData, navDirection2), navDirection2);
    }

    @Override // ab.b
    public void t0(String str) {
        UserContext userContextO = td0.c.o(this.f212b);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        c0.b(userContextO, arrayList, new C0007d());
    }
}
