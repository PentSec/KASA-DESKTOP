package com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem;

import android.text.TextUtils;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.util.c0;
import com.tplinkra.activitycenter.impl.CameraActivityOptions;
import com.tplinkra.activitycenter.impl.DeleteActivityRequest;
import com.tplinkra.activitycenter.impl.DeleteActivityResponse;
import com.tplinkra.activitycenter.impl.RetrieveActivityRequest;
import com.tplinkra.activitycenter.impl.RetrieveActivityResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.media.Media;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iotclient.CloudClient;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class CameraClipItemViewPresenter extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.b> implements com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudClient f11884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f11885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private da.b f11886d;

    enum EventActionType {
        DOWNLOAD_VIDEO,
        STREAM_VIDEO,
        DOWNLOAD_SNAPSHOT,
        SHARE_VIDEO
    }

    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ EventActionType f11888c;

        a(EventActionType eventActionType) {
            this.f11888c = eventActionType;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, RetrieveActivityResponse.class)) {
                RetrieveActivityResponse retrieveActivityResponse = (RetrieveActivityResponse) iOTResponse.getData();
                if (retrieveActivityResponse.getActivity() == null || !CameraClipItemViewPresenter.this.G8(retrieveActivityResponse.getActivity())) {
                    return;
                }
                CameraEventData cameraEventData = (CameraEventData) retrieveActivityResponse.getActivity().getEvent().getData();
                if (CameraClipItemViewPresenter.this.C8()) {
                    CameraClipItemViewPresenter.this.I8(EventActionType.DOWNLOAD_SNAPSHOT == this.f11888c ? cameraEventData.getSnapshot().getStatus() : cameraEventData.getVideo().getStatus(), this.f11888c, cameraEventData);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !CameraClipItemViewPresenter.this.C8()) {
                return;
            }
            CameraClipItemViewPresenter.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !CameraClipItemViewPresenter.this.C8()) {
                return;
            }
            CameraClipItemViewPresenter.this.B8().b(iOTResponse.getMsg());
        }
    }

    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f11890c;

        b(String str) {
            this.f11890c = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, DeleteActivityResponse.class) && CameraClipItemViewPresenter.this.C8()) {
                CameraClipItemViewPresenter.this.J8(this.f11890c);
                CameraClipItemViewPresenter.this.B8().ld();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || TextUtils.isEmpty(iOTResponse.getException().getMessage())) {
                return;
            }
            CameraClipItemViewPresenter.this.B8().b(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !CameraClipItemViewPresenter.this.C8()) {
                return;
            }
            CameraClipItemViewPresenter.this.B8().b(iOTResponse.getMsg());
        }
    }

    class c implements c0.b {
        c() {
        }

        @Override // com.tplink.hellotp.util.c0.b
        public void F() {
            if (CameraClipItemViewPresenter.this.C8()) {
                CameraClipItemViewPresenter.this.B8().F();
            }
        }

        @Override // com.tplink.hellotp.util.c0.b
        public void s(String str) {
            if (CameraClipItemViewPresenter.this.C8()) {
                CameraClipItemViewPresenter.this.B8().s(str);
            }
        }
    }

    public CameraClipItemViewPresenter(CloudClient cloudClient, zd0.a aVar, da.b bVar) {
        this.f11884b = cloudClient;
        this.f11885c = aVar;
        this.f11886d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G8(Activity activity) {
        return (activity.getEvent() == null || activity.getDevice() == null || !(activity.getEvent().getData() instanceof CameraEventData) || ((CameraEventData) activity.getEvent().getData()).getVideo() == null) ? false : true;
    }

    private CameraActivityOptions H8() {
        CameraActivityOptions cameraActivityOptions = new CameraActivityOptions();
        Boolean bool = Boolean.TRUE;
        cameraActivityOptions.setDeleteActivity(bool);
        cameraActivityOptions.setDeleteSnapshot(bool);
        cameraActivityOptions.setDeleteVideo(bool);
        return cameraActivityOptions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8(Media.Status status, EventActionType eventActionType, CameraEventData cameraEventData) {
        if (Media.Status.ready != status) {
            if (Media.Status.preparing == status || Media.Status.uploading == status) {
                B8().ae(eventActionType);
                return;
            } else {
                B8().G2(eventActionType);
                return;
            }
        }
        if (EventActionType.DOWNLOAD_SNAPSHOT == eventActionType) {
            B8().H7(ActivityEventHelper.a(cameraEventData.getSnapshot().getUrl(), this.f11885c.Y()), eventActionType);
        } else if (EventActionType.STREAM_VIDEO == eventActionType) {
            B8().N8(ActivityEventHelper.a(cameraEventData.getVideo().getStreamUrl(), this.f11885c.Y()));
        } else if (EventActionType.DOWNLOAD_VIDEO == eventActionType) {
            B8().H7(ActivityEventHelper.a(cameraEventData.getVideo().getUrl(), this.f11885c.Y()), eventActionType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8(String str) {
        this.f11886d.h(str);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.a
    public void Y6(String str, String str2) {
        DeleteActivityRequest deleteActivityRequest = new DeleteActivityRequest();
        deleteActivityRequest.setId(str);
        deleteActivityRequest.setEventId(str2);
        deleteActivityRequest.setCameraActivityOptions(H8());
        this.f11884b.invoke(IOTRequest.builder().withRequest(deleteActivityRequest).withUserContext(td0.c.o(this.f11885c)).build(), new b(str));
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.a
    public void i3(String str, EventActionType eventActionType) {
        RetrieveActivityRequest retrieveActivityRequest = new RetrieveActivityRequest();
        retrieveActivityRequest.setEventId(str);
        this.f11884b.invoke(IOTRequest.builder().withRequest(retrieveActivityRequest).withUserContext(td0.c.o(this.f11885c)).build(), new a(eventActionType));
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.cameraclipitem.a
    public void t0(String str) {
        UserContext userContextO = td0.c.o(this.f11885c);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        c0.b(userContextO, arrayList, new c());
    }
}
