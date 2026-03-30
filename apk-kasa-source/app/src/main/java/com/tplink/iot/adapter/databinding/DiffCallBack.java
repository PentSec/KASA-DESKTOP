package com.tplink.iot.adapter.databinding;

import androidx.collection.ArrayMap;
import androidx.recyclerview.widget.DiffUtil;
import com.tplink.iot.adapter.databinding.DataBindingListAdapter;
import gp.g;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.internal.j;
import qb0.a;

/* JADX INFO: compiled from: DiffCallBack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B'\u0012\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\f\u0012\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\f\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b%\u0010&J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016R\u0018\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0018\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u0018\u0010!\u001a\u0006\u0012\u0002\b\u00030\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u000eR\u0014\u0010#\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0012¨\u0006'"}, d2 = {"Lcom/tplink/iot/adapter/databinding/DiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "", "oldItemPosition", "newItemPosition", "", "areContentsTheSame", "getNewListSize", "getOldListSize", "areItemsTheSame", "", "getChangePayload", "Ljava/util/ArrayList;", "a", "Ljava/util/ArrayList;", "newData", "", "b", "[I", "identifyIdsIndex", "", "kotlin.jvm.PlatformType", "c", "Ljava/lang/String;", "tag", "d", "I", "oldItemCount", "e", "newItemCount", "f", "mOldData", "g", "mNewData", "h", "contentIdsIndex", "oldData", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;[I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DiffCallBack extends DiffUtil.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<?> newData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int[] identifyIdsIndex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int oldItemCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int newItemCount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<?> mOldData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<?> mNewData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int[] contentIdsIndex;

    public DiffCallBack(ArrayList<?> oldData, ArrayList<?> newData, int[] identifyIdsIndex) {
        j.h(oldData, "oldData");
        j.h(newData, "newData");
        j.h(identifyIdsIndex, "identifyIdsIndex");
        this.newData = newData;
        this.identifyIdsIndex = identifyIdsIndex;
        this.tag = DiffCallBack.class.getSimpleName();
        ArrayList<?> arrayList = new ArrayList<>();
        this.mOldData = arrayList;
        g.f(oldData, arrayList);
        ArrayList<?> arrayList2 = new ArrayList<>();
        this.mNewData = arrayList2;
        g.f(newData, arrayList2);
        Iterator<?> it = arrayList.iterator();
        while (it.hasNext()) {
            int iD = g.d(it.next());
            if (iD > this.oldItemCount) {
                this.oldItemCount = iD;
            }
        }
        Iterator<?> it2 = this.mNewData.iterator();
        while (it2.hasNext()) {
            int iD2 = g.d(it2.next());
            if (iD2 > this.newItemCount) {
                this.newItemCount = iD2;
            }
        }
        int[] iArr = new int[this.mNewData.size() - this.identifyIdsIndex.length];
        this.contentIdsIndex = iArr;
        if (!(iArr.length == 0)) {
            int size = this.mNewData.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                if (!m.n(this.identifyIdsIndex, i12)) {
                    this.contentIdsIndex[i11] = i12;
                    i11++;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
        if (oldItemPosition != newItemPosition) {
            return false;
        }
        for (int i11 : this.contentIdsIndex) {
            if (!j.c(g.c(this.mNewData.get(i11), newItemPosition), g.c(this.mOldData.get(i11), oldItemPosition))) {
                a.d(this.tag, "areContentsTheSame(" + oldItemPosition + ", " + newItemPosition + "):false");
                return false;
            }
        }
        a.d(this.tag, "areContentsTheSame(" + oldItemPosition + ", " + newItemPosition + "):true");
        return true;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        for (int i11 : this.identifyIdsIndex) {
            if (!j.c(g.c(this.mNewData.get(i11), newItemPosition), g.c(this.mOldData.get(i11), oldItemPosition))) {
                a.d(this.tag, "areItemsTheSame(" + oldItemPosition + ", " + newItemPosition + "):false");
                return false;
            }
        }
        a.d(this.tag, "areItemsTheSame(" + oldItemPosition + ", " + newItemPosition + "):true");
        return true;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public Object getChangePayload(int oldItemPosition, int newItemPosition) {
        ArrayMap arrayMap = new ArrayMap();
        DataBindingListAdapter.Companion companion = DataBindingListAdapter.INSTANCE;
        if (companion.a() != -1 && oldItemPosition != newItemPosition) {
            arrayMap.put(Integer.valueOf(companion.a()), Boolean.TRUE);
        }
        for (int i11 : this.contentIdsIndex) {
            Object obj = this.mOldData.get(i11);
            if (!j.c(g.c(this.mNewData.get(i11), newItemPosition), g.c(obj, oldItemPosition))) {
                arrayMap.put(Integer.valueOf(i11), Boolean.TRUE);
            }
        }
        return arrayMap;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    /* JADX INFO: renamed from: getNewListSize, reason: from getter */
    public int getNewItemCount() {
        return this.newItemCount;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    /* JADX INFO: renamed from: getOldListSize, reason: from getter */
    public int getOldItemCount() {
        return this.oldItemCount;
    }
}
