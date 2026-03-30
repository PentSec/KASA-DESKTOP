package com.tplinkra.subscriptiongateway.v2.comparators;

import com.tplinkra.common.money.Currency;
import com.tplinkra.subscriptiongateway.v2.SubscriptionGatewayUtils;
import com.tplinkra.subscriptiongateway.v2.model.Plan;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class PlanComparator implements Comparator<Plan> {
    public static final PlanComparator INSTANCE = new PlanComparator();

    @Override // java.util.Comparator
    public int compare(Plan plan, Plan plan2) {
        if (plan == null || plan2 == null) {
            return -1;
        }
        Currency currency = Currency.USD;
        long jLongValue = SubscriptionGatewayUtils.getPlanAmount(plan, currency).longValue();
        long jLongValue2 = SubscriptionGatewayUtils.getPlanAmount(plan2, currency).longValue();
        int iIntValue = plan.getTier().intValue();
        int iIntValue2 = plan2.getTier().intValue();
        return iIntValue == iIntValue2 ? (int) (jLongValue2 - jLongValue) : iIntValue2 - iIntValue;
    }
}
