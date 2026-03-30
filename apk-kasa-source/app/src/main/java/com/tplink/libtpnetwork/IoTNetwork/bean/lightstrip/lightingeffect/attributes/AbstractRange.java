package com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.attributes;

import java.lang.Number;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractRange<T extends Number> {
    public static AbstractRange newInstance(String str) {
        if (str.equalsIgnoreCase(Integer.class.getSimpleName())) {
            return new IntegerRange();
        }
        if (str.equals(Long.class.getSimpleName())) {
            return new LongRange();
        }
        if (str.equals(Double.class.getSimpleName())) {
            return new DoubleRange();
        }
        return null;
    }

    public abstract T getFrom();

    public String getNumberType() {
        return ((Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0]).getSimpleName();
    }

    public abstract T getTo();

    public boolean isInRange(T t11) {
        if (t11 == null) {
            return false;
        }
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(t11));
        return bigDecimal.compareTo(new BigDecimal(String.valueOf(getFrom()))) >= 0 && bigDecimal.compareTo(new BigDecimal(String.valueOf(getTo()))) <= 0;
    }

    public boolean isValid() {
        return new BigDecimal(String.valueOf(getFrom())).compareTo(new BigDecimal(String.valueOf(getTo()))) <= 0;
    }

    public abstract void setFrom(T t11);

    public abstract void setTo(T t11);

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AbstractRange<T> m110clone() {
        AbstractRange<T> abstractRangeNewInstance = newInstance(getNumberType());
        abstractRangeNewInstance.setFrom(getFrom());
        abstractRangeNewInstance.setTo(getTo());
        return abstractRangeNewInstance;
    }
}
