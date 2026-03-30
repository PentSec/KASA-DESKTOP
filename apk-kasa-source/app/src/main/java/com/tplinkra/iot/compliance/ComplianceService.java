package com.tplinkra.iot.compliance;

import ch0.c;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.compliance.model.ComplianceFSConfig;
import com.tplinkra.iot.compliance.service.ComplianceFSService;
import com.tplinkra.iot.compliance.utils.ComplianceUtils;
import com.tplinkra.iot.exceptions.IOTIOException;
import com.tplinkra.iot.exceptions.MandatoryParameterMissingException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import java.io.File;
import java.io.IOException;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes7.dex */
public class ComplianceService extends AbstractCompliance {
    private static final SDKLogger logger = SDKLogger.v(ComplianceService.class);
    private ComplianceFSService complianceFS;

    public ComplianceService(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new ComplianceRequestFactory());
        this.complianceFS = new ComplianceFSService(getModule());
    }

    public void cleanup(String str) throws IOTIOException {
        try {
            this.complianceFS.a(str);
        } catch (IOException e11) {
            throw new IOTIOException(String.format("Cleanup compliance json file error, (%s) %s", getModule(), str), e11);
        }
    }

    public <T> void generateComplianceJsonFile(String str, String str2, T t11) throws IOTIOException {
        try {
            if (Utils.n0(t11)) {
                return;
            }
            this.complianceFS.c(str, str2, t11);
        } catch (IOException e11) {
            throw new IOTIOException(String.format("Generate compliance json file error, (%s) %s/%s.json", getModule(), str, str2), e11);
        }
    }

    public ComplianceFSService getComplianceFS() {
        return this.complianceFS;
    }

    public void uploadResources(ComplianceStore complianceStore, String str, Long l11, String str2) throws IOTIOException {
        uploadResources(complianceStore, str, l11, str2, Boolean.TRUE);
    }

    public void uploadResources(ComplianceStore complianceStore, String str, Long l11, String str2, Boolean bool) throws IOTIOException {
        boolean z11;
        try {
            ComplianceFSConfig fsConfig = this.complianceFS.getFsConfig();
            if (Utils.h0(fsConfig.getBasePath())) {
                throw new MandatoryParameterMissingException("Compliance.TmpLocalStoragePath");
            }
            String strB = ComplianceUtils.b(fsConfig.getBasePath(), fsConfig.getModule(), str2);
            File file = new File(strB);
            if (file.exists() && file.isDirectory() && c.n(file, new String[]{"json"}, true).size() > 0) {
                complianceStore.a(str, strB + MqttTopic.TOPIC_LEVEL_SEPARATOR, l11, str2, bool);
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return;
            }
            logger.z(String.format("No compliance resources need to be uploaded, (%s) %s - %s", getModule(), str2, str));
        } catch (Exception e11) {
            throw new IOTIOException(String.format("Upload compliance resources error, (%s) %s - %s", getModule(), str2, str), e11);
        }
    }

    public <T> void generateComplianceJsonFile(String str, String str2, List<T> list) throws IOTIOException {
        try {
            if (Utils.i0(list)) {
                return;
            }
            this.complianceFS.d(str, str2, list);
        } catch (IOException e11) {
            throw new IOTIOException(String.format("Generate compliance json file error, (%s) %s/%s.json", getModule(), str, str2), e11);
        }
    }
}
