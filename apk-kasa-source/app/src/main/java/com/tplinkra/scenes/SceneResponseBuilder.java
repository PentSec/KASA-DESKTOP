package com.tplinkra.scenes;

import com.google.gson.e;
import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.schema.Nullable;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.factory.JsonIotResponseBuilder;
import com.tplinkra.scenes.impl.CreateSceneResponse;
import com.tplinkra.scenes.impl.EditSceneResponse;
import com.tplinkra.scenes.impl.GetSceneResponse;
import com.tplinkra.scenes.impl.IOTScene;
import com.tplinkra.scenes.impl.ListScenesResponse;
import com.tplinkra.scenes.impl.PlaySceneResponse;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class SceneResponseBuilder extends JsonIotResponseBuilder {
    private static final SDKLogger logger = SDKLogger.v(SceneResponseBuilder.class);

    protected SceneResponseBuilder(JsonIotResponseBuilder.Builder<?> builder) {
        super(builder);
    }

    @Nullable
    private IOTScene parseSceneFrom(j jVar) {
        if (jVar != null && jVar.v("scene")) {
            return SceneUtils.convert(jVar.s("scene").f());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.tplinkra.iot.common.ListingResponse, com.tplinkra.scenes.impl.ListScenesResponse] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.tplinkra.scenes.impl.PlaySceneResponse] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tplinkra.iot.common.Response] */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.tplinkra.scenes.impl.GetSceneResponse] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.tplinkra.scenes.impl.CreateSceneResponse, com.tplinkra.scenes.impl.EditSceneResponse] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.tplinkra.scenes.impl.CreateSceneResponse] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // com.tplinkra.iot.factory.JsonIotResponseBuilder, com.tplinkra.iot.ResponseBuilder
    public Response getData() {
        j jVarU;
        int i11;
        ?? r02;
        j jVar = this.j_response;
        ?? editSceneResponse = 0;
        if (jVar == null || !jVar.v("data")) {
            return null;
        }
        jVarU = this.j_response.u("data");
        String method = this.request.getMethod();
        method.hashCode();
        switch (method) {
            case "playScene":
                e eVarE = jVarU.v("complete") ? jVarU.y("complete").e() : null;
                e eVarE2 = jVarU.v("failed") ? jVarU.y("failed").e() : null;
                r02 = (PlaySceneResponse) Utils.B(jVarU, PlaySceneResponse.class);
                if (eVarE != null) {
                    r02.setComplete(SceneUtils.parseSceneControlsResponse(eVarE));
                }
                if (eVarE2 != null) {
                    r02.setFailed(SceneUtils.parseSceneControlsResponse(eVarE2));
                }
                editSceneResponse = r02;
                break;
            case "editScene":
                editSceneResponse = new EditSceneResponse();
                editSceneResponse.setScene(parseSceneFrom(jVarU));
                break;
            case "createScene":
                editSceneResponse = new CreateSceneResponse();
                editSceneResponse.setScene(parseSceneFrom(jVarU));
                break;
            case "listScenes":
                e eVarE3 = jVarU.v("listing") ? jVarU.y("listing").e() : null;
                r02 = (ListScenesResponse) Utils.B(jVarU, ListScenesResponse.class);
                ArrayList arrayList = new ArrayList();
                r02.setListing(arrayList);
                if (eVarE3 != null) {
                    for (i11 = 0; i11 < eVarE3.size(); i11++) {
                        try {
                            arrayList.add(SceneUtils.convert(eVarE3.s(i11).f()));
                        } catch (Exception e11) {
                            logger.m("##SCENE_ERROR: Unable to resolve scene. " + e11.getMessage());
                        }
                    }
                }
                editSceneResponse = r02;
                break;
            case "getScene":
                editSceneResponse = new GetSceneResponse();
                editSceneResponse.setScene(parseSceneFrom(jVarU));
                break;
        }
        return editSceneResponse != 0 ? editSceneResponse : super.getData();
    }
}
