package com.tplink.hellotp.features.setup.installguide.installguideitems;

/* JADX INFO: loaded from: classes3.dex */
public class BaseInstallGuideViewModel implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CustomResourceType f20698f;

    public enum CustomResourceType {
        CUSTOM_IMAGE,
        PARTIAL_BOLD_DESC
    }

    public BaseInstallGuideViewModel(int i11, int i12, int i13, int i14) {
        this.f20693a = i11;
        this.f20694b = i12;
        this.f20695c = i13;
        this.f20696d = i14;
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.a
    public int a() {
        return this.f20693a;
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.a
    public int b() {
        return this.f20696d;
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.a
    public CustomResourceType c() {
        return this.f20698f;
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.a
    public int d() {
        return this.f20697e;
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.a
    public int e() {
        return this.f20695c;
    }

    @Override // com.tplink.hellotp.features.setup.installguide.installguideitems.a
    public int f() {
        return this.f20694b;
    }

    public BaseInstallGuideViewModel(int i11, int i12, int i13) {
        this.f20693a = i11;
        this.f20694b = i12;
        this.f20695c = 0;
        this.f20696d = i13;
    }

    public BaseInstallGuideViewModel(int i11, int i12, CustomResourceType customResourceType, int i13) {
        this.f20693a = i11;
        this.f20694b = i12;
        this.f20695c = 0;
        this.f20698f = customResourceType;
        this.f20697e = i13;
    }
}
