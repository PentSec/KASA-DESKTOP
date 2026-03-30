package com.tplinkra.subscriptiongateway.v2;

import com.tplinkra.common.money.Currency;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.subscriptiongateway.v2.comparators.PlanComparator;
import com.tplinkra.subscriptiongateway.v2.exceptions.SgwGeneralException;
import com.tplinkra.subscriptiongateway.v2.model.Plan;
import com.tplinkra.subscriptiongateway.v2.model.Subscription;
import com.tplinkra.subscriptiongateway.v2.model.SubscriptionStatus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class SubscriptionContext {
    private Long accountId;
    private Map<String, Subscription> activeDeviceSubscriptions;
    private Map<String, Subscription> activeSubscriptions;
    private Map<Long, String> couponCodes;
    private Currency currency;
    private Map<String, DeviceContext> devices;
    private Map<String, Subscription> futureDeviceSubscriptions;
    private Map<String, Subscription> futureSubscriptions;
    private Map<String, Plan> plans;

    /* JADX INFO: renamed from: com.tplinkra.subscriptiongateway.v2.SubscriptionContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplinkra$subscriptiongateway$v2$model$SubscriptionStatus;

        static {
            int[] iArr = new int[SubscriptionStatus.values().length];
            $SwitchMap$com$tplinkra$subscriptiongateway$v2$model$SubscriptionStatus = iArr;
            try {
                iArr[SubscriptionStatus.active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tplinkra$subscriptiongateway$v2$model$SubscriptionStatus[SubscriptionStatus.canceled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tplinkra$subscriptiongateway$v2$model$SubscriptionStatus[SubscriptionStatus.future.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tplinkra$subscriptiongateway$v2$model$SubscriptionStatus[SubscriptionStatus.expired.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class SubscriptionContextBuilder {
        private Long accountId;
        private List<Subscription> activeSubscriptions;
        private Map<Long, String> couponCodes;
        private Currency currency = Currency.USD;
        private List<DeviceContext> devices;
        private List<Subscription> futureSubscriptions;
        private List<Plan> plans;

        private SubscriptionContextBuilder() {
        }

        public static SubscriptionContextBuilder aSubscriptionContext() {
            return new SubscriptionContextBuilder();
        }

        public SubscriptionContextBuilder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public SubscriptionContextBuilder activeSubscriptions(List<Subscription> list) {
            this.activeSubscriptions = list;
            return this;
        }

        public SubscriptionContext build() {
            SubscriptionContext subscriptionContext = new SubscriptionContext();
            subscriptionContext.setAccountId(this.accountId);
            subscriptionContext.setCurrency(this.currency);
            subscriptionContext.setActiveSubscriptions(this.activeSubscriptions);
            subscriptionContext.setFutureSubscriptions(this.futureSubscriptions);
            subscriptionContext.setDevices(this.devices);
            subscriptionContext.setPlans(this.plans);
            subscriptionContext.setCouponCodes(this.couponCodes);
            return subscriptionContext;
        }

        public SubscriptionContextBuilder couponCodes(Map<Long, String> map) {
            this.couponCodes = map;
            return this;
        }

        public SubscriptionContextBuilder currency(Currency currency) {
            this.currency = currency;
            return this;
        }

        public SubscriptionContextBuilder devices(List<DeviceContext> list) {
            this.devices = list;
            return this;
        }

        public SubscriptionContextBuilder futureSubscriptions(List<Subscription> list) {
            this.futureSubscriptions = list;
            return this;
        }

        public SubscriptionContextBuilder plans(List<Plan> list) {
            this.plans = list;
            return this;
        }
    }

    public SubscriptionContext() {
        this.currency = Currency.USD;
        this.activeSubscriptions = new LinkedHashMap();
        this.futureSubscriptions = new LinkedHashMap();
        this.activeDeviceSubscriptions = new LinkedHashMap();
        this.futureDeviceSubscriptions = new LinkedHashMap();
        this.devices = new LinkedHashMap();
        this.plans = new LinkedHashMap();
        this.couponCodes = new HashMap();
    }

    private void addFutureSubscription(Subscription subscription) {
        if (subscription == null || subscription.getStatus() == null || subscription.getStatus() != SubscriptionStatus.future) {
            return;
        }
        Subscription subscription2 = new Subscription(subscription);
        this.futureSubscriptions.put(subscription.getId(), subscription2);
        this.futureDeviceSubscriptions.put(subscription.getDeviceId(), subscription2);
    }

    private boolean hasFutureSubscription(String str) {
        return this.futureSubscriptions.containsKey(str);
    }

    public void addActiveSubscription(Subscription subscription) {
        if (subscription == null || subscription.getStatus() == null) {
            return;
        }
        if ((subscription.getStatus() == SubscriptionStatus.active || subscription.getStatus() == SubscriptionStatus.canceled) && !SubscriptionGatewayUtils.isFreetrialPeriodActive(subscription)) {
            Subscription subscription2 = new Subscription(subscription);
            this.activeSubscriptions.put(subscription.getId(), subscription2);
            this.activeDeviceSubscriptions.put(subscription.getDeviceId(), subscription2);
        }
    }

    public DeviceContext anyDeviceWithoutSubscription() {
        Map<String, DeviceContext> map = this.devices;
        if (map != null && map.size() != 0) {
            for (DeviceContext deviceContext : this.devices.values()) {
                if (this.activeDeviceSubscriptions.get(deviceContext.getDeviceId()) == null && this.futureDeviceSubscriptions.get(deviceContext.getDeviceId()) == null) {
                    return deviceContext;
                }
            }
        }
        return null;
    }

    public boolean deviceHasActiveSubscription(DeviceContext deviceContext) {
        if (hasActiveSubscriptions()) {
            return this.activeDeviceSubscriptions.containsKey(deviceContext.getDeviceId());
        }
        return false;
    }

    public boolean deviceHasFutureFreetrialSubscription(DeviceContext deviceContext) {
        Subscription subscription;
        if (hasFutureSubscriptions() && (subscription = this.futureDeviceSubscriptions.get(deviceContext.getDeviceId())) != null) {
            return subscription.getPlan().hasFreetrial();
        }
        return false;
    }

    public boolean deviceHasFutureSubscription(DeviceContext deviceContext) {
        if (hasFutureSubscriptions()) {
            return this.futureDeviceSubscriptions.containsKey(deviceContext.getDeviceId());
        }
        return false;
    }

    public boolean doesSubscriptionExist(String str) {
        return (this.activeSubscriptions.get(str) == null && this.futureSubscriptions.get(str) == null) ? false : true;
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public Subscription getActiveSubscription(DeviceContext deviceContext) {
        if (hasActiveSubscriptions()) {
            return this.activeDeviceSubscriptions.get(deviceContext.getDeviceId());
        }
        return null;
    }

    public int getActiveSubscriptionCount() {
        return this.activeSubscriptions.size();
    }

    public List<Subscription> getActiveSubscriptions() {
        ArrayList arrayList = new ArrayList();
        Iterator<Subscription> it = this.activeSubscriptions.values().iterator();
        while (it.hasNext()) {
            arrayList.add(new Subscription(it.next()));
        }
        return arrayList;
    }

    public Subscription getAnyActiveSubscription(int i11) {
        Map<String, Subscription> map = this.activeSubscriptions;
        if (map != null && map.size() != 0) {
            for (Subscription subscription : this.activeSubscriptions.values()) {
                if (subscription.getPlan().getTier().intValue() == i11) {
                    return subscription;
                }
            }
        }
        return null;
    }

    public List<String> getApplicableBillingCycles() {
        HashSet hashSet = new HashSet();
        int size = this.activeSubscriptions.size() + this.futureSubscriptions.size();
        int i11 = 0;
        for (Subscription subscription : this.activeSubscriptions.values()) {
            if (SubscriptionGatewayUtils.isFreetrialPeriodActive(subscription)) {
                i11++;
            } else {
                hashSet.add(SubscriptionGatewayUtils.getBillingCycle(subscription.getPlan()));
            }
        }
        HashSet hashSet2 = new HashSet();
        Iterator<Subscription> it = this.futureSubscriptions.values().iterator();
        while (it.hasNext()) {
            hashSet2.add(SubscriptionGatewayUtils.getBillingCycle(it.next().getPlan()));
        }
        if (size == 0 || i11 == size) {
            return Arrays.asList(Constants.BILLING_CYCLE_MONTHLY, Constants.BILLING_CYCLE_YEARLY);
        }
        if (hashSet.size() > 0) {
            return Collections.singletonList((String) hashSet.iterator().next());
        }
        if (hashSet2.size() > 0) {
            return Collections.singletonList((String) hashSet2.iterator().next());
        }
        return null;
    }

    public List<Plan> getApplicablePlans() {
        ArrayList arrayList = new ArrayList();
        List<String> applicableBillingCycles = getApplicableBillingCycles();
        if (applicableBillingCycles == null) {
            return null;
        }
        for (Plan plan : this.plans.values()) {
            if (applicableBillingCycles.contains(SubscriptionGatewayUtils.getBillingCycle(plan))) {
                arrayList.add(new Plan(plan));
            }
        }
        Collections.sort(arrayList, PlanComparator.INSTANCE);
        return arrayList;
    }

    public String getCouponCode(Long l11) {
        Map<Long, String> map = this.couponCodes;
        if (map == null) {
            return null;
        }
        return map.get(l11);
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public List<DeviceContext> getDevices() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.devices.values());
        return arrayList;
    }

    public Subscription getFutureSubscription(DeviceContext deviceContext) {
        if (hasFutureSubscriptions()) {
            return this.futureDeviceSubscriptions.get(deviceContext.getDeviceId());
        }
        return null;
    }

    public List<Subscription> getFutureSubscriptions() {
        ArrayList arrayList = new ArrayList();
        Iterator<Subscription> it = this.futureSubscriptions.values().iterator();
        while (it.hasNext()) {
            arrayList.add(new Subscription(it.next()));
        }
        return arrayList;
    }

    public Plan getPlan(String str) {
        Plan plan = this.plans.get(str);
        if (plan != null) {
            return new Plan(plan);
        }
        throw new SgwGeneralException("Plan not found for id: " + str);
    }

    public List<Plan> getPlans() {
        ArrayList arrayList = new ArrayList();
        Iterator<Plan> it = this.plans.values().iterator();
        while (it.hasNext()) {
            arrayList.add(new Plan(it.next()));
        }
        return arrayList;
    }

    public Subscription getSubscription(String str) {
        Subscription subscription = this.activeSubscriptions.get(str);
        if (subscription != null) {
            return new Subscription(subscription);
        }
        Subscription subscription2 = this.futureSubscriptions.get(str);
        if (subscription2 != null) {
            return new Subscription(subscription2);
        }
        return null;
    }

    public boolean hasActiveFullPriceSubscription(int i11) {
        Map<String, Subscription> map = this.activeSubscriptions;
        if (map != null && map.size() != 0) {
            for (Subscription subscription : this.activeSubscriptions.values()) {
                if (subscription.getPlan().getTier().intValue() == i11 && !subscription.isMultipleSubscriptionDiscountApplied()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasActiveSubscription(int i11) {
        Map<String, Subscription> map = this.activeSubscriptions;
        if (map != null && map.size() != 0) {
            Iterator<Subscription> it = this.activeSubscriptions.values().iterator();
            while (it.hasNext()) {
                if (it.next().getPlan().getTier().intValue() == i11) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasActiveSubscriptions() {
        Map<String, Subscription> map;
        Map<String, Subscription> map2 = this.activeSubscriptions;
        return map2 != null && map2.size() > 0 && (map = this.activeDeviceSubscriptions) != null && map.size() > 0;
    }

    public boolean hasFutureSubscriptions() {
        Map<String, Subscription> map;
        Map<String, Subscription> map2 = this.futureSubscriptions;
        return map2 != null && map2.size() > 0 && (map = this.futureDeviceSubscriptions) != null && map.size() > 0;
    }

    public boolean hasMoreThanOneActiveSubscription() {
        return hasActiveSubscriptions() && this.activeSubscriptions.size() > 1;
    }

    public boolean isBillingCycleApplicable(Plan plan) {
        Plan plan2 = getPlan(plan.getId());
        if (plan2 != null) {
            return getApplicableBillingCycles().contains(SubscriptionGatewayUtils.getBillingCycle(plan2));
        }
        throw new SgwGeneralException("Plan not found in context for id: " + plan.getId());
    }

    public void removeSubscription(Subscription subscription) {
        this.activeSubscriptions.remove(subscription.getId());
        this.activeDeviceSubscriptions.remove(subscription.getDeviceId());
        this.futureSubscriptions.remove(subscription.getId());
        this.futureDeviceSubscriptions.remove(subscription.getDeviceId());
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setActiveSubscriptions(List<Subscription> list) {
        if (list == null) {
            return;
        }
        for (Subscription subscription : list) {
            addActiveSubscription(subscription);
            if (subscription.getFutureSubscription() != null) {
                addFutureSubscription(subscription.getFutureSubscription());
            }
        }
    }

    public void setCouponCodes(Map<Long, String> map) {
        this.couponCodes = map;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setDevices(List<DeviceContext> list) {
        if (list == null) {
            return;
        }
        for (DeviceContext deviceContext : list) {
            this.devices.put(deviceContext.getDeviceId(), deviceContext);
        }
    }

    public void setFutureSubscriptions(List<Subscription> list) {
        if (list == null) {
            return;
        }
        Iterator<Subscription> it = list.iterator();
        while (it.hasNext()) {
            addFutureSubscription(it.next());
        }
    }

    public void setPlans(List<Plan> list) {
        if (list == null) {
            return;
        }
        for (Plan plan : list) {
            this.plans.put(plan.getId(), plan);
        }
    }

    public void subscriptionCreatedOrUpdated(Subscription subscription) {
        int i11 = AnonymousClass1.$SwitchMap$com$tplinkra$subscriptiongateway$v2$model$SubscriptionStatus[subscription.getStatus().ordinal()];
        if (i11 == 1 || i11 == 2) {
            addActiveSubscription(subscription);
        } else if (i11 != 3) {
            removeSubscription(subscription);
        } else {
            addFutureSubscription(subscription);
        }
    }

    public List<Subscription> getActiveSubscriptions(int i11) {
        ArrayList arrayList = new ArrayList();
        Map<String, Subscription> map = this.activeSubscriptions;
        if (map == null) {
            return null;
        }
        for (Subscription subscription : map.values()) {
            if (subscription.getPlan().getTier().intValue() == i11) {
                arrayList.add(new Subscription(subscription));
            }
        }
        return arrayList;
    }

    public Subscription getAnyActiveSubscription(int i11, boolean z11) {
        Map<String, Subscription> map = this.activeSubscriptions;
        if (map != null && map.size() != 0) {
            for (Subscription subscription : this.activeSubscriptions.values()) {
                if (subscription.getPlan().getTier().intValue() == i11) {
                    if (z11 && subscription.isMultipleSubscriptionDiscountApplied()) {
                        return subscription;
                    }
                    if (!z11 && !subscription.isMultipleSubscriptionDiscountApplied()) {
                        return subscription;
                    }
                }
            }
        }
        return null;
    }

    public Plan getPlan(int i11, boolean z11) {
        Plan plan;
        if (this.plans == null || (plan = SubscriptionGatewayUtils.getPlan(getPlans(), i11, z11)) == null) {
            return null;
        }
        return new Plan(plan);
    }

    public boolean hasActiveSubscription(int i11, int i12) {
        Map<String, Subscription> map = this.activeSubscriptions;
        if (map != null && map.size() != 0) {
            for (Subscription subscription : this.activeSubscriptions.values()) {
                if (subscription.getPlan().getTier().intValue() == i11 && subscription.isMultipleSubscriptionDiscountApplied(i12)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean hasActiveSubscription(String str) {
        return this.activeSubscriptions.containsKey(str);
    }

    public SubscriptionContext(SubscriptionContext subscriptionContext) {
        this.currency = Currency.USD;
        this.activeSubscriptions = new LinkedHashMap();
        this.futureSubscriptions = new LinkedHashMap();
        this.activeDeviceSubscriptions = new LinkedHashMap();
        this.futureDeviceSubscriptions = new LinkedHashMap();
        this.devices = new LinkedHashMap();
        this.plans = new LinkedHashMap();
        this.couponCodes = new HashMap();
        this.accountId = subscriptionContext.accountId;
        this.currency = subscriptionContext.currency;
        Map<String, Subscription> map = subscriptionContext.activeSubscriptions;
        if (map != null) {
            for (Subscription subscription : map.values()) {
                this.activeSubscriptions.put(subscription.getId(), new Subscription(subscription));
            }
        }
        Map<String, Subscription> map2 = subscriptionContext.activeDeviceSubscriptions;
        if (map2 != null) {
            for (Subscription subscription2 : map2.values()) {
                this.activeDeviceSubscriptions.put(subscription2.getDeviceId(), new Subscription(subscription2));
            }
        }
        Map<String, Subscription> map3 = subscriptionContext.futureSubscriptions;
        if (map3 != null) {
            for (Subscription subscription3 : map3.values()) {
                this.futureSubscriptions.put(subscription3.getId(), new Subscription(subscription3));
            }
        }
        Map<String, Subscription> map4 = subscriptionContext.futureDeviceSubscriptions;
        if (map4 != null) {
            for (Subscription subscription4 : map4.values()) {
                this.futureDeviceSubscriptions.put(subscription4.getDeviceId(), new Subscription(subscription4));
            }
        }
        Map<String, DeviceContext> map5 = subscriptionContext.devices;
        if (map5 != null) {
            for (DeviceContext deviceContext : map5.values()) {
                this.devices.put(deviceContext.getDeviceId(), deviceContext.m129clone());
            }
        }
        Map<String, Plan> map6 = subscriptionContext.plans;
        if (map6 != null) {
            for (Plan plan : map6.values()) {
                this.plans.put(plan.getId(), new Plan(plan));
            }
        }
        Map<Long, String> map7 = subscriptionContext.couponCodes;
        if (map7 != null) {
            this.couponCodes = map7;
        }
    }
}
