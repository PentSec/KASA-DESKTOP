package com.tplink.libtapocameraapi.repo;

import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.ArmScheduleInfo;
import com.tplink.libtapocameranetwork.model.DetectionInfo;
import com.tplink.libtapocameranetwork.model.IntrusionDetectionInfo;
import com.tplink.libtapocameranetwork.model.IntrusionDetectionRegion;
import com.tplink.libtapocameranetwork.model.IntrusionSchedule;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import n20.d;

/* JADX INFO: compiled from: AreaIntrusionRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0011\u0012\b\b\u0001\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00070\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\nH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\nH\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\"\u0010\u0018\u001a\u00020\u00122\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00070\bH\u0002J\u0006\u0010\u001a\u001a\u00020\u0019J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u00062\u0006\u0010\u001f\u001a\u00020\u001eJ&\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00062\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00070\bJ\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0007R\u0014\u0010'\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006."}, d2 = {"Lcom/tplink/libtapocameraapi/repo/AreaIntrusionRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionInfo;", "intrusionDetectionInfo", "Lpf0/j;", "c0", "Lze0/q;", "", "", "", "Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionRegion;", "R", AuthenticationConstants.FACET_REGION, "", ExifInterface.GPS_DIRECTION_TRUE, "U", ExifInterface.LONGITUDE_WEST, "Q", "Lcom/tplink/libtapocameranetwork/model/ArmScheduleInfo;", "result", "b0", "Lcom/tplink/libtapocameranetwork/business/model/DayOfWeek;", "Lcom/tplink/libtapocameranetwork/model/IntrusionSchedule;", "schedules", "P", "Ln20/d;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "X", "h0", "Lcom/tplink/libtapocameranetwork/model/DetectionInfo;", "detectionInfo", "d0", "f0", "Ln20/d$a;", "regions", "N", "b", "Ln20/d;", "areaIntrusionSetting", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "c", "a", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AreaIntrusionRepository extends CameraRepository {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n20.d areaIntrusionSetting;

    /* JADX INFO: renamed from: com.tplink.libtapocameraapi.repo.AreaIntrusionRepository$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AreaIntrusionRepository.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ<\u0010\t\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0002`\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0010\n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/AreaIntrusionRepository$a;", "", "", "Ln20/d$a;", "regions", "Ljava/util/HashMap;", "", "Lcom/tplink/libtapocameranetwork/model/IntrusionDetectionRegion;", "Lkotlin/collections/HashMap;", "a", EventConstants.Device.NAME_OFF, "Ljava/lang/String;", EventConstants.Device.NAME_ON, "REGION_INFO", "<init>", "()V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final HashMap<String, List<IntrusionDetectionRegion>> a(List<? extends d.a> regions) {
            kotlin.jvm.internal.j.h(regions, "regions");
            ArrayList arrayList = new ArrayList();
            for (d.a aVar : regions) {
                arrayList.add(new IntrusionDetectionRegion(String.valueOf(aVar.c()), String.valueOf(aVar.d()), String.valueOf(aVar.c() + aVar.b()), String.valueOf(aVar.d()), String.valueOf(aVar.c() + aVar.b()), String.valueOf(aVar.d() + aVar.a()), String.valueOf(aVar.c()), String.valueOf(aVar.d() + aVar.a()), "50", "0", "0"));
            }
            HashMap<String, List<IntrusionDetectionRegion>> map = new HashMap<>();
            map.put("region_info", arrayList);
            return map;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AreaIntrusionRepository(@NonNull TPCameraDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.areaIntrusionSetting = new n20.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean O(AreaIntrusionRepository this$0, List regions, Object it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(regions, "$regions");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.areaIntrusionSetting.e(regions);
        return Boolean.TRUE;
    }

    private final ArmScheduleInfo P(Map<DayOfWeek, ? extends List<IntrusionSchedule>> schedules) {
        return new ArmScheduleInfo(ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.MONDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.TUESDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.WEDNESDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.THURSDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.FRIDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.SATURDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.SUNDAY)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q(IntrusionDetectionRegion region) {
        int i11 = Integer.parseInt(region.getLeftTopY());
        int i12 = Integer.parseInt(region.getRightTopY());
        return i11 != i12 ? Math.abs(i11 - i12) : Math.abs(i11 - Integer.parseInt(region.getRightBottomY()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<List<Map<String, IntrusionDetectionRegion>>> R() {
        ze0.q qVarR0 = t().p3().k(t20.m.i()).R0(jf0.a.c());
        final AreaIntrusionRepository$getIntrusionDetectionRegion$1 areaIntrusionRepository$getIntrusionDetectionRegion$1 = new AreaIntrusionRepository$getIntrusionDetectionRegion$1(this);
        ze0.q<List<Map<String, IntrusionDetectionRegion>>> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.y0
            @Override // df0.g
            public final void accept(Object obj) {
                AreaIntrusionRepository.S(areaIntrusionRepository$getIntrusionDetectionRegion$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "private fun getIntrusion…\n                }\n\n    }");
        return qVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int T(IntrusionDetectionRegion region) {
        return eg0.g.d(eg0.g.d(Integer.parseInt(region.getLeftTopX()), Integer.parseInt(region.getLeftBottomX())), eg0.g.d(Integer.parseInt(region.getRightTopX()), Integer.parseInt(region.getRightBottomX())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int U(IntrusionDetectionRegion region) {
        return eg0.g.d(eg0.g.d(Integer.parseInt(region.getLeftTopY()), Integer.parseInt(region.getLeftBottomY())), eg0.g.d(Integer.parseInt(region.getRightTopY()), Integer.parseInt(region.getRightBottomY())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int W(IntrusionDetectionRegion region) {
        int i11 = Integer.parseInt(region.getLeftTopX());
        int i12 = Integer.parseInt(region.getRightTopX());
        return i11 != i12 ? Math.abs(i11 - i12) : Math.abs(i11 - Integer.parseInt(region.getRightBottomX()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean a0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(ArmScheduleInfo armScheduleInfo) {
        this.areaIntrusionSetting.f(DayOfWeek.SUNDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getSunday()));
        this.areaIntrusionSetting.f(DayOfWeek.MONDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getMonday()));
        this.areaIntrusionSetting.f(DayOfWeek.TUESDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getTuesday()));
        this.areaIntrusionSetting.f(DayOfWeek.WEDNESDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getWednesday()));
        this.areaIntrusionSetting.f(DayOfWeek.THURSDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getThursday()));
        this.areaIntrusionSetting.f(DayOfWeek.FRIDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getFriday()));
        this.areaIntrusionSetting.f(DayOfWeek.SATURDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getSaturday()));
    }

    private final void c0(IntrusionDetectionInfo intrusionDetectionInfo) {
        n20.d dVar = this.areaIntrusionSetting;
        DetectionInfo detectionInfo = intrusionDetectionInfo.getDetectionInfo();
        dVar.d(kotlin.jvm.internal.j.c("on", detectionInfo != null ? detectionInfo.getEnabled() : null));
        ArmScheduleInfo armScheduleInfo = intrusionDetectionInfo.getArmScheduleInfo();
        if (armScheduleInfo != null) {
            b0(armScheduleInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e0(AreaIntrusionRepository this$0, DetectionInfo detectionInfo, Object it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(detectionInfo, "$detectionInfo");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.areaIntrusionSetting.d(kotlin.jvm.internal.j.c("on", detectionInfo.getEnabled()));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g0(AreaIntrusionRepository this$0, Map schedules, Object it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(schedules, "$schedules");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.b0(this$0.P(schedules));
        return Boolean.TRUE;
    }

    public final ze0.q<Boolean> N(final List<? extends d.a> regions) {
        kotlin.jvm.internal.j.h(regions, "regions");
        ze0.q<Boolean> qVarI0 = t().O1(INSTANCE.a(regions)).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.z0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AreaIntrusionRepository.O(this.f66743a, regions, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.addIntrusio…   true\n                }");
        return qVarI0;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final n20.d getAreaIntrusionSetting() {
        return this.areaIntrusionSetting;
    }

    public final ze0.q<Boolean> X() {
        ze0.q qVarR0 = t().o3().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<IntrusionDetectionInfo, pf0.j> lVar = new yf0.l<IntrusionDetectionInfo, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.AreaIntrusionRepository$loadAreaIntrusionConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IntrusionDetectionInfo intrusionDetectionInfo) {
                invoke2(intrusionDetectionInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IntrusionDetectionInfo intrusionDetectionInfo) {
                n20.d dVar = this.this$0.areaIntrusionSetting;
                DetectionInfo detectionInfo = intrusionDetectionInfo.getDetectionInfo();
                dVar.d(kotlin.jvm.internal.j.c("on", detectionInfo != null ? detectionInfo.getEnabled() : null));
                ArmScheduleInfo armScheduleInfo = intrusionDetectionInfo.getArmScheduleInfo();
                if (armScheduleInfo != null) {
                    this.this$0.b0(armScheduleInfo);
                }
            }
        };
        ze0.q qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.v0
            @Override // df0.g
            public final void accept(Object obj) {
                AreaIntrusionRepository.Y(lVar, obj);
            }
        });
        final yf0.l<IntrusionDetectionInfo, ze0.t<? extends List<? extends Map<String, ? extends IntrusionDetectionRegion>>>> lVar2 = new yf0.l<IntrusionDetectionInfo, ze0.t<? extends List<? extends Map<String, ? extends IntrusionDetectionRegion>>>>() { // from class: com.tplink.libtapocameraapi.repo.AreaIntrusionRepository$loadAreaIntrusionConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends List<Map<String, IntrusionDetectionRegion>>> invoke(IntrusionDetectionInfo intrusionDetectionInfo) {
                kotlin.jvm.internal.j.h(intrusionDetectionInfo, "<anonymous parameter 0>");
                return this.this$0.R();
            }
        };
        ze0.q qVarP = qVarG.P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.w0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AreaIntrusionRepository.Z(lVar2, obj);
            }
        });
        final AreaIntrusionRepository$loadAreaIntrusionConfig$3 areaIntrusionRepository$loadAreaIntrusionConfig$3 = new yf0.l<List<? extends Map<String, ? extends IntrusionDetectionRegion>>, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.AreaIntrusionRepository$loadAreaIntrusionConfig$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ Boolean invoke(List<? extends Map<String, ? extends IntrusionDetectionRegion>> list) {
                return invoke2((List<? extends Map<String, IntrusionDetectionRegion>>) list);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Boolean invoke2(List<? extends Map<String, IntrusionDetectionRegion>> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarP.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.x0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AreaIntrusionRepository.a0(areaIntrusionRepository$loadAreaIntrusionConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun loadAreaIntrusionCon…\n                }\n\n    }");
        return qVarI0;
    }

    public final ze0.q<Boolean> d0(final DetectionInfo detectionInfo) {
        kotlin.jvm.internal.j.h(detectionInfo, "detectionInfo");
        ze0.q<Boolean> qVarI0 = t().g8(detectionInfo).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.a1
            @Override // df0.l
            public final Object apply(Object obj) {
                return AreaIntrusionRepository.e0(this.f66194a, detectionInfo, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.setIntrusio…   true\n                }");
        return qVarI0;
    }

    public final ze0.q<Boolean> f0(final Map<DayOfWeek, ? extends List<IntrusionSchedule>> schedules) {
        kotlin.jvm.internal.j.h(schedules, "schedules");
        ze0.q<Boolean> qVarI0 = t().h8(P(schedules)).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.u0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AreaIntrusionRepository.g0(this.f66650a, schedules, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.setIntrusio…   true\n                }");
        return qVarI0;
    }

    public final void h0(IntrusionDetectionInfo intrusionDetectionInfo) {
        kotlin.jvm.internal.j.h(intrusionDetectionInfo, "intrusionDetectionInfo");
        c0(intrusionDetectionInfo);
    }
}
