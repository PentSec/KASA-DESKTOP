package aa;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.exceptions.IOTException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.notifications.AbstractNotifications;
import com.tplinkra.notifications.impl.CreateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.CreateNotificationSettingsResponse;
import com.tplinkra.notifications.impl.DeleteNotificationSettingsRequest;
import com.tplinkra.notifications.impl.DeleteNotificationSettingsResponse;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsRequest;
import com.tplinkra.notifications.impl.RetrieveNotificationSettingsResponse;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsRequest;
import com.tplinkra.notifications.impl.UpdateNotificationSettingsResponse;
import com.tplinkra.notifications.model.DeviceSetting;
import com.tplinkra.notifications.model.NotificationSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: LocalSettings.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends AbstractNotifications {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final SDKLogger f182e = SDKLogger.v(b.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudClient f184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, NotificationSetting> f185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Lock f186d;

    /* JADX INFO: compiled from: LocalSettings.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IOTRequest f187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ResponseHandler f188b;

        a(IOTRequest iOTRequest, ResponseHandler responseHandler) {
            this.f187a = iOTRequest;
            this.f188b = responseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f188b.handle(b.this.invoke(this.f187a));
            } catch (Exception e11) {
                this.f188b.handle(this.f187a.clone(e11));
            }
        }
    }

    public b(MessageBroker messageBroker) {
        super(messageBroker);
        this.f186d = new ReentrantLock();
        this.f183a = Executors.newSingleThreadScheduledExecutor();
        this.f184b = ClientFactory.getNotificationsClient();
        this.f185c = new ConcurrentHashMap();
    }

    private boolean isCloudRequestFailed(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) ? false : true;
    }

    private void j(IOTRequest iOTRequest) {
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        IOTUtils.b(iotContext, "iotContext");
        IOTUtils.b(iotContext.getUserContext(), "iotContext.userContext");
    }

    private boolean k(@Nullable NotificationSetting notificationSetting, String str) {
        DeviceSetting device;
        List<String> deviceIds;
        if (notificationSetting == null || (device = notificationSetting.getDevice()) == null || (deviceIds = device.getDeviceIds()) == null || deviceIds.isEmpty()) {
            return false;
        }
        return deviceIds.contains(str);
    }

    @NonNull
    private List<NotificationSetting> n(String str) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, NotificationSetting> entry : this.f185c.entrySet()) {
            if (k(entry.getValue(), str)) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    private Map<String, NotificationSetting> o() {
        return this.f185c;
    }

    private IOTResponse sanitizeAndLogCloudErrorResponse(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg() != null ? iOTResponse.getMsg() : "Cloud request failed";
        Exception exception = iOTResponse.getException();
        Integer numValueOf = Integer.valueOf(iOTResponse.getErrorCode() != null ? iOTResponse.getErrorCode().intValue() : ErrorConstants.IOT_GENERAL_EXCEPTION);
        if (TextUtils.isEmpty(msg) && exception != null) {
            f182e.n(exception.getMessage(), exception);
        } else if (!TextUtils.isEmpty(msg)) {
            f182e.m(msg);
        }
        if (exception == null) {
            iOTResponse.setException(new IOTException(numValueOf, msg));
        }
        return iOTResponse;
    }

    @Override // com.tplinkra.notifications.AbstractNotifications
    public IOTResponse<CreateNotificationSettingsResponse> d(IOTRequest<CreateNotificationSettingsRequest> iOTRequest) {
        try {
            j(iOTRequest);
            IOTUtils.b(((CreateNotificationSettingsRequest) iOTRequest.getData()).getSettings(), "notificationSetting in create");
            try {
                this.f186d.lock();
                IOTResponse iOTResponseInvoke = this.f184b.invoke(iOTRequest);
                if (isCloudRequestFailed(iOTResponseInvoke)) {
                    return iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException()));
                }
                List<NotificationSetting> settings = ((CreateNotificationSettingsResponse) iOTResponseInvoke.getData()).getSettings();
                if (settings != null) {
                    for (NotificationSetting notificationSetting : settings) {
                        this.f185c.put(notificationSetting.getId(), notificationSetting);
                    }
                }
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, (CreateNotificationSettingsResponse) iOTResponseInvoke.getData());
            } finally {
                this.f186d.unlock();
            }
        } catch (Exception e11) {
            f182e.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.notifications.AbstractNotifications
    public IOTResponse<DeleteNotificationSettingsResponse> e(IOTRequest<DeleteNotificationSettingsRequest> iOTRequest) {
        try {
            j(iOTRequest);
            DeleteNotificationSettingsRequest deleteNotificationSettingsRequest = (DeleteNotificationSettingsRequest) iOTRequest.getData();
            DeviceSetting device = deleteNotificationSettingsRequest.getDevice();
            List<String> ids = deleteNotificationSettingsRequest.getIds();
            boolean z11 = true;
            boolean z12 = false;
            boolean z13 = (ids == null || ids.isEmpty()) ? false : true;
            if (device != null) {
                if (device.getDeviceIds() == null || device.getDeviceIds().isEmpty()) {
                    z11 = false;
                }
                z12 = z11;
            }
            if (!z12) {
                IOTUtils.b(ids, "notificationSetting id in delete");
            }
            try {
                this.f186d.lock();
                IOTResponse iOTResponseInvoke = this.f184b.invoke(iOTRequest);
                if (isCloudRequestFailed(iOTResponseInvoke)) {
                    return iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException()));
                }
                if (z13) {
                    Iterator<String> it = ids.iterator();
                    while (it.hasNext()) {
                        this.f185c.remove(it.next());
                    }
                } else if (z12) {
                    Iterator<String> it2 = device.getDeviceIds().iterator();
                    while (it2.hasNext()) {
                        Iterator<NotificationSetting> it3 = n(it2.next()).iterator();
                        while (it3.hasNext()) {
                            this.f185c.remove(it3.next().getId());
                        }
                    }
                }
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, (DeleteNotificationSettingsResponse) iOTResponseInvoke.getData());
            } finally {
                this.f186d.unlock();
            }
        } catch (Exception e11) {
            f182e.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.notifications.AbstractNotifications
    public IOTResponse<RetrieveNotificationSettingsResponse> g(IOTRequest<RetrieveNotificationSettingsRequest> iOTRequest) {
        boolean z11;
        try {
            j(iOTRequest);
            try {
                this.f186d.lock();
                IOTResponse iOTResponseInvoke = this.f184b.invoke(iOTRequest);
                if (isCloudRequestFailed(iOTResponseInvoke)) {
                    return iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException()));
                }
                List<NotificationSetting> settings = ((RetrieveNotificationSettingsResponse) iOTResponseInvoke.getData()).getSettings();
                if (settings != null) {
                    DeviceSetting device = ((RetrieveNotificationSettingsRequest) iOTRequest.getData()).getDevice();
                    boolean z12 = false;
                    if (device != null) {
                        boolean z13 = (device.getDeviceIds() == null || device.getDeviceIds().isEmpty()) ? false : true;
                        if (device.getDeviceCategories() != null && !device.getDeviceCategories().isEmpty()) {
                            z12 = true;
                        }
                        z11 = z12;
                        z12 = z13;
                    } else {
                        z11 = false;
                    }
                    if (z12 || z11) {
                        f182e.a(iOTRequest.getRequestId(), "Retrieving notification setting for a single device");
                    } else {
                        this.f185c.clear();
                    }
                    for (NotificationSetting notificationSetting : settings) {
                        this.f185c.put(notificationSetting.getId(), notificationSetting);
                    }
                }
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, (RetrieveNotificationSettingsResponse) iOTResponseInvoke.getData());
            } finally {
                this.f186d.unlock();
            }
        } catch (Exception e11) {
            f182e.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.notifications.AbstractNotifications
    public IOTResponse<UpdateNotificationSettingsResponse> i(IOTRequest<UpdateNotificationSettingsRequest> iOTRequest) {
        try {
            j(iOTRequest);
            IOTUtils.b(((UpdateNotificationSettingsRequest) iOTRequest.getData()).getSettings(), "notificationSetting id in update");
            try {
                this.f186d.lock();
                IOTResponse iOTResponseInvoke = this.f184b.invoke(iOTRequest);
                if (isCloudRequestFailed(iOTResponseInvoke)) {
                    return iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException()));
                }
                NotificationSetting notificationSetting = ((UpdateNotificationSettingsResponse) iOTResponseInvoke.getData()).getSettings().get(0);
                if (this.f185c.containsKey(notificationSetting.getId())) {
                    this.f185c.put(notificationSetting.getId(), notificationSetting);
                }
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, (UpdateNotificationSettingsResponse) iOTResponseInvoke.getData());
            } finally {
                this.f186d.unlock();
            }
        } catch (Exception e11) {
            f182e.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.notifications.AbstractNotifications, com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        this.f183a.submit(new a(iOTRequest, responseHandler));
    }

    @Nullable
    public NotificationSetting l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f185c.get(str);
    }

    public List<NotificationSetting> m() {
        return new ArrayList(o().values());
    }
}
