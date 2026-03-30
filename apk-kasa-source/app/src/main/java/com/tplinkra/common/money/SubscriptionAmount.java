package com.tplinkra.common.money;

import com.tplinkra.common.currency.CurrencyUtils;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class SubscriptionAmount {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Double f72444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Currency f72445b;

    public static final class Builder {
        private Builder() {
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SubscriptionAmount clone() {
        SubscriptionAmount subscriptionAmount = new SubscriptionAmount();
        subscriptionAmount.setCurrency(this.f72445b);
        subscriptionAmount.setValue(this.f72444a);
        return subscriptionAmount;
    }

    public Currency getCurrency() {
        return this.f72445b;
    }

    public Double getValue() {
        return this.f72444a;
    }

    public void setCurrency(Currency currency) {
        this.f72445b = currency;
    }

    public void setValue(Double d11) {
        this.f72444a = d11;
    }

    public String toString() {
        return CurrencyUtils.b(Double.valueOf(Utils.I(this.f72444a, 0.0d)), this.f72445b);
    }
}
