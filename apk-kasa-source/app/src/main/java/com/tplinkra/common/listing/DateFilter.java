package com.tplinkra.common.listing;

import java.util.TimeZone;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class DateFilter extends AbstractFilter {
    public static final String FILTER_TYPE = "date";

    /* JADX INFO: renamed from: eq, reason: collision with root package name */
    private Long f72398eq;

    /* JADX INFO: renamed from: gt, reason: collision with root package name */
    private Long f72399gt;
    private Long gte;

    /* JADX INFO: renamed from: lt, reason: collision with root package name */
    private Long f72400lt;
    private Long lte;

    /* JADX INFO: renamed from: ne, reason: collision with root package name */
    private Long f72401ne;

    public static DateFilter dateRange(String str, String str2, Integer num) {
        DateTimeZone dateTimeZoneForID;
        try {
            dateTimeZoneForID = DateTimeZone.forID(str);
        } catch (Exception unused) {
            dateTimeZoneForID = DateTimeZone.forID("Asia/Shanghai");
        }
        DateFilter dateFilter = new DateFilter();
        dateFilter.setKey(str2);
        dateFilter.setGte(DateTime.now(dateTimeZoneForID).minusDays(num.intValue()));
        dateFilter.setLte(DateTime.now(dateTimeZoneForID));
        return dateFilter;
    }

    public Long getEq() {
        return this.f72398eq;
    }

    @Override // com.tplinkra.common.listing.Filter
    public String getFilterType() {
        return "date";
    }

    public Long getGt() {
        return this.f72399gt;
    }

    public Long getGte() {
        return this.gte;
    }

    public Long getLt() {
        return this.f72400lt;
    }

    public Long getLte() {
        return this.lte;
    }

    public Long getNe() {
        return this.f72401ne;
    }

    public boolean isBoundedRange() {
        return ((this.f72400lt == null && this.lte == null) || (this.f72399gt == null && this.gte == null)) ? false : true;
    }

    public boolean isRange() {
        return (this.f72400lt == null && this.lte == null && this.f72399gt == null && this.gte == null) ? false : true;
    }

    public void setEq(Long l11) {
        this.f72398eq = l11;
    }

    public void setGt(Long l11) {
        this.f72399gt = l11;
    }

    public void setGte(Long l11) {
        this.gte = l11;
    }

    public void setGteAbsolute(DateTime dateTime) {
        this.gte = Long.valueOf(dateTime.getMillis());
    }

    public void setLt(Long l11) {
        this.f72400lt = l11;
    }

    public void setLte(Long l11) {
        this.lte = l11;
    }

    public void setLteAbsolute(DateTime dateTime) {
        this.lte = Long.valueOf(dateTime.getMillis());
    }

    public void setNe(Long l11) {
        this.f72401ne = l11;
    }

    public void setGte(DateTime dateTime) {
        this.gte = Long.valueOf(dateTime.withTimeAtStartOfDay().getMillis());
    }

    public void setLte(DateTime dateTime) {
        this.lte = Long.valueOf(dateTime.withTime(23, 59, 59, 999).getMillis());
    }

    public static DateFilter dateRange(String str, String str2, DateTime dateTime, Integer num) {
        DateTimeZone dateTimeZoneForID;
        try {
            dateTimeZoneForID = DateTimeZone.forID(str);
        } catch (Exception unused) {
            dateTimeZoneForID = DateTimeZone.forID("Asia/Shanghai");
        }
        DateTime dateTime2 = new DateTime(dateTime.getMillis(), dateTimeZoneForID);
        DateFilter dateFilter = new DateFilter();
        dateFilter.setKey(str2);
        dateFilter.setGteAbsolute(dateTime2.minusDays(num.intValue()));
        dateFilter.setLteAbsolute(dateTime2);
        return dateFilter;
    }

    public static DateFilter dateRange(String str, Integer num) {
        return dateRange(TimeZone.getDefault().getID(), str, num);
    }
}
