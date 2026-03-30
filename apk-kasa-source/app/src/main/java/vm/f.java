package vm;

import android.location.Location;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.DBUtils;
import com.tplinkra.db.android.DatabaseManager;
import com.tplinkra.db.android.dao.LocationV2DAO;
import com.tplinkra.db.android.model.LocalDBLocation;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.impl.CreateLocationRequest;
import com.tplinkra.iot.authentication.impl.CreateLocationResponse;
import com.tplinkra.iot.authentication.impl.RetrieveLocationRequest;
import com.tplinkra.iot.authentication.impl.RetrieveLocationResponse;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.common.TimeZone;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.network.response.ResponseHandler;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LocationRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f91664e = "f";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DatabaseManager f91665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f91666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final vm.b f91667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LocationV2DAO f91668d;

    /* JADX INFO: compiled from: LocationRepository.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(f.f91664e, "onComplete create location");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(f.f91664e, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(f.f91664e, "onFailed to create location");
        }
    }

    /* JADX INFO: compiled from: LocationRepository.java */
    class b extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppSettingsManager f91670b;

        b(AppSettingsManager appSettingsManager) {
            this.f91670b = appSettingsManager;
        }

        @Override // vm.e, android.location.LocationListener
        public void onLocationChanged(Location location) {
            com.tplinkra.iot.authentication.model.Location location2 = new com.tplinkra.iot.authentication.model.Location();
            location2.setLatitude(Double.valueOf(location.getLatitude()));
            location2.setLongitude(Double.valueOf(location.getLongitude()));
            this.f91670b.j(x7.i.u().c().getSavedDevices(), location2, null);
            location2.setTimezoneId(new TimeZoneInfo(x7.i.e()).getTimezoneId());
            f.this.d(location2);
        }
    }

    public f(DatabaseManager databaseManager, zd0.a aVar, vm.b bVar) {
        this.f91665a = databaseManager;
        this.f91666b = aVar;
        this.f91667c = bVar;
        this.f91668d = databaseManager.getLocationV2DAO();
    }

    @NonNull
    private <REQ extends Request> IOTRequest<REQ> b(REQ req) {
        return new IOTRequest<>(ContextFactory.b(td0.c.o(this.f91666b), null), req);
    }

    private void c(LocalDBLocation localDBLocation, LocalDBLocation localDBLocation2) {
        localDBLocation2.setAccountId(localDBLocation.getAccountId());
        localDBLocation2.setLocationIndex(localDBLocation.getLocationIndex());
        localDBLocation2.setAlias(localDBLocation.getAlias());
        localDBLocation2.setTimezoneId(localDBLocation.getTimezoneId());
        localDBLocation2.setLatitude(localDBLocation.getLatitude());
        localDBLocation2.setLongitude(localDBLocation.getLongitude());
        localDBLocation2.setAwayHomeStatus(localDBLocation.getAwayHomeStatus());
        localDBLocation2.setAwayHomeStatusUpdatedOn(localDBLocation.getAwayHomeStatusUpdatedOn());
        localDBLocation2.setAwayHomeStatusSource(localDBLocation.getAwayHomeStatusSource());
        localDBLocation2.setAwaySettings(localDBLocation.getAwaySettings());
        localDBLocation2.setHomeSettings(localDBLocation.getHomeSettings());
    }

    @NonNull
    private List<LocalDBLocation> l() {
        List<LocalDBLocation> list;
        ArrayList arrayList = new ArrayList();
        Paginator paginator = new Paginator();
        paginator.setPageSize(100L);
        paginator.setFrom(0L);
        SortBy sortBy = new SortBy();
        sortBy.setKey("updatedOn");
        sortBy.setValue(NotificationMsgParam.MessageQueryDirection.DESC);
        try {
            list = this.f91668d.list(paginator, arrayList, sortBy);
        } catch (SQLException e11) {
            e11.printStackTrace();
            list = null;
        }
        return list == null ? Collections.emptyList() : list;
    }

    private com.google.gson.j n(String str) {
        try {
            return Utils.s0(ch0.d.j(TimeZone.class.getClassLoader().getResourceAsStream(str)));
        } catch (Exception e11) {
            r.b(f91664e, Log.getStackTraceString(e11));
            return null;
        }
    }

    @Nullable
    private com.tplinkra.iot.authentication.model.Location o(com.tplinkra.iot.authentication.model.Location location) {
        if (location == null) {
            r.b(f91664e, "Null Location provided");
            return null;
        }
        try {
            List<LocalDBLocation> listL = l();
            boolean z11 = true;
            boolean z12 = !listL.isEmpty();
            LocalDBLocation localDBLocationConvert = DBUtils.convert(p(location));
            if (z12) {
                LocalDBLocation localDBLocation = listL.get(0);
                c(localDBLocationConvert, localDBLocation);
                this.f91668d.update(localDBLocation);
            } else {
                if (localDBLocationConvert.getId() != null) {
                    z11 = false;
                }
                if (z11) {
                    localDBLocationConvert.setId(0L);
                }
                this.f91668d.create(localDBLocationConvert);
            }
            return g();
        } catch (SQLException e11) {
            r.b(f91664e, Log.getStackTraceString(e11));
            return location;
        }
    }

    private com.tplinkra.iot.authentication.model.Location p(com.tplinkra.iot.authentication.model.Location location) {
        TimeZone timeZoneFromValue;
        String timezoneId = location.getTimezoneId();
        if (!TextUtils.isEmpty(timezoneId) && (timeZoneFromValue = TimeZone.fromValue(timezoneId)) != null) {
            location.setTimezoneId(TimeZone.resolveStandardIdFromTimeZone(timeZoneFromValue));
        }
        return location;
    }

    private void q() {
        com.tplinkra.iot.authentication.model.Location locationG = g();
        if (locationG != null) {
            com.tplinkra.iot.authentication.model.Location locationP = p(locationG);
            CreateLocationRequest createLocationRequest = new CreateLocationRequest();
            createLocationRequest.setLocation(locationP);
            this.f91667c.b(b(createLocationRequest));
            return;
        }
        h hVarB = x7.i.u().i().b();
        if (hVarB.k()) {
            hVarB.s().d().a(new b(x7.i.u().d())).b();
        }
    }

    public void d(com.tplinkra.iot.authentication.model.Location location) {
        e(location, new a());
    }

    public void e(com.tplinkra.iot.authentication.model.Location location, ResponseHandler responseHandler) {
        CreateLocationRequest createLocationRequest = new CreateLocationRequest();
        IOTRequest iOTRequestB = b(createLocationRequest);
        if (location == null) {
            if (responseHandler != null) {
                responseHandler.handle(iOTRequestB.clone(IOTResponseStatus.ERROR, new CreateLocationResponse()));
                return;
            }
            return;
        }
        createLocationRequest.setLocation(p(location));
        if (this.f91666b.c0()) {
            this.f91667c.e(iOTRequestB, responseHandler);
            return;
        }
        com.tplinkra.iot.authentication.model.Location locationO = o(location);
        if (responseHandler != null) {
            CreateLocationResponse createLocationResponse = new CreateLocationResponse();
            createLocationResponse.setLocation(locationO);
            responseHandler.handle(iOTRequestB.clone(IOTResponseStatus.SUCCESS, createLocationResponse));
        }
    }

    public void f() {
        this.f91668d.deleteAll();
        try {
            this.f91665a.getLocationDAO().removeAll();
        } catch (Exception e11) {
            r.b(f91664e, Log.getStackTraceString(e11));
        }
    }

    @Nullable
    public com.tplinkra.iot.authentication.model.Location g() {
        List<LocalDBLocation> listEmptyList;
        ArrayList arrayList = new ArrayList();
        Paginator paginator = new Paginator();
        paginator.setPageSize(100L);
        paginator.setFrom(0L);
        SortBy sortBy = new SortBy();
        sortBy.setKey("updatedOn");
        sortBy.setValue(NotificationMsgParam.MessageQueryDirection.DESC);
        try {
            listEmptyList = this.f91668d.list(paginator, arrayList, sortBy);
        } catch (SQLException e11) {
            e11.printStackTrace();
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return null;
        }
        return DBUtils.convert(listEmptyList.get(0));
    }

    public void h(ResponseHandler responseHandler) {
        IOTRequest iOTRequestB = b(new RetrieveLocationRequest());
        if (!this.f91666b.c0() && responseHandler != null) {
            RetrieveLocationResponse retrieveLocationResponse = new RetrieveLocationResponse();
            retrieveLocationResponse.setLocation(g());
            responseHandler.handle(iOTRequestB.clone(IOTResponseStatus.SUCCESS, retrieveLocationResponse));
        }
        this.f91667c.e(iOTRequestB, responseHandler);
    }

    @WorkerThread
    public IOTResponse<RetrieveLocationResponse> i() {
        return this.f91667c.m(b(new RetrieveLocationRequest()));
    }

    @Nullable
    public String j() {
        com.tplinkra.iot.authentication.model.Location locationG = g();
        if (i.d(locationG)) {
            return locationG.getTimezoneId();
        }
        return null;
    }

    @WorkerThread
    public void k() {
        IOTResponse<RetrieveLocationResponse> iOTResponseI = i();
        if (iOTResponseI.getStatus() == IOTResponseStatus.SUCCESS) {
            com.tplinkra.iot.authentication.model.Location location = iOTResponseI.getData().getLocation();
            if (i.c(location) || i.d(location)) {
                return;
            }
            q();
        }
    }

    public List<k> m() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, com.google.gson.h> entry : n("timezone_id.json").entrySet()) {
            com.google.gson.j jVarF = entry.getValue().f();
            arrayList.add(new k(entry.getKey(), Utils.W(jVarF, AppMeasurementSdk.ConditionalUserProperty.NAME), Utils.W(jVarF, "offset"), Utils.R(jVarF, "dst"), Utils.W(jVarF, FirebaseAnalytics.Param.INDEX)));
        }
        return arrayList;
    }
}
