package com.tplinkra.lightingeffects.android;

import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.lightingeffects.AbstractLightingEffects;
import com.tplinkra.lightingeffects.impl.CreateCustomizedEffectRequest;
import com.tplinkra.lightingeffects.impl.CreateCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.DeleteCustomizedEffectRequest;
import com.tplinkra.lightingeffects.impl.DeleteCustomizedEffectResponse;
import com.tplinkra.lightingeffects.impl.ExpandLightingEffectRequest;
import com.tplinkra.lightingeffects.impl.ExpandLightingEffectResponse;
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
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: loaded from: classes7.dex */
public class LocalLightingEffects extends AbstractLightingEffects {
    private CloudClient client;

    public LocalLightingEffects(MessageBroker messageBroker) {
        super(messageBroker);
        this.client = ClientFactory.getLightingEffectsClient();
    }

    private void checkError(IOTResponse iOTResponse) {
        IOTUtils.a(iOTResponse);
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<CreateCustomizedEffectResponse> createCustomizedEffect(IOTRequest<CreateCustomizedEffectRequest> iOTRequest) {
        try {
            CreateCustomizedEffectRequest createCustomizedEffectRequest = (CreateCustomizedEffectRequest) iOTRequest.getData();
            IOTUtils.b(createCustomizedEffectRequest, "data");
            IOTUtils.b(createCustomizedEffectRequest.getEffect(), "effect");
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (CreateCustomizedEffectResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<DeleteCustomizedEffectResponse> deleteCustomizedEffect(IOTRequest<DeleteCustomizedEffectRequest> iOTRequest) {
        try {
            IOTUtils.b((DeleteCustomizedEffectRequest) iOTRequest.getData(), "data");
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (DeleteCustomizedEffectResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<ExpandLightingEffectResponse> expandLightingEffect(IOTRequest<ExpandLightingEffectRequest> iOTRequest) {
        try {
            ExpandLightingEffectRequest expandLightingEffectRequest = (ExpandLightingEffectRequest) iOTRequest.getData();
            IOTUtils.b(expandLightingEffectRequest, "data");
            IOTUtils.b(expandLightingEffectRequest.getLength(), Name.LENGTH);
            String type = expandLightingEffectRequest.getType();
            String id2 = expandLightingEffectRequest.getId();
            String customId = expandLightingEffectRequest.getCustomId();
            if (Utils.a(id2, customId)) {
                return iOTRequest.clone(new InvalidRequestException("Either of [id, customId] is required"));
            }
            boolean zH0 = Utils.h0(type);
            String str = ExpandLightingEffectRequest.CUSTOMIZED;
            if (zH0 || (!type.equalsIgnoreCase(ExpandLightingEffectRequest.PREDEFINED) && !type.equalsIgnoreCase(ExpandLightingEffectRequest.CUSTOMIZED))) {
                if (!Utils.h0(customId)) {
                    str = ExpandLightingEffectRequest.PREDEFINED;
                }
                expandLightingEffectRequest.setType(str);
            }
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (ExpandLightingEffectResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<ListCustomizedEffectsResponse> listCustomizedEffects(IOTRequest<ListCustomizedEffectsRequest> iOTRequest) {
        try {
            ListCustomizedEffectsRequest listCustomizedEffectsRequest = (ListCustomizedEffectsRequest) iOTRequest.getData();
            IOTUtils.b(listCustomizedEffectsRequest, "data");
            if (listCustomizedEffectsRequest.getPaginator() == null) {
                listCustomizedEffectsRequest.setPaginator(Paginator.getDefault());
            }
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (ListCustomizedEffectsResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<ListPredefinedEffectTemplatesResponse> listPredefinedEffectTemplates(IOTRequest<ListPredefinedEffectTemplatesRequest> iOTRequest) {
        try {
            ListPredefinedEffectTemplatesRequest listPredefinedEffectTemplatesRequest = (ListPredefinedEffectTemplatesRequest) iOTRequest.getData();
            IOTUtils.b(listPredefinedEffectTemplatesRequest, "data");
            if (listPredefinedEffectTemplatesRequest.getPaginator() == null) {
                listPredefinedEffectTemplatesRequest.setPaginator(Paginator.getDefault());
            }
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (ListPredefinedEffectTemplatesResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<ListPredefinedEffectsResponse> listPredefinedEffects(IOTRequest<ListPredefinedEffectsRequest> iOTRequest) {
        try {
            ListPredefinedEffectsRequest listPredefinedEffectsRequest = (ListPredefinedEffectsRequest) iOTRequest.getData();
            IOTUtils.b(listPredefinedEffectsRequest, "data");
            if (listPredefinedEffectsRequest.getPaginator() == null) {
                listPredefinedEffectsRequest.setPaginator(Paginator.getDefault());
            }
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (ListPredefinedEffectsResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<RetrieveCustomizedEffectResponse> retrieveCustomizedEffect(IOTRequest<RetrieveCustomizedEffectRequest> iOTRequest) {
        try {
            IOTUtils.b((RetrieveCustomizedEffectRequest) iOTRequest.getData(), "data");
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (RetrieveCustomizedEffectResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<RetrievePredefinedEffectResponse> retrievePredefinedEffect(IOTRequest<RetrievePredefinedEffectRequest> iOTRequest) {
        try {
            IOTUtils.b((RetrievePredefinedEffectRequest) iOTRequest.getData(), "data");
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (RetrievePredefinedEffectResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<RetrievePredefinedEffectTemplateResponse> retrievePredefinedEffectTemplate(IOTRequest<RetrievePredefinedEffectTemplateRequest> iOTRequest) {
        try {
            IOTUtils.b((RetrievePredefinedEffectTemplateRequest) iOTRequest.getData(), "data");
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (RetrievePredefinedEffectTemplateResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.lightingeffects.AbstractLightingEffects
    public IOTResponse<UpdateCustomizedEffectResponse> updateCustomizedEffect(IOTRequest<UpdateCustomizedEffectRequest> iOTRequest) {
        try {
            UpdateCustomizedEffectRequest updateCustomizedEffectRequest = (UpdateCustomizedEffectRequest) iOTRequest.getData();
            IOTUtils.b(updateCustomizedEffectRequest, "data");
            IOTUtils.b(updateCustomizedEffectRequest.getEffect(), "effect");
            IOTResponse iOTResponseInvoke = this.client.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (UpdateCustomizedEffectResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
