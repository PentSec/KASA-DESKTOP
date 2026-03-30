package com.tplinkra.featureregistry.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class FeatureRegistryException extends IOTRuntimeException {
    public FeatureRegistryException(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public FeatureRegistryException(Integer num, Throwable th2) {
        super(num, th2);
    }

    public FeatureRegistryException(Integer num, String str) {
        super(num, str);
    }
}
