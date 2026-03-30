package com.tplinkra.scenes;

import ch0.d;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.e;
import com.google.gson.h;
import com.google.gson.j;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.common.listing.ListingUtils;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.LocalDBScene;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.scenes.impl.IOTScene;
import com.tplinkra.scenes.impl.ListScenesRequest;
import com.tplinkra.scenes.impl.SceneControl;
import com.tplinkra.scenes.impl.SceneControls;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SceneUtils {
    private static final String ENCODING = "UTF-8";
    private static final SDKLogger logger = SDKLogger.v(SceneUtils.class);

    public static void applyFilterDefaults(IOTRequest<ListScenesRequest> iOTRequest) {
        ListScenesRequest listScenesRequest = (ListScenesRequest) iOTRequest.getData();
        if (listScenesRequest.getFilters() == null) {
            listScenesRequest.setFilters(new ArrayList());
        }
        Paginator paginator = listScenesRequest.getPaginator();
        if (paginator == null) {
            paginator = Paginator.getDefault();
            listScenesRequest.setPaginator(paginator);
        }
        if (paginator.getPageSize() != null && paginator.getPageSize().longValue() > 100) {
            paginator.setPageSize(100L);
        }
        if (paginator.getFrom() == null) {
            paginator.setFrom(0L);
        }
        if (listScenesRequest.getSortBy() == null) {
            listScenesRequest.setSortBy(ListingUtils.getSortBy("updatedOn", false));
        }
    }

    public static IOTScene convert(j jVar) {
        return convert(jVar, false);
    }

    public static SceneControl getSceneControl(IOTContext iOTContext, Request request) {
        return new SceneControl(iOTContext, request);
    }

    public static SceneControls getSceneData(byte[] bArr) throws UnknownDeviceException, IOException {
        if (bArr == null) {
            return null;
        }
        String strN = d.n(bArr, ENCODING);
        SceneControls sceneControls = new SceneControls();
        sceneControls.setControls(parseSceneData(strN));
        return sceneControls;
    }

    public static SceneControl parseSceneControl(j jVar, boolean z11) {
        try {
            j jVarF = jVar.f();
            j jVarU = jVarF.u("iotContext");
            if (jVarU == null) {
                return null;
            }
            j jVarU2 = jVarU.u("deviceContext");
            j jVarU3 = jVarU.u("userContext");
            DeviceContext deviceContext = (DeviceContext) Utils.B(jVarU2, DeviceContextImpl.class);
            IOTContextImpl iOTContextImpl = new IOTContextImpl((UserContext) Utils.B(jVarU3, UserContextImpl.class), deviceContext);
            String module = DeviceFactory.getModule(deviceContext);
            if (Utils.h0(module)) {
                module = ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel())).getModule();
            }
            SceneControl sceneControl = new SceneControl(iOTContextImpl, (Request) Utils.B(jVarF.u("data"), RequestFactory.b(module, jVarF.s(FirebaseAnalytics.Param.METHOD).j())));
            if (jVarF.v("requestId")) {
                sceneControl.setRequestId(jVarF.s("requestId").j());
            }
            return sceneControl;
        } catch (UnknownDeviceException e11) {
            logger.m("##SCENE_ERROR: Unable to resolve device in a scene. " + e11.getMessage());
            if (z11) {
                throw e11;
            }
            return null;
        }
    }

    public static List<SceneControl> parseSceneControls(String str, boolean z11) throws UnknownDeviceException {
        return Utils.h0(str) ? new ArrayList() : parseSceneControls(Utils.r0(str), z11);
    }

    public static List<IOTResponse> parseSceneControlsResponse(e eVar) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < eVar.size(); i11++) {
            j jVarF = eVar.s(i11).f();
            j jVarF2 = jVarF.y(StreamControlType.REQUEST).f();
            IOTResponse iOTResponse = (IOTResponse) Utils.B(jVarF, IOTResponse.class);
            try {
                iOTResponse.setRequest(parseSceneControl(jVarF2, false));
                arrayList.add(iOTResponse);
            } catch (Exception e11) {
                logger.m("##SCENE_ERROR: Unable to resolve scene. " + e11.getMessage());
            }
        }
        return arrayList;
    }

    public static List<SceneControl> parseSceneData(String str) throws UnknownDeviceException {
        ArrayList arrayList = new ArrayList();
        Iterator<h> it = Utils.s0(str).t(LocalDBScene.CONTROLS).iterator();
        while (it.hasNext()) {
            j jVarF = it.next().f();
            j jVarU = jVarF.u("iotContext");
            if (jVarU != null) {
                j jVarU2 = jVarU.u("deviceContext");
                j jVarU3 = jVarU.u("userContext");
                if (jVarU2.v("deviceCategory")) {
                    jVarU2.y("deviceCategory");
                }
                DeviceContext deviceContext = (DeviceContext) Utils.B(jVarU2, DeviceContextImpl.class);
                IOTContextImpl iOTContextImpl = new IOTContextImpl((UserContext) Utils.B(jVarU3, UserContextImpl.class), deviceContext);
                String module = DeviceFactory.getModule(deviceContext);
                if (Utils.h0(module)) {
                    module = ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel())).getModule();
                }
                SceneControl sceneControl = new SceneControl(iOTContextImpl, (Request) Utils.B(jVarF.u("data"), RequestFactory.b(module, jVarF.s(FirebaseAnalytics.Param.METHOD).j())));
                String strW = Utils.W(jVarF, "controlId");
                if (strW == null) {
                    strW = Utils.W(jVarF, "requestId");
                }
                sceneControl.setControlId(strW);
                arrayList.add(sceneControl);
            }
        }
        return arrayList;
    }

    public static DeviceContext sanitizeDeviceContext(DeviceContext deviceContext) {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        IOTUtils.b(deviceContext.getDeviceType(), "scene.controls[].deviceContext.deviceType");
        deviceContextImpl.setDeviceType(deviceContext.getDeviceType());
        String deviceId = deviceContext.getDeviceId();
        IOTUtils.b(deviceId, "scene.controls[].deviceContext.deviceId");
        deviceContextImpl.setDeviceId(deviceId);
        deviceContextImpl.setDeviceKey(deviceContext.getDeviceKey());
        if (deviceContext.getParentDeviceContext() == null) {
            String model = deviceContext.getModel();
            IOTUtils.b(model, "scene.controls[].deviceContext.model");
            deviceContextImpl.setModel(model);
            deviceContextImpl.setAppServerUrl(Utils.M(deviceContext.getAppServerUrl(), null));
        } else {
            DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
            IOTUtils.b(parentDeviceContext, "scene.controls[].deviceContext.parentDeviceContext");
            deviceContextImpl.setParentDeviceContext(sanitizeParentDeviceContext(parentDeviceContext));
            deviceContextImpl.setModel(Utils.M(deviceContext.getModel(), null));
        }
        return deviceContextImpl;
    }

    public static IOTContext sanitizeIOTContext(IOTContext iOTContext) {
        return new IOTContextImpl(null, sanitizeDeviceContext(iOTContext.getDeviceContext()));
    }

    private static DeviceContext sanitizeParentDeviceContext(DeviceContext deviceContext) {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        String deviceType = deviceContext.getDeviceType();
        IOTUtils.b(deviceType, "scene.controls[].deviceContext.parentDeviceContext.deviceType");
        deviceContextImpl.setDeviceType(deviceType);
        String deviceId = deviceContext.getDeviceId();
        IOTUtils.b(deviceId, "scene.controls[].deviceContext.parentDeviceContext.deviceId");
        deviceContextImpl.setDeviceId(deviceId);
        String model = deviceContext.getModel();
        IOTUtils.b(model, "scene.controls[].deviceContext.parentDeviceContext.model");
        deviceContextImpl.setModel(model);
        deviceContextImpl.setAppServerUrl(Utils.M(deviceContext.getAppServerUrl(), null));
        return deviceContextImpl;
    }

    public static SceneControl sanitizeSceneControl(SceneControl sceneControl) {
        SceneControl sceneControl2 = new SceneControl();
        sceneControl2.setRequestId(sceneControl.getRequestId());
        if (sceneControl.getIotContext() == null) {
            throw new InvalidRequestException("Mandatory parameter missing: scene.controls[].iotContext");
        }
        sceneControl2.setIotContext(sanitizeIOTContext(sceneControl.getIotContext()));
        sceneControl2.setData(sceneControl.getData());
        if (Utils.h0(sceneControl.getMethod())) {
            throw new InvalidRequestException("Mandatory parameter missing: scene.controls[].method");
        }
        sceneControl2.setMethod(sceneControl.getMethod());
        return sceneControl2;
    }

    public static List<SceneControl> sanitizeSceneControls(List<SceneControl> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<SceneControl> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(sanitizeSceneControl(it.next()));
        }
        return arrayList;
    }

    public static byte[] setScenesData(SceneControls sceneControls) throws IOException {
        if (sceneControls == null) {
            return null;
        }
        for (SceneControl sceneControl : sceneControls.getControls()) {
            if (Utils.h0(sceneControl.getControlId())) {
                sceneControl.setControlId(Utils.G());
            }
        }
        return Utils.A0(sceneControls).getBytes(ENCODING);
    }

    public static IOTScene convert(j jVar, boolean z11) {
        IOTScene iOTScene = new IOTScene();
        iOTScene.setId(Utils.V(jVar, "id"));
        iOTScene.setAccountId(Utils.V(jVar, "accountId"));
        iOTScene.setAlias(Utils.W(jVar, "alias"));
        iOTScene.setImageUrl(Utils.W(jVar, LocalDBScene.IMAGEURL));
        iOTScene.setUsageCount(Utils.V(jVar, "usageCount"));
        iOTScene.setLastPlayed(Utils.S(jVar, LocalDBScene.LASTPLAYED));
        iOTScene.setControls(parseSceneControls(jVar.t(LocalDBScene.CONTROLS), z11));
        iOTScene.setCreatedOn(Utils.S(jVar, "createdOn"));
        iOTScene.setUpdatedOn(Utils.S(jVar, "updatedOn"));
        return iOTScene;
    }

    public static List<SceneControl> parseSceneControls(e eVar, boolean z11) throws UnknownDeviceException {
        ArrayList arrayList = new ArrayList();
        if (eVar == null) {
            return arrayList;
        }
        Iterator<h> it = eVar.iterator();
        while (it.hasNext()) {
            SceneControl sceneControl = parseSceneControl(it.next().f(), z11);
            if (sceneControl != null) {
                arrayList.add(sceneControl);
            }
        }
        return arrayList;
    }
}
