package com.tplink.iot.Utils;

import com.tplink.libcloud.repository.TCAccountRepository;
import kotlin.Metadata;

/* JADX INFO: compiled from: RelayRefactorUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0006\u0010\u0001\u001a\u00020\u0000¨\u0006\u0002"}, d2 = {"", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class t0 {
    public static final boolean a() {
        String cloudUserName = ((TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class)).d0().getCloudUserName();
        boolean zA0 = r10.d.H0().a0(cloudUserName);
        qb0.a.d("FFmpegCanary", cloudUserName + " is canary: " + zA0);
        return zA0;
    }
}
