package com.tplinkra.iot.authentication.jwt;

import com.tplinkra.iot.IOTRequest;

/* JADX INFO: loaded from: classes7.dex */
public interface JwtAuth<T> {
    T decode(IOTRequest iOTRequest, String str);

    String generate(IOTRequest iOTRequest, T t11);

    T validate(IOTRequest iOTRequest, String str);
}
