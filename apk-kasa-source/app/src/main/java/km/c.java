package km;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.smartactions.AppLocalSmartActions;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.smartactions.AbstractSmartActions;
import com.tplinkra.smartactions.SmartActions;
import com.tplinkra.smartactions.impl.UpdateRuleRequest;
import com.tplinkra.smartactions.model.Rule;

/* JADX INFO: compiled from: SmartActionsRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zd0.a f81105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractSmartActions f81106b;

    public c(zd0.a aVar, SmartActions smartActions) {
        this.f81105a = aVar;
        this.f81106b = (AbstractSmartActions) smartActions;
    }

    private <T extends Request> void d(T t11, ResponseHandler responseHandler) {
        this.f81106b.invoke(IOTRequest.builder().withIotContext(ContextFactory.b(td0.c.o(this.f81105a), null)).withRequest(t11).build(), responseHandler);
    }

    public void a() {
        ((AppLocalSmartActions) this.f81106b).deleteQuotas();
    }

    public void b() {
        ((AppLocalSmartActions) this.f81106b).deleteAll();
    }

    @Nullable
    public Rule c(String str) {
        return ((AppLocalSmartActions) this.f81106b).getRule(str);
    }

    public void e(Rule rule, ResponseHandler responseHandler) {
        UpdateRuleRequest updateRuleRequest = new UpdateRuleRequest();
        updateRuleRequest.setRule(rule);
        d(updateRuleRequest, responseHandler);
    }
}
