package com.tplinkra.devicecapability.triggers;

/* JADX INFO: loaded from: classes7.dex */
public class Trigger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient String f72573c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f72574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f72575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72576c;

        private Builder() {
        }

        public static Builder a() {
            return new Builder();
        }

        public Trigger b() {
            Trigger trigger = new Trigger();
            trigger.setId(this.f72574a);
            trigger.setName(this.f72575b);
            trigger.setDescription(this.f72576c);
            return trigger;
        }

        public Builder c(String str) {
            this.f72576c = str;
            return this;
        }

        public Builder d(String str) {
            this.f72574a = str;
            return this;
        }

        public Builder e(String str) {
            this.f72575b = str;
            return this;
        }
    }

    public static Builder a() {
        return Builder.a();
    }

    public String getDescription() {
        return this.f72573c;
    }

    public String getId() {
        return this.f72571a;
    }

    public String getName() {
        return this.f72572b;
    }

    public void setDescription(String str) {
        this.f72573c = str;
    }

    public void setId(String str) {
        this.f72571a = str;
    }

    public void setName(String str) {
        this.f72572b = str;
    }
}
