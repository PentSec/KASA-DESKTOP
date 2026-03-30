package jw;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: compiled from: ChildCameraStorageItemInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f80324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f80326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MutableLiveData<Boolean> f80327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<String> f80328e;

    public q(String str, int i11, String str2, MutableLiveData<Boolean> mutableLiveData, MutableLiveData<String> mutableLiveData2) {
        this.f80324a = str;
        this.f80325b = i11;
        this.f80326c = str2;
        this.f80327d = mutableLiveData;
        this.f80328e = mutableLiveData2;
    }

    public int a() {
        return this.f80325b;
    }

    public String b() {
        return this.f80324a;
    }

    public String c() {
        return this.f80326c;
    }

    public MutableLiveData<Boolean> d() {
        return this.f80327d;
    }

    public MutableLiveData<String> e() {
        return this.f80328e;
    }
}
