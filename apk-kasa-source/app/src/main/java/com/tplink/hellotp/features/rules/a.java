package com.tplink.hellotp.features.rules;

import androidx.annotation.Nullable;
import com.tplinkra.common.listing.Paginator;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.exceptions.IOTException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.router.iotrouter.rules.AbstractRouterRules;
import com.tplinkra.router.iotrouter.rules.RouterRulesRequestFactory;
import com.tplinkra.router.iotrouter.rules.impl.CreateRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.CreateRuleResponse;
import com.tplinkra.router.iotrouter.rules.impl.DeleteRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.DeleteRuleResponse;
import com.tplinkra.router.iotrouter.rules.impl.ListRulesRequest;
import com.tplinkra.router.iotrouter.rules.impl.ListRulesResponse;
import com.tplinkra.router.iotrouter.rules.impl.ReadRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.ReadRuleResponse;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleResponse;
import com.tplinkra.router.iotrouter.xml.Rule;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: LocalRules.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends AbstractRouterRules {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final SDKLogger f20237e = SDKLogger.v(a.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f20238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudClient f20239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Long, Rule> f20240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Lock f20241d;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.rules.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocalRules.java */
    class RunnableC0334a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IOTRequest f20242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ResponseHandler f20243b;

        RunnableC0334a(IOTRequest iOTRequest, ResponseHandler responseHandler) {
            this.f20242a = iOTRequest;
            this.f20243b = responseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f20243b.handle(a.this.invoke(this.f20242a));
            } catch (Exception e11) {
                this.f20243b.handle(this.f20242a.clone(e11));
            }
        }
    }

    public a(MessageBroker messageBroker) {
        super(messageBroker);
        this.f20241d = new ReentrantLock();
        this.f20238a = Executors.newSingleThreadScheduledExecutor();
        this.f20239b = ClientFactory.getRuleClient();
        this.f20240c = new ConcurrentHashMap();
        RequestFactory.d(new RouterRulesRequestFactory());
    }

    private void d(IOTRequest iOTRequest) {
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        IOTUtils.b(iotContext, "iotContext");
        IOTUtils.b(iotContext.getUserContext(), "iotContext.userContext");
    }

    private Map<Long, Rule> h() {
        return this.f20240c;
    }

    private boolean isCloudRequestFailed(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) ? false : true;
    }

    private IOTResponse sanitizeAndLogCloudErrorResponse(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg();
        Exception exception = iOTResponse.getException();
        if (TextUtils.a(msg) && exception != null) {
            f20237e.n(exception.getMessage(), exception);
        } else if (!TextUtils.a(msg)) {
            f20237e.m(msg);
        }
        if (exception == null) {
            iOTResponse.setException(new IOTException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), "Cloud request failed"));
        }
        return iOTResponse;
    }

    @Override // com.tplinkra.router.iotrouter.rules.AbstractRouterRules
    public IOTResponse<CreateRuleResponse> createRule(IOTRequest<CreateRuleRequest> iOTRequest) {
        try {
            d(iOTRequest);
            IOTUtils.b(((CreateRuleRequest) iOTRequest.getData()).getRule(), "rule");
            try {
                this.f20241d.lock();
                IOTResponse iOTResponseInvoke = this.f20239b.invoke(iOTRequest);
                if (isCloudRequestFailed(iOTResponseInvoke)) {
                    return iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException()));
                }
                Rule rule = ((CreateRuleResponse) iOTResponseInvoke.getData()).getRule();
                this.f20240c.put(rule.getCloudRuleId(), rule);
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, (CreateRuleResponse) iOTResponseInvoke.getData());
            } finally {
                this.f20241d.unlock();
            }
        } catch (Exception e11) {
            f20237e.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.router.iotrouter.rules.AbstractRouterRules
    public IOTResponse<DeleteRuleResponse> deleteRule(IOTRequest<DeleteRuleRequest> iOTRequest) {
        try {
            d(iOTRequest);
            DeleteRuleRequest deleteRuleRequest = (DeleteRuleRequest) iOTRequest.getData();
            IOTUtils.b(deleteRuleRequest.getId(), "ruleId");
            try {
                this.f20241d.lock();
                IOTResponse iOTResponseInvoke = this.f20239b.invoke(iOTRequest);
                if (isCloudRequestFailed(iOTResponseInvoke)) {
                    return iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException()));
                }
                this.f20240c.remove(deleteRuleRequest.getId());
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, (DeleteRuleResponse) iOTResponseInvoke.getData());
            } finally {
                this.f20241d.unlock();
            }
        } catch (Exception e11) {
            f20237e.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    public void e() {
        this.f20240c.clear();
    }

    public List<Rule> f() {
        return new ArrayList(h().values());
    }

    @Nullable
    public Rule g(Long l11) {
        return this.f20240c.get(l11);
    }

    @Override // com.tplinkra.router.iotrouter.rules.AbstractRouterRules, com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        this.f20238a.submit(new RunnableC0334a(iOTRequest, responseHandler));
    }

    @Override // com.tplinkra.router.iotrouter.rules.AbstractRouterRules
    public IOTResponse<ListRulesResponse> listRules(IOTRequest<ListRulesRequest> iOTRequest) {
        try {
            d(iOTRequest);
            ListRulesRequest listRulesRequest = (ListRulesRequest) iOTRequest.getData();
            Paginator paginator = listRulesRequest.getPaginator();
            if (paginator == null) {
                paginator = Paginator.getDefault();
                paginator.setPageSize(50L);
            } else if (Utils.L(paginator.getPageSize(), 50L) > 100) {
                paginator.setPageSize(100L);
            }
            listRulesRequest.setPaginator(paginator);
            try {
                this.f20241d.lock();
                IOTResponse iOTResponseInvoke = this.f20239b.invoke(iOTRequest);
                if (isCloudRequestFailed(iOTResponseInvoke)) {
                    return iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException()));
                }
                List<Rule> listing = ((ListRulesResponse) iOTResponseInvoke.getData()).getListing();
                if (listing != null) {
                    this.f20240c.clear();
                    for (Rule rule : listing) {
                        this.f20240c.put(rule.getCloudRuleId(), rule);
                    }
                }
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, (ListRulesResponse) iOTResponseInvoke.getData());
            } finally {
                this.f20241d.unlock();
            }
        } catch (Exception e11) {
            f20237e.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.router.iotrouter.rules.AbstractRouterRules
    public IOTResponse<ReadRuleResponse> readRule(IOTRequest<ReadRuleRequest> iOTRequest) {
        try {
            d(iOTRequest);
            IOTUtils.b(((ReadRuleRequest) iOTRequest.getData()).getId(), "ruleId");
            try {
                this.f20241d.lock();
                IOTResponse iOTResponseInvoke = this.f20239b.invoke(iOTRequest);
                if (isCloudRequestFailed(iOTResponseInvoke)) {
                    return iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException()));
                }
                Rule rule = ((ReadRuleResponse) iOTResponseInvoke.getData()).getRule();
                this.f20240c.put(rule.getCloudRuleId(), rule);
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, (ReadRuleResponse) iOTResponseInvoke.getData());
            } finally {
                this.f20241d.unlock();
            }
        } catch (Exception e11) {
            f20237e.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.router.iotrouter.rules.AbstractRouterRules
    public IOTResponse<UpdateRuleResponse> updateRule(IOTRequest<UpdateRuleRequest> iOTRequest) {
        try {
            d(iOTRequest);
            IOTUtils.b(((UpdateRuleRequest) iOTRequest.getData()).getRule(), "rule");
            try {
                this.f20241d.lock();
                IOTResponse iOTResponseInvoke = this.f20239b.invoke(iOTRequest);
                if (isCloudRequestFailed(iOTResponseInvoke)) {
                    return iOTRequest.clone(IOTUtils.V(sanitizeAndLogCloudErrorResponse(iOTResponseInvoke).getException()));
                }
                Rule rule = ((UpdateRuleResponse) iOTResponseInvoke.getData()).getRule();
                this.f20240c.put(rule.getCloudRuleId(), rule);
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, (UpdateRuleResponse) iOTResponseInvoke.getData());
            } finally {
                this.f20241d.unlock();
            }
        } catch (Exception e11) {
            f20237e.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }
}
