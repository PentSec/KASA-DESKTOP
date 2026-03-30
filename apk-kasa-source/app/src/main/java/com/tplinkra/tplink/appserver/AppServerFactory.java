package com.tplinkra.tplink.appserver;

import android.os.Trace;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.AppServerParams;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.SDKConfig;
import com.tplinkra.iot.config.TPLINKAppServer;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tplink.appserver.client.AppServerClient;
import com.tplinkra.tplink.appserver.client.AppServerProxy;

/* JADX INFO: loaded from: classes7.dex */
public class AppServerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AppServer f73710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f73711b = new Object();

    public static AppServer a(AppServerParams appServerParams) {
        return b(appServerParams, null);
    }

    public static AppServer b(AppServerParams appServerParams, TokenExpiryHandler tokenExpiryHandler) {
        if (f73710a == null) {
            synchronized (f73711b) {
                Trace.beginSection("AppServerFactory.getInstance");
                if (c()) {
                    MessageBroker defaultMessageBroker = MessageBrokerFactory.getDefaultMessageBroker();
                    IOTUtils.b(Configuration.getConfig().getMock(), "SDKConfig.Mock");
                    IOTUtils.b(Configuration.getConfig().getMock().getEndpoint(), "SDKConfig.Mock.Endpoint");
                    f73710a = new AppServerProxy(defaultMessageBroker, new AppServerClient(defaultMessageBroker, Configuration.getConfig().getMock().getEndpoint()));
                } else {
                    AppServerService.O().c(appServerParams).d(tokenExpiryHandler).a();
                    f73710a = AppServerService.N();
                }
                Trace.endSection();
            }
        }
        return f73710a;
    }

    public static boolean c() {
        SDKConfig config = Configuration.getConfig();
        IOTUtils.b(config, "SDKConfig");
        TPLINKAppServer tplinkAppServer = config.getTplinkAppServer();
        IOTUtils.b(tplinkAppServer, "SDKConfig.TPLINKAppServer");
        return Utils.O(tplinkAppServer.getMock(), false);
    }

    public static AppServer getInstance() {
        return a(null);
    }
}
