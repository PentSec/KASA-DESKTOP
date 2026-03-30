package com.tplink.iot.adapter.home;

import android.annotation.SuppressLint;
import android.widget.TextView;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NotificationNormalMsgAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0012\u0018\u0000 +2\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0002,-B\u0017\u0012\u0006\u0010'\u001a\u00020\f\u0012\u0006\u0010(\u001a\u00020\u0014¢\u0006\u0004\b)\u0010*J\u0016\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005J \u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0015J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0007J\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002J\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR(\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001dR\u001e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0018\u0010&\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006."}, d2 = {"Lcom/tplink/iot/adapter/home/NotificationNormalMsgAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "", "dataList", "Lpf0/j;", "w0", "holder", "item", "t0", "", "itemMode", "x0", "u0", "v0", "Lcom/tplink/iot/adapter/home/NotificationNormalMsgAdapter$b;", "selectedChangeListener", "y0", "Landroidx/lifecycle/ViewModel;", "B", "Landroidx/lifecycle/ViewModel;", "mViewModel", "", "H", "Ljava/util/List;", "mGroupList", "", "I", "Ljava/util/Map;", "mMap", "L", "mItemMode", "M", "mSelectedList", "P", "Lcom/tplink/iot/adapter/home/NotificationNormalMsgAdapter$b;", "mSelectedChangeListener", "layoutResId", "viewModel", "<init>", "(ILandroidx/lifecycle/ViewModel;)V", "Q", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationNormalMsgAdapter extends BaseQuickAdapter<List<NotificationMsgBean>, BaseViewHolder> {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ViewModel mViewModel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private List<String> mGroupList;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Map<String, List<NotificationMsgBean>> mMap;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private int mItemMode;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private List<NotificationMsgBean> mSelectedList;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private b mSelectedChangeListener;

    /* JADX INFO: compiled from: NotificationNormalMsgAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/adapter/home/NotificationNormalMsgAdapter$b;", "", "Lpf0/j;", "Ic", "Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "msgItem", "ma", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void Ic();

        void ma(NotificationMsgBean notificationMsgBean);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationNormalMsgAdapter(int i11, ViewModel viewModel) {
        super(i11, null, 2, null);
        j.h(viewModel, "viewModel");
        this.mViewModel = viewModel;
        this.mGroupList = new ArrayList();
        this.mMap = new LinkedHashMap();
        this.mSelectedList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public void t(BaseViewHolder holder, List<NotificationMsgBean> item) {
        j.h(holder, "holder");
        j.h(item, "item");
        String str = this.mGroupList.get(holder.getAdapterPosition());
        List<NotificationMsgBean> list = this.mMap.get(str);
        int size = list != null ? list.size() : 0;
        ((TextView) holder.getView(R.id.tv_group_title)).setText(str + '(' + size + ')');
        RecyclerView recyclerView = (RecyclerView) holder.getView(R.id.rcv_one_day_messages);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        if (recyclerView.getAdapter() == null) {
            NotificationNormalMsgItemAdapter notificationNormalMsgItemAdapter = new NotificationNormalMsgItemAdapter(R.layout.item_notification_item_info, this.mViewModel);
            notificationNormalMsgItemAdapter.x0(this.mItemMode);
            b bVar = this.mSelectedChangeListener;
            if (bVar != null) {
                notificationNormalMsgItemAdapter.y0(bVar);
            }
            recyclerView.setAdapter(notificationNormalMsgItemAdapter);
            notificationNormalMsgItemAdapter.o0(item);
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        j.f(adapter, "null cannot be cast to non-null type com.tplink.iot.adapter.home.NotificationNormalMsgItemAdapter");
        NotificationNormalMsgItemAdapter notificationNormalMsgItemAdapter2 = (NotificationNormalMsgItemAdapter) adapter;
        notificationNormalMsgItemAdapter2.x0(this.mItemMode);
        b bVar2 = this.mSelectedChangeListener;
        if (bVar2 != null) {
            notificationNormalMsgItemAdapter2.y0(bVar2);
        }
        notificationNormalMsgItemAdapter2.o0(item);
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public final int getMItemMode() {
        return this.mItemMode;
    }

    public final List<NotificationMsgBean> v0() {
        try {
            this.mSelectedList.clear();
            int i11 = 0;
            for (Object obj : z()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.r();
                }
                RecyclerView recyclerView = (RecyclerView) R(i11, R.id.rcv_one_day_messages);
                RecyclerView.Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
                j.f(adapter, "null cannot be cast to non-null type com.tplink.iot.adapter.home.NotificationNormalMsgItemAdapter");
                List<NotificationMsgBean> listW0 = ((NotificationNormalMsgItemAdapter) adapter).w0();
                if (!listW0.isEmpty()) {
                    this.mSelectedList.addAll(listW0);
                }
                i11 = i12;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return this.mSelectedList;
    }

    public final void w0(List<? extends NotificationMsgBean> dataList) {
        j.h(dataList, "dataList");
        this.mGroupList.clear();
        this.mMap.clear();
        this.mSelectedList.clear();
        for (NotificationMsgBean notificationMsgBean : dataList) {
            if (notificationMsgBean != null) {
                String strJ = NotificationUtils.J(y(), notificationMsgBean.getTime());
                if (this.mMap.get(strJ) == null) {
                    this.mGroupList.add(strJ);
                    this.mMap.put(strJ, new ArrayList());
                }
                List<NotificationMsgBean> list = this.mMap.get(strJ);
                if (list != null) {
                    list.add(notificationMsgBean);
                }
            }
        }
        b bVar = this.mSelectedChangeListener;
        if (bVar != null) {
            bVar.Ic();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, List<NotificationMsgBean>>> it = this.mMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        try {
            o0(arrayList);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void x0(int i11) {
        this.mItemMode = i11;
        this.mSelectedList.clear();
        try {
            int i12 = 0;
            for (Object obj : z()) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    r.r();
                }
                RecyclerView recyclerView = (RecyclerView) R(i12, R.id.rcv_one_day_messages);
                NotificationNormalMsgItemAdapter notificationNormalMsgItemAdapter = (NotificationNormalMsgItemAdapter) (recyclerView != null ? recyclerView.getAdapter() : null);
                if (notificationNormalMsgItemAdapter != null) {
                    notificationNormalMsgItemAdapter.x0(i11);
                }
                i12 = i13;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        notifyDataSetChanged();
    }

    public final void y0(b selectedChangeListener) {
        j.h(selectedChangeListener, "selectedChangeListener");
        this.mSelectedChangeListener = selectedChangeListener;
    }
}
