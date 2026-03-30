package com.tplink.hellotp.features.smartactions;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.smartactions.android.LocalSmartActions;
import com.tplinkra.smartactions.impl.CreateRuleRequest;
import com.tplinkra.smartactions.impl.CreateRuleResponse;
import com.tplinkra.smartactions.impl.DeleteRuleRequest;
import com.tplinkra.smartactions.impl.DeleteRuleResponse;
import com.tplinkra.smartactions.impl.DisableRuleRequest;
import com.tplinkra.smartactions.impl.DisableRuleResponse;
import com.tplinkra.smartactions.impl.EnableRuleRequest;
import com.tplinkra.smartactions.impl.EnableRuleResponse;
import com.tplinkra.smartactions.impl.ListRulesRequest;
import com.tplinkra.smartactions.impl.ListRulesResponse;
import com.tplinkra.smartactions.impl.RetrieveQuotaRequest;
import com.tplinkra.smartactions.impl.RetrieveQuotaResponse;
import com.tplinkra.smartactions.impl.RetrieveRuleRequest;
import com.tplinkra.smartactions.impl.RetrieveRuleResponse;
import com.tplinkra.smartactions.impl.UpdateRuleRequest;
import com.tplinkra.smartactions.impl.UpdateRuleResponse;
import com.tplinkra.smartactions.model.AccountQuota;
import com.tplinkra.smartactions.model.Rule;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public class AppLocalSmartActions extends LocalSmartActions {
    private Lock LOCK;
    private ExecutorService executorService;
    private Map<String, AccountQuota> quotasMap;
    private Map<String, Rule> rulesMap;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IOTRequest f21117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ResponseHandler f21118b;

        a(IOTRequest iOTRequest, ResponseHandler responseHandler) {
            this.f21117a = iOTRequest;
            this.f21118b = responseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f21118b.handle(AppLocalSmartActions.this.invoke(this.f21117a));
            } catch (Exception e11) {
                this.f21118b.handle(this.f21117a.clone(e11));
            }
        }
    }

    public AppLocalSmartActions(MessageBroker messageBroker, km.a aVar) {
        super(messageBroker, aVar, aVar);
        this.LOCK = new ReentrantLock();
        this.executorService = Executors.newSingleThreadScheduledExecutor();
        this.rulesMap = new ConcurrentHashMap();
        this.quotasMap = new ConcurrentHashMap();
    }

    @Override // com.tplinkra.smartactions.android.LocalSmartActions, com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<CreateRuleResponse> createRule(IOTRequest<CreateRuleRequest> iOTRequest) {
        IOTResponse<CreateRuleResponse> iOTResponseCreateRule = super.createRule(iOTRequest);
        if (IOTUtils.Q(iOTResponseCreateRule)) {
            Rule rule = iOTResponseCreateRule.getData().getRule();
            try {
                this.LOCK.lock();
                this.rulesMap.put(rule.getId(), rule);
            } finally {
                this.LOCK.unlock();
            }
        }
        return iOTResponseCreateRule;
    }

    public void deleteAll() {
        this.rulesMap.clear();
    }

    public void deleteQuotas() {
        this.quotasMap.clear();
    }

    @Override // com.tplinkra.smartactions.android.LocalSmartActions, com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<DeleteRuleResponse> deleteRule(IOTRequest<DeleteRuleRequest> iOTRequest) {
        IOTResponse<DeleteRuleResponse> iOTResponseDeleteRule = super.deleteRule(iOTRequest);
        if (IOTUtils.Q(iOTResponseDeleteRule)) {
            try {
                this.LOCK.lock();
                this.rulesMap.remove(((DeleteRuleRequest) iOTRequest.getData()).getId());
            } finally {
                this.LOCK.unlock();
            }
        }
        return iOTResponseDeleteRule;
    }

    @Override // com.tplinkra.smartactions.android.LocalSmartActions, com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<DisableRuleResponse> disableRule(IOTRequest<DisableRuleRequest> iOTRequest) {
        IOTResponse<DisableRuleResponse> iOTResponseDisableRule = super.disableRule(iOTRequest);
        if (IOTUtils.Q(iOTResponseDisableRule)) {
            try {
                this.LOCK.lock();
                Rule rule = this.rulesMap.get(((DisableRuleRequest) iOTRequest.getData()).getId());
                if (rule != null) {
                    rule.setEnabled(Boolean.FALSE);
                }
            } finally {
                this.LOCK.unlock();
            }
        }
        return iOTResponseDisableRule;
    }

    @Override // com.tplinkra.smartactions.android.LocalSmartActions, com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<EnableRuleResponse> enableRule(IOTRequest<EnableRuleRequest> iOTRequest) {
        IOTResponse<EnableRuleResponse> iOTResponseEnableRule = super.enableRule(iOTRequest);
        if (IOTUtils.Q(iOTResponseEnableRule)) {
            try {
                this.LOCK.lock();
                Rule rule = this.rulesMap.get(((EnableRuleRequest) iOTRequest.getData()).getId());
                if (rule != null) {
                    rule.setEnabled(Boolean.TRUE);
                }
            } finally {
                this.LOCK.unlock();
            }
        }
        return iOTResponseEnableRule;
    }

    @Nullable
    public AccountQuota getQuota(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.quotasMap.get(str);
    }

    @Nullable
    public Rule getRule(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.rulesMap.get(str);
    }

    @NonNull
    public List<Rule> getRules() {
        return new ArrayList(this.rulesMap.values());
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        this.executorService.submit(new a(iOTRequest, responseHandler));
    }

    @Override // com.tplinkra.smartactions.android.LocalSmartActions, com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<ListRulesResponse> listRules(IOTRequest<ListRulesRequest> iOTRequest) {
        IOTResponse<ListRulesResponse> iOTResponseListRules = super.listRules(iOTRequest);
        if (IOTUtils.Q(iOTResponseListRules)) {
            try {
                this.LOCK.lock();
                deleteAll();
                List<Rule> listing = iOTResponseListRules.getData().getListing();
                if (listing != null) {
                    for (Rule rule : listing) {
                        this.rulesMap.put(rule.getId(), rule);
                    }
                }
            } finally {
                this.LOCK.unlock();
            }
        }
        return iOTResponseListRules;
    }

    @Override // com.tplinkra.smartactions.android.LocalSmartActions, com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<RetrieveQuotaResponse> retrieveQuota(IOTRequest<RetrieveQuotaRequest> iOTRequest) {
        IOTResponse<RetrieveQuotaResponse> iOTResponseRetrieveQuota = super.retrieveQuota(iOTRequest);
        if (IOTUtils.Q(iOTResponseRetrieveQuota)) {
            try {
                this.LOCK.lock();
                AccountQuota accountQuota = iOTResponseRetrieveQuota.getData().getAccountQuota();
                this.quotasMap.put(accountQuota.getKey(), accountQuota);
            } finally {
                this.LOCK.unlock();
            }
        }
        return iOTResponseRetrieveQuota;
    }

    @Override // com.tplinkra.smartactions.android.LocalSmartActions, com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<RetrieveRuleResponse> retrieveRule(IOTRequest<RetrieveRuleRequest> iOTRequest) {
        IOTResponse<RetrieveRuleResponse> iOTResponseRetrieveRule = super.retrieveRule(iOTRequest);
        if (IOTUtils.Q(iOTResponseRetrieveRule)) {
            try {
                this.LOCK.lock();
                Rule rule = iOTResponseRetrieveRule.getData().getRule();
                this.rulesMap.put(rule.getId(), rule);
            } finally {
                this.LOCK.unlock();
            }
        }
        return iOTResponseRetrieveRule;
    }

    @Override // com.tplinkra.smartactions.android.LocalSmartActions, com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<UpdateRuleResponse> updateRule(IOTRequest<UpdateRuleRequest> iOTRequest) {
        IOTResponse<UpdateRuleResponse> iOTResponseUpdateRule = super.updateRule(iOTRequest);
        if (IOTUtils.Q(iOTResponseUpdateRule)) {
            try {
                this.LOCK.lock();
                Rule rule = iOTResponseUpdateRule.getData().getRule();
                this.rulesMap.put(rule.getId(), rule);
            } finally {
                this.LOCK.unlock();
            }
        }
        return iOTResponseUpdateRule;
    }
}
