package com.tplink.hellotp.features.scene;

import com.tplink.hellotp.util.r;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.db.android.DatabaseManager;
import com.tplinkra.db.android.dao.SceneV2DAO;
import com.tplinkra.db.android.model.LocalDBScene;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.Router;
import com.tplinkra.iot.devices.router.impl.ExecuteIOTSceneRequest;
import com.tplinkra.iot.devices.router.impl.ExecuteIOTSceneResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.scenes.InvokeSceneControl;
import com.tplinkra.scenes.android.LocalSceneDBHelper;
import com.tplinkra.scenes.android.LocalSceneV2;
import com.tplinkra.scenes.impl.IOTScene;
import com.tplinkra.scenes.impl.PlaySceneRequest;
import com.tplinkra.scenes.impl.PlaySceneResponse;
import com.tplinkra.scenes.impl.SceneControl;
import com.tplinkra.scenes.impl.ScenePlayedRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: LocalSceneV3.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends LocalSceneV2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f20515g = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SceneV2DAO f20516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CloudClient f20517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f20518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m8.c f20519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f20521f;

    public a(MessageBroker messageBroker, DatabaseManager databaseManager, m8.c cVar) {
        super(messageBroker, databaseManager);
        this.f20520e = 20;
        this.f20521f = 15000;
        this.f20517b = ClientFactory.getSceneClient();
        this.f20516a = databaseManager.getSceneV2DAO();
        this.f20519d = cVar;
        this.f20518c = ExecutorFactory.d("scenes.localSceneV2", this.f20520e);
    }

    private IOTResponse<PlaySceneResponse> playSceneViaRouter(IOTRequest<PlaySceneRequest> iOTRequest, SceneControl sceneControl) {
        try {
            PlaySceneRequest playSceneRequest = (PlaySceneRequest) iOTRequest.getData();
            ExecuteIOTSceneRequest executeIOTSceneRequest = new ExecuteIOTSceneRequest();
            executeIOTSceneRequest.setCloudSceneId(playSceneRequest.getId());
            executeIOTSceneRequest.setExcludeWiFiDevices(Boolean.TRUE);
            IOTRequest iOTRequestClone = iOTRequest.clone(executeIOTSceneRequest);
            DeviceContext deviceContextA = IOTUtils.A(sceneControl);
            Router router = (Router) DeviceFactory.resolve(deviceContextA);
            iOTRequestClone.getIotContext().setDeviceContext(deviceContextA);
            IOTResponse iOTResponseInvoke = router.invoke(iOTRequestClone);
            PlaySceneResponse playSceneResponse = new PlaySceneResponse();
            if (iOTResponseInvoke != null) {
                IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
                if (iOTResponseStatus.equals(iOTResponseInvoke.getStatus())) {
                    playSceneResponse.setScene(playSceneRequest.getIotScene());
                    playSceneResponse.setComplete(Collections.emptyList());
                    playSceneResponse.setFailed(Collections.emptyList());
                    return iOTRequest.clone(iOTResponseStatus, playSceneResponse);
                }
            }
            return iOTRequest.clone(IOTResponseStatus.FAILED, playSceneResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.scenes.android.LocalSceneV2, com.tplinkra.scenes.AbstractScene, com.tplinkra.scenes.Scene
    public IOTResponse<PlaySceneResponse> playScene(IOTRequest<PlaySceneRequest> iOTRequest) {
        try {
            IOTContextImpl iotContext = iOTRequest.getIotContext();
            if (iotContext == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext");
            }
            UserContext userContext = iotContext.getUserContext();
            if (userContext == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext.userContext");
            }
            Long id2 = ((PlaySceneRequest) iOTRequest.getData()).getId();
            if (id2 == null) {
                throw new InvalidRequestException("Mandatory parameter missing: id");
            }
            LocalDBScene localDBScene = this.f20516a.get(id2);
            if (localDBScene == null) {
                throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_SCENE_NOT_FOUND), "Scene not found for id: " + id2);
            }
            ScenePlayedRequest scenePlayedRequest = new ScenePlayedRequest();
            scenePlayedRequest.setId(id2);
            this.f20517b.invoke(new IOTRequest(iotContext, scenePlayedRequest));
            this.f20516a.scenePlayed(id2);
            IOTScene iOTSceneConvert = LocalSceneDBHelper.convert(localDBScene);
            int size = iOTSceneConvert.getControls().size();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ExecutorCompletionService executorCompletionService = new ExecutorCompletionService(this.f20518c);
            SceneControl sceneControl = null;
            for (SceneControl sceneControl2 : iOTSceneConvert.getControls()) {
                IOTContextImpl iotContext2 = sceneControl2.getIotContext();
                try {
                    DeviceContext deviceContextG = this.f20519d.g(iotContext2.getDeviceContext());
                    if (td0.b.g0(deviceContextG)) {
                        iotContext2.setDeviceContext(deviceContextG);
                        iotContext2.setUserContext(userContext);
                        arrayList2.add(sceneControl2.clone(IOTResponseStatus.SUCCESS, new ExecuteIOTSceneResponse()));
                        size--;
                        if (sceneControl == null) {
                            sceneControl = sceneControl2;
                        }
                    } else {
                        iotContext2.setDeviceContext(deviceContextG);
                        iotContext2.setUserContext(userContext);
                        executorCompletionService.submit(new InvokeSceneControl(sceneControl2));
                    }
                } catch (Exception e11) {
                    r.c(f20515g, e11.getMessage(), e11);
                    arrayList.add(iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION)));
                    size--;
                }
            }
            if (sceneControl != null) {
                playSceneViaRouter(iOTRequest, sceneControl);
            }
            while (size > 0) {
                try {
                    Future futurePoll = executorCompletionService.poll(this.f20521f, TimeUnit.MILLISECONDS);
                    if (futurePoll != null) {
                        IOTResponse iOTResponse = (IOTResponse) futurePoll.get();
                        size--;
                        if (iOTResponse == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) {
                            arrayList.add(iOTResponse);
                        } else {
                            arrayList2.add(iOTResponse);
                        }
                    }
                } catch (Exception e12) {
                    r.c(f20515g, e12.getMessage(), e12);
                }
            }
            PlaySceneResponse playSceneResponse = new PlaySceneResponse();
            playSceneResponse.setScene(iOTSceneConvert);
            playSceneResponse.setComplete(arrayList2);
            playSceneResponse.setFailed(arrayList);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, playSceneResponse);
        } catch (Exception e13) {
            r.c(f20515g, e13.getMessage(), e13);
            return iOTRequest.clone(IOTUtils.W(e13, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
        }
    }

    @Override // com.tplinkra.scenes.android.LocalSceneV2, com.tplinkra.scenes.AbstractScene, com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void shutdown() {
        super.shutdown();
        this.f20518c.shutdown();
    }
}
