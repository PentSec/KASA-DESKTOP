package com.tplinkra.lightingeffects;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.lightingeffects.impl.ActivatePredefinedEffectRequest;
import com.tplinkra.lightingeffects.impl.ActivatePredefinedEffectResponse;
import com.tplinkra.lightingeffects.impl.ChangePredefinedEffectCustomIdRequest;
import com.tplinkra.lightingeffects.impl.ChangePredefinedEffectCustomIdResponse;
import com.tplinkra.lightingeffects.impl.CreateCustomizedEffectRequest;
import com.tplinkra.lightingeffects.impl.CreateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.CreatePredefinedEffectRequest;
import com.tplinkra.lightingeffects.impl.CreatePredefinedEffectResponse;
import com.tplinkra.lightingeffects.impl.CreatePredefinedEffectTemplateRequest;
import com.tplinkra.lightingeffects.impl.CreatePredefinedEffectTemplateResponse;
import com.tplinkra.lightingeffects.impl.DeactivatePredefinedEffectRequest;
import com.tplinkra.lightingeffects.impl.DeactivatePredefinedEffectResponse;
import com.tplinkra.lightingeffects.impl.DeleteCustomizedEffectRequest;
import com.tplinkra.lightingeffects.impl.DeleteCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.DeletePredefinedEffectRequest;
import com.tplinkra.lightingeffects.impl.DeletePredefinedEffectResponse;
import com.tplinkra.lightingeffects.impl.DeletePredefinedEffectTemplateRequest;
import com.tplinkra.lightingeffects.impl.DeletePredefinedEffectTemplateResponse;
import com.tplinkra.lightingeffects.impl.ExpandLightingEffectRequest;
import com.tplinkra.lightingeffects.impl.ExpandLightingEffectResponse;
import com.tplinkra.lightingeffects.impl.ListAllPredefinedEffectsRequest;
import com.tplinkra.lightingeffects.impl.ListAllPredefinedEffectsResponse;
import com.tplinkra.lightingeffects.impl.ListCustomizedEffectsRequest;
import com.tplinkra.lightingeffects.impl.ListCustomizedEffectsResponse;
import com.tplinkra.lightingeffects.impl.ListPredefinedEffectTemplatesRequest;
import com.tplinkra.lightingeffects.impl.ListPredefinedEffectTemplatesResponse;
import com.tplinkra.lightingeffects.impl.ListPredefinedEffectsRequest;
import com.tplinkra.lightingeffects.impl.ListPredefinedEffectsResponse;
import com.tplinkra.lightingeffects.impl.RetrieveCustomizedEffectRequest;
import com.tplinkra.lightingeffects.impl.RetrieveCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.RetrievePredefinedEffectRequest;
import com.tplinkra.lightingeffects.impl.RetrievePredefinedEffectResponse;
import com.tplinkra.lightingeffects.impl.RetrievePredefinedEffectTemplateRequest;
import com.tplinkra.lightingeffects.impl.RetrievePredefinedEffectTemplateResponse;
import com.tplinkra.lightingeffects.impl.UpdateCustomizedEffectRequest;
import com.tplinkra.lightingeffects.impl.UpdateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.UpdateCustomizedEffectVersionRequest;
import com.tplinkra.lightingeffects.impl.UpdateCustomizedEffectVersionResponse;
import com.tplinkra.lightingeffects.impl.UpdatePredefinedEffectRequest;
import com.tplinkra.lightingeffects.impl.UpdatePredefinedEffectResponse;
import com.tplinkra.lightingeffects.impl.UpdatePredefinedEffectTemplateRequest;
import com.tplinkra.lightingeffects.impl.UpdatePredefinedEffectTemplateResponse;
import com.tplinkra.lightingeffects.impl.UpdatePredefinedEffectVersionRequest;
import com.tplinkra.lightingeffects.impl.UpdatePredefinedEffectVersionResponse;
import com.tplinkra.network.response.ResponseHandler;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractLightingEffects extends ComplianceService implements LightingEffects {
    public static final String MODULE = "lighting-effects";
    public static final String activatePredefinedEffect = "activatePredefinedEffect";
    public static final String changePredefinedEffectCustomId = "changePredefinedEffectCustomId";
    public static final String createCustomizedEffect = "createCustomizedEffect";
    public static final String createPredefinedEffect = "createPredefinedEffect";
    public static final String createPredefinedEffectTemplate = "createPredefinedEffectTemplate";
    public static final String deactivatePredefinedEffect = "deactivatePredefinedEffect";
    public static final String deleteCustomizedEffect = "deleteCustomizedEffect";
    public static final String deletePredefinedEffect = "deletePredefinedEffect";
    public static final String deletePredefinedEffectTemplate = "deletePredefinedEffectTemplate";
    public static final String expandLightingEffect = "expandLightingEffect";
    public static final String listAllPredefinedEffects = "listAllPredefinedEffects";
    public static final String listCustomizedEffects = "listCustomizedEffects";
    public static final String listPredefinedEffectTemplates = "listPredefinedEffectTemplates";
    public static final String listPredefinedEffects = "listPredefinedEffects";
    public static final String retrieveCustomizedEffect = "retrieveCustomizedEffect";
    public static final String retrievePredefinedEffect = "retrievePredefinedEffect";
    public static final String retrievePredefinedEffectTemplate = "retrievePredefinedEffectTemplate";
    public static final String updateCustomizedEffect = "updateCustomizedEffect";
    public static final String updateCustomizedEffectVersion = "updateCustomizedEffectVersion";
    public static final String updatePredefinedEffect = "updatePredefinedEffect";
    public static final String updatePredefinedEffectTemplate = "updatePredefinedEffectTemplate";
    public static final String updatePredefinedEffectVersion = "updatePredefinedEffectVersion";

    public AbstractLightingEffects(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new LightingEffectsRequestFactory());
    }

    public IOTResponse<ActivatePredefinedEffectResponse> activatePredefinedEffect(IOTRequest<ActivatePredefinedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ChangePredefinedEffectCustomIdResponse> changePredefinedEffectCustomId(IOTRequest<ChangePredefinedEffectCustomIdRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateCustomizedEffectResponse> createCustomizedEffect(IOTRequest<CreateCustomizedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreatePredefinedEffectResponse> createPredefinedEffect(IOTRequest<CreatePredefinedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreatePredefinedEffectTemplateResponse> createPredefinedEffectTemplate(IOTRequest<CreatePredefinedEffectTemplateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeactivatePredefinedEffectResponse> deactivatePredefinedEffect(IOTRequest<DeactivatePredefinedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteCustomizedEffectResponse> deleteCustomizedEffect(IOTRequest<DeleteCustomizedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeletePredefinedEffectResponse> deletePredefinedEffect(IOTRequest<DeletePredefinedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeletePredefinedEffectTemplateResponse> deletePredefinedEffectTemplate(IOTRequest<DeletePredefinedEffectTemplateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ExpandLightingEffectResponse> expandLightingEffect(IOTRequest<ExpandLightingEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<ListAllPredefinedEffectsResponse> listAllPredefinedEffects(IOTRequest<ListAllPredefinedEffectsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListCustomizedEffectsResponse> listCustomizedEffects(IOTRequest<ListCustomizedEffectsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListPredefinedEffectTemplatesResponse> listPredefinedEffectTemplates(IOTRequest<ListPredefinedEffectTemplatesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListPredefinedEffectsResponse> listPredefinedEffects(IOTRequest<ListPredefinedEffectsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveCustomizedEffectResponse> retrieveCustomizedEffect(IOTRequest<RetrieveCustomizedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrievePredefinedEffectResponse> retrievePredefinedEffect(IOTRequest<RetrievePredefinedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrievePredefinedEffectTemplateResponse> retrievePredefinedEffectTemplate(IOTRequest<RetrievePredefinedEffectTemplateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateCustomizedEffectResponse> updateCustomizedEffect(IOTRequest<UpdateCustomizedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateCustomizedEffectVersionResponse> updateCustomizedEffectVersion(IOTRequest<UpdateCustomizedEffectVersionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdatePredefinedEffectResponse> updatePredefinedEffect(IOTRequest<UpdatePredefinedEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdatePredefinedEffectTemplateResponse> updatePredefinedEffectTemplate(IOTRequest<UpdatePredefinedEffectTemplateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdatePredefinedEffectVersionResponse> updatePredefinedEffectVersion(IOTRequest<UpdatePredefinedEffectVersionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -1870986963:
                if (method.equals(retrievePredefinedEffectTemplate)) {
                    b11 = 0;
                }
                break;
            case -1575120579:
                if (method.equals(deleteCustomizedEffect)) {
                    b11 = 1;
                }
                break;
            case -1570273596:
                if (method.equals(listPredefinedEffectTemplates)) {
                    b11 = 2;
                }
                break;
            case -1478932389:
                if (method.equals(updateCustomizedEffect)) {
                    b11 = 3;
                }
                break;
            case -1138203974:
                if (method.equals(updatePredefinedEffectTemplate)) {
                    b11 = 4;
                }
                break;
            case -1064729353:
                if (method.equals(expandLightingEffect)) {
                    b11 = 5;
                }
                break;
            case -790817901:
                if (method.equals(retrievePredefinedEffect)) {
                    b11 = 6;
                }
                break;
            case -686987117:
                if (method.equals(changePredefinedEffectCustomId)) {
                    b11 = 7;
                }
                break;
            case -388280253:
                if (method.equals(listCustomizedEffects)) {
                    b11 = 8;
                }
                break;
            case -228838453:
                if (method.equals(deactivatePredefinedEffect)) {
                    b11 = 9;
                }
                break;
            case -210427411:
                if (method.equals(createPredefinedEffectTemplate)) {
                    b11 = 10;
                }
                break;
            case -153622983:
                if (method.equals(listAllPredefinedEffects)) {
                    b11 = 11;
                }
                break;
            case -21034546:
                if (method.equals(retrieveCustomizedEffect)) {
                    b11 = 12;
                }
                break;
            case 90436691:
                if (method.equals(createPredefinedEffect)) {
                    b11 = 13;
                }
                break;
            case 308894282:
                if (method.equals(activatePredefinedEffect)) {
                    b11 = 14;
                }
                break;
            case 860220046:
                if (method.equals(createCustomizedEffect)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 1004429309:
                if (method.equals(updateCustomizedEffectVersion)) {
                    b11 = 16;
                }
                break;
            case 1188806296:
                if (method.equals(updatePredefinedEffectVersion)) {
                    b11 = 17;
                }
                break;
            case 1443801500:
                if (method.equals(deletePredefinedEffectTemplate)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 1518239518:
                if (method.equals(listPredefinedEffects)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 1950063362:
                if (method.equals(deletePredefinedEffect)) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 2046251552:
                if (method.equals(updatePredefinedEffect)) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
        }
        switch (b11) {
            case 0:
                return retrievePredefinedEffectTemplate(iOTRequest);
            case 1:
                return deleteCustomizedEffect(iOTRequest);
            case 2:
                return listPredefinedEffectTemplates(iOTRequest);
            case 3:
                return updateCustomizedEffect(iOTRequest);
            case 4:
                return updatePredefinedEffectTemplate(iOTRequest);
            case 5:
                return expandLightingEffect(iOTRequest);
            case 6:
                return retrievePredefinedEffect(iOTRequest);
            case 7:
                return changePredefinedEffectCustomId(iOTRequest);
            case 8:
                return listCustomizedEffects(iOTRequest);
            case 9:
                return deactivatePredefinedEffect(iOTRequest);
            case 10:
                return createPredefinedEffectTemplate(iOTRequest);
            case 11:
                return listAllPredefinedEffects(iOTRequest);
            case 12:
                return retrieveCustomizedEffect(iOTRequest);
            case 13:
                return createPredefinedEffect(iOTRequest);
            case 14:
                return activatePredefinedEffect(iOTRequest);
            case 15:
                return createCustomizedEffect(iOTRequest);
            case 16:
                return updateCustomizedEffectVersion(iOTRequest);
            case 17:
                return updatePredefinedEffectVersion(iOTRequest);
            case 18:
                return deletePredefinedEffectTemplate(iOTRequest);
            case 19:
                return listPredefinedEffects(iOTRequest);
            case 20:
                return deletePredefinedEffect(iOTRequest);
            case 21:
                return updatePredefinedEffect(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}
