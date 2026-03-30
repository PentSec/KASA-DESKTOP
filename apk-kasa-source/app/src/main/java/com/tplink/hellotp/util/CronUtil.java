package com.tplink.hellotp.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cronutils.model.Cron;
import com.cronutils.model.CronType;
import com.cronutils.model.definition.CronDefinition;
import com.cronutils.model.field.CronFieldName;
import com.cronutils.model.field.expression.Always;
import com.cronutils.model.field.expression.And;
import com.cronutils.model.field.expression.FieldExpression;
import com.cronutils.model.field.expression.On;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.date.DayOfWeek;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.PatternSyntaxException;
import org.joda.time.LocalTime;

/* JADX INFO: loaded from: classes3.dex */
public class CronUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f22957a = "CronUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Integer, String> f22958b = new HashMap<Integer, String>() { // from class: com.tplink.hellotp.util.CronUtil.1
        {
            put(1, "SUN");
            put(2, "MON");
            put(3, "TUE");
            put(4, "WED");
            put(5, "THU");
            put(6, "FRI");
            put(7, "SAT");
        }
    };

    public static String a(LocalTime localTime, List<DayOfWeek> list) {
        String strAsString = e1.a.b(d()).j(com.cronutils.model.field.expression.a.a()).h(com.cronutils.model.field.expression.a.a()).e(b(list)).d(com.cronutils.model.field.expression.a.d()).f(com.cronutils.model.field.expression.a.c(localTime.getHourOfDay())).g(com.cronutils.model.field.expression.a.c(localTime.getMinuteOfHour())).i(com.cronutils.model.field.expression.a.c(0)).c().asString();
        String str = f22957a;
        r.a(str, "cron - " + strAsString);
        String strC = c(strAsString);
        r.a(str, "final cron = " + strC);
        return strC;
    }

    private static FieldExpression b(List<DayOfWeek> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.isEmpty()) {
            arrayList.add(com.cronutils.model.field.expression.a.c(DayOfWeek.SUNDAY.getId()));
            arrayList.add(com.cronutils.model.field.expression.a.c(DayOfWeek.MONDAY.getId()));
            arrayList.add(com.cronutils.model.field.expression.a.c(DayOfWeek.TUESDAY.getId()));
            arrayList.add(com.cronutils.model.field.expression.a.c(DayOfWeek.WEDNESDAY.getId()));
            arrayList.add(com.cronutils.model.field.expression.a.c(DayOfWeek.THURSDAY.getId()));
            arrayList.add(com.cronutils.model.field.expression.a.c(DayOfWeek.FRIDAY.getId()));
            arrayList.add(com.cronutils.model.field.expression.a.c(DayOfWeek.SATURDAY.getId()));
        } else {
            Iterator<DayOfWeek> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(com.cronutils.model.field.expression.a.c(it.next().getId()));
            }
        }
        return com.cronutils.model.field.expression.a.b(arrayList);
    }

    @NonNull
    private static String c(String str) {
        String str2 = SSLClient.COMMA;
        try {
            String[] strArrSplit = str.split("\\s+");
            String str3 = strArrSplit[5];
            if (TextUtils.isEmpty(str3)) {
                return str;
            }
            String[] strArrSplit2 = str3.split(SSLClient.COMMA);
            int length = strArrSplit2.length;
            String[] strArr = new String[length];
            for (int i11 = 0; i11 < strArrSplit2.length; i11++) {
                strArr[i11] = f22958b.get(Integer.valueOf(Integer.parseInt(strArrSplit2[i11])));
            }
            if (length <= 1) {
                str2 = "";
            }
            strArrSplit[5] = TextUtils.join(str2, strArr);
            return TextUtils.join(SSLClient.WHITE_SPACE, strArrSplit);
        } catch (IndexOutOfBoundsException | NumberFormatException | PatternSyntaxException e11) {
            r.b(f22957a, r.d(e11));
            return str;
        }
    }

    private static CronDefinition d() {
        return com.cronutils.model.definition.a.e(CronType.QUARTZ);
    }

    @NonNull
    public static List<DayOfWeek> e(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            FieldExpression expression = new j1.a(d()).b(str).retrieve(CronFieldName.DAY_OF_WEEK).getExpression();
            if (expression instanceof Always) {
                arrayList.add(DayOfWeek.SUNDAY);
                arrayList.add(DayOfWeek.MONDAY);
                arrayList.add(DayOfWeek.TUESDAY);
                arrayList.add(DayOfWeek.WEDNESDAY);
                arrayList.add(DayOfWeek.THURSDAY);
                arrayList.add(DayOfWeek.FRIDAY);
                arrayList.add(DayOfWeek.SATURDAY);
            } else if (expression instanceof And) {
                List<FieldExpression> expressions = ((And) expression).getExpressions();
                if (expressions == null) {
                    return arrayList;
                }
                Iterator<FieldExpression> it = expressions.iterator();
                while (it.hasNext()) {
                    arrayList.add(DayOfWeek.fromId(((On) it.next()).getTime().getValue().intValue()));
                }
            } else if (expression instanceof On) {
                arrayList.add(DayOfWeek.fromId(((On) expression).getTime().getValue().intValue()));
            }
        } catch (ClassCastException | IllegalArgumentException e11) {
            r.b(f22957a, r.d(e11));
        }
        return arrayList;
    }

    @Nullable
    public static LocalTime f(String str) {
        try {
            Cron cronB = new j1.a(d()).b(str);
            int iIntValue = ((On) cronB.retrieve(CronFieldName.SECOND).getExpression()).getTime().getValue().intValue();
            return new LocalTime(((On) cronB.retrieve(CronFieldName.HOUR).getExpression()).getTime().getValue().intValue(), ((On) cronB.retrieve(CronFieldName.MINUTE).getExpression()).getTime().getValue().intValue(), iIntValue);
        } catch (ClassCastException | IllegalArgumentException e11) {
            r.b(f22957a, r.d(e11));
            return null;
        }
    }
}
