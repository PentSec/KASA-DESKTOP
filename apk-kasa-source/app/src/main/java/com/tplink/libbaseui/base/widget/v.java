package com.tplink.libbaseui.base.widget;

import android.content.Context;
import com.google.android.material.timepicker.TimeModel;
import java.text.DateFormatSymbols;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: compiled from: TimeLoopOption.java */
/* JADX INFO: loaded from: classes6.dex */
public class v {
    public static String[] a() {
        String[] strArr = new String[12];
        int i11 = 0;
        while (i11 < 12) {
            Formatter formatter = new Formatter();
            int i12 = i11 + 1;
            strArr[i11] = formatter.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i12)).toString();
            formatter.close();
            i11 = i12;
        }
        return strArr;
    }

    public static String[] b() {
        String[] strArr = new String[24];
        for (int i11 = 0; i11 < 24; i11++) {
            Formatter formatter = new Formatter();
            strArr[i11] = formatter.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i11)).toString();
            formatter.close();
        }
        return strArr;
    }

    public static String[] c() {
        String[] strArr = new String[24];
        for (int i11 = 0; i11 < 24; i11++) {
            Formatter formatter = new Formatter();
            strArr[i11] = formatter.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i11)).toString();
            formatter.close();
        }
        return strArr;
    }

    public static String[] d() {
        return DateFormatSymbols.getInstance(Locale.getDefault()).getAmPmStrings();
    }

    public static String[] e() {
        String[] strArr = new String[24];
        String str = DateFormatSymbols.getInstance(Locale.getDefault()).getAmPmStrings()[0];
        String str2 = DateFormatSymbols.getInstance(Locale.getDefault()).getAmPmStrings()[1];
        int i11 = 0;
        while (i11 < 24) {
            int i12 = i11 + 2;
            strArr[i11] = String.format("%s %s - %s %s", m(i11 * 60), i11 < 12 ? str : str2, m(i12 * 60), i12 % 24 < 12 ? str : str2);
            i11++;
        }
        return strArr;
    }

    public static String[] f() {
        String[] strArr = new String[24];
        for (int i11 = 0; i11 < 24; i11++) {
            strArr[i11] = String.format("%s - %s", n(i11 * 60), n((i11 + 2) * 60));
        }
        return strArr;
    }

    public static String[] g() {
        String[] strArr = new String[3];
        int i11 = 0;
        while (i11 < 3) {
            int i12 = i11 + 1;
            strArr[i11] = String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i12));
            i11 = i12;
        }
        return strArr;
    }

    public static String[] h() {
        String[] strArr = new String[60];
        for (int i11 = 0; i11 < 60; i11++) {
            Formatter formatter = new Formatter();
            strArr[i11] = formatter.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i11)).toString();
            formatter.close();
        }
        return strArr;
    }

    public static String[] i(int i11, int i12) {
        String[] strArr = new String[(i11 / i12) + 1];
        Formatter formatter = new Formatter();
        strArr[0] = formatter.format(TimeModel.NUMBER_FORMAT, 1).toString();
        formatter.close();
        int i13 = i12;
        int i14 = 1;
        while (i13 <= i11) {
            Formatter formatter2 = new Formatter();
            strArr[i14] = formatter2.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i13)).toString();
            formatter2.close();
            i13 += i12;
            i14++;
        }
        return strArr;
    }

    public static String[] j() {
        String[] strArr = new String[60];
        for (int i11 = 0; i11 < 60; i11++) {
            Formatter formatter = new Formatter();
            strArr[i11] = formatter.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i11)).toString();
            formatter.close();
        }
        return strArr;
    }

    public static String[] k() {
        String[] strArr = new String[48];
        int i11 = 0;
        while (i11 < 48) {
            int i12 = i11 + 1;
            strArr[i11] = String.format("%s - %s", n(i11 * 30), n(i12 * 30));
            i11 = i12;
        }
        return strArr;
    }

    public static String[] l() {
        String[] strArr = new String[48];
        String str = DateFormatSymbols.getInstance(Locale.getDefault()).getAmPmStrings()[0];
        String str2 = DateFormatSymbols.getInstance(Locale.getDefault()).getAmPmStrings()[1];
        int i11 = 0;
        while (i11 < 48) {
            if (i11 < 24) {
                Object[] objArr = new Object[4];
                objArr[0] = m(i11 * 30);
                objArr[1] = str;
                objArr[2] = m((i11 + 1) * 30);
                objArr[3] = i11 == 23 ? str2 : str;
                strArr[i11] = String.format("%s %s - %s %s", objArr);
            } else {
                Object[] objArr2 = new Object[4];
                objArr2[0] = m(i11 * 30);
                objArr2[1] = str2;
                objArr2[2] = m((i11 + 1) * 30);
                objArr2[3] = i11 == 47 ? str : str2;
                strArr[i11] = String.format("%s %s - %s %s", objArr2);
            }
            i11++;
        }
        return strArr;
    }

    private static String m(int i11) {
        int i12 = ((i11 / 60) % 24) % 12;
        return new Formatter().format("%d:%02d", Integer.valueOf(i12 != 0 ? i12 : 12), Integer.valueOf(i11 % 60)).toString();
    }

    private static String n(int i11) {
        return new Formatter().format("%02d:%02d", Integer.valueOf(((i11 / 60) % 24) % 24), Integer.valueOf(i11 % 60)).toString();
    }

    public static String[] o() {
        return h();
    }

    public static String[] p(int i11) {
        if (i11 == 0) {
            return new String[]{String.valueOf(0)};
        }
        if (i11 <= 0) {
            i11 = 6;
        }
        String[] strArr = new String[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            Formatter formatter = new Formatter();
            strArr[i12] = formatter.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i12)).toString();
            formatter.close();
        }
        return strArr;
    }

    public static String[] q(Context context) {
        return new String[]{context.getString(rz.i.before), context.getString(rz.i.after)};
    }
}
