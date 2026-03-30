package com.tplinkra.iot;

import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class Service {
    private String name;
    private String url;

    public boolean equals(Object obj) {
        return getName().equals(((Service) obj).getName());
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        if (Utils.k0(getName())) {
            sb2.append("name : ");
            sb2.append(getName());
        }
        if (Utils.k0(getUrl())) {
            sb2.append(",url : ");
            sb2.append(getUrl());
        }
        sb2.append("}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Service m127clone() {
        Service service = new Service();
        service.setName(this.name);
        service.setUrl(this.url);
        return service;
    }
}
