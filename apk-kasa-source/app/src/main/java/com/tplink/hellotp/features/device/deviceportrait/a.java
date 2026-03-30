package com.tplink.hellotp.features.device.deviceportrait;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DevicePortraitItem.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15274b;

    public static a a(String str) {
        a aVar = new a();
        aVar.g(str);
        return aVar;
    }

    public static List<a> b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            arrayList.add(a(list.get(i11)));
        }
        return arrayList;
    }

    @Nullable
    public String c() {
        return this.f15274b;
    }

    @Nullable
    public String d() {
        return this.f15273a;
    }

    public boolean e() {
        return TextUtils.isEmpty(this.f15273a) && !TextUtils.isEmpty(this.f15274b);
    }

    public void f(@Nullable String str) {
        this.f15274b = str;
    }

    public void g(String str) {
        this.f15273a = str;
    }
}
