package com.tplinkra.devicegroups;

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
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDeviceGroups extends ComplianceService implements DeviceGroups {
    public AbstractDeviceGroups(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new DeviceGroupsRequestFactory());
    }

    public IOTResponse<CreateDeviceGroupResponse> d(IOTRequest<CreateDeviceGroupRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteDeviceFromDeviceGroupsResponse> e(IOTRequest<DeleteDeviceFromDeviceGroupsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteDeviceGroupResponse> f(IOTRequest<DeleteDeviceGroupRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ExecuteActionResponse> g(IOTRequest<ExecuteActionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return "device-groups";
    }

    public IOTResponse<ListDeviceGroupsResponse> h(IOTRequest<ListDeviceGroupsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveDeviceGroupResponse> i(IOTRequest<RetrieveDeviceGroupRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<UpdateDeviceGroupResponse> j(IOTRequest<UpdateDeviceGroupRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "deleteDeviceGroup":
                return f(iOTRequest);
            case "deleteDeviceFromDeviceGroups":
                return e(iOTRequest);
            case "createDeviceGroup":
                return d(iOTRequest);
            case "executeAction":
                return g(iOTRequest);
            case "retrieveDeviceGroup":
                return i(iOTRequest);
            case "listDeviceGroups":
                return h(iOTRequest);
            case "updateDeviceGroup":
                return j(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}
