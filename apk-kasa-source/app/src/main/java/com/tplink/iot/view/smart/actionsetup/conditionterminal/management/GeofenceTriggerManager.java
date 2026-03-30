package com.tplink.iot.view.smart.actionsetup.conditionterminal.management;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.util.r;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.libtpnetwork.IoTNetwork.repository.GeofencingRepository;
import com.tplinkra.common.json.JsonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: GeofenceTriggerManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 72\u00020\u0001:\u0001\u001fB\u0011\b\u0016\u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b5\u00106J*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002H\u0002J\u001a\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u0016\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0002JD\u0010\u0015\u001a\u00020\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0013J6\u0010\u0017\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0013J\u0006\u0010\u0018\u001a\u00020\u0011J\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019J\u0016\u0010\u001d\u001a\u00020\u00112\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0002R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u00103¨\u00068"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/management/GeofenceTriggerManager;", "", "", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "places", "", "actions", "", "Lcom/google/android/gms/location/Geofence;", "q", "place", "action", "n", "geofenceList", "Lcom/google/android/gms/location/GeofencingRequest;", "o", "Lkotlin/Function0;", "Lpf0/j;", FirebaseAnalytics.Param.SUCCESS, "Lkotlin/Function1;", "failure", "x", "placeIds", "D", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "t", "smartInfoList", "u", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "b", "Ljava/util/List;", "registeredPlaceIdList", "Lcom/google/android/gms/location/GeofencingClient;", "c", "Lpf0/f;", "r", "()Lcom/google/android/gms/location/GeofencingClient;", "geofencingClient", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/GeofencingRepository;", "d", "s", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/GeofencingRepository;", "geofencingRepository", "Landroid/app/PendingIntent;", "e", "p", "()Landroid/app/PendingIntent;", "geofencePendingIntent", "<init>", "(Landroid/content/Context;)V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofenceTriggerManager {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static GeofenceTriggerManager f57342g;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<String> registeredPlaceIdList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f geofencingClient;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f geofencingRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f geofencePendingIntent;

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GeofenceTriggerManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/management/GeofenceTriggerManager$a;", "", "Landroid/content/Context;", "context", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/management/GeofenceTriggerManager;", "a", "", "REGISTER_GEOFENCE_KEY", "Ljava/lang/String;", "TAG", "geofenceTriggerManager", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/management/GeofenceTriggerManager;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final GeofenceTriggerManager a(Context context) {
            j.h(context, "context");
            synchronized (GeofenceTriggerManager.class) {
                if (GeofenceTriggerManager.f57342g == null) {
                    Context applicationContext = context.getApplicationContext();
                    j.g(applicationContext, "context.applicationContext");
                    GeofenceTriggerManager.f57342g = new GeofenceTriggerManager(applicationContext);
                }
                pf0.j jVar = pf0.j.f86523a;
            }
            GeofenceTriggerManager geofenceTriggerManager = GeofenceTriggerManager.f57342g;
            j.e(geofenceTriggerManager);
            return geofenceTriggerManager;
        }

        private Companion() {
        }
    }

    public GeofenceTriggerManager(Context context) {
        j.h(context, "context");
        this.registeredPlaceIdList = new ArrayList();
        this.geofencingClient = kotlin.b.b(new yf0.a<GeofencingClient>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$geofencingClient$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final GeofencingClient invoke() {
                Context context2 = this.this$0.context;
                if (context2 == null) {
                    j.y("context");
                    context2 = null;
                }
                GeofencingClient geofencingClient = LocationServices.getGeofencingClient(context2);
                j.g(geofencingClient, "getGeofencingClient(context)");
                return geofencingClient;
            }
        });
        this.geofencingRepository = kotlin.b.b(new yf0.a<GeofencingRepository>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$geofencingRepository$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final GeofencingRepository invoke() {
                return (GeofencingRepository) s7.b.a(u10.a.g(), GeofencingRepository.class);
            }
        });
        this.geofencePendingIntent = kotlin.b.b(new yf0.a<PendingIntent>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$geofencePendingIntent$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PendingIntent invoke() {
                Context context2 = this.this$0.context;
                Context context3 = null;
                if (context2 == null) {
                    j.y("context");
                    context2 = null;
                }
                Intent intent = new Intent(context2, (Class<?>) GeofenceTriggeredBroadcastReceiver.class);
                Context context4 = this.this$0.context;
                if (context4 == null) {
                    j.y("context");
                } else {
                    context3 = context4;
                }
                return PendingIntent.getBroadcast(context3, 0, intent, ed0.b.d(134217728));
            }
        });
        this.context = context;
        List<String> listM = s().M();
        j.g(listM, "geofencingRepository.monitoringPlaceList");
        this.registeredPlaceIdList = listM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(Exception it) {
        j.h(it, "it");
        qb0.a.d("GeofenceTriggerManager", "Remoce All Geofences failed!!: " + xc0.b.g(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(l failure, Exception it) {
        j.h(failure, "$failure");
        j.h(it, "it");
        qb0.a.d("GeofenceTriggerManager", "Remove Geofences failed!!: " + xc0.b.g(it));
    }

    private final Geofence n(Place place, String action) {
        double latitude = place.getLatitude();
        double d11 = PlaybackException.CUSTOM_ERROR_CODE_BASE;
        return new Geofence.Builder().setRequestId(place.getPlaceId()).setCircularRegion(latitude / d11, ((double) place.getLongitude()) / d11, place.getRadix()).setTransitionTypes(j.c(action, "ENTER") ? 1 : 2).setExpirationDuration(-1L).build();
    }

    private final GeofencingRequest o(List<? extends Geofence> geofenceList) {
        GeofencingRequest geofencingRequestBuild = new GeofencingRequest.Builder().setInitialTrigger(0).addGeofences(geofenceList).build();
        j.g(geofencingRequestBuild, "Builder()\n              …\n                .build()");
        return geofencingRequestBuild;
    }

    private final PendingIntent p() {
        Object value = this.geofencePendingIntent.getValue();
        j.g(value, "<get-geofencePendingIntent>(...)");
        return (PendingIntent) value;
    }

    private final List<Geofence> q(List<? extends Place> places, List<String> actions) {
        ArrayList arrayList = new ArrayList();
        int size = places.size();
        for (int i11 = 0; i11 < size; i11++) {
            Geofence geofenceN = n(places.get(i11), actions.get(i11));
            if (geofenceN != null) {
                arrayList.add(geofenceN);
            }
        }
        return arrayList;
    }

    private final GeofencingClient r() {
        return (GeofencingClient) this.geofencingClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GeofencingRepository s() {
        Object value = this.geofencingRepository.getValue();
        j.g(value, "<get-geofencingRepository>(...)");
        return (GeofencingRepository) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e v(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e w(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(l failure, GeofenceTriggerManager this$0, Exception it) {
        j.h(failure, "$failure");
        j.h(this$0, "this$0");
        j.h(it, "it");
        qb0.a.d("GeofenceTriggerManager", "Register Geofences failed!!: " + xc0.b.g(it));
        a aVar = a.f57349a;
        Context context = this$0.context;
        if (context == null) {
            j.y("context");
            context = null;
        }
        failure.invoke(aVar.b(context, it));
    }

    public final void A() {
        Task<Void> taskRemoveGeofences = r().removeGeofences(p());
        final l<Void, pf0.j> lVar = new l<Void, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$removeAllGeoFences$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Void r12) {
                invoke2(r12);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Void r22) {
                this.this$0.s().e0(this.this$0.registeredPlaceIdList);
                qb0.a.d("GeofenceTriggerManager", "Remove All Geofences succeed!!");
            }
        };
        taskRemoveGeofences.addOnSuccessListener(new OnSuccessListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.b
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                GeofenceTriggerManager.B(lVar, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.c
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                GeofenceTriggerManager.C(exc);
            }
        });
    }

    public final void D(final List<String> placeIds, final yf0.a<pf0.j> success, final l<? super String, pf0.j> failure) {
        j.h(placeIds, "placeIds");
        j.h(success, "success");
        j.h(failure, "failure");
        Task<Void> taskRemoveGeofences = r().removeGeofences(placeIds);
        final l<Void, pf0.j> lVar = new l<Void, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$removeGeofencing$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Void r12) {
                invoke2(r12);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Void r22) {
                this.this$0.s().e0(placeIds);
                qb0.a.d("GeofenceTriggerManager", "Remove Geofences succeed!!: " + xc0.b.g(placeIds));
            }
        };
        taskRemoveGeofences.addOnSuccessListener(new OnSuccessListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.e
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                GeofenceTriggerManager.E(lVar, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.f
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                GeofenceTriggerManager.F(failure, exc);
            }
        });
    }

    public final void t(SmartInfo smartInfo) {
        j.h(smartInfo, "smartInfo");
        q qVarH0 = q.h0(smartInfo);
        final l<SmartInfo, ze0.e> lVar = new l<SmartInfo, ze0.e>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(SmartInfo smartInfo2) {
                j.h(smartInfo2, "smartInfo");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (smartInfo2.getTriggerSetting() == null || smartInfo2.getTriggerSetting().getTerminals() == null) {
                    return ze0.a.e();
                }
                for (SmartTerminalTrigger smartTerminalTrigger : smartInfo2.getTriggerSetting().getTerminals()) {
                    if (smartTerminalTrigger.getPlaceCondition() != null) {
                        Place place = new Place();
                        place.setPlaceId(smartTerminalTrigger.getPlaceCondition().getPlaceId());
                        place.setLatitude(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getLatitude());
                        place.setLongitude(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getLongitude());
                        place.setRadix(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getRadix());
                        place.setName(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getName());
                        place.setVersion(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getVersion());
                        if (smartInfo2.isEnabled()) {
                            if (smartTerminalTrigger.getPlaceCondition().getTerminalIds().contains(com.tplink.libbaseui.base.core.h.f64140b) && !this.this$0.registeredPlaceIdList.contains(smartTerminalTrigger.getPlaceCondition().getPlaceId())) {
                                arrayList.add(place);
                                String eventType = smartTerminalTrigger.getPlaceCondition().getEventType();
                                j.g(eventType, "terminalTrigger.placeCondition.eventType");
                                arrayList2.add(eventType);
                            }
                        } else if (this.this$0.registeredPlaceIdList.contains(place.getPlaceId())) {
                            String placeId = place.getPlaceId();
                            j.g(placeId, "place.placeId");
                            arrayList3.add(placeId);
                        }
                    }
                }
                if (arrayList3.size() != 0) {
                    this.this$0.D(arrayList3, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$1.1
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }
                    }, new l<String, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$1.2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String it) {
                            j.h(it, "it");
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                            invoke2(str);
                            return pf0.j.f86523a;
                        }
                    });
                }
                if (arrayList.size() != 0) {
                    this.this$0.x(arrayList, arrayList2, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$1.3
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }
                    }, new l<String, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$1.4
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String it) {
                            j.h(it, "it");
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                            invoke2(str);
                            return pf0.j.f86523a;
                        }
                    });
                }
                return ze0.a.e();
            }
        };
        qVarH0.T(new df0.l() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return GeofenceTriggerManager.w(lVar, obj);
            }
        }).G(jf0.a.c()).C();
    }

    public final void u(List<? extends SmartInfo> list) {
        if (list == null) {
            return;
        }
        q qVarH0 = q.h0(list);
        final l<List<? extends SmartInfo>, ze0.e> lVar = new l<List<? extends SmartInfo>, ze0.e>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(List<? extends SmartInfo> smartInfoList) {
                j.h(smartInfoList, "smartInfoList");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (SmartInfo smartInfo : smartInfoList) {
                    if (smartInfo.getTriggerSetting() != null && smartInfo.getTriggerSetting().getTerminals() != null) {
                        for (SmartTerminalTrigger smartTerminalTrigger : smartInfo.getTriggerSetting().getTerminals()) {
                            if (smartTerminalTrigger.getPlaceCondition() != null) {
                                Place place = new Place();
                                place.setPlaceId(smartTerminalTrigger.getPlaceCondition().getPlaceId());
                                place.setLatitude(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getLatitude());
                                place.setLongitude(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getLongitude());
                                place.setRadix(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getRadix());
                                place.setName(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getName());
                                place.setVersion(smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getVersion());
                                String placeId = place.getPlaceId();
                                j.g(placeId, "place.placeId");
                                arrayList4.add(placeId);
                                if (smartTerminalTrigger.getPlaceCondition().getTerminalIds().contains(com.tplink.libbaseui.base.core.h.f64140b) && !this.this$0.registeredPlaceIdList.contains(smartTerminalTrigger.getPlaceCondition().getPlaceId())) {
                                    if (smartInfo.isEnabled()) {
                                        if (!this.this$0.registeredPlaceIdList.contains(place.getPlaceId())) {
                                            arrayList.add(place);
                                            String eventType = smartTerminalTrigger.getPlaceCondition().getEventType();
                                            j.g(eventType, "terminalTrigger.placeCondition.eventType");
                                            arrayList2.add(eventType);
                                        }
                                    } else if (this.this$0.registeredPlaceIdList.contains(place.getPlaceId())) {
                                        String placeId2 = place.getPlaceId();
                                        j.g(placeId2, "place.placeId");
                                        arrayList3.add(placeId2);
                                    }
                                }
                            }
                        }
                    }
                }
                for (String str : this.this$0.registeredPlaceIdList) {
                    if (!arrayList4.contains(str)) {
                        arrayList3.add(str);
                    }
                }
                if (arrayList3.size() != 0) {
                    this.this$0.D(arrayList3, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$2.1
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }
                    }, new l<String, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$2.2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String it) {
                            j.h(it, "it");
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ pf0.j invoke(String str2) {
                            invoke2(str2);
                            return pf0.j.f86523a;
                        }
                    });
                }
                if (arrayList.size() != 0) {
                    this.this$0.x(arrayList, arrayList2, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$2.3
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }
                    }, new l<String, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofence$2.4
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String it) {
                            j.h(it, "it");
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ pf0.j invoke(String str2) {
                            invoke2(str2);
                            return pf0.j.f86523a;
                        }
                    });
                }
                return ze0.a.e();
            }
        };
        qVarH0.T(new df0.l() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return GeofenceTriggerManager.v(lVar, obj);
            }
        }).G(jf0.a.c()).C();
    }

    public final void x(final List<? extends Place> places, final List<String> actions, final yf0.a<pf0.j> success, final l<? super String, pf0.j> failure) {
        j.h(places, "places");
        j.h(actions, "actions");
        j.h(success, "success");
        j.h(failure, "failure");
        List<Geofence> listQ = q(places, actions);
        r.a("GeofenceTriggerManager", "Registering geofences -> " + JsonUtils.p(listQ));
        if (!listQ.isEmpty()) {
            Context context = this.context;
            if (context == null) {
                j.y("context");
                context = null;
            }
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                Task<Void> taskAddGeofences = r().addGeofences(o(listQ), p());
                final l<Void, pf0.j> lVar = new l<Void, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager$registerGeofenceList$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(Void r12) {
                        invoke2(r12);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Void r42) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<Place> it = places.iterator();
                        while (it.hasNext()) {
                            String placeId = it.next().getPlaceId();
                            j.g(placeId, "place.placeId");
                            arrayList.add(placeId);
                        }
                        this.s().A(arrayList);
                        qb0.a.d("GeofenceTriggerManager", "Register Geofences succeed!!: " + xc0.b.g(places) + ' ' + xc0.b.g(actions));
                        success.invoke();
                    }
                };
                taskAddGeofences.addOnSuccessListener(new OnSuccessListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.h
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        GeofenceTriggerManager.y(lVar, obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.management.i
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        GeofenceTriggerManager.z(failure, this, exc);
                    }
                });
            }
        }
    }
}
