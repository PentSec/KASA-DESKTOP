package org.greenrobot.greendao.converter;

/* JADX INFO: loaded from: classes8.dex */
public interface PropertyConverter<P, D> {
    D convertToDatabaseValue(P p11);

    P convertToEntityProperty(D d11);
}
