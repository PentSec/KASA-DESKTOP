package com.tplinkra.iot.config;

import com.tplinkra.iot.config.util.SecurityConfigUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractSecurityConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SecurityConfigUtils f72815a;

    public static void setParamSupplier(ParameterStoreSupplier parameterStoreSupplier) {
        f72815a = new SecurityConfigUtils(parameterStoreSupplier);
    }
}
