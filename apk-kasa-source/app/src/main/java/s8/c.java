package s8;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.detail.camera.cvr.j0;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneListRequest;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneListResponse;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneListRequest;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneListResponse;
import com.tplinkra.iot.devices.camera.impl.VideoOnDemandClip;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.v;
import kotlin.jvm.internal.j;
import xb.CVREvent;

/* JADX INFO: compiled from: QueryCVRInformationInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ0\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J0\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J,\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J,\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J$\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000e0\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Ls8/c;", "Lv8/a;", "Ls8/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lzd0/a;", "appConfig", "", "startTime", "endTime", "", "Lcom/tplinkra/iot/devices/camera/impl/VideoOnDemandClip;", "Q0", "T0", "Lcom/tplinkra/iot/IOTResponse;", "R0", "S0", "videoOnDemandClips", "Lxb/a;", "P0", "Ls8/d;", StreamControlType.REQUEST, "Ldo/b;", "Ls8/e;", "t", "l", "Lzd0/a;", "<init>", "(Lzd0/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends v8.a implements s8.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(((VideoOnDemandClip) t11).getStartTime(), ((VideoOnDemandClip) t12).getStartTime());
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

    /* JADX INFO: renamed from: s8.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class C0720c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(Long.valueOf(((CVREvent) t11).getStartTime()), Long.valueOf(((CVREvent) t12).getStartTime()));
        }
    }

    public c(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    private final List<CVREvent> P0(List<? extends VideoOnDemandClip> videoOnDemandClips) {
        ArrayList arrayList = new ArrayList();
        for (VideoOnDemandClip videoOnDemandClip : videoOnDemandClips) {
            Long startTime = videoOnDemandClip.getStartTime();
            j.g(startTime, "videoOnDemandClip.startTime");
            long jLongValue = startTime.longValue();
            Long endTime = videoOnDemandClip.getEndTime();
            j.g(endTime, "videoOnDemandClip.endTime");
            arrayList.add(new CVREvent(jLongValue, endTime.longValue(), videoOnDemandClip.getEventTriggerType()));
        }
        return arrayList;
    }

    private final List<VideoOnDemandClip> Q0(DeviceContext deviceContext, zd0.a appConfig, long startTime, long endTime) throws Exception {
        ArrayList arrayList = new ArrayList();
        IOTResponse<?> iOTResponseR0 = R0(deviceContext, appConfig, startTime, endTime);
        if (iOTResponseR0.getStatus() != IOTResponseStatus.SUCCESS) {
            if (iOTResponseR0.getException() == null) {
                throw new RuntimeException(iOTResponseR0.getMsg());
            }
            Exception exception = iOTResponseR0.getException();
            j.g(exception, "getRecordZoneListIOTResponse.exception");
            throw exception;
        }
        Object data = iOTResponseR0.getData();
        GetRecordZoneListResponse getRecordZoneListResponse = data instanceof GetRecordZoneListResponse ? (GetRecordZoneListResponse) data : null;
        List<VideoOnDemandClip> videoOnDemandClips = getRecordZoneListResponse != null ? getRecordZoneListResponse.getVideoOnDemandClips() : null;
        if (videoOnDemandClips != null) {
            if (videoOnDemandClips.size() >= 100) {
                if (videoOnDemandClips.size() > 1) {
                    v.w(videoOnDemandClips, new a());
                }
                arrayList.addAll(videoOnDemandClips);
                Long endTime2 = videoOnDemandClips.get(videoOnDemandClips.size() - 1).getEndTime();
                j.g(endTime2, "clips[clips.size - 1].endTime");
                List<VideoOnDemandClip> listQ0 = Q0(deviceContext, appConfig, endTime2.longValue(), endTime);
                arrayList.addAll(listQ0 != null ? listQ0 : r.i());
            } else {
                arrayList.addAll(videoOnDemandClips);
            }
        }
        return arrayList;
    }

    private final IOTResponse<?> R0(DeviceContext deviceContext, zd0.a appConfig, long startTime, long endTime) {
        GetRecordZoneListRequest getRecordZoneListRequest = new GetRecordZoneListRequest();
        getRecordZoneListRequest.setStartTime(Long.valueOf(startTime));
        getRecordZoneListRequest.setEndTime(Long.valueOf(endTime));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(getRecordZoneListRequest).withUserContext(td0.c.o(appConfig)).withDeviceContext(deviceContext).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            return new IOTResponse<>(IOTResponseStatus.FAILED, "Failed to resolve device");
        }
        IOTResponse<?> iOTResponseInvoke = smartDeviceR.invoke(iOTRequestBuild);
        j.g(iOTResponseInvoke, "{\n            smartDevic…oke(iotRequest)\n        }");
        return iOTResponseInvoke;
    }

    private final IOTResponse<?> S0(DeviceContext deviceContext, zd0.a appConfig, long startTime, long endTime) {
        GetDetectZoneListRequest getDetectZoneListRequest = new GetDetectZoneListRequest();
        getDetectZoneListRequest.setStartTime(Long.valueOf(startTime));
        getDetectZoneListRequest.setEndTime(Long.valueOf(endTime));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(getDetectZoneListRequest).withUserContext(td0.c.o(appConfig)).withDeviceContext(deviceContext).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            return new IOTResponse<>(IOTResponseStatus.FAILED, "Failed to resolve device");
        }
        IOTResponse<?> iOTResponseInvoke = smartDeviceR.invoke(iOTRequestBuild);
        j.g(iOTResponseInvoke, "{\n            smartDevic…oke(iotRequest)\n        }");
        return iOTResponseInvoke;
    }

    private final List<VideoOnDemandClip> T0(DeviceContext deviceContext, zd0.a appConfig, long startTime, long endTime) throws Exception {
        ArrayList arrayList = new ArrayList();
        IOTResponse<?> iOTResponseS0 = S0(deviceContext, appConfig, startTime, endTime);
        if (iOTResponseS0.getStatus() != IOTResponseStatus.SUCCESS) {
            if (iOTResponseS0.getException() == null) {
                throw new RuntimeException(iOTResponseS0.getMsg());
            }
            Exception exception = iOTResponseS0.getException();
            j.g(exception, "getDetectListIOTResponse.exception");
            throw exception;
        }
        Object data = iOTResponseS0.getData();
        GetDetectZoneListResponse getDetectZoneListResponse = data instanceof GetDetectZoneListResponse ? (GetDetectZoneListResponse) data : null;
        List<VideoOnDemandClip> videoOnDemandClips = getDetectZoneListResponse != null ? getDetectZoneListResponse.getVideoOnDemandClips() : null;
        if (videoOnDemandClips != null) {
            if (videoOnDemandClips.size() >= 100) {
                if (videoOnDemandClips.size() > 1) {
                    v.w(videoOnDemandClips, new b());
                }
                arrayList.addAll(videoOnDemandClips);
                Long endTime2 = videoOnDemandClips.get(videoOnDemandClips.size() - 1).getEndTime();
                j.g(endTime2, "clips[clips.size - 1].endTime");
                List<VideoOnDemandClip> listT0 = T0(deviceContext, appConfig, endTime2.longValue(), endTime);
                arrayList.addAll(listT0 != null ? listT0 : r.i());
            } else {
                arrayList.addAll(videoOnDemandClips);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IOTResponse U0(c this$0, DeviceContext deviceContext, d request) {
        j.h(this$0, "this$0");
        j.h(deviceContext, "$deviceContext");
        j.h(request, "$request");
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<VideoOnDemandClip> listQ0 = this$0.Q0(deviceContext, this$0.appConfig, request.getStartTime(), request.getEndTime());
            if (listQ0 != null) {
                arrayList.addAll(this$0.P0(listQ0));
            }
            if (arrayList.size() > 1) {
                v.w(arrayList, new C0720c());
            }
            List<VideoOnDemandClip> listT0 = this$0.T0(deviceContext, this$0.appConfig, arrayList.isEmpty() ? request.getStartTime() : ((CVREvent) arrayList.get(0)).getStartTime(), arrayList.isEmpty() ? request.getEndTime() : ((CVREvent) arrayList.get(arrayList.size() - 1)).getEndTime());
            if (listT0 != null) {
                arrayList2.addAll(this$0.P0(listT0));
            }
            return new IOTResponse(IOTResponseStatus.SUCCESS, new e(new j0(arrayList, arrayList2)));
        } catch (Exception e11) {
            return new IOTResponse(e11);
        }
    }

    @Override // s8.a
    public p000do.b<IOTResponse<e>> t(final DeviceContext deviceContext, final d request) {
        j.h(deviceContext, "deviceContext");
        j.h(request, "request");
        return L0(new Callable() { // from class: s8.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return c.U0(this.f88801a, deviceContext, request);
            }
        });
    }
}
