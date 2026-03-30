package com.tplinkra.iot.config.util;

import com.tplinkra.iot.config.ParameterStoreSupplier;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class SecurityConfigUtils {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f72830c = Pattern.compile("\\$\\{(.*?)\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ParameterStoreSupplier f72832b;

    public SecurityConfigUtils(ParameterStoreSupplier parameterStoreSupplier) {
        this(null, parameterStoreSupplier);
    }

    public SecurityConfigUtils(String str, ParameterStoreSupplier parameterStoreSupplier) {
        this.f72832b = parameterStoreSupplier;
        this.f72831a = str;
    }
}
