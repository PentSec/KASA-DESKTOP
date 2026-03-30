package com.tplink.libtpappcommonmedia.cloud;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.TPMediaAccountInfo;
import com.tplink.libtpappcommonmedia.cloud.d;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: MediaCloudAccountContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPMediaAccountInfo f68046a;

    public c(TPMediaAccountInfo account) {
        this.f68046a = account;
    }

    public TPMediaAccountInfo a() {
        return this.f68046a;
    }

    @Override // com.tplink.libtpappcommonmedia.cloud.d.a
    @NonNull
    public <T extends a> T create(@NonNull Class<T> repositoryClass) {
        try {
            return repositoryClass.getConstructor(c.class).newInstance(this);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e11) {
            throw new RuntimeException("Cannot create an instance of " + repositoryClass, e11);
        }
    }

    public boolean equals(Object o11) {
        if ((o11 instanceof c) && this.f68046a != null) {
            c cVar = (c) o11;
            if (cVar.a() != null) {
                if (this == o11) {
                    return true;
                }
                if (!TextUtils.isEmpty(this.f68046a.getAccountId()) && !TextUtils.isEmpty(cVar.a().getAccountId())) {
                    return this.f68046a.getAccountId().equals(cVar.a().getAccountId());
                }
            }
        }
        return false;
    }
}
