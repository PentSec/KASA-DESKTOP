package com.tplink.libtapocameranetwork.bean.listing;

import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.libtapocameranetwork.bean.helpers.KeyValue;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ListingUtils {
    public static List<ColumnFilter> getDefaultFilters() {
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        arrayList.add(new ColumnFilter("updatedOn", calendar.getTime(), Operation.GE));
        arrayList.add(new ColumnFilter("updatedOn", Calendar.getInstance().getTime(), Operation.LE));
        return arrayList;
    }

    public static KeyValue<String> getSortBy(String str, boolean z11) {
        KeyValue<String> keyValue = new KeyValue<>();
        keyValue.setKey(str);
        keyValue.setValue(z11 ? NotificationMsgParam.MessageQueryDirection.ASC : NotificationMsgParam.MessageQueryDirection.DESC);
        return keyValue;
    }
}
