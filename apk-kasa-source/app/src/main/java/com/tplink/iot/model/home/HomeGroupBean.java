package com.tplink.iot.model.home;

import ac0.a;
import androidx.annotation.NonNull;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import nt.g;

/* JADX INFO: loaded from: classes4.dex */
public class HomeGroupBean extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GroupBean f46585b;

    public HomeGroupBean(GroupBean groupBean) {
        k(groupBean);
    }

    @Override // nt.g
    @NonNull
    public String d() {
        return i();
    }

    @Override // nt.g
    public String e() {
        GroupBean groupBean = this.f46585b;
        String strH = groupBean != null ? a.h(groupBean.getGroupId()) : null;
        return strH == null ? "" : strH;
    }

    @Override // nt.g
    @NonNull
    public String f() {
        GroupBean groupBean = this.f46585b;
        return groupBean != null ? groupBean.getName() : "";
    }

    public String g() {
        GroupBean groupBean = this.f46585b;
        if (groupBean != null) {
            return groupBean.getFamilyId();
        }
        return null;
    }

    public GroupBean h() {
        return this.f46585b;
    }

    public String i() {
        GroupBean groupBean = this.f46585b;
        return groupBean != null ? groupBean.getGroupId() : "";
    }

    public boolean j() {
        GroupBean groupBean = this.f46585b;
        if (groupBean != null) {
            return groupBean.isCommon();
        }
        return false;
    }

    public void k(GroupBean groupBean) {
        this.f46585b = groupBean;
    }

    public void l(GroupInfo groupInfo) {
        GroupBean groupBean = this.f46585b;
        if (groupBean == null) {
            this.f46585b = new GroupBean(groupInfo);
        } else {
            groupBean.setGroupInfo(groupInfo);
        }
    }
}
