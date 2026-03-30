package com.tplink.hellotp.features.device.detail.camera.cvr.eventlist;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import cn.n;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.EventTriggerType;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneListRequest;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneListResponse;
import com.tplinkra.iot.devices.camera.impl.VideoOnDemandClip;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.v;
import kotlin.collections.y;
import kotlin.jvm.internal.j;
import org.joda.time.DateTime;
import r8.SnapshotDownloadRequest;
import yf0.l;

/* JADX INFO: compiled from: CVREventListPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001b\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a\u0012\b\u0010!\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b&\u0010'J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u001e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0016R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/c;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "startTime", "endTime", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/GetDetectZoneListResponse;", "H8", "", "Lcom/tplinkra/iot/devices/camera/impl/VideoOnDemandClip;", "clipList", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/a;", "I8", "Ljava/util/Date;", "queryDate", "Lpf0/j;", "V3", "timestamp", "Q2", "currentPlayTime", "currentViewModels", "C4", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lq8/a;", "d", "Lq8/a;", "downloadCVRSnapshotInteractor", "Lcn/n;", "e", "Lcn/n;", "rateLimiter", "<init>", "(Lzd0/a;Lq8/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVREventListPresenter extends com.tplink.hellotp.ui.mvp.e<com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c> implements com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final q8.a downloadCVRSnapshotInteractor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final n rateLimiter;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(((VideoOnDemandClip) t11).getStartTime(), ((VideoOnDemandClip) t12).getStartTime());
        }
    }

    /* JADX INFO: compiled from: CVREventListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListPresenter$b", "Lmo/a;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "p0", "g", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends mo.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CVREventListPresenter f12987d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, CVREventListPresenter cVREventListPresenter) {
            super(bVar);
            this.f12987d = cVREventListPresenter;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c cVar;
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, GetDetectZoneListResponse.class)) {
                Object data = iOTResponse != null ? iOTResponse.getData() : null;
                GetDetectZoneListResponse getDetectZoneListResponse = data instanceof GetDetectZoneListResponse ? (GetDetectZoneListResponse) data : null;
                if (getDetectZoneListResponse != null) {
                    CVREventListPresenter cVREventListPresenter = this.f12987d;
                    List<VideoOnDemandClip> videoOnDemandClips = getDetectZoneListResponse.getVideoOnDemandClips();
                    j.g(videoOnDemandClips, "it.videoOnDemandClips");
                    List<CVREventItemViewModel> listI8 = cVREventListPresenter.I8(videoOnDemandClips);
                    if (!cVREventListPresenter.C8() || (cVar = (com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c) cVREventListPresenter.B8()) == null) {
                        return;
                    }
                    cVar.c2(listI8);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c cVar;
            super.f(iOTResponse);
            if ((iOTResponse != null ? iOTResponse.getStatus() : null) != IOTResponseStatus.ERROR || (cVar = (com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c) this.f12987d.B8()) == null) {
                return;
            }
            String strK = td0.c.k(iOTResponse);
            j.g(strK, "getIOTResponseExceptionMsg(iotResponse)");
            cVar.a(strK);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c cVar;
            if ((iOTResponse != null ? iOTResponse.getStatus() : null) == IOTResponseStatus.FAILED && this.f12987d.C8() && (cVar = (com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c) this.f12987d.B8()) != null) {
                String strJ = td0.c.j(iOTResponse);
                j.g(strJ, "getIOTResponseErrorMsg(p0)");
                cVar.a(strJ);
            }
        }
    }

    /* JADX INFO: compiled from: CVREventListPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventListPresenter$c", "Lmo/a;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "p0", "g", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends mo.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CVREventListPresenter f12988d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, CVREventListPresenter cVREventListPresenter) {
            super(bVar);
            this.f12988d = cVREventListPresenter;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c cVar;
            super.d(iOTResponse);
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            r8.b bVar = data instanceof r8.b ? (r8.b) data : null;
            if (!this.f12988d.C8() || bVar == null || (cVar = (com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.c) this.f12988d.B8()) == null) {
                return;
            }
            cVar.T0(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            String strK;
            if (!this.f12988d.C8() || (strK = td0.c.k(iOTResponse)) == null) {
                return;
            }
            Log.e("CVREventListPresenter", "onException: " + strK);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            String strJ;
            if (!this.f12988d.C8() || (strJ = td0.c.j(iOTResponse)) == null) {
                return;
            }
            Log.e("CVREventListPresenter", "onFailed: " + strJ);
        }
    }

    public CVREventListPresenter(zd0.a appConfig, q8.a aVar) {
        j.h(appConfig, "appConfig");
        this.rateLimiter = new n(1.0d, 1000.0d);
        this.appConfig = appConfig;
        this.downloadCVRSnapshotInteractor = aVar;
        if (aVar != null) {
            aVar.c(this);
        }
    }

    private final IOTResponse<GetDetectZoneListResponse> H8(DeviceContext deviceContext, long startTime, long endTime) {
        GetDetectZoneListRequest getDetectZoneListRequest = new GetDetectZoneListRequest();
        getDetectZoneListRequest.setStartTime(Long.valueOf(startTime));
        getDetectZoneListRequest.setEndTime(Long.valueOf(endTime));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(getDetectZoneListRequest).withUserContext(td0.c.o(this.appConfig)).withDeviceContext(deviceContext).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        IOTResponse<GetDetectZoneListResponse> iOTResponseInvoke = smartDeviceR != null ? smartDeviceR.invoke(iOTRequestBuild) : null;
        if (!td0.c.c(iOTResponseInvoke, GetDetectZoneListResponse.class)) {
            j.f(iOTResponseInvoke, "null cannot be cast to non-null type com.tplinkra.iot.IOTResponse<com.tplinkra.iot.devices.camera.impl.GetDetectZoneListResponse>");
            return iOTResponseInvoke;
        }
        GetDetectZoneListResponse data = iOTResponseInvoke != null ? iOTResponseInvoke.getData() : null;
        j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetDetectZoneListResponse");
        GetDetectZoneListResponse getDetectZoneListResponse = data;
        Integer totalNumber = getDetectZoneListResponse.getTotalNumber();
        j.g(totalNumber, "response.totalNumber");
        if (totalNumber.intValue() < 100) {
            j.f(iOTResponseInvoke, "null cannot be cast to non-null type com.tplinkra.iot.IOTResponse<com.tplinkra.iot.devices.camera.impl.GetDetectZoneListResponse>");
        } else {
            List<VideoOnDemandClip> clips = getDetectZoneListResponse.getVideoOnDemandClips();
            j.g(clips, "clips");
            if (clips.size() > 1) {
                v.w(clips, new a());
            }
            Long endTime2 = clips.get(clips.size() - 1).getEndTime();
            j.g(endTime2, "clips[clips.size - 1].endTime");
            List<VideoOnDemandClip> newClips = H8(deviceContext, endTime2.longValue(), endTime).getData().getVideoOnDemandClips();
            j.g(newClips, "newClips");
            clips.addAll(newClips);
            getDetectZoneListResponse.setVideoOnDemandClips(clips);
            j.f(iOTResponseInvoke, "null cannot be cast to non-null type com.tplinkra.iot.IOTResponse<com.tplinkra.iot.devices.camera.impl.GetDetectZoneListResponse>");
        }
        return iOTResponseInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CVREventItemViewModel> I8(List<? extends VideoOnDemandClip> clipList) {
        ArrayList arrayList = new ArrayList();
        for (VideoOnDemandClip videoOnDemandClip : clipList) {
            Long startTime = videoOnDemandClip.getStartTime();
            j.g(startTime, "clip.startTime");
            long jLongValue = startTime.longValue();
            Long endTime = videoOnDemandClip.getEndTime();
            j.g(endTime, "clip.endTime");
            long jLongValue2 = endTime.longValue();
            EventTriggerType eventTriggerType = videoOnDemandClip.getEventTriggerType();
            if (eventTriggerType == null) {
                eventTriggerType = EventTriggerType.MOTION;
            }
            EventTriggerType eventTriggerType2 = eventTriggerType;
            j.g(eventTriggerType2, "clip.eventTriggerType?: EventTriggerType.MOTION");
            arrayList.add(new CVREventItemViewModel(jLongValue, jLongValue2, eventTriggerType2, false, 8, null));
        }
        y.E(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IOTResponse J8(CVREventListPresenter this$0, DeviceContext deviceContext, long j11, long j12) {
        j.h(this$0, "this$0");
        j.h(deviceContext, "$deviceContext");
        return this$0.H8(deviceContext, j11, j12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair K8(List currentViewModels, long j11) {
        j.h(currentViewModels, "$currentViewModels");
        ArrayList arrayList = new ArrayList();
        int size = currentViewModels.size();
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < size; i13++) {
            CVREventItemViewModel cVREventItemViewModel = (CVREventItemViewModel) currentViewModels.get(i13);
            if (cVREventItemViewModel.getIsSelected()) {
                i11 = i13;
            }
            if (cVREventItemViewModel.getStartTime() > j11 || cVREventItemViewModel.getEndTime() < j11) {
                arrayList.add(new CVREventItemViewModel(cVREventItemViewModel.getStartTime(), cVREventItemViewModel.getEndTime(), cVREventItemViewModel.getTriggerType(), false, 8, null));
            } else {
                arrayList.add(new CVREventItemViewModel(cVREventItemViewModel.getStartTime(), cVREventItemViewModel.getEndTime(), cVREventItemViewModel.getTriggerType(), true));
                i12 = i13;
            }
        }
        return new Pair(Boolean.valueOf(i11 != i12), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L8(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.b
    public void C4(final long j11, final List<CVREventItemViewModel> currentViewModels) {
        j.h(currentViewModels, "currentViewModels");
        if (this.rateLimiter.c() || currentViewModels.isEmpty()) {
            return;
        }
        CVREventItemViewModel cVREventItemViewModel = currentViewModels.get(0);
        CVREventItemViewModel cVREventItemViewModel2 = currentViewModels.get(currentViewModels.size() - 1);
        if ((j11 <= cVREventItemViewModel.getEndTime() && j11 >= cVREventItemViewModel2.getStartTime()) || cVREventItemViewModel.getIsSelected() || cVREventItemViewModel2.getIsSelected()) {
            p000do.b bVarC = p000do.a.c(new Callable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return CVREventListPresenter.K8(currentViewModels, j11);
                }
            });
            final l<Pair<? extends Boolean, ? extends List<CVREventItemViewModel>>, pf0.j> lVar = new l<Pair<? extends Boolean, ? extends List<CVREventItemViewModel>>, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.CVREventListPresenter$updateCurrentPlayTime$2
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Pair<? extends Boolean, ? extends List<CVREventItemViewModel>> pair) {
                    invoke2((Pair<Boolean, ? extends List<CVREventItemViewModel>>) pair);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Pair<Boolean, ? extends List<CVREventItemViewModel>> pair) {
                    c cVar;
                    if (!pair.getFirst().booleanValue() || (cVar = (c) this.this$0.B8()) == null) {
                        return;
                    }
                    cVar.Y3(pair.getSecond());
                }
            };
            bVarC.f(new p000do.f() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.e
                @Override // p000do.f
                public final void onSuccess(Object obj) {
                    CVREventListPresenter.L8(lVar, obj);
                }
            });
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.b
    public void Q2(DeviceContext deviceContext, long j11) {
        j.h(deviceContext, "deviceContext");
        String deviceId = deviceContext.getDeviceId();
        j.g(deviceId, "deviceContext.deviceId");
        SnapshotDownloadRequest snapshotDownloadRequest = new SnapshotDownloadRequest(deviceId, j11);
        IOTRequest<SnapshotDownloadRequest> iotRequest = IOTRequest.builder().request(snapshotDownloadRequest).iotContext(td0.c.i(this.appConfig, deviceContext)).build();
        com.tplink.hellotp.util.b bVarF = com.tplink.hellotp.util.b.a().g(deviceContext).f();
        q8.a aVar = this.downloadCVRSnapshotInteractor;
        if (aVar != null) {
            j.g(iotRequest, "iotRequest");
            p000do.b<IOTResponse<r8.b>> bVarI = aVar.I(iotRequest);
            if (bVarI != null) {
                bVarI.c(new c(bVarF, this));
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.b
    public void V3(final DeviceContext deviceContext, Date queryDate) {
        j.h(deviceContext, "deviceContext");
        j.h(queryDate, "queryDate");
        final long millis = DateTime.now().withMillis(queryDate.getTime()).withTimeAtStartOfDay().getMillis();
        final long millis2 = DateTime.now().withMillis(queryDate.getTime()).plusDays(1).withTimeAtStartOfDay().getMillis();
        p000do.a.c(new Callable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.eventlist.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CVREventListPresenter.J8(this.f13003a, deviceContext, millis, millis2);
            }
        }).c(new b(com.tplink.hellotp.util.b.a().g(deviceContext).f(), this));
    }
}
