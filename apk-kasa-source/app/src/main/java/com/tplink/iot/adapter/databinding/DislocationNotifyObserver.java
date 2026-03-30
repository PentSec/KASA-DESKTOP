package com.tplink.iot.adapter.databinding;

import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DislocationNotifyObserver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0011\u001a\u00020\u0001\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\"\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J \u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016R\u0014\u0010\u0011\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/adapter/databinding/DislocationNotifyObserver;", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "Lpf0/j;", "onChanged", "", "positionStart", "itemCount", "onItemRangeChanged", "", "payload", "onItemRangeInserted", "fromPosition", "toPosition", "onItemRangeMoved", "onItemRangeRemoved", "a", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "dataObserver", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", "headerItemSize", "<init>", "(Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;Landroidx/lifecycle/MutableLiveData;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DislocationNotifyObserver extends RecyclerView.AdapterDataObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView.AdapterDataObserver dataObserver;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> headerItemSize;

    public DislocationNotifyObserver(RecyclerView.AdapterDataObserver dataObserver, MutableLiveData<Integer> headerItemSize) {
        j.h(dataObserver, "dataObserver");
        j.h(headerItemSize, "headerItemSize");
        this.dataObserver = dataObserver;
        this.headerItemSize = headerItemSize;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public void onChanged() {
        this.dataObserver.onChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public void onItemRangeChanged(int i11, int i12) {
        RecyclerView.AdapterDataObserver adapterDataObserver = this.dataObserver;
        Integer value = this.headerItemSize.getValue();
        if (value == null) {
            value = 0;
        }
        adapterDataObserver.onItemRangeChanged(i11 + value.intValue(), i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public void onItemRangeInserted(int i11, int i12) {
        RecyclerView.AdapterDataObserver adapterDataObserver = this.dataObserver;
        Integer value = this.headerItemSize.getValue();
        if (value == null) {
            value = 0;
        }
        adapterDataObserver.onItemRangeInserted(i11 + value.intValue(), i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public void onItemRangeMoved(int i11, int i12, int i13) {
        RecyclerView.AdapterDataObserver adapterDataObserver = this.dataObserver;
        Integer value = this.headerItemSize.getValue();
        if (value == null) {
            value = num;
        }
        int iIntValue = i11 + value.intValue();
        Integer value2 = this.headerItemSize.getValue();
        adapterDataObserver.onItemRangeMoved(iIntValue, i12 + (value2 != null ? value2 : 0).intValue(), i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public void onItemRangeRemoved(int i11, int i12) {
        RecyclerView.AdapterDataObserver adapterDataObserver = this.dataObserver;
        Integer value = this.headerItemSize.getValue();
        if (value == null) {
            value = 0;
        }
        adapterDataObserver.onItemRangeRemoved(i11 + value.intValue(), i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public void onItemRangeChanged(int i11, int i12, Object obj) {
        RecyclerView.AdapterDataObserver adapterDataObserver = this.dataObserver;
        Integer value = this.headerItemSize.getValue();
        if (value == null) {
            value = 0;
        }
        adapterDataObserver.onItemRangeChanged(i11 + value.intValue(), i12, obj);
    }
}
