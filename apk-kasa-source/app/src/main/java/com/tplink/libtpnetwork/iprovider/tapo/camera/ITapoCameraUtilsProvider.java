package com.tplink.libtpnetwork.iprovider.tapo.camera;

import com.alibaba.android.arouter.facade.template.IProvider;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.ServiceList;
import ze0.q;

/* JADX INFO: loaded from: classes6.dex */
public interface ITapoCameraUtilsProvider extends IProvider {
    boolean I(String str);

    ServiceList b(String str);

    q<ServiceList> i(String str);

    boolean p(ComponentType componentType, String str);

    boolean t(String str);
}
