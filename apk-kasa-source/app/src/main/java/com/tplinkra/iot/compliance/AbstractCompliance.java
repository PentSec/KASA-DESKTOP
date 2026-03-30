package com.tplinkra.iot.compliance;

import com.tplinkra.common.logging.ConsoleLogger;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.distributedlock.CacheBasedDistributedLock;
import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.compliance.impl.DeleteUserAccountRequest;
import com.tplinkra.iot.compliance.impl.DeleteUserAccountResponse;
import com.tplinkra.iot.compliance.impl.RetrieveUserAccountDataRequest;
import com.tplinkra.iot.compliance.impl.RetrieveUserAccountDataResponse;
import com.tplinkra.iot.compliance.task.DeleteUserAccountTask;
import com.tplinkra.iot.compliance.task.RetrieveUserAccountDataTask;
import com.tplinkra.iot.compliance.utils.ComplianceUtils;
import com.tplinkra.iot.config.ComplianceConfig;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.config.ingress.IngressConfig;
import com.tplinkra.iot.config.messagerouter.MessageRouterConfig;
import com.tplinkra.iot.exceptions.MandatoryParameterMissingException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.server.DistributedLock;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.message.router.outbound.client.OutboundMessageRouterClient;
import com.tplinkra.network.response.ResponseHandler;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractCompliance extends Base implements Compliance {
    private static final String EXECUTOR_KEY_PREFIX = "compliance.";
    private static ExecutorService EXECUTOR_SERVICE = null;
    public static final String MODULE = "compliance";
    public static final String deleteUserAccount = "deleteUserAccount";
    private static ConsoleLogger logger = ConsoleLogger.c("AbstractCompliance");
    public static final String reportComplianceStatus = "reportComplianceStatus";
    public static final String retrieveUserAccountData = "retrieveUserAccountData";
    private ComplianceConfig complianceConfig;
    private DistributedLock distributedLock;
    private Map<String, String> lockKeyValueMap;
    private OutboundMessageRouterClient outboundMessageRouterClient;

    public AbstractCompliance(MessageBroker messageBroker) {
        super(messageBroker);
        if (!ComplianceUtils.c()) {
            logger.f("SDKConfig.Flags does not include compliance. Compliance service NOT initialized for module: " + getModule());
            return;
        }
        ComplianceConfig compliance = Configuration.getConfig().getCompliance();
        this.complianceConfig = compliance;
        IOTUtils.b(compliance, "SDKConfig.Compliance");
        this.distributedLock = CacheBasedDistributedLock.h().b(messageBroker).a();
        initializeExecutor();
        initializeOutboundMessageBrokerClient(messageBroker);
        logger.f("compliance service initialized for module: " + getModule());
    }

    private IOTResponse<DeleteUserAccountResponse> asyncDeleteUserAccount(IOTRequest<DeleteUserAccountRequest> iOTRequest) {
        try {
            DeleteUserAccountRequest deleteUserAccountRequest = (DeleteUserAccountRequest) iOTRequest.getData();
            IOTUtils.b(deleteUserAccountRequest, "data");
            IOTUtils.b(deleteUserAccountRequest.getAccountId(), "data.accountId");
            IOTUtils.b(deleteUserAccountRequest.getCorrelationId(), "data.correlationId");
            IOTUtils.b(deleteUserAccountRequest.getTimeoutInSecs(), "timeoutInSecs");
            if (Utils.n0(this.complianceConfig)) {
                return notSupported(iOTRequest);
            }
            EXECUTOR_SERVICE.submit(DeleteUserAccountTask.k().c(iOTRequest).b(this).a());
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteUserAccountResponse());
        } catch (Exception unused) {
            return iOTRequest.clone(IOTResponseStatus.FAILED, new DeleteUserAccountResponse());
        }
    }

    private IOTResponse<RetrieveUserAccountDataResponse> asyncRetrieveUserAccountData(IOTRequest<RetrieveUserAccountDataRequest> iOTRequest) {
        try {
            RetrieveUserAccountDataRequest retrieveUserAccountDataRequest = (RetrieveUserAccountDataRequest) iOTRequest.getData();
            IOTUtils.b(retrieveUserAccountDataRequest, "data");
            IOTUtils.b(retrieveUserAccountDataRequest.getAccountId(), "data.accountId");
            IOTUtils.b(retrieveUserAccountDataRequest.getCorrelationId(), "data.correlationId");
            IOTUtils.b(retrieveUserAccountDataRequest.getTimeoutInSecs(), "timeoutInSecs");
            if (Utils.n0(this.complianceConfig)) {
                return notSupported(iOTRequest);
            }
            EXECUTOR_SERVICE.submit(RetrieveUserAccountDataTask.k().c(iOTRequest).b(this).a());
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new RetrieveUserAccountDataResponse());
        } catch (Exception unused) {
            return iOTRequest.clone(IOTResponseStatus.FAILED, new RetrieveUserAccountDataResponse());
        }
    }

    private String getExecutorKey() {
        return EXECUTOR_KEY_PREFIX + getModule();
    }

    private void initializeExecutor() {
        Integer threadPoolSize = this.complianceConfig.getThreadPoolSize();
        IOTUtils.b(threadPoolSize, "SDKConfig.ComplianceConfig.ThreadPoolSize");
        IOTUtils.b(this.complianceConfig.getThreadPoolTimeoutInSecs(), "SDKConfig.ComplianceConfig.ThreadPoolTimeout");
        EXECUTOR_SERVICE = ExecutorFactory.d(getExecutorKey(), threadPoolSize.intValue());
        this.lockKeyValueMap = new ConcurrentHashMap();
    }

    private void initializeOutboundMessageBrokerClient(MessageBroker messageBroker) {
        IngressConfig ingress = Configuration.getConfig().getIngress();
        MessageRouterConfig messageRouter = Configuration.getConfig().getMessageRouter();
        if (Utils.n0(ingress) && Utils.n0(messageRouter)) {
            throw new MandatoryParameterMissingException("SDKConfig.MessageRouter / SDKConfig.IngressConfig");
        }
        EndpointConfig endpointConfigB = Utils.n0(messageRouter) ? ingress.b(IOTUtils.getCurrentRegion()) : messageRouter.getOutboundEndpoint();
        IOTUtils.b(endpointConfigB, "SDKConfig.MessageRouter.OutboundEndpoint / SDKConfig.IngressConfig");
        this.outboundMessageRouterClient = new OutboundMessageRouterClient(messageBroker, endpointConfigB);
    }

    public IOTResponse<DeleteUserAccountResponse> deleteUserAccount(IOTRequest<DeleteUserAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public DistributedLock getDistributedLock() {
        return this.distributedLock;
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    public OutboundMessageRouterClient getOutboundMessageRouterClient() {
        return this.outboundMessageRouterClient;
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public void lockAcquired(String str, String str2) {
        this.lockKeyValueMap.put(str, str2);
    }

    public void lockReleased(String str) {
        this.lockKeyValueMap.remove(str);
    }

    public IOTResponse<RetrieveUserAccountDataResponse> retrieveUserAccountData(IOTRequest<RetrieveUserAccountDataRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public void shutdown() {
        if (ComplianceUtils.c()) {
            EXECUTOR_SERVICE.shutdown();
            IOTRequest iOTRequest = new IOTRequest();
            for (Map.Entry<String, String> entry : this.lockKeyValueMap.entrySet()) {
                this.distributedLock.c(iOTRequest, entry.getKey(), entry.getValue());
            }
        }
        super.shutdown();
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        if (method.equals(deleteUserAccount)) {
            return asyncDeleteUserAccount(iOTRequest);
        }
        if (method.equals(retrieveUserAccountData)) {
            return asyncRetrieveUserAccountData(iOTRequest);
        }
        return null;
    }
}
