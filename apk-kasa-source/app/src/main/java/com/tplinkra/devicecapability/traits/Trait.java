package com.tplinkra.devicecapability.traits;

import com.tplinkra.devicecapability.actions.Action;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Trait {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Action> f72566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f72567c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f72568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<Action> f72569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Boolean f72570c;

        private Builder() {
        }

        public static Builder a() {
            return new Builder();
        }

        public Builder b(List<Action> list) {
            this.f72569b = list;
            return this;
        }

        public Trait c() {
            Trait trait = new Trait();
            trait.setId(this.f72568a);
            trait.setActions(this.f72569b);
            trait.setExclude(this.f72570c);
            return trait;
        }

        public Builder d(Boolean bool) {
            this.f72570c = bool;
            return this;
        }

        public Builder e(String str) {
            this.f72568a = str;
            return this;
        }
    }

    public static Builder a() {
        return Builder.a();
    }

    public List<Action> getActions() {
        return this.f72566b;
    }

    public Boolean getExclude() {
        return this.f72567c;
    }

    public String getId() {
        return this.f72565a;
    }

    public void setActions(List<Action> list) {
        this.f72566b = list;
    }

    public void setExclude(Boolean bool) {
        this.f72567c = bool;
    }

    public void setId(String str) {
        this.f72565a = str;
    }
}
