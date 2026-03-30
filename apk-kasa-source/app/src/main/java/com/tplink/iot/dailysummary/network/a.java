package com.tplink.iot.dailysummary.network;

import com.tplink.iot.dailysummary.network.bean.common.SummaryCanaryEnable;
import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.iot.dailysummary.network.bean.params.CancelCreateSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.CreateSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.DeleteSummaryParams;
import com.tplink.iot.dailysummary.network.bean.params.SummaryCreateProgressParams;
import com.tplink.iot.dailysummary.network.bean.result.RecentSummaryListResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryClipInfoResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryEventIdResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryListCreateResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryListResult;
import com.tplink.iot.dailysummary.network.bean.result.SummaryResult;
import com.tplink.iot.dailysummary.network.bean.result.SummarySupportResult;
import com.tplinkra.db.android.model.Location;

/* JADX INFO: compiled from: DailySummaryApi.java */
/* JADX INFO: loaded from: classes4.dex */
public interface a {
    @cl0.o("{url}/v1/summary")
    ze0.q<SummaryEventIdResult> a(@cl0.s(encoded = true, value = "url") String str, @cl0.a CreateSummaryParams createSummaryParams);

    @cl0.f("{url}/v1/summary/metadata")
    @cl0.k({"x-cipher-suite:2"})
    ze0.q<SummaryClipInfoResult> b(@cl0.s(encoded = true, value = "url") String str, @cl0.t("deviceId") String str2, @cl0.t("date") String str3, @cl0.t("uuid") String str4);

    @cl0.o("{url}/v1/summary/progress")
    ze0.q<SummaryListCreateResult> c(@cl0.s(encoded = true, value = "url") String str, @cl0.a SummaryCreateProgressParams summaryCreateProgressParams);

    @cl0.o("{url}/v1/summary/config")
    ze0.a d(@cl0.s(encoded = true, value = "url") String str, @cl0.a SummaryConfig summaryConfig);

    @cl0.f("{url}/v1/summary/config")
    ze0.q<SummaryConfig> e(@cl0.s(encoded = true, value = "url") String str, @cl0.t("deviceId") String str2);

    @cl0.f("{url}/v1/summary/support")
    ze0.q<SummarySupportResult> f(@cl0.s(encoded = true, value = "url") String str, @cl0.t("deviceId") String str2, @cl0.t("deviceType") String str3, @cl0.t(Location.TIMEZONE) String str4);

    @cl0.f("{url}/v1/summary/recent")
    @cl0.k({"x-cipher-suite:2"})
    ze0.q<RecentSummaryListResult> g(@cl0.s(encoded = true, value = "url") String str, @cl0.t("deviceId") String str2, @cl0.t("size") int i11);

    @cl0.f("{url}/v1/summary")
    @cl0.k({"x-cipher-suite:2"})
    ze0.q<SummaryResult> h(@cl0.s(encoded = true, value = "url") String str, @cl0.t("deviceId") String str2, @cl0.t("date") String str3);

    @cl0.f("{url}/v1/summary/list")
    @cl0.k({"x-cipher-suite:2"})
    ze0.q<SummaryListResult> i(@cl0.s(encoded = true, value = "url") String str, @cl0.t("deviceId") String str2, @cl0.t("page") int i11, @cl0.t("pageSize") int i12);

    @cl0.h(hasBody = true, method = "DELETE", path = "{url}/v1/summary")
    ze0.a j(@cl0.s(encoded = true, value = "url") String str, @cl0.a DeleteSummaryParams deleteSummaryParams);

    @cl0.f("{url}/v1/summary/global")
    ze0.q<SummaryCanaryEnable> k(@cl0.s(encoded = true, value = "url") String str);

    @cl0.o("{url}/v1/summary/cancel")
    ze0.q<SummaryEventIdResult> l(@cl0.s(encoded = true, value = "url") String str, @cl0.a CancelCreateSummaryParams cancelCreateSummaryParams);
}
