package com.tplinkra.kasadevicecapability.model.internal;

/* JADX INFO: loaded from: classes7.dex */
public class Attributes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f73202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f73203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f73204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f73205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f73206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f73207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f73208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Integer f73209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Integer f73210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f73211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f73212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Double f73213l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Double f73214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Double f73215n;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f73216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f73217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f73218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f73219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f73220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f73221f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f73222g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Integer f73223h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Integer f73224i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Boolean f73225j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f73226k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Double f73227l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Double f73228m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Double f73229n;

        public Attributes a() {
            Attributes attributes = new Attributes();
            attributes.setMinVoltage(this.f73216a);
            attributes.setMaxVoltage(this.f73217b);
            attributes.setMaxLumen(this.f73218c);
            attributes.setWattage(this.f73219d);
            attributes.setEquivalencyWatts(this.f73220e);
            attributes.setMinColorTemperature(this.f73221f);
            attributes.setMaxColorTemperature(this.f73222g);
            attributes.setLampBeamAngel(this.f73223h);
            attributes.setColorRenderingIndex(this.f73224i);
            attributes.setHasEnergyMeter(this.f73225j);
            attributes.setEnergyReportingFirmware(this.f73226k);
            attributes.setStandbyWattage(this.f73227l);
            attributes.setOnWattage(this.f73228m);
            attributes.setMaximumWattage(this.f73229n);
            return attributes;
        }

        public Builder b(String str) {
            this.f73226k = str;
            return this;
        }

        public Builder c(Boolean bool) {
            this.f73225j = bool;
            return this;
        }

        public Builder d(Integer num) {
            this.f73222g = num;
            return this;
        }

        public Builder e(Double d11) {
            this.f73229n = d11;
            return this;
        }

        public Builder f(Integer num) {
            this.f73221f = num;
            return this;
        }

        public Builder g(Double d11) {
            this.f73227l = d11;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder a() {
        return new Builder();
    }

    public Integer getColorRenderingIndex() {
        return this.f73210i;
    }

    public String getEnergyReportingFirmware() {
        return this.f73212k;
    }

    public Integer getEquivalencyWatts() {
        return this.f73206e;
    }

    public Boolean getHasEnergyMeter() {
        return this.f73211j;
    }

    public Integer getLampBeamAngel() {
        return this.f73209h;
    }

    public Integer getMaxColorTemperature() {
        return this.f73208g;
    }

    public Integer getMaxLumen() {
        return this.f73204c;
    }

    public Integer getMaxVoltage() {
        return this.f73203b;
    }

    public Double getMaximumWattage() {
        return this.f73215n;
    }

    public Integer getMinColorTemperature() {
        return this.f73207f;
    }

    public Integer getMinVoltage() {
        return this.f73202a;
    }

    public Double getOnWattage() {
        return this.f73214m;
    }

    public Double getStandbyWattage() {
        return this.f73213l;
    }

    public Integer getWattage() {
        return this.f73205d;
    }

    public void setColorRenderingIndex(Integer num) {
        this.f73210i = num;
    }

    public void setEnergyReportingFirmware(String str) {
        this.f73212k = str;
    }

    public void setEquivalencyWatts(Integer num) {
        this.f73206e = num;
    }

    public void setHasEnergyMeter(Boolean bool) {
        this.f73211j = bool;
    }

    public void setLampBeamAngel(Integer num) {
        this.f73209h = num;
    }

    public void setMaxColorTemperature(Integer num) {
        this.f73208g = num;
    }

    public void setMaxLumen(Integer num) {
        this.f73204c = num;
    }

    public void setMaxVoltage(Integer num) {
        this.f73203b = num;
    }

    public void setMaximumWattage(Double d11) {
        this.f73215n = d11;
    }

    public void setMinColorTemperature(Integer num) {
        this.f73207f = num;
    }

    public void setMinVoltage(Integer num) {
        this.f73202a = num;
    }

    public void setOnWattage(Double d11) {
        this.f73214m = d11;
    }

    public void setStandbyWattage(Double d11) {
        this.f73213l = d11;
    }

    public void setWattage(Integer num) {
        this.f73205d = num;
    }
}
