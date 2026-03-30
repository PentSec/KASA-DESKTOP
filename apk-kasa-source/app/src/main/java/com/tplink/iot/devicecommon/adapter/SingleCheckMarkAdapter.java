package com.tplink.iot.devicecommon.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter;
import com.tplink.kasa_android.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import pf0.j;
import yf0.q;

/* JADX INFO: compiled from: SingleCheckMarkAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\u0012\u0006\u0010 \u001a\u00020\u001b\u0012\f\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000@\u0012\b\b\u0002\u0010B\u001a\u00020\u0004¢\u0006\u0004\bC\u0010DJ \u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J'\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0004J&\u0010\u001a\u001a\u00020\t2\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0018R\u001a\u0010 \u001a\u00020\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\n \"*\u0004\u0018\u00010!0!8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R \u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000(8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\"\u00104\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R0\u0010:\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0013\u0010=\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0011\u0010?\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b>\u0010<¨\u0006E"}, d2 = {"Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkViewHolder;", "", "old", AppSettingsData.STATUS_NEW, "", "fromUser", "Lpf0/j;", "o", "Landroid/view/ViewGroup;", "parent", "viewType", "w", "holder", "position", "u", "getItemCount", "data", "n", "(Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkViewHolder;Ljava/lang/Object;I)V", "idx", "y", "Lkotlin/Function3;", "action", "x", "Landroid/content/Context;", "a", "Landroid/content/Context;", "p", "()Landroid/content/Context;", "mContext", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "r", "()Landroid/view/LayoutInflater;", "mInflater", "", "c", "Ljava/util/List;", "q", "()Ljava/util/List;", "mDataList", "d", "I", "getMSelectIdx", "()I", "setMSelectIdx", "(I)V", "mSelectIdx", "e", "Z", "mAllowRepeat", "f", "Lyf0/q;", "mOnItemSelectListener", "t", "()Ljava/lang/Object;", "selectDataOrNull", "s", "selectData", "", "dataList", "initSelectIndex", "<init>", "(Landroid/content/Context;Ljava/util/List;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class SingleCheckMarkAdapter<T> extends RecyclerView.Adapter<SingleCheckMarkViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<T> mDataList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mSelectIdx;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mAllowRepeat;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private q<? super T, ? super Integer, ? super Boolean, j> mOnItemSelectListener;

    public SingleCheckMarkAdapter(Context mContext, List<? extends T> dataList, int i11) {
        kotlin.jvm.internal.j.h(mContext, "mContext");
        kotlin.jvm.internal.j.h(dataList, "dataList");
        this.mContext = mContext;
        this.mInflater = LayoutInflater.from(mContext);
        List<T> listQ0 = CollectionsKt___CollectionsKt.q0(dataList);
        this.mDataList = listQ0;
        this.mSelectIdx = i11 >= 0 && i11 < listQ0.size() ? i11 : 0;
    }

    private final void o(int i11, int i12, boolean z11) {
        if (this.mAllowRepeat || i11 != i12) {
            boolean z12 = false;
            if (i12 >= 0 && i12 < this.mDataList.size()) {
                z12 = true;
            }
            if (z12) {
                this.mSelectIdx = i12;
                notifyItemChanged(i11);
                notifyItemChanged(i12);
                q<? super T, ? super Integer, ? super Boolean, j> qVar = this.mOnItemSelectListener;
                if (qVar != null) {
                    qVar.invoke(this.mDataList.get(this.mSelectIdx), Integer.valueOf(this.mSelectIdx), Boolean.valueOf(z11));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(SingleCheckMarkAdapter this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.o(this$0.mSelectIdx, i11, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDataList.size();
    }

    public abstract void n(SingleCheckMarkViewHolder holder, T data, int position);

    /* JADX INFO: renamed from: p, reason: from getter */
    protected final Context getMContext() {
        return this.mContext;
    }

    protected final List<T> q() {
        return this.mDataList;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    protected final LayoutInflater getMInflater() {
        return this.mInflater;
    }

    public final T s() {
        return this.mDataList.get(this.mSelectIdx);
    }

    public final T t() {
        return (T) CollectionsKt___CollectionsKt.O(this.mDataList, this.mSelectIdx);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SingleCheckMarkViewHolder holder, final int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        n(holder, this.mDataList.get(i11), i11);
        holder.getCheckIcon().setVisibility(i11 == this.mSelectIdx ? 0 : 4);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: gq.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SingleCheckMarkAdapter.v(this.f76758a, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public SingleCheckMarkViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        View viewInflate = this.mInflater.inflate(R.layout.item_single_check_mark, parent, false);
        kotlin.jvm.internal.j.g(viewInflate, "mInflater.inflate(R.layo…heck_mark, parent, false)");
        return new SingleCheckMarkViewHolder(viewInflate);
    }

    public final void x(q<? super T, ? super Integer, ? super Boolean, j> action) {
        kotlin.jvm.internal.j.h(action, "action");
        this.mOnItemSelectListener = action;
    }

    public final void y(int i11) {
        o(this.mSelectIdx, i11, false);
    }
}
