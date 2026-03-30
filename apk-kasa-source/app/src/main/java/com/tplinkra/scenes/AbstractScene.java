package com.tplinkra.scenes;

import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.SceneConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.scenes.impl.AddControlRequest;
import com.tplinkra.scenes.impl.AddControlResponse;
import com.tplinkra.scenes.impl.ApplyChangesRequest;
import com.tplinkra.scenes.impl.BeginChangesRequest;
import com.tplinkra.scenes.impl.CleanUpRequest;
import com.tplinkra.scenes.impl.CreateSceneRequest;
import com.tplinkra.scenes.impl.CreateSceneResponse;
import com.tplinkra.scenes.impl.DeviceRemovedRequest;
import com.tplinkra.scenes.impl.DeviceRemovedResponse;
import com.tplinkra.scenes.impl.EditControlRequest;
import com.tplinkra.scenes.impl.EditControlResponse;
import com.tplinkra.scenes.impl.EditSceneRequest;
import com.tplinkra.scenes.impl.EditSceneResponse;
import com.tplinkra.scenes.impl.GetSceneRequest;
import com.tplinkra.scenes.impl.GetSceneResponse;
import com.tplinkra.scenes.impl.ListScenesRequest;
import com.tplinkra.scenes.impl.ListScenesResponse;
import com.tplinkra.scenes.impl.PlaySceneRequest;
import com.tplinkra.scenes.impl.PlaySceneResponse;
import com.tplinkra.scenes.impl.ReindexScenesRequest;
import com.tplinkra.scenes.impl.ReindexScenesResponse;
import com.tplinkra.scenes.impl.RemoveControlRequest;
import com.tplinkra.scenes.impl.RemoveControlResponse;
import com.tplinkra.scenes.impl.RemoveSceneRequest;
import com.tplinkra.scenes.impl.RemoveSceneResponse;
import com.tplinkra.scenes.impl.ReorderControlRequest;
import com.tplinkra.scenes.impl.ReorderControlResponse;
import com.tplinkra.scenes.impl.ScenePlayedRequest;
import com.tplinkra.scenes.impl.ScenePlayedResponse;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractScene extends ComplianceService implements Scene {
    private static final String EXECUTOR_ID = "iot.scenes.abstractScene";
    public static final String MODULE = "scenes";
    public static final String addControl = "addControl";
    public static final String applyChanges = "applyChanges";
    public static final String beginChanges = "beginChanges";
    public static final String cleanUp = "cleanUp";
    public static final String createScene = "createScene";
    public static final String deviceRemoved = "deviceRemoved";
    public static final String editControl = "editControl";
    public static final String editScene = "editScene";
    public static final String getScene = "getScene";
    public static final String listScenes = "listScenes";
    public static final String playScene = "playScene";
    public static final String reindexScenes = "reindexScenes";
    public static final String removeControl = "removeControl";
    public static final String removeScene = "removeScene";
    public static final String reorderControl = "reorderControl";
    public static final String scenePlayed = "scenePlayed";
    private int poolSize;

    public AbstractScene(MessageBroker messageBroker) {
        super(messageBroker);
        this.poolSize = 1;
        RequestFactory.d(new SceneRequestFactory());
        SceneConfig scenes = Configuration.getConfig().getScenes();
        if (scenes == null) {
            return;
        }
        this.poolSize = Utils.J(scenes.getPoolSize(), 1);
    }

    @Override // com.tplinkra.scenes.Scene
    public void addControl(IOTRequest<AddControlRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void applyChanges(IOTRequest<ApplyChangesRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void beginChanges(IOTRequest<BeginChangesRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void cleanUp(IOTRequest<CleanUpRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void createScene(IOTRequest<CreateSceneRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void deviceRemoved(IOTRequest<DeviceRemovedRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void editControl(IOTRequest<EditControlRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void editScene(IOTRequest<EditSceneRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.scenes.Scene
    public void getScene(IOTRequest<GetSceneRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "reindexScenes":
                return reindexScenes(iOTRequest);
            case "playScene":
                return playScene(iOTRequest);
            case "editScene":
                return editScene(iOTRequest);
            case "editControl":
                return editControl(iOTRequest);
            case "addControl":
                return addControl(iOTRequest);
            case "createScene":
                return createScene(iOTRequest);
            case "scenePlayed":
                return scenePlayed(iOTRequest);
            case "removeScene":
                return removeScene(iOTRequest);
            case "deviceRemoved":
                return deviceRemoved(iOTRequest);
            case "listScenes":
                return listScenes(iOTRequest);
            case "reorderControl":
                return reorderControl(iOTRequest);
            case "getScene":
                return getScene(iOTRequest);
            case "removeControl":
                return removeControl(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }

    @Override // com.tplinkra.scenes.Scene
    public void listScenes(IOTRequest<ListScenesRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void playScene(IOTRequest<PlaySceneRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<ReindexScenesResponse> reindexScenes(IOTRequest<ReindexScenesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public void removeControl(IOTRequest<RemoveControlRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void removeScene(IOTRequest<RemoveSceneRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public void reorderControl(IOTRequest<ReorderControlRequest> iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<ScenePlayedResponse> scenePlayed(IOTRequest<ScenePlayedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void shutdown() {
        ExecutorFactory.j(EXECUTOR_ID);
        super.shutdown();
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<AddControlResponse> addControl(IOTRequest<AddControlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<CreateSceneResponse> createScene(IOTRequest<CreateSceneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<DeviceRemovedResponse> deviceRemoved(IOTRequest<DeviceRemovedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<EditControlResponse> editControl(IOTRequest<EditControlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<EditSceneResponse> editScene(IOTRequest<EditSceneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<GetSceneResponse> getScene(IOTRequest<GetSceneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<ListScenesResponse> listScenes(IOTRequest<ListScenesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PlaySceneResponse> playScene(IOTRequest<PlaySceneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<RemoveControlResponse> removeControl(IOTRequest<RemoveControlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<RemoveSceneResponse> removeScene(IOTRequest<RemoveSceneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.scenes.Scene
    public IOTResponse<ReorderControlResponse> reorderControl(IOTRequest<ReorderControlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(final IOTRequest iOTRequest, final ResponseHandler responseHandler) {
        ExecutorFactory.d(EXECUTOR_ID, this.poolSize).submit(new Runnable() { // from class: com.tplinkra.scenes.AbstractScene.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    responseHandler.handle(AbstractScene.this.invoke(iOTRequest));
                } catch (Exception e11) {
                    responseHandler.handle(iOTRequest.clone(e11));
                }
            }
        });
    }
}
