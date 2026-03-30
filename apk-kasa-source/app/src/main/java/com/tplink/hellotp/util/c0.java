package com.tplink.hellotp.util;

import android.content.Intent;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.video.sharing.impl.CreateSharedVideoRequest;
import com.tplinkra.video.sharing.impl.CreateSharedVideoResponse;
import com.tplinkra.video.sharing.model.VideoSharing;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.util.List;

/* JADX INFO: compiled from: VideoSharingUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f22978a = "c0";

    /* JADX INFO: compiled from: VideoSharingUtils.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f22979c;

        a(b bVar) {
            this.f22979c = bVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c0.f22978a, "onComplete VideoSharing");
            if (!td0.c.c(iOTResponse, CreateSharedVideoResponse.class)) {
                this.f22979c.F();
                return;
            }
            VideoSharing videoSharing = ((CreateSharedVideoResponse) iOTResponse.getData()).getVideoSharing();
            String url = videoSharing.getUrl();
            r.a(c0.f22978a, "Event id: " + videoSharing.getEventIds().toString() + "Short Url -->" + url);
            this.f22979c.s(url);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c0.f22978a, r.d(iOTResponse.getException()));
            this.f22979c.F();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c0.f22978a, "onFailed VideoSharing");
            this.f22979c.F();
        }
    }

    /* JADX INFO: compiled from: VideoSharingUtils.java */
    public interface b {
        void F();

        void s(String str);
    }

    public static void b(UserContext userContext, List<String> list, b bVar) {
        VideoSharing videoSharingBuild = VideoSharing.builder().eventIds(list).build();
        CreateSharedVideoRequest createSharedVideoRequest = new CreateSharedVideoRequest();
        createSharedVideoRequest.setVideoSharing(videoSharingBuild);
        ClientFactory.getVideoSharingClient().invoke(IOTRequest.builder().withRequest(createSharedVideoRequest).withUserContext(userContext).build(), new a(bVar));
    }

    public static Intent c(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        return intent;
    }
}
