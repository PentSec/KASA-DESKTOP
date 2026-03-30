package s90;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpp2prelay.bean.request.checkrelayready.CheckRelayBean;
import com.tplink.libtpp2prelay.bean.request.checkrelayready.CheckRelayBeanWrapper;
import com.tplink.libtpp2prelay.bean.request.checkrelayready.CheckRelayContent;
import com.tplink.libtpp2prelay.bean.request.checkrelayready.CheckRelayParams;
import com.tplink.libtpp2prelay.bean.request.checkrelayready.CheckRelayWrapper;
import com.tplink.libtpp2prelay.bean.request.cloudrelay.RequestRelayBean;
import com.tplink.libtpp2prelay.bean.request.cloudrelay.RequestRelayBeanWrapper;
import com.tplink.libtpp2prelay.bean.request.cloudrelay.RequestRelayContent;
import com.tplink.libtpp2prelay.bean.request.cloudrelay.RequestRelayExtraData;
import com.tplink.libtpp2prelay.bean.request.cloudrelay.RequestRelayParams;
import com.tplink.libtpp2prelay.bean.request.cloudrelay.RequestRelayWrapper;

/* JADX INFO: compiled from: RelayRequestBodyBuilder.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a(m90.a cloudInfo, String extra) {
        CheckRelayBean checkRelayBean = new CheckRelayBean();
        CheckRelayBeanWrapper checkRelayBeanWrapper = new CheckRelayBeanWrapper();
        CheckRelayParams checkRelayParams = new CheckRelayParams();
        CheckRelayContent checkRelayContent = new CheckRelayContent();
        new CheckRelayWrapper();
        checkRelayBean.setSid(extra);
        checkRelayBeanWrapper.setPrepared(checkRelayBean);
        checkRelayParams.setRelay(checkRelayBeanWrapper);
        checkRelayParams.setMethod("do");
        checkRelayContent.setRequestData(checkRelayParams);
        if (cloudInfo.g() != 1) {
            checkRelayContent.setDeviceId(cloudInfo.e().g());
        }
        if (cloudInfo.e().h() == 1) {
            checkRelayContent.setShareList(n90.a.c(cloudInfo.e().l(), String.class));
        }
        return n90.a.a(checkRelayContent);
    }

    public static String b(m90.a cloudInfo, String relayReqUrl, String localReqUrl) {
        RequestRelayExtraData requestRelayExtraData = new RequestRelayExtraData();
        RequestRelayBean requestRelayBean = new RequestRelayBean();
        RequestRelayBeanWrapper requestRelayBeanWrapper = new RequestRelayBeanWrapper();
        RequestRelayParams requestRelayParams = new RequestRelayParams();
        RequestRelayContent requestRelayContent = new RequestRelayContent();
        new RequestRelayWrapper();
        requestRelayBean.setVersion("1.3");
        requestRelayBean.setToken(cloudInfo.e().h() == 1 ? cloudInfo.q() : cloudInfo.s());
        requestRelayBean.setStreamType(cloudInfo.r().ordinal());
        requestRelayBean.setProtocol(cloudInfo.m());
        if (cloudInfo.p() != null) {
            requestRelayBean.setRelayServer(cloudInfo.p().replace(SSLClient.HTTP_PREFIX, "").replace(SSLClient.HTTPS_PREFIX, ""));
            requestRelayBean.setRelayPort(80);
        }
        if (cloudInfo.f() != null) {
            requestRelayBean.setRelaysPort(443);
        }
        requestRelayBean.setRelayRequestUrl(relayReqUrl);
        requestRelayBean.setLocalRequestUrl(localReqUrl);
        if (cloudInfo.e().h() == 1) {
            requestRelayExtraData.setShareInfo(cloudInfo.e().k());
            requestRelayBean.setExtraData(requestRelayExtraData);
        }
        requestRelayBeanWrapper.setRequest_relay(requestRelayBean);
        requestRelayParams.setRelay(requestRelayBeanWrapper);
        requestRelayParams.setMethod("do");
        requestRelayContent.setRequestData(requestRelayParams);
        if (cloudInfo.g() != 1) {
            requestRelayContent.setDeviceId(cloudInfo.e().g());
        }
        if (cloudInfo.e().h() == 1) {
            requestRelayContent.setShareList(n90.a.c(cloudInfo.e().l(), String.class));
        }
        return n90.a.a(requestRelayContent);
    }
}
