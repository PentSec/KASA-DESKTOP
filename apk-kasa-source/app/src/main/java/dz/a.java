package dz;

import cl0.f;
import cl0.o;
import cl0.s;
import cl0.t;
import com.tplink.iot.weeklyreport.network.bean.params.WeeklyReportTimezoneParams;
import com.tplink.iot.weeklyreport.network.bean.result.WeeklyReport;
import retrofit2.v;
import ze0.q;

/* JADX INFO: compiled from: WeeklyReportApi.java */
/* JADX INFO: loaded from: classes5.dex */
public interface a {
    @f("{url}/v1/weeklyReport/dates")
    q<v<WeeklyReport>> a(@s(encoded = true, value = "url") String str, @t("page") int i11, @t("order") String str2);

    @o("{url}/v1/userTimezone/updateTimezone")
    ze0.a b(@s(encoded = true, value = "url") String str, @cl0.a WeeklyReportTimezoneParams weeklyReportTimezoneParams);
}
