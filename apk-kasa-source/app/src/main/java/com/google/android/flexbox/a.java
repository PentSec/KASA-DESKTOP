package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: FlexContainer.java */
/* JADX INFO: loaded from: classes.dex */
interface a {
    void a(View view, int i11, int i12, b bVar);

    View b(int i11);

    int c(int i11, int i12, int i13);

    int d(View view);

    View e(int i11);

    int f(View view, int i11, int i12);

    int g(int i11, int i12, int i13);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<b> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void h(b bVar);

    void i(int i11, View view);

    boolean j();

    void setFlexLines(List<b> list);
}
