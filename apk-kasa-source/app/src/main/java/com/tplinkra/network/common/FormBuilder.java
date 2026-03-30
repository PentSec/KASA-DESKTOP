package com.tplinkra.network.common;

/* JADX INFO: loaded from: classes7.dex */
public class FormBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f73323a = new StringBuilder();

    public void a(String str, String str2) {
        StringBuilder sb2 = this.f73323a;
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        sb2.append("&");
    }

    public String b() {
        return this.f73323a.toString();
    }
}
