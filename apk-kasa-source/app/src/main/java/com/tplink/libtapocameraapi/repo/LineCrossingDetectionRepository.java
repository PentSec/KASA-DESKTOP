package com.tplink.libtapocameraapi.repo;

import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.ArmScheduleInfo;
import com.tplink.libtapocameranetwork.model.DetectionInfo;
import com.tplink.libtapocameranetwork.model.IntrusionSchedule;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionInfo;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: LineCrossingDetectionRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0001(B\u0011\u0012\b\b\u0001\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00070\u0006H\u0002J>\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\rj\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0007`\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\"\u0010\u0016\u001a\u00020\u00102\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00070\bH\u0002J\u0006\u0010\u0018\u001a\u00020\u0017J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\u0006\u0010\u0003\u001a\u00020\u001cJ&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00070\bJ\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0007R\u0014\u0010\"\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006)"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/LineCrossingDetectionRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionInfo;", "detectionInfo", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lze0/q;", "", "", "", "Lcom/tplink/libtapocameranetwork/model/LineCrossingDetectionRegion;", "N", "regions", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "L", "Lcom/tplink/libtapocameranetwork/model/ArmScheduleInfo;", "result", "U", "Lcom/tplink/libtapocameranetwork/business/model/DayOfWeek;", "Lcom/tplink/libtapocameranetwork/model/IntrusionSchedule;", "schedules", "M", "Ln20/g;", "P", "", "Q", "a0", "Lcom/tplink/libtapocameranetwork/model/DetectionInfo;", ExifInterface.LONGITUDE_WEST, "Y", "J", "b", "Ln20/g;", "lineCrossingSetting", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "c", "a", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LineCrossingDetectionRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n20.g lineCrossingSetting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LineCrossingDetectionRepository(@NonNull TPCameraDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.lineCrossingSetting = new n20.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean K(LineCrossingDetectionRepository this$0, List regions, Object it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(regions, "$regions");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.lineCrossingSetting.e(regions);
        return Boolean.TRUE;
    }

    private final HashMap<String, List<LineCrossingDetectionRegion>> L(List<LineCrossingDetectionRegion> regions) {
        HashMap<String, List<LineCrossingDetectionRegion>> map = new HashMap<>();
        map.put("region_info", regions);
        return map;
    }

    private final ArmScheduleInfo M(Map<DayOfWeek, ? extends List<IntrusionSchedule>> schedules) {
        return new ArmScheduleInfo(ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.MONDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.TUESDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.WEDNESDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.THURSDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.FRIDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.SATURDAY)), ScheduleParser.formatIntrusionSchedules(schedules.get(DayOfWeek.SUNDAY)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<List<Map<String, LineCrossingDetectionRegion>>> N() {
        ze0.q qVarR0 = t().u3().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<List<Map<String, LineCrossingDetectionRegion>>, pf0.j> lVar = new yf0.l<List<Map<String, LineCrossingDetectionRegion>>, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.LineCrossingDetectionRepository$getLineCrossingDetectionRegion$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<Map<String, LineCrossingDetectionRegion>> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<Map<String, LineCrossingDetectionRegion>> list) {
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList.add((LineCrossingDetectionRegion) CollectionsKt___CollectionsKt.K(list.get(i11).values()));
                }
                this.this$0.lineCrossingSetting.e(arrayList);
            }
        };
        ze0.q<List<Map<String, LineCrossingDetectionRegion>>> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.h8
            @Override // df0.g
            public final void accept(Object obj) {
                LineCrossingDetectionRepository.O(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "private fun getLineCross…\n                }\n\n    }");
        return qVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(ArmScheduleInfo armScheduleInfo) {
        this.lineCrossingSetting.f(DayOfWeek.SUNDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getSunday()));
        this.lineCrossingSetting.f(DayOfWeek.MONDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getMonday()));
        this.lineCrossingSetting.f(DayOfWeek.TUESDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getTuesday()));
        this.lineCrossingSetting.f(DayOfWeek.WEDNESDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getWednesday()));
        this.lineCrossingSetting.f(DayOfWeek.THURSDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getThursday()));
        this.lineCrossingSetting.f(DayOfWeek.FRIDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getFriday()));
        this.lineCrossingSetting.f(DayOfWeek.SATURDAY, ScheduleParser.parseIntrusionSchedules(armScheduleInfo.getSaturday()));
    }

    private final void V(LineCrossingDetectionInfo lineCrossingDetectionInfo) {
        n20.g gVar = this.lineCrossingSetting;
        DetectionInfo detectionInfo = lineCrossingDetectionInfo.getDetectionInfo();
        gVar.d(kotlin.jvm.internal.j.c("on", detectionInfo != null ? detectionInfo.getEnabled() : null));
        ArmScheduleInfo armScheduleInfo = lineCrossingDetectionInfo.getArmScheduleInfo();
        if (armScheduleInfo != null) {
            U(armScheduleInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean X(LineCrossingDetectionRepository this$0, DetectionInfo detectionInfo, Object it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(detectionInfo, "$detectionInfo");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.lineCrossingSetting.d(kotlin.jvm.internal.j.c("on", detectionInfo.getEnabled()));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Z(LineCrossingDetectionRepository this$0, Map schedules, Object it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(schedules, "$schedules");
        kotlin.jvm.internal.j.h(it, "it");
        this$0.U(this$0.M(schedules));
        return Boolean.TRUE;
    }

    public final ze0.q<Boolean> J(final List<LineCrossingDetectionRegion> regions) {
        kotlin.jvm.internal.j.h(regions, "regions");
        ze0.q<Boolean> qVarI0 = t().P1(L(regions)).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.e8
            @Override // df0.l
            public final Object apply(Object obj) {
                return LineCrossingDetectionRepository.K(this.f66350a, regions, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.addLinecros…   true\n                }");
        return qVarI0;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final n20.g getLineCrossingSetting() {
        return this.lineCrossingSetting;
    }

    public final ze0.q<Boolean> Q() {
        ze0.q qVarR0 = t().t3().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<LineCrossingDetectionInfo, pf0.j> lVar = new yf0.l<LineCrossingDetectionInfo, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.LineCrossingDetectionRepository$loadLineCrossingConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LineCrossingDetectionInfo lineCrossingDetectionInfo) {
                invoke2(lineCrossingDetectionInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LineCrossingDetectionInfo lineCrossingDetectionInfo) {
                n20.g gVar = this.this$0.lineCrossingSetting;
                DetectionInfo detectionInfo = lineCrossingDetectionInfo.getDetectionInfo();
                gVar.d(kotlin.jvm.internal.j.c("on", detectionInfo != null ? detectionInfo.getEnabled() : null));
                ArmScheduleInfo armScheduleInfo = lineCrossingDetectionInfo.getArmScheduleInfo();
                if (armScheduleInfo != null) {
                    this.this$0.U(armScheduleInfo);
                }
            }
        };
        ze0.q qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.b8
            @Override // df0.g
            public final void accept(Object obj) {
                LineCrossingDetectionRepository.R(lVar, obj);
            }
        });
        final yf0.l<LineCrossingDetectionInfo, ze0.t<? extends List<? extends Map<String, ? extends LineCrossingDetectionRegion>>>> lVar2 = new yf0.l<LineCrossingDetectionInfo, ze0.t<? extends List<? extends Map<String, ? extends LineCrossingDetectionRegion>>>>() { // from class: com.tplink.libtapocameraapi.repo.LineCrossingDetectionRepository$loadLineCrossingConfig$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends List<Map<String, LineCrossingDetectionRegion>>> invoke(LineCrossingDetectionInfo lineCrossingDetectionInfo) {
                kotlin.jvm.internal.j.h(lineCrossingDetectionInfo, "<anonymous parameter 0>");
                return this.this$0.N();
            }
        };
        ze0.q qVarP = qVarG.P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.c8
            @Override // df0.l
            public final Object apply(Object obj) {
                return LineCrossingDetectionRepository.S(lVar2, obj);
            }
        });
        final LineCrossingDetectionRepository$loadLineCrossingConfig$3 lineCrossingDetectionRepository$loadLineCrossingConfig$3 = new yf0.l<List<? extends Map<String, ? extends LineCrossingDetectionRegion>>, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.LineCrossingDetectionRepository$loadLineCrossingConfig$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ Boolean invoke(List<? extends Map<String, ? extends LineCrossingDetectionRegion>> list) {
                return invoke2((List<? extends Map<String, LineCrossingDetectionRegion>>) list);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Boolean invoke2(List<? extends Map<String, LineCrossingDetectionRegion>> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarP.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.d8
            @Override // df0.l
            public final Object apply(Object obj) {
                return LineCrossingDetectionRepository.T(lineCrossingDetectionRepository$loadLineCrossingConfig$3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun loadLineCrossingConf…\n                }\n\n    }");
        return qVarI0;
    }

    public final ze0.q<Boolean> W(final DetectionInfo detectionInfo) {
        kotlin.jvm.internal.j.h(detectionInfo, "detectionInfo");
        ze0.q<Boolean> qVarI0 = t().o8(detectionInfo).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.g8
            @Override // df0.l
            public final Object apply(Object obj) {
                return LineCrossingDetectionRepository.X(this.f66393a, detectionInfo, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.setLinecros…   true\n                }");
        return qVarI0;
    }

    public final ze0.q<Boolean> Y(final Map<DayOfWeek, ? extends List<IntrusionSchedule>> schedules) {
        kotlin.jvm.internal.j.h(schedules, "schedules");
        ze0.q<Boolean> qVarI0 = t().p8(M(schedules)).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.f8
            @Override // df0.l
            public final Object apply(Object obj) {
                return LineCrossingDetectionRepository.Z(this.f66373a, schedules, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "cameraClient.setLinecros…   true\n                }");
        return qVarI0;
    }

    public final void a0(LineCrossingDetectionInfo detectionInfo) {
        kotlin.jvm.internal.j.h(detectionInfo, "detectionInfo");
        V(detectionInfo);
    }
}
