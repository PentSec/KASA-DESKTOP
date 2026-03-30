package com.tplinkra.router.iotrouter;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.StatusFlag;
import com.tplinkra.iot.devices.router.Router;
import com.tplinkra.iot.devices.router.impl.ControlCategory;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceInfoRequest;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceInfoResponse;
import com.tplinkra.iot.devices.router.impl.SetIOTDeviceNameRequest;
import com.tplinkra.iot.devices.router.impl.SetIOTDeviceNameResponse;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.router.iotrouter.api.IOTRouterUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterDeviceHelper {
    private static final SDKLogger logger = SDKLogger.v(IOTRouterDeviceHelper.class);

    /* JADX WARN: Multi-variable type inference failed */
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        try {
            GetIOTDeviceInfoRequest getIOTDeviceInfoRequest = new GetIOTDeviceInfoRequest();
            getIOTDeviceInfoRequest.setDeviceId(iOTRequest.getIotContext().getDeviceContext().getDeviceId());
            IOTRequest<REQ> iOTRequestClone = iOTRequest.clone(getIOTDeviceInfoRequest);
            DeviceContext routerContext = IOTRouterUtils.getRouterContext(iOTRequest.getIotContext());
            Router router = (Router) DeviceFactory.resolve(routerContext);
            iOTRequestClone.getIotContext().setDeviceContext(routerContext);
            IOTResponse<GetIOTDeviceInfoResponse> iOTDeviceInfo = router.getIOTDeviceInfo(iOTRequestClone);
            GetDeviceContextResponse getDeviceContextResponse = new GetDeviceContextResponse();
            if (iOTDeviceInfo != null) {
                IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
                if (iOTResponseStatus.equals(iOTDeviceInfo.getStatus())) {
                    getDeviceContextResponse.setDeviceContext(iOTDeviceInfo.getData().getDevice());
                    return iOTRequest.clone(iOTResponseStatus, getDeviceContextResponse);
                }
            }
            return iOTRequest.clone(IOTResponseStatus.FAILED, getDeviceContextResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    public boolean isAnyDeviceControlInProgress(DeviceState deviceState) {
        if (deviceState == null || deviceState.getControlStatusFlags() == null) {
            return false;
        }
        Iterator<Integer> it = deviceState.getControlStatusFlags().values().iterator();
        while (it.hasNext()) {
            if (StatusFlag.PROGRESS.equals(StatusFlag.fromValue(it.next()))) {
                return true;
            }
        }
        return false;
    }

    public boolean isAnyDeviceControlTimeout(DeviceState deviceState) {
        if (deviceState == null || deviceState.getControlStatusFlags() == null) {
            return false;
        }
        Iterator<Integer> it = deviceState.getControlStatusFlags().values().iterator();
        while (it.hasNext()) {
            if (StatusFlag.TIMEOUT.equals(StatusFlag.fromValue(it.next()))) {
                return true;
            }
        }
        return false;
    }

    public boolean isDeviceControlTimeout(DeviceState deviceState, ControlCategory controlCategory) {
        if (deviceState == null || deviceState.getControlStatusFlags() == null) {
            return false;
        }
        return StatusFlag.TIMEOUT.equals(StatusFlag.fromValue(deviceState.getControlStatusFlags().get(controlCategory.value())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        try {
            SetIOTDeviceNameRequest setIOTDeviceNameRequest = new SetIOTDeviceNameRequest();
            String alias = ((SetDeviceAliasRequest) iOTRequest.getData()).getAlias();
            if (!Utils.h0(alias)) {
                setIOTDeviceNameRequest.setIotDeviceName(alias);
            }
            IOTResponse<SetIOTDeviceNameResponse> iOTDeviceName = ((Router) DeviceFactory.resolve(IOTRouterUtils.getRouterContext(iOTRequest.getIotContext()))).setIOTDeviceName(iOTRequest.clone(setIOTDeviceNameRequest));
            SetDeviceAliasResponse setDeviceAliasResponse = new SetDeviceAliasResponse();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            return iOTResponseStatus.equals(iOTDeviceName.getStatus()) ? iOTRequest.clone(iOTResponseStatus, setDeviceAliasResponse) : iOTRequest.clone(IOTResponseStatus.FAILED, setDeviceAliasResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
