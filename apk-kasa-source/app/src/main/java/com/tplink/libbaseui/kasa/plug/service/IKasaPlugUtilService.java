package com.tplink.libbaseui.kasa.plug.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import qb0.a;

/* JADX INFO: loaded from: classes6.dex */
public interface IKasaPlugUtilService extends IProvider {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    default void init(Context context) {
        a.j(getClass().getSimpleName() + "初始化");
    }
}
