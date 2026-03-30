package com.tplinkra.featureregistry.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class FeatureRegistryGeneralException extends FeatureRegistryException {
    private static final int ERROR_CODE = -96200;

    public FeatureRegistryGeneralException(String str, Throwable th2) {
        super(-96200, str, th2);
    }

    public FeatureRegistryGeneralException(Throwable th2) {
        super((Integer) (-96200), th2);
    }

    public FeatureRegistryGeneralException(String str) {
        super((Integer) (-96200), str);
    }
}
