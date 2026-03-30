package com.tplinkra.video.sharing.client;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.video.sharing.AbstractVideoSharing;
import com.tplinkra.video.sharing.impl.CreateSharedVideoRequest;
import com.tplinkra.video.sharing.impl.CreateSharedVideoResponse;
import com.tplinkra.video.sharing.impl.DeleteSharedVideoRequest;
import com.tplinkra.video.sharing.impl.DeleteSharedVideoResponse;
import com.tplinkra.video.sharing.impl.ListSharedVideosRequest;
import com.tplinkra.video.sharing.impl.ListSharedVideosResponse;
import com.tplinkra.video.sharing.impl.RetrieveSharedVideoRequest;
import com.tplinkra.video.sharing.impl.RetrieveSharedVideoResponse;
import com.tplinkra.video.sharing.impl.UpdateSharedVideoRequest;
import com.tplinkra.video.sharing.impl.UpdateSharedVideoResponse;
import com.tplinkra.video.sharing.impl.ViewSharedVideosRequest;
import com.tplinkra.video.sharing.impl.ViewSharedVideosResponse;

/* JADX INFO: loaded from: classes7.dex */
public class VideoSharingProxy extends AbstractVideoSharing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VideoSharingClient f73725a;

    public static final class Builder {
        private Builder() {
        }
    }

    @Override // com.tplinkra.video.sharing.AbstractVideoSharing
    public IOTResponse<CreateSharedVideoResponse> d(IOTRequest<CreateSharedVideoRequest> iOTRequest) {
        return this.f73725a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.video.sharing.AbstractVideoSharing
    public IOTResponse<DeleteSharedVideoResponse> e(IOTRequest<DeleteSharedVideoRequest> iOTRequest) {
        return this.f73725a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.video.sharing.AbstractVideoSharing
    public IOTResponse<ListSharedVideosResponse> f(IOTRequest<ListSharedVideosRequest> iOTRequest) {
        return this.f73725a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.video.sharing.AbstractVideoSharing
    public IOTResponse<RetrieveSharedVideoResponse> g(IOTRequest<RetrieveSharedVideoRequest> iOTRequest) {
        return this.f73725a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.video.sharing.AbstractVideoSharing
    public IOTResponse<UpdateSharedVideoResponse> h(IOTRequest<UpdateSharedVideoRequest> iOTRequest) {
        return this.f73725a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.video.sharing.AbstractVideoSharing
    public IOTResponse<ViewSharedVideosResponse> i(IOTRequest<ViewSharedVideosRequest> iOTRequest) {
        return this.f73725a.invoke(iOTRequest);
    }
}
