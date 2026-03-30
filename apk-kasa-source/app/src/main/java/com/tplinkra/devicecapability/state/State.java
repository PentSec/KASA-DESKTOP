package com.tplinkra.devicecapability.state;

/* JADX INFO: loaded from: classes7.dex */
public class State {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient String f72559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient String f72560c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f72561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f72562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72563c;

        private Builder() {
        }

        public static Builder a() {
            return new Builder();
        }

        public State b() {
            State state = new State();
            state.setId(this.f72561a);
            state.setTitle(this.f72562b);
            state.setDescription(this.f72563c);
            return state;
        }

        public Builder c(String str) {
            this.f72563c = str;
            return this;
        }

        public Builder d(String str) {
            this.f72561a = str;
            return this;
        }

        public Builder e(String str) {
            this.f72562b = str;
            return this;
        }
    }

    public static Builder a() {
        return Builder.a();
    }

    public String getDescription() {
        return this.f72560c;
    }

    public String getId() {
        return this.f72558a;
    }

    public String getTitle() {
        return this.f72559b;
    }

    public void setDescription(String str) {
        this.f72560c = str;
    }

    public void setId(String str) {
        this.f72558a = str;
    }

    public void setTitle(String str) {
        this.f72559b = str;
    }
}
