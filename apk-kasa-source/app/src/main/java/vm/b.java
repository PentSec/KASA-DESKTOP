package vm;

import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.DBUtils;
import com.tplinkra.db.android.DatabaseManager;
import com.tplinkra.db.android.dao.LocationV2DAO;
import com.tplinkra.db.android.model.LocalDBLocation;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.impl.CreateLocationRequest;
import com.tplinkra.iot.authentication.impl.CreateLocationResponse;
import com.tplinkra.iot.authentication.impl.RetrieveLocationRequest;
import com.tplinkra.iot.authentication.impl.RetrieveLocationResponse;
import com.tplinkra.iot.authentication.impl.UpdateLocationRequest;
import com.tplinkra.iot.authentication.impl.UpdateLocationResponse;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.exceptions.IOTException;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.network.response.ResponseHandler;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.apache.commons.lang.ObjectUtils;

/* JADX INFO: compiled from: LocationClient.java */
/* JADX INFO: loaded from: classes3.dex */
class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f91655d = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DatabaseManager f91656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationV2DAO f91657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ExecutorService f91658c;

    /* JADX INFO: compiled from: LocationClient.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IOTRequest f91659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ResponseHandler f91660b;

        a(IOTRequest iOTRequest, ResponseHandler responseHandler) {
            this.f91659a = iOTRequest;
            this.f91660b = responseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f91660b.handle(b.this.d(this.f91659a));
            } catch (Exception e11) {
                this.f91660b.handle(this.f91659a.clone(e11));
            }
        }
    }

    b(DatabaseManager databaseManager, ExecutorService executorService) {
        this.f91656a = databaseManager;
        this.f91657b = databaseManager.getLocationV2DAO();
        this.f91658c = executorService;
    }

    private boolean c(@NonNull LocalDBLocation localDBLocation, @NonNull LocalDBLocation localDBLocation2) {
        return (ObjectUtils.e(localDBLocation.getTimezoneId(), localDBLocation2.getTimezoneId()) || ObjectUtils.e(localDBLocation.getLatitude(), localDBLocation2.getLatitude()) || ObjectUtils.e(localDBLocation.getLongitude(), localDBLocation2.getLongitude()) || ObjectUtils.e(localDBLocation.getAwayHomeStatus(), localDBLocation2.getAwayHomeStatus()) || ObjectUtils.e(localDBLocation.getAwayHomeStatusSource(), localDBLocation2.getAwayHomeStatusSource()) || ObjectUtils.e(localDBLocation.getHomeSettings(), localDBLocation2.getHomeSettings()) || ObjectUtils.e(localDBLocation.getAwaySettings(), localDBLocation2.getAwaySettings())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IOTResponse d(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "updateLocation":
                return p(iOTRequest);
            case "createLocation":
                return b(iOTRequest);
            case "retrieveLocation":
                return n(iOTRequest);
            default:
                return null;
        }
    }

    private <REQ extends Request, RES extends Response> IOTResponse<RES> f(IOTRequest<REQ> iOTRequest) {
        return ClientFactory.getAuthenticationClient().invoke(iOTRequest);
    }

    private boolean g(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) ? false : true;
    }

    private boolean h(Location location) {
        return i.c(location) || i.d(location);
    }

    @NonNull
    private List<LocalDBLocation> i() {
        List<LocalDBLocation> list;
        ArrayList arrayList = new ArrayList();
        Paginator paginator = new Paginator();
        paginator.setPageSize(100L);
        paginator.setFrom(0L);
        SortBy sortBy = new SortBy();
        sortBy.setKey("updatedOn");
        sortBy.setValue(NotificationMsgParam.MessageQueryDirection.DESC);
        try {
            list = this.f91657b.list(paginator, arrayList, sortBy);
        } catch (SQLException e11) {
            e11.printStackTrace();
            list = null;
        }
        return list == null ? Collections.emptyList() : list;
    }

    private boolean j(LocalDBLocation localDBLocation, LocalDBLocation localDBLocation2) {
        Date updatedOn = localDBLocation.getUpdatedOn();
        Date updatedOn2 = localDBLocation2.getUpdatedOn();
        if (updatedOn2 == null || updatedOn == null) {
            return true;
        }
        return updatedOn2.before(updatedOn) ? !c(localDBLocation, localDBLocation2) : updatedOn2.compareTo(updatedOn) > 0;
    }

    private void k(LocalDBLocation localDBLocation) {
        l(localDBLocation, false, false, false);
    }

    private void l(LocalDBLocation localDBLocation, boolean z11, boolean z12, boolean z13) {
        Long id2 = localDBLocation.getId();
        try {
            if (!this.f91657b.exists(id2)) {
                List<LocalDBLocation> listI = i();
                if (!listI.isEmpty()) {
                    this.f91657b.delete(listI.get(0).getId());
                }
                this.f91657b.create(localDBLocation);
                return;
            }
            boolean zJ = j(this.f91657b.get(id2), localDBLocation);
            boolean z14 = z11 || z12 || z13;
            if (zJ || z14) {
                if (z14) {
                    this.f91657b.update(localDBLocation, z11, z12, z13);
                } else {
                    this.f91657b.update(localDBLocation);
                }
            }
        } catch (Exception e11) {
            throw IOTUtils.W(e11, ErrorConstants.DB_GENERAL_ERROR);
        }
    }

    private IOTResponse o(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg();
        Exception exception = iOTResponse.getException();
        if (TextUtils.a(msg) && exception != null) {
            r.b(f91655d, Log.getStackTraceString(exception));
        } else if (!TextUtils.a(msg)) {
            r.b(f91655d, msg);
        }
        if (exception == null) {
            iOTResponse.setException(new IOTException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), "Cloud request failed"));
        }
        return iOTResponse;
    }

    public IOTResponse<CreateLocationResponse> b(IOTRequest<CreateLocationRequest> iOTRequest) {
        try {
            IOTContextImpl iotContext = iOTRequest.getIotContext();
            if (iotContext == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext");
            }
            if (iotContext.getUserContext() == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext.userContext");
            }
            IOTResponse iOTResponseF = f(iOTRequest);
            if (g(iOTResponseF)) {
                return iOTRequest.clone(IOTUtils.W(o(iOTResponseF).getException(), ErrorConstants.IOT_GENERAL_EXCEPTION));
            }
            CreateLocationResponse createLocationResponse = (CreateLocationResponse) iOTResponseF.getData();
            Location location = createLocationResponse.getLocation();
            if (location == null) {
                return iOTRequest.clone(new IOTException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), "Cloud request failed"));
            }
            k(DBUtils.convert(location));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, createLocationResponse);
        } catch (Exception e11) {
            r.b(f91655d, Log.getStackTraceString(e11));
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }

    public void e(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        this.f91658c.submit(new a(iOTRequest, responseHandler));
    }

    public IOTResponse<RetrieveLocationResponse> m(IOTRequest<RetrieveLocationRequest> iOTRequest) {
        try {
            IOTResponse<RetrieveLocationResponse> iOTResponseF = f(iOTRequest);
            if (iOTResponseF.getStatus() == IOTResponseStatus.SUCCESS) {
                Location location = iOTResponseF.getData().getLocation();
                if (h(location)) {
                    LocalDBLocation localDBLocationConvert = DBUtils.convert(location);
                    l(localDBLocationConvert, android.text.TextUtils.isEmpty(localDBLocationConvert.getAwaySettings()), android.text.TextUtils.isEmpty(localDBLocationConvert.getHomeSettings()), android.text.TextUtils.isEmpty(localDBLocationConvert.getAwayHomeStatus()));
                }
            }
            return iOTResponseF;
        } catch (Exception e11) {
            r.b(f91655d, Log.getStackTraceString(e11));
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }

    public IOTResponse<RetrieveLocationResponse> n(IOTRequest<RetrieveLocationRequest> iOTRequest) {
        LocalDBLocation byAccountId;
        try {
            IOTResponse iOTResponseF = f(iOTRequest);
            IOTResponseStatus status = iOTResponseF.getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (status == iOTResponseStatus) {
                Location location = ((RetrieveLocationResponse) iOTResponseF.getData()).getLocation();
                if (h(location)) {
                    LocalDBLocation localDBLocationConvert = DBUtils.convert(location);
                    l(localDBLocationConvert, android.text.TextUtils.isEmpty(localDBLocationConvert.getAwaySettings()), android.text.TextUtils.isEmpty(localDBLocationConvert.getHomeSettings()), android.text.TextUtils.isEmpty(localDBLocationConvert.getAwayHomeStatus()));
                }
            }
            RetrieveLocationResponse retrieveLocationResponse = new RetrieveLocationResponse();
            IOTContextImpl iotContext = iOTRequest.getIotContext();
            if (iotContext == null || iotContext.getUserContext() == null) {
                throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Location not found");
            }
            if (iotContext.getUserContext().getAccountId() != null) {
                byAccountId = this.f91657b.getByAccountId(iotContext.getUserContext().getAccountId());
            } else {
                List<LocalDBLocation> listI = i();
                byAccountId = !listI.isEmpty() ? listI.get(0) : null;
            }
            if (byAccountId == null) {
                throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.DB_OBJECT_NOT_FOUND), "Location not found");
            }
            retrieveLocationResponse.setLocation(DBUtils.convert(byAccountId));
            return iOTRequest.clone(iOTResponseStatus, retrieveLocationResponse);
        } catch (Exception e11) {
            r.b(f91655d, Log.getStackTraceString(e11));
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }

    public IOTResponse<UpdateLocationResponse> p(IOTRequest<UpdateLocationRequest> iOTRequest) {
        try {
            IOTContextImpl iotContext = iOTRequest.getIotContext();
            if (iotContext == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext");
            }
            if (iotContext.getUserContext() == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext.userContext");
            }
            IOTResponse iOTResponseF = f(iOTRequest);
            if (g(iOTResponseF)) {
                return iOTRequest.clone(IOTUtils.W(o(iOTResponseF).getException(), ErrorConstants.IOT_GENERAL_EXCEPTION));
            }
            UpdateLocationResponse updateLocationResponse = (UpdateLocationResponse) iOTResponseF.getData();
            Location location = updateLocationResponse.getLocation();
            if (location == null) {
                return iOTRequest.clone(new IOTException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), "Cloud request failed"));
            }
            LocalDBLocation localDBLocationConvert = DBUtils.convert(location);
            UpdateLocationRequest updateLocationRequest = (UpdateLocationRequest) iOTRequest.getData();
            boolean zO = Utils.O(updateLocationRequest.getDeleteAwaySettings(), false);
            boolean zO2 = Utils.O(updateLocationRequest.getDeleteHomeSettings(), false);
            boolean zO3 = Utils.O(updateLocationRequest.getDeleteHomeAwayStatus(), false);
            if (zO || zO2) {
                l(localDBLocationConvert, zO, zO2, zO3);
            } else {
                k(localDBLocationConvert);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, updateLocationResponse);
        } catch (Exception e11) {
            r.b(f91655d, Log.getStackTraceString(e11));
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }
}
