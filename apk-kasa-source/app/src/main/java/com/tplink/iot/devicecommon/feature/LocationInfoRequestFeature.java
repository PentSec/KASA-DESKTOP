package com.tplink.iot.devicecommon.feature;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationInfoRequestFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0007J\b\u0010\u0006\u001a\u00020\u0002H\u0007J\b\u0010\u0007\u001a\u00020\u0002H\u0007R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR(\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LocationInfoRequestFeature;", "Landroidx/lifecycle/LifecycleObserver;", "Lpf0/j;", "g", "d", "onResume", "onStop", "onDestroy", "Lio/reactivex/disposables/b;", "a", "Lio/reactivex/disposables/b;", "mLocationDisposable", "", "<set-?>", "b", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "longitude", "c", "e", "latitude", "Landroidx/lifecycle/LifecycleOwner;", "owner", "<init>", "(Landroidx/lifecycle/LifecycleOwner;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LocationInfoRequestFeature implements LifecycleObserver {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mLocationDisposable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Integer longitude;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Integer latitude;

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.LocationInfoRequestFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocationInfoRequestFeature.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LocationInfoRequestFeature$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/tplink/iot/devicecommon/feature/LocationInfoRequestFeature;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final LocationInfoRequestFeature a(LifecycleOwner owner) {
            kotlin.jvm.internal.j.h(owner, "owner");
            return new LocationInfoRequestFeature(owner);
        }

        private Companion() {
        }
    }

    public LocationInfoRequestFeature(LifecycleOwner owner) {
        kotlin.jvm.internal.j.h(owner, "owner");
        owner.getLifecycle().addObserver(this);
    }

    private final void d() {
        io.reactivex.disposables.b bVar = this.mLocationDisposable;
        if (bVar != null) {
            com.tplink.iot.Utils.extension.m.a(bVar);
        }
        this.mLocationDisposable = null;
    }

    private final void g() {
        ze0.q<DeviceLocationInfo> qVarG = m00.c.h().g(5000L);
        final yf0.l<DeviceLocationInfo, pf0.j> lVar = new yf0.l<DeviceLocationInfo, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LocationInfoRequestFeature$initLongitudeLatitudeListener$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DeviceLocationInfo deviceLocationInfo) {
                invoke2(deviceLocationInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceLocationInfo deviceLocationInfo) {
                if (deviceLocationInfo.getLongitude() == null || deviceLocationInfo.getLatitude() == null) {
                    return;
                }
                this.this$0.longitude = deviceLocationInfo.getLongitude();
                this.this$0.latitude = deviceLocationInfo.getLatitude();
            }
        };
        this.mLocationDisposable = qVarG.G(new df0.g() { // from class: com.tplink.iot.devicecommon.feature.p
            @Override // df0.g
            public final void accept(Object obj) {
                LocationInfoRequestFeature.h(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final LocationInfoRequestFeature i(LifecycleOwner lifecycleOwner) {
        return INSTANCE.a(lifecycleOwner);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getLongitude() {
        return this.longitude;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        d();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.longitude == null && this.latitude == null) {
            g();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        d();
    }
}
