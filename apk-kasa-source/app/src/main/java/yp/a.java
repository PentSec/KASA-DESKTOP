package yp;

import cl0.s;
import cl0.t;
import com.tplink.iot.cloud.bean.account.params.AccountCommonConfigParams;
import com.tplink.iot.cloud.bean.account.result.AccountCommonConfigResult;
import java.util.List;
import ze0.q;

/* JADX INFO: compiled from: AccountApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface a {
    @cl0.o("{url}/v1/account/common-config")
    ze0.a j1(@s(encoded = true, value = "url") String str, @cl0.a AccountCommonConfigParams accountCommonConfigParams);

    @cl0.f("{url}/v1/account/common-config")
    q<AccountCommonConfigResult> m1(@s(encoded = true, value = "url") String str, @t("configNames") List<String> list);
}
