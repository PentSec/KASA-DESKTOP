package gb0;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;

/* JADX INFO: compiled from: RemoteServerInfoUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a(String env, String deviceServerName) {
        return (deviceServerName == null || !deviceServerName.contains("aps")) ? (deviceServerName == null || !deviceServerName.contains("euw")) ? (env == null || !env.contains(AppEnvironment.BETA)) ? "http://use1-cipc-api.i.tplinknbu.com" : "http://use1-cipc-api-beta.i.tplinknbu.com" : (env == null || !env.contains(AppEnvironment.BETA)) ? "http://euw1-cipc-api.i.tplinknbu.com" : "http://aps1-cipc-api-beta.i.tplinknbu.com" : (env == null || !env.contains(AppEnvironment.BETA)) ? "http://aps1-cipc-api.i.tplinknbu.com" : "http://aps1-cipc-api-beta.i.tplinknbu.com";
    }

    public static String b(String evn, String deviceServerName) {
        return (deviceServerName == null || !deviceServerName.contains("aps")) ? (deviceServerName == null || !deviceServerName.contains("euw")) ? (evn == null || !evn.contains("dev")) ? (evn == null || !evn.contains(AppEnvironment.STAGING)) ? (evn == null || !evn.contains("beta2")) ? (evn == null || !evn.contains(AppEnvironment.BETA)) ? "http://use1-relay-dcipc.i.tplinknbu.com" : "http://aps1-relay-dcipc-beta.i.tplinknbu.com" : "http://use1-relay-dcipc-beta2.i.tplinknbu.com" : "http://use1-relay-dcipc-staging.i.tplinknbu.com" : "http://aps1-relay-dcipc-alpha.i.tplinknbu.com" : (evn == null || !evn.contains(AppEnvironment.BETA)) ? "http://euw1-relay-dcipc.i.tplinknbu.com" : "http://aps1-relay-dcipc-beta.i.tplinknbu.com" : (evn == null || !evn.contains("dev")) ? (evn == null || !evn.contains(AppEnvironment.STAGING)) ? (evn == null || !evn.contains("beta2")) ? (evn == null || !evn.contains(AppEnvironment.BETA)) ? "http://aps1-relay-dcipc.i.tplinknbu.com" : "http://aps1-relay-dcipc-beta.i.tplinknbu.com" : "http://aps1-relay-dcipc-beta2.i.tplinknbu.com" : "http://aps1-relay-dcipc-staging.i.tplinknbu.com" : "http://aps1-relay-dcipc-alpha.i.tplinknbu.com";
    }

    public static String c(String env, String deviceServerName) {
        return (deviceServerName == null || !deviceServerName.contains("aps")) ? (deviceServerName == null || !deviceServerName.contains("euw")) ? (env == null || !env.contains(AppEnvironment.BETA)) ? "us-stun.tplinkcloud.com" : "us-stun-beta.tplinkcloud.com" : (env == null || !env.contains(AppEnvironment.BETA)) ? "ie-stun.tplinkcloud.com" : "us-stun-beta.tplinkcloud.com" : (env == null || !env.contains(AppEnvironment.BETA)) ? "sg-stun.tplinkcloud.com" : "sg-stun-beta.tplinkcloud.com";
    }
}
