package com.tplink.hellotp.features.onboarding.common.pager.navigation;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;

/* JADX INFO: compiled from: PageAction.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PageNavigation.Action f18680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final si.a f18681b;

    public a(PageNavigation.Action action, T t11) {
        this.f18680a = action;
        this.f18681b = si.b.b(t11);
    }

    public PageNavigation.Action a() {
        return this.f18680a;
    }

    @Nullable
    public T b() {
        return (T) si.b.a(this.f18681b);
    }

    public a(PageNavigation.Action action) {
        this.f18680a = action;
        this.f18681b = null;
    }
}
