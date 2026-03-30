package com.tplink.hellotp.features.device.detail.camera.cvr;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneBriefRequest;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneBriefResponse;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneRangeRequest;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneRangeResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoOnDemandStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoOnDemandStatusResponse;
import com.tplinkra.iot.devices.camera.impl.VideoOnDemandClip;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import org.joda.time.DateTime;
import xb.CVREvent;

/* JADX INFO: compiled from: CameraCVRPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00010B!\b\u0016\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\u0006\u0010,\u001a\u00020$\u0012\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b-\u0010.J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J \u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J(\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u00061"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/i0;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/h0;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "startTime", "endTime", "Ljava/util/Date;", "date", "Lpf0/j;", "N8", "", "Lxb/a;", "cvrEvents", "P8", "Lcom/tplinkra/iot/devices/camera/impl/GetRecordZoneBriefResponse;", "getRecordZoneBriefResponse", "", "Lcom/tplink/hellotp/ui/datepicker/b;", "O8", "m0", "t8", "W7", "c8", "z3", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "d", "Ljava/util/List;", "availableRecordingList", "e", "detectZoneList", "Ls8/a;", "f", "Ls8/a;", "cameraCVRInteractor", "Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "g", "Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "cameraCVRStatusRepository", "cameraCVRInteractorImpl", "<init>", "(Lzd0/a;Ls8/a;Lcom/tplink/hellotp/data/cvr/cvrstatus/a;)V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraCVRPresenter extends com.tplink.hellotp.ui.mvp.e<i0> implements h0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f12924k;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<CVREvent> availableRecordingList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<CVREvent> detectZoneList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final s8.a cameraCVRInteractor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraCVRPresenter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRPresenter$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "ONE_DAY_IN_SECS", "I", "VIEW_MODEL_SIZE", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return CameraCVRPresenter.f12924k;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(((VideoOnDemandClip) t11).getStartTime(), ((VideoOnDemandClip) t12).getStartTime());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(Long.valueOf(((CVREvent) t11).getStartTime()), Long.valueOf(((CVREvent) t12).getStartTime()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(Long.valueOf(((CVREvent) t11).getEndTime()), Long.valueOf(((CVREvent) t12).getEndTime()));
        }
    }

    /* JADX INFO: compiled from: CameraCVRPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/cvr/CameraCVRPresenter$e", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CameraCVRPresenter f12932d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.tplink.hellotp.util.b bVar, CameraCVRPresenter cameraCVRPresenter) {
            super(bVar);
            this.f12932d = cameraCVRPresenter;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            super.d(iOTResponse);
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            GetVideoOnDemandStatusResponse getVideoOnDemandStatusResponse = data instanceof GetVideoOnDemandStatusResponse ? (GetVideoOnDemandStatusResponse) data : null;
            if (getVideoOnDemandStatusResponse != null) {
                CameraCVRPresenter cameraCVRPresenter = this.f12932d;
                CameraCVRStatus cameraCVRStatus = getVideoOnDemandStatusResponse.isOccupied() ? CameraCVRStatus.OCCUPIED : CameraCVRStatus.IDLE;
                i0 i0Var = (i0) cameraCVRPresenter.B8();
                if (i0Var != null) {
                    i0Var.ig(cameraCVRStatus);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            com.tplink.hellotp.util.r.b(CameraCVRPresenter.INSTANCE.a(), td0.c.k(iOTResponse));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            com.tplink.hellotp.util.r.b(CameraCVRPresenter.INSTANCE.a(), td0.c.j(iOTResponse));
        }
    }

    static {
        String simpleName = CameraCVRPresenter.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "CameraCVRPresenter::class.java.simpleName");
        f12924k = simpleName;
    }

    public CameraCVRPresenter(zd0.a appConfig, s8.a cameraCVRInteractorImpl, com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository) {
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        kotlin.jvm.internal.j.h(cameraCVRInteractorImpl, "cameraCVRInteractorImpl");
        kotlin.jvm.internal.j.h(cameraCVRStatusRepository, "cameraCVRStatusRepository");
        this.availableRecordingList = new ArrayList();
        this.detectZoneList = new ArrayList();
        this.appConfig = appConfig;
        this.cameraCVRInteractor = cameraCVRInteractorImpl;
        this.cameraCVRStatusRepository = cameraCVRStatusRepository;
        cameraCVRStatusRepository.c(this);
    }

    private final void N8(DeviceContext deviceContext, long j11, long j12, Date date) {
        this.cameraCVRInteractor.t(deviceContext, new s8.d(j11, j12)).c(new CameraCVRPresenter$baseQueryTimelineInformation$1(com.tplink.hellotp.util.b.a().g(deviceContext).f(), this, date));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<com.tplink.hellotp.ui.datepicker.b> O8(GetRecordZoneBriefResponse getRecordZoneBriefResponse) {
        List<VideoOnDemandClip> clipList = getRecordZoneBriefResponse.getVideoOnDemandClips();
        kotlin.jvm.internal.j.g(clipList, "clipList");
        if (clipList.size() > 1) {
            kotlin.collections.v.w(clipList, new b());
        }
        HashSet hashSet = new HashSet();
        for (VideoOnDemandClip videoOnDemandClip : clipList) {
            DateTime dateTimeNow = DateTime.now();
            Long startTime = videoOnDemandClip.getStartTime();
            kotlin.jvm.internal.j.g(startTime, "clip.startTime");
            hashSet.add(Long.valueOf(dateTimeNow.withMillis(startTime.longValue()).withTimeAtStartOfDay().getMillis()));
            DateTime dateTimeNow2 = DateTime.now();
            Long endTime = videoOnDemandClip.getEndTime();
            kotlin.jvm.internal.j.g(endTime, "clip.endTime");
            hashSet.add(Long.valueOf(dateTimeNow2.withMillis(endTime.longValue()).withTimeAtStartOfDay().getMillis()));
        }
        int iB = 30;
        if (clipList.size() != 0) {
            DateTime dateTimeNow3 = DateTime.now();
            Long startTime2 = clipList.get(0).getStartTime();
            kotlin.jvm.internal.j.g(startTime2, "clipList[0].startTime");
            iB = eg0.g.b(((int) (((DateTime.now().withTimeAtStartOfDay().getMillis() - dateTimeNow3.withMillis(startTime2.longValue()).withTimeAtStartOfDay().getMillis()) / ((long) 1000)) / ((long) 86400))) + 1, 30);
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < iB; i11++) {
            DateTime dateTimeWithTimeAtStartOfDay = DateTime.now().minusDays(i11).withTimeAtStartOfDay();
            arrayList.add(new com.tplink.hellotp.ui.datepicker.b(dateTimeWithTimeAtStartOfDay.toDate(), false, hashSet.contains(Long.valueOf(dateTimeWithTimeAtStartOfDay.getMillis()))));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CVREvent> P8(List<CVREvent> cvrEvents) {
        ArrayList arrayList = new ArrayList();
        if (!cvrEvents.isEmpty()) {
            if (cvrEvents.size() > 1) {
                kotlin.collections.v.w(cvrEvents, new c());
            }
            CVREvent cVREvent = cvrEvents.get(0);
            if (cvrEvents.size() > 1) {
                int size = cvrEvents.size();
                for (int i11 = 1; i11 < size; i11++) {
                    CVREvent cVREvent2 = cvrEvents.get(i11);
                    if (cVREvent2.getStartTime() <= cVREvent.getEndTime()) {
                        cVREvent.d(Math.max(cVREvent2.getEndTime(), cVREvent.getEndTime()));
                    } else {
                        arrayList.add(cVREvent);
                        cVREvent = cVREvent2;
                    }
                }
            }
            arrayList.add(cVREvent);
        }
        if (arrayList.size() > 1) {
            kotlin.collections.v.w(arrayList, new d());
        }
        kotlin.collections.y.E(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IOTResponse Q8(CameraCVRPresenter this$0, DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(deviceContext, "$deviceContext");
        GetRecordZoneRangeRequest getRecordZoneRangeRequest = new GetRecordZoneRangeRequest();
        UserContext userContextO = td0.c.o(this$0.appConfig);
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(getRecordZoneRangeRequest).deviceContext(deviceContext).userContext(userContextO).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            return iOTRequestBuild.clone(IOTResponseStatus.FAILED, "Failed to resolve device");
        }
        IOTResponse iOTResponseInvoke = smartDeviceR.invoke(iOTRequestBuild);
        if (iOTResponseInvoke.getStatus() != IOTResponseStatus.SUCCESS) {
            return iOTResponseInvoke;
        }
        Object data = iOTResponseInvoke.getData();
        kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetRecordZoneRangeResponse");
        GetRecordZoneRangeResponse getRecordZoneRangeResponse = (GetRecordZoneRangeResponse) data;
        Long startTime = getRecordZoneRangeResponse.getStartTime();
        Long endTime = getRecordZoneRangeResponse.getEndTime();
        GetRecordZoneBriefRequest getRecordZoneBriefRequest = new GetRecordZoneBriefRequest();
        getRecordZoneBriefRequest.setStartTime(startTime);
        getRecordZoneBriefRequest.setEndTime(endTime);
        getRecordZoneBriefRequest.setStep(86400);
        return smartDeviceR.invoke(IOTRequest.builder().request(getRecordZoneBriefRequest).deviceContext(deviceContext).userContext(userContextO).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R8(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.h0
    public void W7(final DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        p000do.b bVarC = p000do.a.c(new Callable() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.k0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CameraCVRPresenter.Q8(this.f13022a, deviceContext);
            }
        });
        final yf0.l<IOTResponse<?>, pf0.j> lVar = new yf0.l<IOTResponse<?>, pf0.j>() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRPresenter$queryDatePickerInformation$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IOTResponse<?> iOTResponse) {
                invoke2(iOTResponse);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IOTResponse<?> iOTResponse) {
                i0 i0Var;
                if (iOTResponse.getStatus() == IOTResponseStatus.FAILED) {
                    com.tplink.hellotp.util.r.b(CameraCVRPresenter.INSTANCE.a(), td0.c.j(iOTResponse));
                }
                if (iOTResponse.getStatus() == IOTResponseStatus.ERROR) {
                    com.tplink.hellotp.util.r.b(CameraCVRPresenter.INSTANCE.a(), td0.c.k(iOTResponse));
                }
                Object data = iOTResponse.getData();
                GetRecordZoneBriefResponse getRecordZoneBriefResponse = data instanceof GetRecordZoneBriefResponse ? (GetRecordZoneBriefResponse) data : null;
                if (getRecordZoneBriefResponse != null) {
                    CameraCVRPresenter cameraCVRPresenter = this.this$0;
                    List<? extends com.tplink.hellotp.ui.datepicker.b> listO8 = cameraCVRPresenter.O8(getRecordZoneBriefResponse);
                    if (!cameraCVRPresenter.C8() || (i0Var = (i0) cameraCVRPresenter.B8()) == null) {
                        return;
                    }
                    i0Var.mf(listO8);
                }
            }
        };
        bVarC.f(new p000do.f() { // from class: com.tplink.hellotp.features.device.detail.camera.cvr.l0
            @Override // p000do.f
            public final void onSuccess(Object obj) {
                CameraCVRPresenter.R8(lVar, obj);
            }
        });
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.h0
    public void c8(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        GetVideoOnDemandStatusRequest getVideoOnDemandStatusRequest = new GetVideoOnDemandStatusRequest();
        getVideoOnDemandStatusRequest.setAppId(this.appConfig.X());
        com.tplink.hellotp.util.b bVarF = com.tplink.hellotp.util.b.a().g(deviceContext).f();
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(getVideoOnDemandStatusRequest).deviceContext(deviceContext).userContext(td0.c.o(this.appConfig)).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR != null) {
            smartDeviceR.invoke(iOTRequestBuild, new e(bVarF, this));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.h0
    public void m0(DeviceContext deviceContext, long j11, long j12) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        N8(deviceContext, j11, j12, null);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.h0
    public void t8(DeviceContext deviceContext, long j11, long j12, Date date) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(date, "date");
        N8(deviceContext, j11, j12, date);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.cvr.h0
    public void z3(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlinx.coroutines.l.d(this, null, null, new CameraCVRPresenter$queryCVREnabled$1(this, deviceContext, null), 3, null);
    }
}
