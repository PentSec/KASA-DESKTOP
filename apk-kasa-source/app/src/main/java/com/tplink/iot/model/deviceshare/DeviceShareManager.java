package com.tplink.iot.model.deviceshare;

import android.text.TextUtils;
import com.tplink.cloud.bean.share.result.ShareBlacklistItemResult;
import com.tplink.libcloud.bean.ShareBlacklistCacheBean;
import com.tplink.libiotcloud.bean.TCDeviceUserInfoBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n7.b;
import s7.a;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareManager extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<TCDeviceUserInfoBean> f46509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<ShareBlacklistCacheBean> f46510f;

    public DeviceShareManager(b bVar) {
        super(bVar);
        this.f46509e = new ArrayList();
        this.f46510f = new ArrayList();
        g();
        h();
    }

    private void g() {
        List<TCDeviceUserInfoBean> arrayList;
        try {
            arrayList = yb0.a.c(ac0.a.h(this.f88749b.e().getCloudUserName()), "device_share_user_record_list", "device_share_user_record_list", TCDeviceUserInfoBean.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        this.f46509e.clear();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (TCDeviceUserInfoBean tCDeviceUserInfoBean : arrayList) {
            if (tCDeviceUserInfoBean != null && !TextUtils.isEmpty(tCDeviceUserInfoBean.getCloudUserName())) {
                this.f46509e.add(tCDeviceUserInfoBean);
            }
        }
    }

    private void h() {
        List arrayList;
        try {
            arrayList = yb0.a.c(ac0.a.h(this.f88749b.e().getCloudUserName()), "device_share_blacklist_record_list", "device_share_blacklist_record_list", ShareBlacklistCacheBean.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        this.f46510f.clear();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.f46510f.addAll(arrayList);
    }

    public List<TCDeviceUserInfoBean> e() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 10 && i11 < this.f46509e.size(); i11++) {
            TCDeviceUserInfoBean tCDeviceUserInfoBean = this.f46509e.get(i11);
            if (tCDeviceUserInfoBean != null && !TextUtils.isEmpty(tCDeviceUserInfoBean.getCloudUserName())) {
                arrayList.add(tCDeviceUserInfoBean);
            }
        }
        return arrayList;
    }

    public List<ShareBlacklistCacheBean> f() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 10 && i11 < this.f46510f.size(); i11++) {
            arrayList.add(this.f46510f.get(i11));
        }
        return arrayList;
    }

    public void i(TCDeviceUserInfoBean tCDeviceUserInfoBean) {
        if (tCDeviceUserInfoBean == null || TextUtils.isEmpty(tCDeviceUserInfoBean.getCloudUserName())) {
            return;
        }
        Iterator<TCDeviceUserInfoBean> it = this.f46509e.iterator();
        while (it.hasNext()) {
            TCDeviceUserInfoBean next = it.next();
            if (TextUtils.equals(next.getCloudUserName(), tCDeviceUserInfoBean.getCloudUserName())) {
                if (TextUtils.isEmpty(tCDeviceUserInfoBean.getAvatarUrl())) {
                    tCDeviceUserInfoBean.setAvatarUrl(next.getAvatarUrl());
                    tCDeviceUserInfoBean.setNickname(next.getNickname());
                }
                it.remove();
            }
        }
        this.f46509e.add(0, tCDeviceUserInfoBean);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 10 && i11 < this.f46509e.size(); i11++) {
            arrayList.add(this.f46509e.get(i11));
        }
        yb0.a.j(ac0.a.h(this.f88749b.e().getCloudUserName()), arrayList, "device_share_user_record_list", "device_share_user_record_list");
    }

    public void j(List<ShareBlacklistCacheBean> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f46510f.clear();
        this.f46510f.addAll(list);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 10 && i11 < this.f46510f.size(); i11++) {
            arrayList.add(this.f46510f.get(i11));
        }
        yb0.a.j(ac0.a.h(this.f88749b.e().getCloudUserName()), arrayList, "device_share_blacklist_record_list", "device_share_blacklist_record_list");
    }

    public void k(List<ShareBlacklistItemResult> list) {
        if (list == null || list.isEmpty() || this.f46510f.isEmpty()) {
            return;
        }
        boolean z11 = false;
        for (ShareBlacklistCacheBean shareBlacklistCacheBean : this.f46510f) {
            Iterator<ShareBlacklistItemResult> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    ShareBlacklistItemResult next = it.next();
                    if (TextUtils.isEmpty(shareBlacklistCacheBean.getAvatarUrl()) && TextUtils.equals(shareBlacklistCacheBean.getEmail(), next.getEmail())) {
                        shareBlacklistCacheBean.setAvatarUrl(next.getAvatarUrl());
                        shareBlacklistCacheBean.setNickname(next.getNickname());
                        z11 = true;
                        break;
                    }
                }
            }
        }
        if (z11) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < 10 && i11 < this.f46510f.size(); i11++) {
                arrayList.add(this.f46510f.get(i11));
            }
            yb0.a.j(ac0.a.h(this.f88749b.e().getCloudUserName()), arrayList, "device_share_blacklist_record_list", "device_share_blacklist_record_list");
        }
    }

    public void l(List<TCDeviceUserInfoBean> list) {
        if (list == null || list.isEmpty() || this.f46509e.isEmpty()) {
            return;
        }
        boolean z11 = false;
        for (int i11 = 0; i11 < this.f46509e.size(); i11++) {
            TCDeviceUserInfoBean tCDeviceUserInfoBean = this.f46509e.get(i11);
            if (TextUtils.isEmpty(tCDeviceUserInfoBean.getAvatarUrl())) {
                Iterator<TCDeviceUserInfoBean> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        TCDeviceUserInfoBean next = it.next();
                        if (TextUtils.equals(tCDeviceUserInfoBean.getCloudUserName(), next.getCloudUserName())) {
                            tCDeviceUserInfoBean.setAvatarUrl(next.getAvatarUrl());
                            tCDeviceUserInfoBean.setNickname(next.getNickname());
                            z11 = true;
                            break;
                        }
                    }
                }
            }
        }
        if (z11) {
            ArrayList arrayList = new ArrayList();
            for (int i12 = 0; i12 < 10 && i12 < this.f46509e.size(); i12++) {
                arrayList.add(this.f46509e.get(i12));
            }
            yb0.a.j(ac0.a.h(this.f88749b.e().getCloudUserName()), arrayList, "device_share_user_record_list", "device_share_user_record_list");
        }
    }
}
