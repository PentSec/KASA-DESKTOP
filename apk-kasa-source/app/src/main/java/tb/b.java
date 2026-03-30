package tb;

import androidx.annotation.Nullable;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplinkra.activitycenter.impl.ListActivitiesRequest;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.media.Media;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventType;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: CameraActivityListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends ea.c<Object> implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f90041f;

    public b(zd0.a aVar, da.b bVar) {
        super(aVar, bVar);
    }

    private Filter M8() {
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("event.name");
        HashSet hashSet = new HashSet();
        hashSet.add(EventType.DEVICE_MOTION_TRIGGERED.getName());
        hashSet.add(EventType.DEVICE_SOUND_TRIGGERED.getName());
        hashSet.add(EventType.DEVICE_MANUAL_RECORDING.getName());
        hashSet.add(EventType.DEVICE_PERSON_DETECTED.getName());
        hashSet.add(EventType.DEVICE_BABY_CRY_DETECTED.getName());
        hashSet.add(EventType.DEVICE_RING.getName());
        stringSetFilter.setIn(hashSet);
        return stringSetFilter;
    }

    @Nullable
    private Filter N8() {
        if (this.f90041f == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(this.f90041f.getDeviceId());
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("device.deviceId");
        stringSetFilter.setIn(hashSet);
        return stringSetFilter;
    }

    private List<Filter> O8() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(M8());
        arrayList.add(Q8());
        Filter filterN8 = N8();
        if (filterN8 != null) {
            arrayList.add(filterN8);
        }
        return arrayList;
    }

    private SortBy P8(boolean z11) {
        SortBy sortBy = new SortBy();
        sortBy.setKey("event.timestamp");
        sortBy.setValue(z11 ? NotificationMsgParam.MessageQueryDirection.ASC : NotificationMsgParam.MessageQueryDirection.DESC);
        return sortBy;
    }

    private Filter Q8() {
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("event.cameraEventData.video.status");
        HashSet hashSet = new HashSet();
        hashSet.add(Media.Status.ready.name());
        stringSetFilter.setIn(hashSet);
        return stringSetFilter;
    }

    @Override // ea.c
    protected ListActivitiesRequest F8(Date date, Date date2, boolean z11) {
        ListActivitiesRequest listActivitiesRequest = new ListActivitiesRequest();
        Paginator paginator = Paginator.getDefault();
        paginator.setPageSize(10L);
        listActivitiesRequest.setPaginator(paginator);
        DateFilter dateFilterDateRange = DateFilter.dateRange("event.timestamp", 0);
        dateFilterDateRange.setLte(Long.valueOf(date2.getTime()));
        DateTime dateTimeMinusHours = DateTime.now().minusHours(3);
        if (!z11) {
            date = dateTimeMinusHours.toDate();
        }
        dateFilterDateRange.setGte(Long.valueOf(date.getTime()));
        listActivitiesRequest.setDateRange(dateFilterDateRange);
        listActivitiesRequest.setFilters(O8());
        listActivitiesRequest.setSortBy(P8(z11));
        return listActivitiesRequest;
    }

    @Override // tb.a
    public void H(DeviceContext deviceContext) {
        this.f90041f = deviceContext;
    }

    @Override // ea.c
    protected List<fa.b> I8(List<Activity> list) {
        ArrayList arrayList = new ArrayList();
        c cVar = new c();
        for (Activity activity : list) {
            if (activity != null) {
                if (ActivityEventHelper.d(activity) && cVar.Y(activity) && cVar.X(activity) != null) {
                    arrayList.add(cVar.X(activity));
                } else {
                    arrayList.add(new fa.a(ActivityEventHelper.b(activity), ActivityEventHelper.c(activity).longValue()));
                }
            }
        }
        return arrayList;
    }
}
