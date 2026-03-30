package com.wdullaer.materialdatetimepicker.date;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class SimpleMonthAdapter extends MonthAdapter {
    @Override // com.wdullaer.materialdatetimepicker.date.MonthAdapter
    public MonthView m(Context context) {
        return new SimpleMonthView(context, null, null);
    }
}
