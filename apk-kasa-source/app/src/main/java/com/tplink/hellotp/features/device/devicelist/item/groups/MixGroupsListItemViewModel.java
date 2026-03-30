package com.tplink.hellotp.features.device.devicelist.item.groups;

import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;

/* JADX INFO: loaded from: classes3.dex */
public class MixGroupsListItemViewModel implements xa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GroupBean f15061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15062b;

    MixGroupsListItemViewModel(GroupBean groupBean, String str) {
        this.f15061a = groupBean;
        this.f15062b = str;
    }

    public static MixGroupsListItemViewModel b(GroupBean groupBean, String str) {
        return new MixGroupsListItemViewModel(groupBean, str);
    }

    @Override // xa.a
    public boolean a() {
        return true;
    }

    public GroupBean c() {
        return this.f15061a;
    }

    public String d() {
        return this.f15062b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GroupBean groupBean = this.f15061a;
        GroupBean groupBean2 = ((MixGroupsListItemViewModel) obj).f15061a;
        return groupBean != null ? groupBean.equals(groupBean2) : groupBean2 == null;
    }

    @Override // xa.a
    public String getId() {
        return this.f15061a.getGroupId();
    }

    @Override // xa.a
    public String getName() {
        return this.f15061a.getName();
    }

    public int hashCode() {
        GroupBean groupBean = this.f15061a;
        if (groupBean != null) {
            return groupBean.hashCode();
        }
        return 0;
    }
}
