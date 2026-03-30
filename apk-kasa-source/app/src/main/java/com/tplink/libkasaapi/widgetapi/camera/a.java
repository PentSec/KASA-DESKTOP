package com.tplink.libkasaapi.widgetapi.camera;

import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplinkra.activitycenter.impl.ListActivitiesRequest;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.media.Media;
import com.tplinkra.iot.events.EventType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: KasaCameraWidgetUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    private static Filter a() {
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("event.name");
        HashSet hashSet = new HashSet();
        hashSet.add(EventType.DEVICE_MOTION_TRIGGERED.getName());
        hashSet.add(EventType.DEVICE_SOUND_TRIGGERED.getName());
        hashSet.add(EventType.DEVICE_MANUAL_RECORDING.getName());
        hashSet.add(EventType.DEVICE_VIDEO_SUMMARY.getName());
        stringSetFilter.setIn(hashSet);
        return stringSetFilter;
    }

    private static Filter b(long j11, boolean z11, boolean z12) {
        DateFilter dateFilter = new DateFilter();
        dateFilter.setKey("event.timestamp");
        DateTime dateTimeNow = DateTime.now();
        if (z11) {
            dateFilter.setGt(Long.valueOf(h(z12)));
            dateFilter.setLt(Long.valueOf(j11));
        } else {
            dateFilter.setLte(Long.valueOf(dateTimeNow.toDate().getTime()));
            dateFilter.setGt(Long.valueOf(j11));
        }
        return dateFilter;
    }

    private static Filter c(boolean z11) {
        DateFilter dateFilter = new DateFilter();
        dateFilter.setKey("event.timestamp");
        dateFilter.setLte(Long.valueOf(DateTime.now().toDate().getTime()));
        dateFilter.setGt(Long.valueOf(h(z11)));
        return dateFilter;
    }

    private static Filter d(String str) {
        HashSet hashSet = new HashSet();
        hashSet.add(str);
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("device.deviceId");
        stringSetFilter.setIn(hashSet);
        return stringSetFilter;
    }

    private static ListActivitiesRequest e(String str, long j11) {
        ListActivitiesRequest listActivitiesRequest = new ListActivitiesRequest();
        Paginator paginator = Paginator.getDefault();
        paginator.setPageSize(Long.valueOf(j11));
        listActivitiesRequest.setPaginator(paginator);
        ArrayList arrayList = new ArrayList();
        arrayList.add(a());
        arrayList.add(d(str));
        arrayList.add(i());
        listActivitiesRequest.setFilters(arrayList);
        listActivitiesRequest.setSortBy(j());
        return listActivitiesRequest;
    }

    public static ListActivitiesRequest f(String str, long j11, boolean z11, boolean z12) {
        ListActivitiesRequest listActivitiesRequestE = e(str, 1L);
        List<Filter> filters = listActivitiesRequestE.getFilters();
        filters.add(b(j11, z11, z12));
        listActivitiesRequestE.setFilters(filters);
        k(listActivitiesRequestE, z11);
        return listActivitiesRequestE;
    }

    public static ListActivitiesRequest g(String str, boolean z11) {
        ListActivitiesRequest listActivitiesRequestE = e(str, 1L);
        List<Filter> filters = listActivitiesRequestE.getFilters();
        filters.add(c(z11));
        listActivitiesRequestE.setFilters(filters);
        return listActivitiesRequestE;
    }

    private static long h(boolean z11) {
        DateTime dateTimeNow = DateTime.now();
        return z11 ? dateTimeNow.minusDays(30).toDate().getTime() : dateTimeNow.getMillis() - 10800000;
    }

    private static Filter i() {
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("event.cameraEventData.snapshot.status");
        HashSet hashSet = new HashSet();
        hashSet.add(Media.Status.ready.name());
        stringSetFilter.setIn(hashSet);
        return stringSetFilter;
    }

    private static SortBy j() {
        SortBy sortBy = new SortBy();
        sortBy.setKey("event.timestamp");
        sortBy.setValue(NotificationMsgParam.MessageQueryDirection.DESC);
        return sortBy;
    }

    private static void k(ListActivitiesRequest listActivitiesRequest, boolean z11) {
        SortBy sortBy = listActivitiesRequest.getSortBy();
        if (z11) {
            sortBy.setValue(NotificationMsgParam.MessageQueryDirection.DESC);
        } else {
            sortBy.setValue(NotificationMsgParam.MessageQueryDirection.ASC);
        }
        listActivitiesRequest.setSortBy(sortBy);
    }
}
