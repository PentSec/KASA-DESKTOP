package com.tplinkra.subscriptiongateway.v2;

import com.tplinkra.common.money.Amount;
import com.tplinkra.common.money.Currency;
import com.tplinkra.subscriptiongateway.v2.model.Plan;
import com.tplinkra.subscriptiongateway.v2.model.Subscription;
import com.tplinkra.subscriptiongateway.v2.model.SubscriptionStatus;
import com.tplinkra.subscriptiongateway.v2.model.Transaction;
import com.tplinkra.subscriptiongateway.v2.model.TransactionType;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class MutableSubscription {
    private Currency currency;
    private Subscription subscription;

    /* JADX INFO: renamed from: com.tplinkra.subscriptiongateway.v2.MutableSubscription$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplinkra$subscriptiongateway$v2$model$TransactionType;

        static {
            int[] iArr = new int[TransactionType.values().length];
            $SwitchMap$com$tplinkra$subscriptiongateway$v2$model$TransactionType = iArr;
            try {
                iArr[TransactionType.discount.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public MutableSubscription(Subscription subscription) {
        this.subscription = new Subscription(subscription);
        this.currency = Currency.valueOf(subscription.getCurrency());
    }

    private void applyCommon(Transaction transaction) {
        upsertTransaction(transaction);
        transaction.setApplied(Boolean.TRUE);
    }

    private void applyDiscount(Transaction transaction) {
        applyCommon(transaction);
        long jIntValue = this.subscription.getUnitAmountInCents().intValue();
        int iLongValue = (int) (jIntValue - transaction.getAmount().getValue().longValue());
        this.subscription.setUnitAmountInCents(Integer.valueOf(iLongValue));
        this.subscription.getPlan().setUnitAmountInCents(Integer.valueOf((int) jIntValue), this.currency, true);
        this.subscription.getPlan().setUnitAmountInCents(Integer.valueOf(iLongValue), this.currency);
        transaction.setAction(1);
    }

    public void apply(Transaction transaction) {
        if (AnonymousClass1.$SwitchMap$com$tplinkra$subscriptiongateway$v2$model$TransactionType[transaction.getType().ordinal()] != 1) {
            return;
        }
        applyDiscount(transaction);
    }

    public void cancelMultipleSubscriptionDiscount() {
        Transaction multipleSubscriptionDiscountTransaction = this.subscription.getMultipleSubscriptionDiscountTransaction();
        if (multipleSubscriptionDiscountTransaction == null) {
            return;
        }
        multipleSubscriptionDiscountTransaction.setCanceled(Boolean.TRUE);
        multipleSubscriptionDiscountTransaction.setAction(0);
        Subscription subscription = this.subscription;
        subscription.setUnitAmountInCents(Integer.valueOf((int) (((long) subscription.getUnitAmountInCents().intValue()) + multipleSubscriptionDiscountTransaction.getAmount().getValue().longValue())));
    }

    public void downgrade(Plan plan) {
        if (this.subscription.getPlan().isYearlyBillingCycle()) {
            long time = this.subscription.getCurrentPeriodStartedOn().getTime() / 1000;
            long time2 = (this.subscription.getCurrentPeriodEndsOn().getTime() / 1000) - (System.currentTimeMillis() / 1000);
            long jIntValue = (time2 > 0L ? 1 : (time2 == 0L ? 0 : -1)) > 0 ? (long) (time2 * ((((long) this.subscription.getUnitAmountInCents().intValue()) - plan.getUnitAmountInCents(this.currency).getValue().longValue()) / (r4 - time))) : 0L;
            applyCommon(Transaction.builder().type(TransactionType.partialRefund).title("Downgrade").reason("Downgrade from " + this.subscription.getPlan().getName() + " to " + plan.getName()).amount(Amount.a(Long.valueOf(jIntValue), this.currency)).action(2).build());
        }
    }

    public void expire() {
        long time = this.subscription.getCurrentPeriodStartedOn().getTime() / 1000;
        long time2 = (this.subscription.getCurrentPeriodEndsOn().getTime() / 1000) - (System.currentTimeMillis() / 1000);
        long jDoubleValue = (time2 > 0L ? 1 : (time2 == 0L ? 0 : -1)) > 0 ? (long) (time2 * (Double.valueOf(this.subscription.getUnitAmountInCents().intValue()).doubleValue() / (r4 - time))) : 0L;
        this.subscription.setStatus(SubscriptionStatus.expired);
        this.subscription.setTrialEndsOn(null);
        this.subscription.setTrialEndsOn(null);
        this.subscription.setCurrentPeriodStartedOn(null);
        this.subscription.setCurrentPeriodEndsOn(null);
        applyCommon(Transaction.builder().type(TransactionType.partialRefund).title("Refund").reason("Termination of Subscription").amount(Amount.a(Long.valueOf(jDoubleValue), this.currency)).action(2).build());
    }

    public void future(Date date) {
        this.subscription.setStatus(SubscriptionStatus.future);
        this.subscription.setActivatedOn(date);
        this.subscription.setTrialStartedOn(null);
        this.subscription.setTrialEndsOn(null);
        this.subscription.setCurrentPeriodStartedOn(null);
        this.subscription.setCurrentPeriodEndsOn(null);
    }

    public Subscription getSubscription() {
        return new Subscription(this.subscription);
    }

    public void upsertTransaction(Transaction transaction) {
        Transaction next;
        Subscription subscription = this.subscription;
        if (subscription == null) {
            return;
        }
        Iterator<Transaction> it = subscription.getTransactions().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next.getId().equals(transaction.getId())) {
                    break;
                }
            }
        }
        if (next != null) {
            next.update(transaction);
        } else {
            this.subscription.getTransactions().add(transaction);
        }
    }
}
