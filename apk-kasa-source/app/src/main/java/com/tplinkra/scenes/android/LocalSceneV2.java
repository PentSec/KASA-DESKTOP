package com.tplinkra.scenes.android;

import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.listing.Filter;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.listing.SortBy;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.DBUtils;
import com.tplinkra.db.android.DatabaseManager;
import com.tplinkra.db.android.dao.SceneV2DAO;
import com.tplinkra.db.android.model.LocalDBScene;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.SceneConfig;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.Router;
import com.tplinkra.iot.devices.router.impl.ExecuteIOTSceneRequest;
import com.tplinkra.iot.devices.router.impl.ExecuteIOTSceneResponse;
import com.tplinkra.iot.exceptions.IOTException;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.scenes.AbstractScene;
import com.tplinkra.scenes.InvokeSceneControl;
import com.tplinkra.scenes.SceneRequestFactory;
import com.tplinkra.scenes.SceneUtils;
import com.tplinkra.scenes.impl.CreateSceneRequest;
import com.tplinkra.scenes.impl.CreateSceneResponse;
import com.tplinkra.scenes.impl.DeviceRemovedRequest;
import com.tplinkra.scenes.impl.DeviceRemovedResponse;
import com.tplinkra.scenes.impl.EditSceneRequest;
import com.tplinkra.scenes.impl.EditSceneResponse;
import com.tplinkra.scenes.impl.GetSceneRequest;
import com.tplinkra.scenes.impl.GetSceneResponse;
import com.tplinkra.scenes.impl.IOTScene;
import com.tplinkra.scenes.impl.ListScenesRequest;
import com.tplinkra.scenes.impl.ListScenesResponse;
import com.tplinkra.scenes.impl.PlaySceneRequest;
import com.tplinkra.scenes.impl.PlaySceneResponse;
import com.tplinkra.scenes.impl.RemoveSceneRequest;
import com.tplinkra.scenes.impl.RemoveSceneResponse;
import com.tplinkra.scenes.impl.SceneControl;
import com.tplinkra.scenes.impl.ScenePlayedRequest;
import com.tplinkra.scenes.impl.ScenePlayedResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class LocalSceneV2 extends AbstractScene {
    private static final SDKLogger logger = SDKLogger.v(LocalSceneV2.class);
    private DatabaseManager databaseManager;
    private int executionTimeout;
    private ExecutorService executorService;
    private int poolSize;
    private CloudClient sceneClient;
    private SceneV2DAO sceneV2DAO;

    public LocalSceneV2(MessageBroker messageBroker, DatabaseManager databaseManager) {
        super(messageBroker);
        this.executorService = null;
        this.poolSize = 20;
        this.executionTimeout = 15000;
        this.databaseManager = databaseManager;
        SceneConfig scenes = Configuration.getConfig().getScenes();
        if (scenes != null) {
            this.poolSize = scenes.getPoolSize().intValue();
            this.executionTimeout = scenes.getExecutionTimeout().intValue();
        }
        this.executorService = ExecutorFactory.d("scenes.localSceneV2", this.poolSize);
        this.sceneClient = ClientFactory.getSceneClient();
        SceneV2DAO sceneV2DAO = databaseManager.getSceneV2DAO();
        this.sceneV2DAO = sceneV2DAO;
        IOTUtils.b(sceneV2DAO, "SDKConfig.Database");
        RequestFactory.d(new SceneRequestFactory());
    }

    private boolean isCloudRequestFailed(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) ? false : true;
    }

    private boolean needToUpdateModel(LocalDBScene localDBScene, LocalDBScene localDBScene2) {
        Date updatedOn = localDBScene.getUpdatedOn();
        Date updatedOn2 = localDBScene2.getUpdatedOn();
        return updatedOn2 == null || updatedOn == null || updatedOn2.compareTo(updatedOn) > 0;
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

    private IOTResponse sanitizeAndLogCloudErrorResponse(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg();
        Exception exception = iOTResponse.getException();
        if (TextUtils.a(msg) && exception != null) {
            logger.n(exception.getMessage(), exception);
        } else if (!TextUtils.a(msg)) {
            logger.m(msg);
        }
        if (exception == null) {
            iOTResponse.setException(new IOTException(Integer.valueOf(ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION), "Cloud request failed"));
        }
        return iOTResponse;
    }

    @Override // com.tplinkra.scenes.AbstractScene, com.tplinkra.scenes.Scene
    public IOTResponse<CreateSceneResponse> createScene(IOTRequest<CreateSceneRequest> iOTRequest) {
        try {
            IOTContextImpl iotContext = iOTRequest.getIotContext();
            if (iotContext == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext");
            }
            UserContext userContext = iotContext.getUserContext();
            if (userContext == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext.userContext");
            }
            IOTScene scene = ((CreateSceneRequest) iOTRequest.getData()).getScene();
            if (scene == null) {
                throw new InvalidRequestException("Mandatory parameter missing: scene");
            }
            Long accountId = scene.getAccountId();
            if (accountId == null) {
                accountId = userContext.getAccountId();
            }
            scene.setAccountId(accountId);
            String alias = scene.getAlias();
            if (Utils.h0(alias)) {
                throw new InvalidRequestException("Mandatory parameter missing: alias");
            }
            Utils.j("alias", alias, 255);
            scene.setUsageCount(0L);
            scene.setLastPlayed(null);
            scene.setControls(SceneUtils.sanitizeSceneControls(scene.getControls()));
            IOTResponse iOTResponseInvoke = this.sceneClient.invoke(iOTRequest);
            if (isCloudRequestFailed(iOTResponseInvoke)) {
                return iOTRequest.clone(IOTUtils.W(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException(), ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
            }
            CreateSceneResponse createSceneResponse = (CreateSceneResponse) iOTResponseInvoke.getData();
            this.sceneV2DAO.create(LocalSceneDBHelper.convert(createSceneResponse.getScene()));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, createSceneResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
        }
    }

    @Override // com.tplinkra.scenes.AbstractScene, com.tplinkra.scenes.Scene
    public IOTResponse<DeviceRemovedResponse> deviceRemoved(IOTRequest<DeviceRemovedRequest> iOTRequest) {
        try {
            DeviceRemovedRequest deviceRemovedRequest = (DeviceRemovedRequest) iOTRequest.getData();
            Long lF = IOTUtils.f(iOTRequest);
            String deviceId = deviceRemovedRequest.getDeviceId();
            if (Utils.h0(deviceId)) {
                throw new InvalidRequestException("Mandatory parameter missing: data.deviceId");
            }
            IOTResponse iOTResponseInvoke = this.sceneClient.invoke(iOTRequest);
            if (isCloudRequestFailed(iOTResponseInvoke)) {
                return iOTRequest.clone(IOTUtils.W(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException(), ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
            }
            this.sceneV2DAO.deviceRemoved(lF, deviceId);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeviceRemovedResponse());
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
        }
    }

    @Override // com.tplinkra.scenes.AbstractScene, com.tplinkra.scenes.Scene
    public IOTResponse<EditSceneResponse> editScene(IOTRequest<EditSceneRequest> iOTRequest) {
        try {
            IOTContextImpl iotContext = iOTRequest.getIotContext();
            if (iotContext == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext");
            }
            if (iotContext.getUserContext() == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext.userContext");
            }
            IOTScene scene = ((EditSceneRequest) iOTRequest.getData()).getScene();
            if (scene == null) {
                throw new InvalidRequestException("Mandatory parameter missing: scene");
            }
            Long id2 = scene.getId();
            if (id2 == null) {
                throw new InvalidRequestException("Mandatory parameter missing: scene.id");
            }
            String alias = scene.getAlias();
            if (!Utils.h0(alias)) {
                Utils.j("alias", alias, 255);
            }
            scene.setControls(SceneUtils.sanitizeSceneControls(scene.getControls()));
            IOTResponse iOTResponseInvoke = this.sceneClient.invoke(iOTRequest);
            if (isCloudRequestFailed(iOTResponseInvoke)) {
                return iOTRequest.clone(IOTUtils.W(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException(), ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
            }
            EditSceneResponse editSceneResponse = (EditSceneResponse) iOTResponseInvoke.getData();
            this.sceneV2DAO.update(LocalSceneDBHelper.convert(editSceneResponse.getScene()));
            editSceneResponse.setScene(LocalSceneDBHelper.convert(this.sceneV2DAO.get(id2)));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, editSceneResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
        }
    }

    @Override // com.tplinkra.scenes.AbstractScene, com.tplinkra.scenes.Scene
    public IOTResponse<GetSceneResponse> getScene(IOTRequest<GetSceneRequest> iOTRequest) {
        IOTScene scene;
        try {
            Long id2 = ((GetSceneRequest) iOTRequest.getData()).getId();
            if (id2 == null) {
                throw new InvalidRequestException("Mandatory parameter missing: id");
            }
            IOTResponse iOTResponseInvoke = this.sceneClient.invoke(iOTRequest);
            IOTResponseStatus status = iOTResponseInvoke.getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (status == iOTResponseStatus && (scene = ((GetSceneResponse) iOTResponseInvoke.getData()).getScene()) != null) {
                LocalDBScene localDBSceneConvert = LocalSceneDBHelper.convert(scene);
                if (this.sceneV2DAO.exists(localDBSceneConvert.getId())) {
                    this.sceneV2DAO.update(localDBSceneConvert);
                } else {
                    this.sceneV2DAO.create(localDBSceneConvert);
                }
            }
            LocalDBScene localDBScene = this.sceneV2DAO.get(id2);
            if (localDBScene != null) {
                IOTScene iOTSceneConvert = LocalSceneDBHelper.convert(localDBScene);
                GetSceneResponse getSceneResponse = new GetSceneResponse();
                getSceneResponse.setScene(iOTSceneConvert);
                return iOTRequest.clone(iOTResponseStatus, getSceneResponse);
            }
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_SCENE_NOT_FOUND), "Scene not found for id: " + id2);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
        }
    }

    @Override // com.tplinkra.scenes.AbstractScene, com.tplinkra.scenes.Scene
    public IOTResponse<ListScenesResponse> listScenes(IOTRequest<ListScenesRequest> iOTRequest) {
        try {
            IOTResponse iOTResponseInvoke = this.sceneClient.invoke(iOTRequest);
            if (iOTResponseInvoke.getStatus() == IOTResponseStatus.SUCCESS) {
                Map<Long, LocalDBScene> mapQueryAllSceneIds = this.sceneV2DAO.queryAllSceneIds();
                ArrayList arrayList = new ArrayList();
                List<IOTScene> listing = ((ListScenesResponse) iOTResponseInvoke.getData()).getListing();
                if (listing != null && !listing.isEmpty()) {
                    Iterator<IOTScene> it = listing.iterator();
                    while (it.hasNext()) {
                        LocalDBScene localDBSceneConvert = LocalSceneDBHelper.convert(it.next());
                        Long id2 = localDBSceneConvert.getId();
                        if (!mapQueryAllSceneIds.containsKey(id2)) {
                            this.sceneV2DAO.create(localDBSceneConvert);
                        } else if (needToUpdateModel(mapQueryAllSceneIds.get(id2), localDBSceneConvert)) {
                            this.sceneV2DAO.update(localDBSceneConvert);
                        }
                        arrayList.add(id2);
                    }
                }
                for (Long l11 : mapQueryAllSceneIds.keySet()) {
                    if (!arrayList.contains(l11)) {
                        this.sceneV2DAO.delete(l11);
                    }
                }
            }
            ListScenesRequest listScenesRequest = (ListScenesRequest) iOTRequest.getData();
            Paginator paginator = listScenesRequest.getPaginator();
            if (paginator == null) {
                paginator = Paginator.getDefault();
            } else if (Utils.L(paginator.getPageSize(), 20L) > 100) {
                paginator.setPageSize(100L);
            }
            SortBy sortBy = listScenesRequest.getSortBy();
            if (sortBy == null) {
                sortBy = new SortBy();
            }
            List<Filter> filters = listScenesRequest.getFilters();
            List<LocalDBScene> list = this.sceneV2DAO.list(paginator, filters, sortBy);
            ArrayList arrayList2 = new ArrayList();
            if (list != null && list.size() > 0) {
                Iterator<LocalDBScene> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(LocalSceneDBHelper.convert(it2.next()));
                }
            }
            ListScenesResponse listScenesResponse = new ListScenesResponse();
            listScenesResponse.setListing(arrayList2);
            listScenesResponse.setFilters(filters);
            listScenesResponse.setPaginator(paginator);
            listScenesResponse.setSortBy(sortBy);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, listScenesResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
        }
    }

    @Override // com.tplinkra.scenes.AbstractScene, com.tplinkra.scenes.Scene
    public IOTResponse<PlaySceneResponse> playScene(IOTRequest<PlaySceneRequest> iOTRequest) {
        DeviceContext deviceContextResolveExistingEndpoint;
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
            LocalDBScene localDBScene = this.sceneV2DAO.get(id2);
            if (localDBScene == null) {
                throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_SCENE_NOT_FOUND), "Scene not found for id: " + id2);
            }
            ScenePlayedRequest scenePlayedRequest = new ScenePlayedRequest();
            scenePlayedRequest.setId(id2);
            this.sceneClient.invoke(new IOTRequest(iotContext, scenePlayedRequest));
            this.sceneV2DAO.scenePlayed(id2);
            IOTScene iOTSceneConvert = LocalSceneDBHelper.convert(localDBScene);
            int size = iOTSceneConvert.getControls().size();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ExecutorCompletionService executorCompletionService = new ExecutorCompletionService(this.executorService);
            SceneControl sceneControl = null;
            for (SceneControl sceneControl2 : iOTSceneConvert.getControls()) {
                IOTContextImpl iotContext2 = sceneControl2.getIotContext();
                try {
                    deviceContextResolveExistingEndpoint = DBUtils.resolveExistingEndpoint(this.databaseManager, iotContext2.getDeviceContext());
                } catch (Exception e11) {
                    logger.m(e11.getMessage());
                    arrayList.add(iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION)));
                    size--;
                }
                if (deviceContextResolveExistingEndpoint == null || deviceContextResolveExistingEndpoint.getParentDeviceContext() == null) {
                    iotContext2.setDeviceContext(deviceContextResolveExistingEndpoint);
                    iotContext2.setUserContext(userContext);
                    executorCompletionService.submit(new InvokeSceneControl(sceneControl2));
                } else {
                    iotContext2.setDeviceContext(deviceContextResolveExistingEndpoint);
                    iotContext2.setUserContext(userContext);
                    arrayList2.add(sceneControl2.clone(IOTResponseStatus.SUCCESS, new ExecuteIOTSceneResponse()));
                    size--;
                    if (sceneControl == null) {
                        sceneControl = sceneControl2;
                    }
                }
            }
            if (sceneControl != null) {
                playSceneViaRouter(iOTRequest, sceneControl);
            }
            while (size > 0) {
                try {
                    Future futurePoll = executorCompletionService.poll(this.executionTimeout, TimeUnit.MILLISECONDS);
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
                    logger.n(e12.getMessage(), e12);
                }
            }
            PlaySceneResponse playSceneResponse = new PlaySceneResponse();
            playSceneResponse.setScene(iOTSceneConvert);
            playSceneResponse.setComplete(arrayList2);
            playSceneResponse.setFailed(arrayList);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, playSceneResponse);
        } catch (Exception e13) {
            logger.n(e13.getMessage(), e13);
            return iOTRequest.clone(IOTUtils.W(e13, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
        }
    }

    @Override // com.tplinkra.scenes.AbstractScene, com.tplinkra.scenes.Scene
    public IOTResponse<RemoveSceneResponse> removeScene(IOTRequest<RemoveSceneRequest> iOTRequest) {
        try {
            IOTContextImpl iotContext = iOTRequest.getIotContext();
            if (iotContext == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext");
            }
            if (iotContext.getUserContext() == null) {
                throw new InvalidRequestException("Mandatory parameter missing: iotContext.userContext");
            }
            Long id2 = ((RemoveSceneRequest) iOTRequest.getData()).getId();
            if (id2 == null) {
                throw new InvalidRequestException("Mandatory parameter missing: id");
            }
            IOTResponse iOTResponseInvoke = this.sceneClient.invoke(iOTRequest);
            if (isCloudRequestFailed(iOTResponseInvoke)) {
                return iOTRequest.clone(IOTUtils.W(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException(), ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
            }
            this.sceneV2DAO.delete(id2);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new RemoveSceneResponse());
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
        }
    }

    @Override // com.tplinkra.scenes.AbstractScene, com.tplinkra.scenes.Scene
    public IOTResponse<ScenePlayedResponse> scenePlayed(IOTRequest<ScenePlayedRequest> iOTRequest) {
        try {
            Long id2 = ((ScenePlayedRequest) iOTRequest.getData()).getId();
            if (id2 == null) {
                throw new InvalidRequestException("Mandatory parameter missing: id");
            }
            if (!this.sceneV2DAO.exists(id2)) {
                throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_SCENE_NOT_FOUND), "Scene not found for id: " + id2);
            }
            IOTResponse iOTResponseInvoke = this.sceneClient.invoke(iOTRequest);
            if (isCloudRequestFailed(iOTResponseInvoke)) {
                return iOTRequest.clone(IOTUtils.W(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException(), ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
            }
            this.sceneV2DAO.scenePlayed(id2);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ScenePlayedResponse());
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(IOTUtils.W(e11, ErrorConstants.IOT_GENERAL_SCENE_EXCEPTION));
        }
    }

    @Override // com.tplinkra.scenes.AbstractScene, com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void shutdown() {
        this.executorService.shutdown();
    }
}
