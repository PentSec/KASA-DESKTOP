package com.tplinkra.iot.compliance.task;

import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.AbstractCompliance;
import com.tplinkra.iot.compliance.impl.ReportComplianceStatusRequest;
import com.tplinkra.iot.compliance.model.ReportComplianceStatus;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.message.router.impl.PostOutboundMessageRequest;
import com.tplinkra.message.router.model.MultiplePayloadsRouterMessage;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractComplianceTask implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IOTRequest f72800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AbstractCompliance f72801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ComplianceTaskHelper f72802c;

    private String c() {
        return String.format("%s-%s.%d.%s", this.f72801b.getModule(), this.f72800a.getMethod(), d(), f());
    }

    protected ReportComplianceStatusRequest a(ReportComplianceStatus reportComplianceStatus, String str) {
        String region = Configuration.getConfig().getAmazonAWS() != null ? Configuration.getConfig().getAmazonAWS().getRegion() : null;
        if (region == null && Configuration.getConfig().getIot() != null && Configuration.getConfig().getIot().getIotCloud() != null) {
            region = Configuration.getConfig().getIot().getIotCloud().getRegion();
        }
        return ReportComplianceStatusRequest.a().c(f()).b(e()).d(this.f72801b.getModule()).f(region).g(reportComplianceStatus).e(str).a();
    }

    protected IOTRequest<PostOutboundMessageRequest> b(ReportComplianceStatusRequest reportComplianceStatusRequest) {
        MultiplePayloadsRouterMessage multiplePayloadsRouterMessage = new MultiplePayloadsRouterMessage();
        multiplePayloadsRouterMessage.setType("COMPLIANCE_EVENT");
        if (IOTUtils.M() || IOTUtils.P() || IOTUtils.O()) {
            multiplePayloadsRouterMessage.setSourceRegion(IOTUtils.getCurrentRegion());
        } else {
            multiplePayloadsRouterMessage.setSourceRegion("us-east-1");
        }
        multiplePayloadsRouterMessage.setTargetRegion("us-east-1");
        String strP = JsonUtils.p(reportComplianceStatusRequest);
        LinkedList linkedList = new LinkedList();
        linkedList.add(strP);
        multiplePayloadsRouterMessage.setPayloads(linkedList);
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(multiplePayloadsRouterMessage);
        return IOTRequest.builder().accountId(d()).request(PostOutboundMessageRequest.a().b(linkedList2).a()).build();
    }

    protected abstract Long d();

    protected abstract String e();

    protected abstract String f();

    protected abstract Integer g();

    protected abstract IOTResponse h();

    protected void i(IOTRequest<PostOutboundMessageRequest> iOTRequest) {
        this.f72801b.getOutboundMessageRouterClient().invoke(iOTRequest);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r0 = com.tplinkra.common.utils.Utils.G()
            com.tplinkra.iot.compliance.AbstractCompliance r1 = r7.f72801b
            com.tplinkra.iot.server.DistributedLock r1 = r1.getDistributedLock()
            r2 = 0
            java.lang.String r3 = r7.c()     // Catch: java.lang.Throwable -> L65 java.lang.Exception -> L6a
            com.tplinkra.iot.IOTRequest r4 = r7.f72800a     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.lang.Integer r5 = r7.g()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            boolean r4 = r1.b(r4, r3, r0, r5)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            boolean r4 = com.tplinkra.common.utils.Utils.v(r4, r5)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            if (r4 == 0) goto L4b
            com.tplinkra.iot.compliance.AbstractCompliance r4 = r7.f72801b     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            r4.lockAcquired(r3, r0)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            com.tplinkra.iot.IOTResponse r4 = r7.h()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            boolean r4 = com.tplinkra.iot.util.IOTUtils.Q(r4)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            if (r4 == 0) goto L3b
            com.tplinkra.iot.compliance.model.ReportComplianceStatus r4 = com.tplinkra.iot.compliance.model.ReportComplianceStatus.SUCCESS     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            com.tplinkra.iot.compliance.impl.ReportComplianceStatusRequest r2 = r7.a(r4, r2)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            goto L43
        L3b:
            com.tplinkra.iot.compliance.model.ReportComplianceStatus r2 = com.tplinkra.iot.compliance.model.ReportComplianceStatus.FAILED     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.lang.String r4 = "process failure"
            com.tplinkra.iot.compliance.impl.ReportComplianceStatusRequest r2 = r7.a(r2, r4)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
        L43:
            com.tplinkra.iot.IOTRequest r2 = r7.b(r2)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            r7.i(r2)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            goto L5a
        L4b:
            com.tplinkra.iot.compliance.model.ReportComplianceStatus r2 = com.tplinkra.iot.compliance.model.ReportComplianceStatus.INPROGRESS     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            java.lang.String r4 = "locked"
            com.tplinkra.iot.compliance.impl.ReportComplianceStatusRequest r2 = r7.a(r2, r4)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            com.tplinkra.iot.IOTRequest r2 = r7.b(r2)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            r7.i(r2)     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
        L5a:
            boolean r2 = com.tplinkra.common.utils.Utils.h0(r3)
            if (r2 != 0) goto L8f
            goto L85
        L61:
            r2 = move-exception
            goto L90
        L63:
            r2 = move-exception
            goto L6e
        L65:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
            goto L90
        L6a:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
        L6e:
            com.tplinkra.iot.compliance.model.ReportComplianceStatus r4 = com.tplinkra.iot.compliance.model.ReportComplianceStatus.EXCEPTION     // Catch: java.lang.Throwable -> L61
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L61
            com.tplinkra.iot.compliance.impl.ReportComplianceStatusRequest r2 = r7.a(r4, r2)     // Catch: java.lang.Throwable -> L61
            com.tplinkra.iot.IOTRequest r2 = r7.b(r2)     // Catch: java.lang.Throwable -> L61
            r7.i(r2)     // Catch: java.lang.Throwable -> L61
            boolean r2 = com.tplinkra.common.utils.Utils.h0(r3)
            if (r2 != 0) goto L8f
        L85:
            com.tplinkra.iot.IOTRequest r2 = r7.f72800a
            r1.c(r2, r3, r0)
            com.tplinkra.iot.compliance.AbstractCompliance r0 = r7.f72801b
            r0.lockReleased(r3)
        L8f:
            return
        L90:
            boolean r4 = com.tplinkra.common.utils.Utils.h0(r3)
            if (r4 != 0) goto La0
            com.tplinkra.iot.IOTRequest r4 = r7.f72800a
            r1.c(r4, r3, r0)
            com.tplinkra.iot.compliance.AbstractCompliance r0 = r7.f72801b
            r0.lockReleased(r3)
        La0:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.iot.compliance.task.AbstractComplianceTask.run():void");
    }
}
