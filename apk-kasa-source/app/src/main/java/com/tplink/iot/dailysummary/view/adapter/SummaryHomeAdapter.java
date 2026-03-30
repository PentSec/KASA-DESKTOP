package com.tplink.iot.dailysummary.view.adapter;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.dailysummary.view.DailySummaryActivity;
import com.tplink.iot.dailysummary.view.SummaryPlayActivity;
import com.tplink.iot.dailysummary.view.viewhodlder.SummaryHomeViewHolder;
import com.tplink.iot.dailysummary.viewmodel.DailySummaryViewModel;
import com.tplink.iot.databinding.ItemSummaryHomeBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import eq.SummaryItem;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: SummaryHomeAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010)\u001a\u00020\u0016¢\u0006\u0004\b*\u0010+J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R&\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006,"}, d2 = {"Lcom/tplink/iot/dailysummary/view/adapter/SummaryHomeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/dailysummary/view/viewhodlder/SummaryHomeViewHolder;", "holder", "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/iot/databinding/ItemSummaryHomeBinding;", "binding", "viewHolder", "v", "Landroid/view/ViewGroup;", "parent", "", "viewType", "D", "position", "C", "getItemCount", "Lcom/tplink/iot/dailysummary/view/DailySummaryActivity;", "a", "Lcom/tplink/iot/dailysummary/view/DailySummaryActivity;", "mContext", "Lcom/tplink/iot/dailysummary/viewmodel/DailySummaryViewModel;", "b", "Lcom/tplink/iot/dailysummary/viewmodel/DailySummaryViewModel;", "mViewModel", "Ljava/util/ArrayList;", "Leq/a;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "mAdapterList", "d", "I", "mPositionOffset", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "e", "Lcom/tplink/libtapocameranetwork/bean/ALCameraDevice;", "device", "Landroid/content/Context;", "context", "viewModel", "<init>", "(Landroid/content/Context;Lcom/tplink/iot/dailysummary/viewmodel/DailySummaryViewModel;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryHomeAdapter extends RecyclerView.Adapter<SummaryHomeViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final DailySummaryActivity mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DailySummaryViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ArrayList<SummaryItem> mAdapterList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mPositionOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ALCameraDevice device;

    public SummaryHomeAdapter(Context context, DailySummaryViewModel viewModel) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(viewModel, "viewModel");
        DailySummaryActivity dailySummaryActivity = (DailySummaryActivity) context;
        this.mContext = dailySummaryActivity;
        this.mViewModel = viewModel;
        this.mAdapterList = new ArrayList<>();
        this.mPositionOffset = 1;
        LiveData<ArrayList<SummaryItem>> liveDataB2 = viewModel.b2();
        final yf0.l<ArrayList<SummaryItem>, pf0.j> lVar = new yf0.l<ArrayList<SummaryItem>, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.adapter.SummaryHomeAdapter.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ArrayList<SummaryItem> arrayList) {
                invoke2(arrayList);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ArrayList<SummaryItem> it) {
                SummaryHomeAdapter summaryHomeAdapter = SummaryHomeAdapter.this;
                kotlin.jvm.internal.j.g(it, "it");
                summaryHomeAdapter.mAdapterList = it;
                SummaryHomeAdapter.this.notifyDataSetChanged();
            }
        };
        liveDataB2.observe(dailySummaryActivity, new Observer() { // from class: com.tplink.iot.dailysummary.view.adapter.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHomeAdapter.t(lVar, obj);
            }
        });
        this.device = viewModel.getCameraDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(SummaryHomeViewHolder viewHolder, SummaryHomeAdapter this$0, View it) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition() + this$0.mPositionOffset;
        DailySummaryActivity dailySummaryActivity = this$0.mContext;
        kotlin.jvm.internal.j.g(it, "it");
        dailySummaryActivity.li(it, bindingAdapterPosition);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(SummaryHomeViewHolder viewHolder, SummaryHomeAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (this$0.mAdapterList.size() <= bindingAdapterPosition || this$0.mAdapterList.get(bindingAdapterPosition).getStatus() != -3) {
            return;
        }
        this$0.mViewModel.p0();
    }

    private final void E(SummaryHomeViewHolder summaryHomeViewHolder) {
        CardView cardView;
        ViewGroup.LayoutParams layoutParams;
        this.mContext.getWindowManager().getDefaultDisplay().getRealMetrics(new DisplayMetrics());
        int iA = z70.t.a(this.mContext, 88.0f);
        int i11 = (iA / 3) * 4;
        ItemSummaryHomeBinding mBinding = summaryHomeViewHolder.getMBinding();
        if (mBinding == null || (cardView = mBinding.f36785e) == null || (layoutParams = cardView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = i11;
        layoutParams.height = iA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void v(ItemSummaryHomeBinding itemSummaryHomeBinding, final SummaryHomeViewHolder summaryHomeViewHolder) {
        itemSummaryHomeBinding.f36782b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHomeAdapter.w(summaryHomeViewHolder, this, view);
            }
        });
        itemSummaryHomeBinding.f36781a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHomeAdapter.x(summaryHomeViewHolder, this, view);
            }
        });
        itemSummaryHomeBinding.f36784d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHomeAdapter.y(summaryHomeViewHolder, this, view);
            }
        });
        itemSummaryHomeBinding.f36783c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHomeAdapter.z(summaryHomeViewHolder, this, view);
            }
        });
        itemSummaryHomeBinding.f36789k.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.p
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return SummaryHomeAdapter.A(summaryHomeViewHolder, this, view);
            }
        });
        itemSummaryHomeBinding.f36789k.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHomeAdapter.B(summaryHomeViewHolder, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(SummaryHomeViewHolder viewHolder, SummaryHomeAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mViewModel.o0(viewHolder.getBindingAdapterPosition() + this$0.mPositionOffset, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(SummaryHomeViewHolder viewHolder, SummaryHomeAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mViewModel.o0(viewHolder.getBindingAdapterPosition() + this$0.mPositionOffset, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(SummaryHomeViewHolder viewHolder, SummaryHomeAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SummaryPlayActivity.INSTANCE.a(this$0.mContext, this$0.mAdapterList.get(viewHolder.getBindingAdapterPosition()).getDate(), this$0.mViewModel.getCameraDevice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(SummaryHomeViewHolder viewHolder, SummaryHomeAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mContext.oi(viewHolder.getBindingAdapterPosition() + this$0.mPositionOffset);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SummaryHomeViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        SummaryItem summaryItem = this.mAdapterList.get(i11);
        kotlin.jvm.internal.j.g(summaryItem, "mAdapterList[position]");
        holder.l(summaryItem, this.mViewModel);
        if (DeviceModel.fromValue(this.device.getModel()) == DeviceModel.CAMERA_DOORBELL_D230) {
            E(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public SummaryHomeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemSummaryHomeBinding binding = (ItemSummaryHomeBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_summary_home, parent, false);
        binding.setLifecycleOwner(this.mContext);
        kotlin.jvm.internal.j.g(binding, "binding");
        SummaryHomeViewHolder summaryHomeViewHolder = new SummaryHomeViewHolder(binding);
        v(binding, summaryHomeViewHolder);
        return summaryHomeViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mAdapterList.size();
    }
}
