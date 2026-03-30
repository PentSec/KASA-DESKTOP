package com.tplink.iot.adapter.timezone;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.adapter.timezone.TimeZoneAdapter;
import com.tplink.kasa_android.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import tp.a;
import vm.k;

/* JADX INFO: compiled from: TimeZoneAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b#\u0010$J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0016\u0010\u001a\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/iot/adapter/timezone/TimeZoneAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/adapter/timezone/TimeZoneHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "n", "getItemCount", FirebaseAnalytics.Param.INDEX, "r", "", "Lvm/k;", "a", "Ljava/util/List;", "getTimeZoneList", "()Ljava/util/List;", "timeZoneList", "b", "mTimeZoneList", "c", "I", "mSelectIndex", "Ltp/a;", "d", "Ltp/a;", "getOnClickTimeZone", "()Ltp/a;", "q", "(Ltp/a;)V", "onClickTimeZone", "<init>", "(Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TimeZoneAdapter extends RecyclerView.Adapter<TimeZoneHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<k> timeZoneList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<k> mTimeZoneList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mSelectIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a onClickTimeZone;

    /* JADX WARN: Multi-variable type inference failed */
    public TimeZoneAdapter(List<? extends k> timeZoneList) {
        j.h(timeZoneList, "timeZoneList");
        this.timeZoneList = timeZoneList;
        this.mTimeZoneList = timeZoneList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(TimeZoneAdapter this$0, k item, View view) {
        j.h(this$0, "this$0");
        j.h(item, "$item");
        a aVar = this$0.onClickTimeZone;
        if (aVar != null) {
            String strB = item.b();
            j.g(strB, "item.timezoneId");
            aVar.a(strB);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mTimeZoneList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(TimeZoneHolder holder, int i11) {
        j.h(holder, "holder");
        final k kVar = this.mTimeZoneList.get(i11);
        holder.getTvUtc().setText(kVar.a());
        holder.getTvTimeZoneName().setText(kVar.b());
        holder.getIvCheck().setVisibility(this.mSelectIndex == i11 ? 0 : 8);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: tp.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimeZoneAdapter.o(this.f90181a, kVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public TimeZoneHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_time_zone, parent, false);
        j.g(itemView, "itemView");
        return new TimeZoneHolder(itemView);
    }

    public final void q(a aVar) {
        this.onClickTimeZone = aVar;
    }

    public final void r(int i11) {
        this.mSelectIndex = i11;
        notifyDataSetChanged();
    }
}
