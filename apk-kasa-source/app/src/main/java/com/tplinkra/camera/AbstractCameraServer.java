package com.tplinkra.camera;

import com.tplinkra.camera.impl.GetRecordingStatusRequest;
import com.tplinkra.camera.impl.GetRecordingStatusResponse;
import com.tplinkra.camera.impl.PrepareSnapshotRequest;
import com.tplinkra.camera.impl.PrepareSnapshotResponse;
import com.tplinkra.camera.impl.PrepareStreamRequest;
import com.tplinkra.camera.impl.PrepareStreamResponse;
import com.tplinkra.camera.impl.SetFrameTypeRequest;
import com.tplinkra.camera.impl.SetFrameTypeResponse;
import com.tplinkra.camera.impl.StartRecordingRequest;
import com.tplinkra.camera.impl.StartRecordingResponse;
import com.tplinkra.camera.impl.StopRecordingRequest;
import com.tplinkra.camera.impl.StopRecordingResponse;
import com.tplinkra.camera.impl.StopStreamRequest;
import com.tplinkra.camera.impl.StopStreamResponse;
import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractCameraServer extends Base implements CameraServer {
    public IOTResponse<GetRecordingStatusResponse> d(IOTRequest<GetRecordingStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PrepareSnapshotResponse> e(IOTRequest<PrepareSnapshotRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PrepareStreamResponse> f(IOTRequest<PrepareStreamRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<StartRecordingResponse> g(IOTRequest<StartRecordingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "camera-server";
    }

    public IOTResponse<StopRecordingResponse> h(IOTRequest<StopRecordingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<StopStreamResponse> i(IOTRequest<StopStreamRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<SetFrameTypeResponse> setFrameType(IOTRequest<SetFrameTypeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "getRecordingStatus":
                return d(iOTRequest);
            case "stopStream":
                return i(iOTRequest);
            case "stopRecording":
                return h(iOTRequest);
            case "prepareSnapshot":
                return e(iOTRequest);
            case "startRecording":
                return g(iOTRequest);
            case "prepareStream":
                return f(iOTRequest);
            case "setFrameType":
                return setFrameType(iOTRequest);
            default:
                return null;
        }
    }
}
