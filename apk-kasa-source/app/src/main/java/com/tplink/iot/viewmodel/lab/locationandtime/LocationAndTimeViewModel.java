package com.tplink.iot.viewmodel.lab.locationandtime;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.impl.RetrieveLocationResponse;
import com.tplinkra.iot.authentication.model.Location;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import vm.e;
import vm.h;
import x7.i;

/* JADX INFO: compiled from: LocationAndTimeViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\u0004R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0011\u001a\u0004\b&\u0010'R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070)8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R#\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020)8\u0006¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b5\u0010-R#\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020)8\u0006¢\u0006\f\n\u0004\b7\u0010+\u001a\u0004\b8\u0010-R#\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000203020)8\u0006¢\u0006\f\n\u0004\b:\u0010+\u001a\u0004\b;\u0010-¨\u0006A"}, d2 = {"Lcom/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplinkra/iot/authentication/model/Location;", "v", "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "F", "", "timeZoneId", "I", "", "lat", "lon", "H", "G", "Lx7/i;", "a", "Lpf0/f;", "s", "()Lx7/i;", "app", "Lvm/f;", "b", "y", "()Lvm/f;", "locationRepository", "Lvm/h;", "c", "z", "()Lvm/h;", "locationServicesProvider", "Lcom/tplink/hellotp/model/AppSettingsManager;", "d", "u", "()Lcom/tplink/hellotp/model/AppSettingsManager;", "appSettingsManager", "Lcom/tplink/hellotp/model/AppManager;", "e", "t", "()Lcom/tplink/hellotp/model/AppManager;", "appManager", "Landroidx/lifecycle/MutableLiveData;", "f", "Landroidx/lifecycle/MutableLiveData;", "w", "()Landroidx/lifecycle/MutableLiveData;", "locationLiveData", "g", "C", "timeZoneLiveData", "Lr10/b;", "", "i", "D", "updateTimeZoneEventLiveData", "k", "B", "syncLocationEventLiveData", "o", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "setLocationManuallyEventLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LocationAndTimeViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f app;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f locationRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f locationServicesProvider;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f appSettingsManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f appManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Location> locationLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> timeZoneLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<r10.b<Boolean>> updateTimeZoneEventLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<r10.b<Boolean>> syncLocationEventLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<r10.b<Boolean>> setLocationManuallyEventLiveData;

    /* JADX INFO: compiled from: LocationAndTimeViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel$b", "Lvm/e;", "Landroid/location/Location;", FirebaseAnalytics.Param.LOCATION, "Lpf0/j;", "onLocationChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends e {

        /* JADX INFO: compiled from: LocationAndTimeViewModel.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel$b$a", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ LocationAndTimeViewModel f61697c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Location f61698d;

            a(LocationAndTimeViewModel locationAndTimeViewModel, Location location) {
                this.f61697c = locationAndTimeViewModel;
                this.f61698d = location;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse<?> iOTResponse) {
                try {
                    this.f61697c.u().j(this.f61697c.t().getSavedDevices(), this.f61698d, null);
                } catch (UnknownDeviceException e11) {
                    e11.printStackTrace();
                }
                this.f61697c.B().postValue(new r10.b<>(Boolean.TRUE));
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse<?> iotResponse) {
                j.h(iotResponse, "iotResponse");
                this.f61697c.B().postValue(new r10.b<>(Boolean.FALSE));
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse<?> iOTResponse) {
                this.f61697c.B().postValue(new r10.b<>(Boolean.FALSE));
            }
        }

        b() {
        }

        @Override // vm.e, android.location.LocationListener
        public void onLocationChanged(android.location.Location location) {
            j.h(location, "location");
            Location location2 = new Location();
            location2.setLatitude(Double.valueOf(location.getLatitude()));
            location2.setLongitude(Double.valueOf(location.getLongitude()));
            LocationAndTimeViewModel.this.y().e(location2, new a(LocationAndTimeViewModel.this, location2));
        }
    }

    /* JADX INFO: compiled from: LocationAndTimeViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            LocationAndTimeViewModel.this.A().postValue(new r10.b<>(Boolean.TRUE));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            LocationAndTimeViewModel.this.A().postValue(new r10.b<>(Boolean.FALSE));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            LocationAndTimeViewModel.this.A().postValue(new r10.b<>(Boolean.FALSE));
        }
    }

    /* JADX INFO: compiled from: LocationAndTimeViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel$d", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f61701d;

        d(String str) {
            this.f61701d = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            LocationAndTimeViewModel.this.D().postValue(new r10.b<>(Boolean.TRUE));
            LocationAndTimeViewModel.this.C().postValue(this.f61701d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            LocationAndTimeViewModel.this.D().postValue(new r10.b<>(Boolean.FALSE));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            LocationAndTimeViewModel.this.D().postValue(new r10.b<>(Boolean.FALSE));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationAndTimeViewModel(Application application) {
        super(application);
        j.h(application, "application");
        this.app = kotlin.b.b(new yf0.a<i>() { // from class: com.tplink.iot.viewmodel.lab.locationandtime.LocationAndTimeViewModel$app$2
            @Override // yf0.a
            public final i invoke() {
                return i.u();
            }
        });
        this.locationRepository = kotlin.b.b(new yf0.a<vm.f>() { // from class: com.tplink.iot.viewmodel.lab.locationandtime.LocationAndTimeViewModel$locationRepository$2
            {
                super(0);
            }

            @Override // yf0.a
            public final vm.f invoke() {
                return this.this$0.s().i().a();
            }
        });
        this.locationServicesProvider = kotlin.b.b(new yf0.a<h>() { // from class: com.tplink.iot.viewmodel.lab.locationandtime.LocationAndTimeViewModel$locationServicesProvider$2
            {
                super(0);
            }

            @Override // yf0.a
            public final h invoke() {
                return this.this$0.s().i().b();
            }
        });
        this.appSettingsManager = kotlin.b.b(new yf0.a<AppSettingsManager>() { // from class: com.tplink.iot.viewmodel.lab.locationandtime.LocationAndTimeViewModel$appSettingsManager$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final AppSettingsManager invoke() {
                return this.this$0.s().d();
            }
        });
        this.appManager = kotlin.b.b(new yf0.a<AppManager>() { // from class: com.tplink.iot.viewmodel.lab.locationandtime.LocationAndTimeViewModel$appManager$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final AppManager invoke() {
                return this.this$0.s().c();
            }
        });
        this.locationLiveData = new MutableLiveData<>();
        this.timeZoneLiveData = new MutableLiveData<>();
        this.updateTimeZoneEventLiveData = new MutableLiveData<>();
        this.syncLocationEventLiveData = new MutableLiveData<>();
        this.setLocationManuallyEventLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i s() {
        Object value = this.app.getValue();
        j.g(value, "<get-app>(...)");
        return (i) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppManager t() {
        Object value = this.appManager.getValue();
        j.g(value, "<get-appManager>(...)");
        return (AppManager) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppSettingsManager u() {
        Object value = this.appSettingsManager.getValue();
        j.g(value, "<get-appSettingsManager>(...)");
        return (AppSettingsManager) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final vm.f y() {
        Object value = this.locationRepository.getValue();
        j.g(value, "<get-locationRepository>(...)");
        return (vm.f) value;
    }

    private final h z() {
        Object value = this.locationServicesProvider.getValue();
        j.g(value, "<get-locationServicesProvider>(...)");
        return (h) value;
    }

    public final MutableLiveData<r10.b<Boolean>> A() {
        return this.setLocationManuallyEventLiveData;
    }

    public final MutableLiveData<r10.b<Boolean>> B() {
        return this.syncLocationEventLiveData;
    }

    public final MutableLiveData<String> C() {
        return this.timeZoneLiveData;
    }

    public final MutableLiveData<r10.b<Boolean>> D() {
        return this.updateTimeZoneEventLiveData;
    }

    public final void E() {
        this.locationLiveData.postValue(y().g());
        y().h(new a());
    }

    public final void F() {
        this.timeZoneLiveData.postValue(y().j());
    }

    public final void G() {
        z().s().a(new b()).b();
    }

    public final void H(double d11, double d12) {
        Location location = new Location();
        location.setLatitude(Double.valueOf(d11));
        location.setLongitude(Double.valueOf(d12));
        y().e(location, new c());
    }

    public final void I(String timeZoneId) {
        j.h(timeZoneId, "timeZoneId");
        try {
            s().d().l(s().c().getSavedDevices(), timeZoneId, new d(timeZoneId));
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    public final Location v() {
        return y().g();
    }

    public final MutableLiveData<Location> w() {
        return this.locationLiveData;
    }

    /* JADX INFO: compiled from: LocationAndTimeViewModel.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/viewmodel/lab/locationandtime/LocationAndTimeViewModel$a", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "h", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            Object data = iotResponse.getData();
            j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.authentication.impl.RetrieveLocationResponse");
            LocationAndTimeViewModel.this.w().postValue(((RetrieveLocationResponse) data).getLocation());
            LocationAndTimeViewModel.this.C().postValue(LocationAndTimeViewModel.this.y().j());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            if (td0.c.q(iOTResponse)) {
                return;
            }
            LocationAndTimeViewModel.this.w().postValue(LocationAndTimeViewModel.this.y().g());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
        }
    }
}
