package com.tplink.hellotp.features.device.detail.camera.videosummary;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist.VideoSummaryClipModel;
import com.tplink.hellotp.util.c0;
import com.tplink.hellotp.util.r;
import com.tplinkra.activitycenter.impl.ListActivitiesRequest;
import com.tplinkra.activitycenter.impl.ListActivitiesResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.listing.StringSetFilter;
import com.tplinkra.common.media.Media;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.VideoSummaryEventData;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.video.analytics.impl.RetrieveVideoSummaryMetadataRequest;
import com.tplinkra.video.analytics.impl.RetrieveVideoSummaryMetadataResponse;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: VideoSummaryPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.detail.camera.videosummary.b> implements com.tplink.hellotp.features.device.detail.camera.videosummary.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f13406e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f13407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private da.b f13408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ic.c f13409d;

    /* JADX INFO: compiled from: VideoSummaryPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Date f13410c;

        a(Date date) {
            this.f13410c = date;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f13406e, "loadVideoSummary :onComplete");
            if (td0.c.c(iOTResponse, ListActivitiesResponse.class)) {
                ListActivitiesResponse listActivitiesResponse = (ListActivitiesResponse) iOTResponse.getData();
                if (listActivitiesResponse.getListing() != null && !listActivitiesResponse.getListing().isEmpty()) {
                    SimpleEvent event = listActivitiesResponse.getListing().get(0).getEvent();
                    String id2 = event.getId();
                    Video videoO8 = c.this.O8(event.getData());
                    String streamUrl = videoO8.getStreamUrl();
                    String strY = c.this.f13407b.Y();
                    String strA = ActivityEventHelper.a(streamUrl, strY);
                    String strA2 = ActivityEventHelper.a(videoO8.getUrl(), strY);
                    if (!TextUtils.isEmpty(id2) && !TextUtils.isEmpty(strA) && Media.Status.ready == videoO8.getStatus()) {
                        r.a(c.f13406e, "loadVideoSummary :onComplete with event id " + id2);
                        c.this.N4(id2, strA, strA2, 0L);
                        return;
                    }
                }
            }
            c.this.P8(this.f13410c);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f13406e, "loadVideoSummary :" + r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().id();
                c.this.B8().p6(VideoSummaryClipModel.createViewModelsForEmptyView());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f13406e, "loadVideoSummary :onFailed");
            if (c.this.C8()) {
                c.this.B8().id();
                c.this.B8().p6(VideoSummaryClipModel.createViewModelsForEmptyView());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            r.a(c.f13406e, "loadVideoSummary :onFinish");
        }
    }

    /* JADX INFO: compiled from: VideoSummaryPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f13412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f13413d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f13414e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f13415f;

        b(long j11, String str, String str2, String str3) {
            this.f13412c = j11;
            this.f13413d = str;
            this.f13414e = str2;
            this.f13415f = str3;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f13406e, "retrieveVideoSummaryMetadata :onComplete");
            if (td0.c.c(iOTResponse, RetrieveVideoSummaryMetadataResponse.class)) {
                RetrieveVideoSummaryMetadataResponse retrieveVideoSummaryMetadataResponse = (RetrieveVideoSummaryMetadataResponse) iOTResponse.getData();
                List<Activity> listing = retrieveVideoSummaryMetadataResponse.getListing();
                if (this.f13412c == 0) {
                    List<String> originalEvents = retrieveVideoSummaryMetadataResponse.getOriginalEvents();
                    c.this.K8(retrieveVideoSummaryMetadataResponse.getSplitPoints(), originalEvents);
                    List<VideoSummaryClipModel> listJ8 = c.this.J8(originalEvents, listing);
                    if (listJ8 != null && !listJ8.isEmpty() && c.this.C8()) {
                        c.this.B8().oe(this.f13413d, this.f13414e, this.f13415f);
                        c.this.B8().zd(listJ8);
                    }
                }
                Paginator paginator = retrieveVideoSummaryMetadataResponse.getPaginator();
                long jLongValue = this.f13412c + paginator.getPageSize().longValue();
                if (this.f13412c > 0 && c.this.C8()) {
                    c.this.B8().I7(listing);
                }
                if (jLongValue <= paginator.getTotal().longValue()) {
                    c.this.N4(this.f13413d, this.f13414e, this.f13415f, jLongValue);
                    r.a(c.f13406e, "load more activity data : nextPageFrom " + String.valueOf(jLongValue));
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f13406e, "retrieveVideoSummaryMetadata :" + r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().id();
                c.this.B8().p6(VideoSummaryClipModel.createViewModelsForEmptyView());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f13406e, "retrieveVideoSummaryMetadata :onFailed");
            if (c.this.C8()) {
                c.this.B8().id();
                c.this.B8().p6(VideoSummaryClipModel.createViewModelsForEmptyView());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            r.a(c.f13406e, "retrieveVideoSummaryMetadata :onFinish");
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.videosummary.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoSummaryPresenter.java */
    class C0252c implements c0.b {
        C0252c() {
        }

        @Override // com.tplink.hellotp.util.c0.b
        public void F() {
            if (c.this.C8()) {
                c.this.B8().F();
            }
        }

        @Override // com.tplink.hellotp.util.c0.b
        public void s(String str) {
            if (c.this.C8()) {
                c.this.B8().s(str);
            }
        }
    }

    public c(zd0.a aVar, da.b bVar, ic.c cVar) {
        this.f13407b = aVar;
        this.f13408c = bVar;
        this.f13409d = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<VideoSummaryClipModel> J8(List<String> list, List<Activity> list2) {
        return VideoSummaryClipModel.createViewModelsWithData(list, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(List<Long> list, List<String> list2) {
        this.f13409d.a(list, list2);
    }

    private DateFilter L8(Date date) {
        DateFilter dateFilter = new DateFilter();
        dateFilter.setKey("event.timestamp");
        Date dateD = org.apache.commons.lang.time.a.d(date, 5);
        if (Q8(date)) {
            dateFilter.setGte(Long.valueOf(dateD.getTime()));
            dateFilter.setLte(Long.valueOf(date.getTime()));
        } else {
            Date date2 = new Date(org.apache.commons.lang.time.a.b(dateD, 1).getTime() - 1);
            dateFilter.setGte(Long.valueOf(dateD.getTime()));
            dateFilter.setLte(Long.valueOf(date2.getTime()));
        }
        return dateFilter;
    }

    private List<Filter> M8(DeviceContext deviceContext) {
        ArrayList arrayList = new ArrayList();
        StringSetFilter stringSetFilter = new StringSetFilter();
        stringSetFilter.setKey("event.name");
        HashSet hashSet = new HashSet();
        hashSet.add(EventType.DEVICE_VIDEO_SUMMARY.getName());
        stringSetFilter.setIn(hashSet);
        StringSetFilter stringSetFilter2 = new StringSetFilter();
        stringSetFilter2.setKey("device.deviceId");
        HashSet hashSet2 = new HashSet();
        hashSet2.add(deviceContext.getDeviceId());
        stringSetFilter2.setIn(hashSet2);
        arrayList.add(stringSetFilter);
        arrayList.add(stringSetFilter2);
        return arrayList;
    }

    private SortBy N8() {
        SortBy sortBy = new SortBy();
        sortBy.setKey("event.timestamp");
        sortBy.setValue(NotificationMsgParam.MessageQueryDirection.DESC);
        return sortBy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Video O8(EventData eventData) {
        if (eventData instanceof VideoSummaryEventData) {
            return ((VideoSummaryEventData) eventData).getVideo();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P8(Date date) {
        if (Q8(date)) {
            if (C8()) {
                B8().c7();
                B8().p6(VideoSummaryClipModel.createViewModelsForEmptyView());
                return;
            }
            return;
        }
        if (C8()) {
            B8().Yf();
            B8().p6(VideoSummaryClipModel.createViewModelsForEmptyView());
        }
    }

    private boolean Q8(Date date) {
        return jn.b.a(DateTime.now().withMillis(date.getTime()), DateTime.now());
    }

    private void R8(DateFilter dateFilter, String str) {
        if (dateFilter == null || dateFilter.getGte() == null || dateFilter.getLte() == null) {
            return;
        }
        r.a(f13406e, str + " : gte = " + String.valueOf(dateFilter.getGte()) + ", lte = " + String.valueOf(dateFilter.getLte()));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.a
    public void B2(@Nullable DeviceContext deviceContext, Date date) {
        if (deviceContext == null) {
            return;
        }
        if (C8()) {
            B8().yc();
            B8().p6(VideoSummaryClipModel.createViewModelsForEmptyView());
        }
        UserContext userContextO = td0.c.o(this.f13407b);
        ListActivitiesRequest listActivitiesRequest = new ListActivitiesRequest();
        DateFilter dateFilterL8 = L8(date);
        listActivitiesRequest.setDateRange(dateFilterL8);
        listActivitiesRequest.setFilters(M8(deviceContext));
        listActivitiesRequest.setSortBy(N8());
        IOTRequest<ListActivitiesRequest> iOTRequestBuild = IOTRequest.builder().withRequest(listActivitiesRequest).withUserContext(userContextO).build();
        R8(dateFilterL8, ListActivitiesRequest.class.getSimpleName());
        this.f13408c.f(iOTRequestBuild, new a(date));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.a
    public void N4(String str, String str2, String str3, long j11) {
        UserContext userContextO = td0.c.o(this.f13407b);
        RetrieveVideoSummaryMetadataRequest retrieveVideoSummaryMetadataRequest = new RetrieveVideoSummaryMetadataRequest();
        retrieveVideoSummaryMetadataRequest.setEventId(str);
        Paginator paginator = new Paginator();
        paginator.setPageSize(20L);
        paginator.setFrom(Long.valueOf(j11));
        retrieveVideoSummaryMetadataRequest.setPaginator(paginator);
        ClientFactory.getVideoAnalyticsClient().invoke(IOTRequest.builder().withRequest(retrieveVideoSummaryMetadataRequest).withUserContext(userContextO).build(), new b(j11, str, str2, str3));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.videosummary.a
    public void Q6(String str) {
        UserContext userContextO = td0.c.o(this.f13407b);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        c0.b(userContextO, arrayList, new C0252c());
    }
}
