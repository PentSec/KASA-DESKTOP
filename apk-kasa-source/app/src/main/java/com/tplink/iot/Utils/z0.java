package com.tplink.iot.Utils;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: TPCollectionsSortUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class z0 {
    public static <T> void a(List<T> list, Comparator<? super T> comparator) {
        try {
            Collections.sort(list, comparator);
        } catch (ClassCastException e11) {
            e11.printStackTrace();
        } catch (IllegalArgumentException e12) {
            e12.printStackTrace();
        } catch (UnsupportedOperationException e13) {
            e13.printStackTrace();
        }
    }
}
