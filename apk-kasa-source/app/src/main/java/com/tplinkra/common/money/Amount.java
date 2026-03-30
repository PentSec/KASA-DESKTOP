package com.tplinkra.common.money;

import com.tplinkra.common.currency.CurrencyUtils;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class Amount {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f72438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f72439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Currency f72440c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f72441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f72442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Currency f72443c;

        public Amount a() {
            Amount amount = new Amount();
            amount.setValue(this.f72441a);
            amount.setOriginalValue(this.f72442b);
            amount.setCurrency(this.f72443c);
            return amount;
        }

        public Builder b(Currency currency) {
            this.f72443c = currency;
            return this;
        }

        public Builder c(Long l11) {
            this.f72442b = l11;
            return this;
        }

        public Builder d(Long l11) {
            this.f72441a = l11;
            return this;
        }
    }

    public Amount() {
    }

    public static Amount a(Long l11, Currency currency) {
        return new Builder().d(l11).b(currency).a();
    }

    public static Builder b() {
        return new Builder();
    }

    public Currency getCurrency() {
        return this.f72440c;
    }

    public Long getOriginalValue() {
        Long l11 = this.f72438a;
        return l11 == null ? this.f72439b : l11;
    }

    public Long getValue() {
        return this.f72439b;
    }

    public void setCurrency(Currency currency) {
        this.f72440c = currency;
    }

    public void setOriginalValue(Long l11) {
        this.f72438a = l11;
    }

    public void setValue(Long l11) {
        this.f72439b = l11;
    }

    public String toString() {
        return CurrencyUtils.c(Long.valueOf(Utils.L(this.f72439b, 0L)), this.f72440c);
    }

    public Amount(Amount amount) {
        this.f72438a = amount.f72438a;
        this.f72439b = amount.f72439b;
        this.f72440c = amount.f72440c;
    }
}
