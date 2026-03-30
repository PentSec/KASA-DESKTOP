package lh;

import com.google.android.gms.common.ConnectionResult;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicecapability.actions.Action;
import com.tplinkra.devicegroups.AbstractDeviceGroups;
import com.tplinkra.devicegroups.DeviceGroupsRequestFactory;
import com.tplinkra.devicegroups.DeviceGroupsUtils;
import com.tplinkra.devicegroups.impl.ActionResponse;
import com.tplinkra.devicegroups.impl.CreateDeviceGroupRequest;
import com.tplinkra.devicegroups.impl.CreateDeviceGroupResponse;
import com.tplinkra.devicegroups.impl.DeleteDeviceFromDeviceGroupsRequest;
import com.tplinkra.devicegroups.impl.DeleteDeviceFromDeviceGroupsResponse;
import com.tplinkra.devicegroups.impl.DeleteDeviceGroupRequest;
import com.tplinkra.devicegroups.impl.DeleteDeviceGroupResponse;
import com.tplinkra.devicegroups.impl.ExecuteActionRequest;
import com.tplinkra.devicegroups.impl.ExecuteActionResponse;
import com.tplinkra.devicegroups.impl.ListDeviceGroupsRequest;
import com.tplinkra.devicegroups.impl.ListDeviceGroupsResponse;
import com.tplinkra.devicegroups.impl.RetrieveDeviceGroupRequest;
import com.tplinkra.devicegroups.impl.RetrieveDeviceGroupResponse;
import com.tplinkra.devicegroups.impl.UpdateDeviceGroupRequest;
import com.tplinkra.devicegroups.impl.UpdateDeviceGroupResponse;
import com.tplinkra.devicegroups.model.DeviceGroup;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.exceptions.IOTException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.network.response.ResponseHandler;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: LocalGroups.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends AbstractDeviceGroups {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SDKLogger f81873d = SDKLogger.v(g.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppManager f81874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f81875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CloudClient f81876c;

    /* JADX INFO: compiled from: LocalGroups.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IOTRequest f81877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ResponseHandler f81878b;

        a(IOTRequest iOTRequest, ResponseHandler responseHandler) {
            this.f81877a = iOTRequest;
            this.f81878b = responseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f81878b.handle(g.this.invoke(this.f81877a));
            } catch (Exception e11) {
                this.f81878b.handle(this.f81877a.clone(e11));
            }
        }
    }

    public g(MessageBroker messageBroker, AppManager appManager) {
        super(messageBroker);
        this.f81874a = appManager;
        this.f81875b = Executors.newFixedThreadPool(20);
        this.f81876c = ClientFactory.getDeviceGroupsClient();
        RequestFactory.d(new DeviceGroupsRequestFactory());
    }

    private boolean isCloudRequestFailed(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) ? false : true;
    }

    private void k(IOTRequest iOTRequest) {
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        IOTUtils.b(iotContext, "iotContext");
        IOTUtils.b(iotContext.getUserContext(), "iotContext.userContext");
    }

    private boolean l(DeviceContext deviceContext) {
        return new com.tplink.hellotp.features.device.d(deviceContext).a();
    }

    private IOTRequest m(IOTRequest iOTRequest, Action action) {
        Protocol protocol = Protocol.UDP;
        if (protocol == action.getProtocol()) {
            IOTContextImpl iotContext = iOTRequest.getIotContext();
            DeviceContext deviceContextM129clone = iotContext.getDeviceContext().m129clone();
            ((DeviceContextImpl) deviceContextM129clone).setProtocol(protocol);
            iotContext.setDeviceContext(deviceContextM129clone);
            iOTRequest.setIotContext(iotContext);
            iOTRequest.setTimeout(Integer.valueOf(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED));
        }
        return iOTRequest;
    }

    private IOTResponse sanitizeAndLogCloudErrorResponse(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg();
        Exception exception = iOTResponse.getException();
        if (TextUtils.a(msg) && exception != null) {
            f81873d.n(exception.getMessage(), exception);
        } else if (!TextUtils.a(msg)) {
            f81873d.m(msg);
        }
        if (exception == null) {
            iOTResponse.setException(new IOTException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), "Cloud request failed"));
        }
        return iOTResponse;
    }

    @Override // com.tplinkra.devicegroups.AbstractDeviceGroups
    public IOTResponse<CreateDeviceGroupResponse> d(IOTRequest<CreateDeviceGroupRequest> iOTRequest) {
        try {
            k(iOTRequest);
            IOTUtils.b(((CreateDeviceGroupRequest) iOTRequest.getData()).getDeviceGroup(), "DeviceGroup");
            IOTResponse<CreateDeviceGroupResponse> iOTResponseInvoke = this.f81876c.invoke(iOTRequest);
            return isCloudRequestFailed(iOTResponseInvoke) ? iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException())) : iOTResponseInvoke;
        } catch (Exception e11) {
            f81873d.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }

    @Override // com.tplinkra.devicegroups.AbstractDeviceGroups
    public IOTResponse<DeleteDeviceFromDeviceGroupsResponse> e(IOTRequest<DeleteDeviceFromDeviceGroupsRequest> iOTRequest) {
        try {
            k(iOTRequest);
            IOTUtils.b(((DeleteDeviceFromDeviceGroupsRequest) iOTRequest.getData()).getDeviceId(), "DeleteDeviceGroupRequest.getDeviceId()");
            IOTResponse<DeleteDeviceFromDeviceGroupsResponse> iOTResponseInvoke = this.f81876c.invoke(iOTRequest);
            return isCloudRequestFailed(iOTResponseInvoke) ? iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException())) : iOTResponseInvoke;
        } catch (Exception e11) {
            f81873d.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }

    @Override // com.tplinkra.devicegroups.AbstractDeviceGroups
    public IOTResponse<DeleteDeviceGroupResponse> f(IOTRequest<DeleteDeviceGroupRequest> iOTRequest) {
        try {
            k(iOTRequest);
            IOTUtils.b(((DeleteDeviceGroupRequest) iOTRequest.getData()).getId(), "DeleteDeviceGroupRequest.getId()");
            IOTResponse<DeleteDeviceGroupResponse> iOTResponseInvoke = this.f81876c.invoke(iOTRequest);
            return isCloudRequestFailed(iOTResponseInvoke) ? iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException())) : iOTResponseInvoke;
        } catch (Exception e11) {
            f81873d.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }

    @Override // com.tplinkra.devicegroups.AbstractDeviceGroups
    public IOTResponse<ExecuteActionResponse> g(IOTRequest<ExecuteActionRequest> iOTRequest) {
        Future futurePoll;
        IOTRequest iOTRequestM;
        try {
            k(iOTRequest);
            ExecuteActionRequest executeActionRequest = (ExecuteActionRequest) iOTRequest.getData();
            IOTUtils.b(executeActionRequest, "data");
            UserContext userContextH = IOTUtils.H(iOTRequest);
            DeviceGroup deviceGroup = executeActionRequest.getDeviceGroup();
            ArrayList arrayList = new ArrayList();
            ArrayList<ActionResponse> arrayList2 = new ArrayList();
            if (deviceGroup != null && deviceGroup.getItems() != null) {
                List<DeviceContext> listC = b.c(this.f81874a.getSavedDevices(), deviceGroup.getItems());
                List<Action> actions = ((ExecuteActionRequest) iOTRequest.getData()).getActions();
                if (!Utils.i0(actions)) {
                    for (Action action : actions) {
                        ActionResponse actionResponse = new ActionResponse();
                        ActionResponse actionResponse2 = new ActionResponse();
                        arrayList.add(actionResponse);
                        arrayList2.add(actionResponse2);
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        actionResponse.setActionIotResponses(arrayList3);
                        actionResponse2.setActionIotResponses(arrayList4);
                        try {
                            Set<DeviceContext> setF = b.f(action.getId(), listC);
                            if (setF != null && setF.size() != 0) {
                                ExecutorCompletionService executorCompletionService = new ExecutorCompletionService(this.f81875b);
                                int i11 = 0;
                                for (DeviceContext deviceContext : setF) {
                                    if (l(deviceContext) && (iOTRequestM = m(DeviceGroupsUtils.a(action, deviceContext, userContextH), action)) != null) {
                                        executorCompletionService.submit(new f(iOTRequestM));
                                        i11++;
                                    }
                                }
                                while (i11 > 0) {
                                    try {
                                        futurePoll = executorCompletionService.poll(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME, TimeUnit.MILLISECONDS);
                                    } catch (Exception e11) {
                                        f81873d.n(e11.getMessage(), e11);
                                        arrayList4.add(iOTRequest.clone(IOTResponseStatus.ERROR, e11));
                                    }
                                    if (futurePoll != null) {
                                        IOTResponse iOTResponse = (IOTResponse) futurePoll.get();
                                        i11--;
                                        if (iOTResponse == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) {
                                            arrayList4.add(iOTResponse);
                                        } else {
                                            arrayList3.add(iOTResponse);
                                        }
                                    } else {
                                        arrayList4.add(iOTRequest.clone(IOTResponseStatus.FAILED, "Failed to invoke"));
                                        i11--;
                                    }
                                }
                            }
                        } catch (Exception e12) {
                            arrayList4.add(IOTUtils.I(iOTRequest, e12));
                        }
                    }
                }
            }
            ExecuteActionResponse executeActionResponse = new ExecuteActionResponse();
            executeActionResponse.setCompletedActions(arrayList);
            executeActionResponse.setFailedActions(arrayList2);
            if (!arrayList2.isEmpty()) {
                for (ActionResponse actionResponse3 : arrayList2) {
                    if (actionResponse3.getActionIotResponses() != null && actionResponse3.getActionIotResponses().size() > 0) {
                        return iOTRequest.clone(IOTResponseStatus.FAILED, executeActionResponse);
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, executeActionResponse);
        } catch (Exception e13) {
            f81873d.n(e13.getMessage(), e13);
            return iOTRequest.clone(IOTUtils.W(e13, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }

    @Override // com.tplinkra.devicegroups.AbstractDeviceGroups
    public IOTResponse<ListDeviceGroupsResponse> h(IOTRequest<ListDeviceGroupsRequest> iOTRequest) {
        try {
            k(iOTRequest);
            ListDeviceGroupsRequest listDeviceGroupsRequest = (ListDeviceGroupsRequest) iOTRequest.getData();
            Paginator paginator = listDeviceGroupsRequest.getPaginator();
            if (paginator == null) {
                paginator = Paginator.getDefault();
                paginator.setPageSize(50L);
            } else if (Utils.L(paginator.getPageSize(), 50L) > 100) {
                paginator.setPageSize(100L);
            }
            listDeviceGroupsRequest.setPaginator(paginator);
            IOTResponse<ListDeviceGroupsResponse> iOTResponseInvoke = this.f81876c.invoke(iOTRequest);
            return isCloudRequestFailed(iOTResponseInvoke) ? iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException())) : iOTResponseInvoke;
        } catch (Exception e11) {
            f81873d.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }

    @Override // com.tplinkra.devicegroups.AbstractDeviceGroups
    public IOTResponse<RetrieveDeviceGroupResponse> i(IOTRequest<RetrieveDeviceGroupRequest> iOTRequest) {
        try {
            k(iOTRequest);
            IOTUtils.b(((RetrieveDeviceGroupRequest) iOTRequest.getData()).getId(), "RetrieveDeviceGroupRequest.getId()");
            IOTResponse<RetrieveDeviceGroupResponse> iOTResponseInvoke = this.f81876c.invoke(iOTRequest);
            return isCloudRequestFailed(iOTResponseInvoke) ? iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException())) : iOTResponseInvoke;
        } catch (Exception e11) {
            f81873d.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }

    @Override // com.tplinkra.devicegroups.AbstractDeviceGroups, com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        this.f81875b.submit(new a(iOTRequest, responseHandler));
    }

    @Override // com.tplinkra.devicegroups.AbstractDeviceGroups
    public IOTResponse<UpdateDeviceGroupResponse> j(IOTRequest<UpdateDeviceGroupRequest> iOTRequest) {
        try {
            k(iOTRequest);
            IOTUtils.b(((UpdateDeviceGroupRequest) iOTRequest.getData()).getDeviceGroup(), "DeviceGroup");
            IOTResponse<UpdateDeviceGroupResponse> iOTResponseInvoke = this.f81876c.invoke(iOTRequest);
            return isCloudRequestFailed(iOTResponseInvoke) ? iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException())) : iOTResponseInvoke;
        } catch (Exception e11) {
            f81873d.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_EXCEPTION));
        }
    }
}
