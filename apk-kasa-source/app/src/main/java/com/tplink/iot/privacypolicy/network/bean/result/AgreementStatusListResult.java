package com.tplink.iot.privacypolicy.network.bean.result;

import com.tplink.iot.privacypolicy.network.bean.common.AgreementStatus;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AgreementStatusListResult {
    private List<AgreementStatus> statusList;

    public List<AgreementStatus> getStatusList() {
        return this.statusList;
    }

    public void setStatusList(List<AgreementStatus> list) {
        this.statusList = list;
    }

    public String toString() {
        if (this.statusList == null) {
            return "AgreementStatusListResult{ null }";
        }
        StringBuilder sb2 = new StringBuilder("AgreementStatusListResult{ \n");
        for (int i11 = 0; i11 < this.statusList.size(); i11++) {
            sb2.append("index ");
            sb2.append(i11);
            sb2.append(" = ");
            sb2.append(this.statusList.get(i11));
            sb2.append("\n");
        }
        sb2.append("}");
        return sb2.toString();
    }
}
