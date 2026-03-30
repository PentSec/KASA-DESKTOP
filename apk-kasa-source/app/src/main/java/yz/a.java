package yz;

import com.tplink.cloud.context.TCAccountBean;

/* JADX INFO: compiled from: TapoCareAccountUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a() {
        TCAccountBean tCAccountBeanE = u10.a.g().e();
        if (tCAccountBeanE != null) {
            return tCAccountBeanE.getToken();
        }
        return null;
    }
}
