package com.tplinkra.scenes.impl;

import com.google.gson.JsonParseException;
import com.google.gson.e;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;
import com.tplinkra.scenes.SceneUtils;
import java.lang.reflect.Type;
import java.util.List;
import z3.b;

/* JADX INFO: loaded from: classes7.dex */
@b(Deserializer.class)
public class PlaySceneResponse extends Response {
    private List<IOTResponse> complete;
    private List<IOTResponse> failed;
    private IOTScene scene;

    public static final class Deserializer implements g<PlaySceneResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public PlaySceneResponse deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            j jVarF;
            if (hVar == null || (jVarF = hVar.f()) == null) {
                return null;
            }
            e eVarE = jVarF.v("complete") ? jVarF.y("complete").e() : null;
            e eVarE2 = jVarF.v("failed") ? jVarF.y("failed").e() : null;
            j jVarF2 = jVarF.v("scene") ? jVarF.y("scene").f() : null;
            PlaySceneResponse playSceneResponse = new PlaySceneResponse();
            if (eVarE != null) {
                playSceneResponse.setComplete(SceneUtils.parseSceneControlsResponse(eVarE));
            }
            if (eVarE2 != null) {
                playSceneResponse.setFailed(SceneUtils.parseSceneControlsResponse(eVarE2));
            }
            if (jVarF2 != null) {
                playSceneResponse.setScene((IOTScene) Utils.B(jVarF2, IOTScene.class));
            }
            return playSceneResponse;
        }
    }

    public List<IOTResponse> getComplete() {
        return this.complete;
    }

    public List<IOTResponse> getFailed() {
        return this.failed;
    }

    public IOTScene getScene() {
        return this.scene;
    }

    public void setComplete(List<IOTResponse> list) {
        this.complete = list;
    }

    public void setFailed(List<IOTResponse> list) {
        this.failed = list;
    }

    public void setScene(IOTScene iOTScene) {
        this.scene = iOTScene;
    }
}
