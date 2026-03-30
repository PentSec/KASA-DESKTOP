package com.tplinkra.camera.client;

import com.tplinkra.camera.AbstractCameraServer;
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
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: loaded from: classes5.dex */
public class CameraProxy extends AbstractCameraServer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CameraClient f72170a;

    @Override // com.tplinkra.camera.AbstractCameraServer
    public IOTResponse<GetRecordingStatusResponse> d(IOTRequest<GetRecordingStatusRequest> iOTRequest) {
        return this.f72170a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraServer
    public IOTResponse<PrepareSnapshotResponse> e(IOTRequest<PrepareSnapshotRequest> iOTRequest) {
        return this.f72170a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraServer
    public IOTResponse<PrepareStreamResponse> f(IOTRequest<PrepareStreamRequest> iOTRequest) {
        return this.f72170a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraServer
    public IOTResponse<StartRecordingResponse> g(IOTRequest<StartRecordingRequest> iOTRequest) {
        return this.f72170a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraServer
    public IOTResponse<StopRecordingResponse> h(IOTRequest<StopRecordingRequest> iOTRequest) {
        return this.f72170a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.camera.AbstractCameraServer
    public IOTResponse<SetFrameTypeResponse> setFrameType(IOTRequest<SetFrameTypeRequest> iOTRequest) {
        return this.f72170a.invoke(iOTRequest);
    }
}
