package ba0;

import com.tplink.libtpp2pstun.bean.request.cloudp2pconnect.StunRequestBean;
import com.tplink.libtpp2pstun.bean.request.cloudp2pconnect.StunRequestBeanWrapper;
import com.tplink.libtpp2pstun.bean.request.cloudp2pconnect.StunRequestContent;
import com.tplink.libtpp2pstun.bean.request.cloudp2pconnect.StunRequestParams;
import com.tplink.libtpp2pstun.bean.request.cloudp2pconnect.StunRequestWrapper;
import com.tplink.libtpp2pstun.bean.request.cloudstunisready.CheckStunBean;
import com.tplink.libtpp2pstun.bean.request.cloudstunisready.CheckStunBeanWrapper;
import com.tplink.libtpp2pstun.bean.request.cloudstunisready.CheckStunContent;
import com.tplink.libtpp2pstun.bean.request.cloudstunisready.CheckStunParams;
import com.tplink.libtpp2pstun.bean.request.cloudstunisready.CheckStunWrapper;
import ea0.c;

/* JADX INFO: compiled from: StunRequestBodyBuilder.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a(m90.a cloudInfo, c natInfo) {
        StunRequestBean stunRequestBean = new StunRequestBean();
        StunRequestBeanWrapper stunRequestBeanWrapper = new StunRequestBeanWrapper();
        StunRequestParams stunRequestParams = new StunRequestParams();
        StunRequestContent stunRequestContent = new StunRequestContent();
        new StunRequestWrapper();
        if (cloudInfo.t() < 4) {
            stunRequestBean.setVersion("1.1");
        } else {
            stunRequestBean.setVersion("2.0");
        }
        stunRequestBean.setAppImpVersion(4);
        stunRequestBean.setPublicIp(natInfo.d());
        stunRequestBean.setPublicPort(natInfo.e());
        stunRequestBean.setPrivateIp(natInfo.a());
        stunRequestBean.setPrivatePort(natInfo.b());
        stunRequestBean.setNatType(natInfo.c());
        boolean z11 = cloudInfo.j() > 0;
        if (z11) {
            stunRequestBean.setLocalServerPort(Integer.valueOf(cloudInfo.j()));
        }
        stunRequestBean.setStunUrl(cloudInfo.p());
        if (cloudInfo.e().h() != 0) {
            stunRequestBean.setShareInfo(cloudInfo.e().k());
        }
        if (z11) {
            stunRequestBeanWrapper.setBean(stunRequestBean);
            stunRequestParams.setKasa(stunRequestBeanWrapper);
        } else if (cloudInfo.e().i()) {
            stunRequestBeanWrapper.setC420Bean(stunRequestBean);
            stunRequestParams.setC420Params(stunRequestBeanWrapper);
            stunRequestParams.setMethod("request_p2p");
        } else {
            stunRequestBeanWrapper.setBean(stunRequestBean);
            stunRequestParams.setParams(stunRequestBeanWrapper);
            stunRequestParams.setMethod("do");
        }
        stunRequestContent.setRequestData(stunRequestParams);
        if (cloudInfo.g() != 1) {
            stunRequestContent.setDeviceId(cloudInfo.e().g());
        }
        if (cloudInfo.e().h() == 1) {
            stunRequestContent.setShareList(cloudInfo.e().l());
        }
        return n90.a.a(stunRequestContent);
    }

    public static String b(m90.a cloudInfo, String session) {
        CheckStunBean checkStunBean = new CheckStunBean();
        CheckStunBeanWrapper checkStunBeanWrapper = new CheckStunBeanWrapper();
        CheckStunParams checkStunParams = new CheckStunParams();
        CheckStunContent checkStunContent = new CheckStunContent();
        new CheckStunWrapper();
        checkStunBean.setSid(session);
        if (cloudInfo.j() > 0) {
            checkStunBeanWrapper.setBean(checkStunBean);
            checkStunParams.setKasa(checkStunBeanWrapper);
        } else if (cloudInfo.e().i()) {
            checkStunBeanWrapper.setC420Bean(checkStunBean);
            checkStunParams.setC420Param(checkStunBeanWrapper);
            checkStunParams.setMethod("is_p2p_ready");
        } else {
            checkStunBeanWrapper.setBean(checkStunBean);
            checkStunParams.setParam(checkStunBeanWrapper);
            checkStunParams.setMethod("do");
        }
        checkStunContent.setRequestData(checkStunParams);
        if (cloudInfo.g() != 1) {
            checkStunContent.setDeviceId(cloudInfo.e().g());
        }
        if (cloudInfo.e().h() == 1) {
            checkStunContent.setShareList(cloudInfo.e().l());
        }
        return n90.a.a(checkStunContent);
    }
}
