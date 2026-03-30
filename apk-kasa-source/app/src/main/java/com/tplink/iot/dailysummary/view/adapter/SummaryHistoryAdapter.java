package com.tplink.iot.dailysummary.view.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.dailysummary.view.SummaryHistoryActivity;
import com.tplink.iot.dailysummary.view.SummaryPlayActivity;
import com.tplink.iot.dailysummary.view.viewhodlder.SummaryHistoryViewHolder;
import com.tplink.iot.dailysummary.viewmodel.SummaryHistoryViewModel;
import com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment;
import com.tplink.iot.databinding.ItemSummaryHistoryBinding;
import com.tplink.iot.view.feedback.FeedBackWebActivity;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import eq.SummaryItem;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: SummaryHistoryAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0002J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR&\u0010%\u001a\u0012\u0012\u0004\u0012\u00020!0 j\b\u0012\u0004\u0012\u00020!`\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/tplink/iot/dailysummary/view/adapter/SummaryHistoryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/dailysummary/view/viewhodlder/SummaryHistoryViewHolder;", "", "position", "Lpf0/j;", "M", "Landroid/view/View;", "view", "y", "Lcom/tplink/iot/databinding/ItemSummaryHistoryBinding;", "binding", "viewHolder", "z", "Landroid/view/ViewGroup;", "parent", "viewType", "K", "holder", "J", "getItemCount", "", "edit", "L", "Lcom/tplink/iot/dailysummary/view/SummaryHistoryActivity;", "a", "Lcom/tplink/iot/dailysummary/view/SummaryHistoryActivity;", "mActivity", "Lcom/tplink/iot/dailysummary/viewmodel/SummaryHistoryViewModel;", "b", "Lcom/tplink/iot/dailysummary/viewmodel/SummaryHistoryViewModel;", "mViewModel", "Ljava/util/ArrayList;", "Leq/a;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "mSummaryList", "d", "Z", "mEditMode", "<init>", "(Lcom/tplink/iot/dailysummary/view/SummaryHistoryActivity;Lcom/tplink/iot/dailysummary/viewmodel/SummaryHistoryViewModel;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryHistoryAdapter extends RecyclerView.Adapter<SummaryHistoryViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SummaryHistoryActivity mActivity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SummaryHistoryViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ArrayList<SummaryItem> mSummaryList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mEditMode;

    /* JADX INFO: compiled from: SummaryHistoryAdapter.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/dailysummary/view/adapter/SummaryHistoryAdapter$a", "Lcom/tplink/iot/dailysummary/widget/SummaryRetryCreateDialogFragment$b;", "Lpf0/j;", "a", "b", AbstractAuthentication.cancel, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SummaryRetryCreateDialogFragment.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f25055b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SummaryRetryCreateDialogFragment f25056c;

        a(int i11, SummaryRetryCreateDialogFragment summaryRetryCreateDialogFragment) {
            this.f25055b = i11;
            this.f25056c = summaryRetryCreateDialogFragment;
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment.b
        public void a() {
            SummaryHistoryAdapter.this.mViewModel.o0(this.f25055b, 1);
            this.f25056c.dismiss();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment.b
        public void b() {
            Intent intent = new Intent();
            SummaryHistoryAdapter summaryHistoryAdapter = SummaryHistoryAdapter.this;
            intent.setClass(summaryHistoryAdapter.mActivity, FeedBackWebActivity.class);
            intent.putExtra("feed_back_faq_params", kt.d.d(summaryHistoryAdapter.mActivity));
            this.f25056c.startActivity(intent);
            this.f25056c.dismiss();
        }

        @Override // com.tplink.iot.dailysummary.widget.SummaryRetryCreateDialogFragment.b
        public void cancel() {
            this.f25056c.dismiss();
        }
    }

    public SummaryHistoryAdapter(SummaryHistoryActivity mActivity, final SummaryHistoryViewModel mViewModel) {
        kotlin.jvm.internal.j.h(mActivity, "mActivity");
        kotlin.jvm.internal.j.h(mViewModel, "mViewModel");
        this.mActivity = mActivity;
        this.mViewModel = mViewModel;
        this.mSummaryList = new ArrayList<>();
        MutableLiveData<ArrayList<SummaryItem>> mutableLiveDataW0 = mViewModel.W0();
        final yf0.l<ArrayList<SummaryItem>, pf0.j> lVar = new yf0.l<ArrayList<SummaryItem>, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.adapter.SummaryHistoryAdapter$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                if (kotlin.jvm.internal.j.c(mViewModel.M1().getValue(), Boolean.FALSE)) {
                    SummaryHistoryAdapter summaryHistoryAdapter = this;
                    kotlin.jvm.internal.j.g(it, "it");
                    summaryHistoryAdapter.mSummaryList = it;
                    this.notifyDataSetChanged();
                }
            }
        };
        mutableLiveDataW0.observe(mActivity, new Observer() { // from class: com.tplink.iot.dailysummary.view.adapter.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryAdapter.G(lVar, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataM1 = mViewModel.M1();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.adapter.SummaryHistoryAdapter$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                SummaryHistoryAdapter summaryHistoryAdapter = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                summaryHistoryAdapter.L(it.booleanValue());
            }
        };
        mutableLiveDataM1.observe(mActivity, new Observer() { // from class: com.tplink.iot.dailysummary.view.adapter.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryAdapter.H(lVar2, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataP1 = mViewModel.P1();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.dailysummary.view.adapter.SummaryHistoryAdapter$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.notifyDataSetChanged();
            }
        };
        mutableLiveDataP1.observe(mActivity, new Observer() { // from class: com.tplink.iot.dailysummary.view.adapter.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SummaryHistoryAdapter.I(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(SummaryHistoryViewHolder viewHolder, SummaryHistoryAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        this$0.mViewModel.o0(bindingAdapterPosition, 0);
        this$0.notifyItemChanged(bindingAdapterPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(SummaryHistoryViewHolder viewHolder, SummaryHistoryAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SummaryPlayActivity.INSTANCE.a(this$0.mActivity, this$0.mSummaryList.get(viewHolder.getBindingAdapterPosition()).getDate(), this$0.mViewModel.getCameraDevice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(SummaryHistoryViewHolder viewHolder, SummaryHistoryAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.M(viewHolder.getBindingAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(SummaryHistoryAdapter this$0, SummaryHistoryViewHolder viewHolder, View it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.g(it, "it");
        this$0.y(it, viewHolder.getBindingAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E(SummaryHistoryViewHolder viewHolder, SummaryHistoryAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        if (!this$0.mEditMode) {
            this$0.mActivity.Ah(true);
        }
        this$0.mViewModel.I1(bindingAdapterPosition);
        this$0.notifyItemChanged(bindingAdapterPosition);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(SummaryHistoryViewHolder viewHolder, SummaryHistoryAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(viewHolder, "$viewHolder");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        this$0.mViewModel.o0(bindingAdapterPosition, 1);
        this$0.notifyItemChanged(bindingAdapterPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void M(int i11) {
        SummaryRetryCreateDialogFragment summaryRetryCreateDialogFragment = new SummaryRetryCreateDialogFragment();
        summaryRetryCreateDialogFragment.Jc(new a(i11, summaryRetryCreateDialogFragment));
        summaryRetryCreateDialogFragment.setCancelable(false);
        summaryRetryCreateDialogFragment.show(this.mActivity.getSupportFragmentManager(), "SummaryRetryCreateDialogFragment");
    }

    private final void y(View view, int i11) {
        if (this.mEditMode) {
            view.setClickable(false);
            this.mViewModel.I1(i11);
            notifyItemChanged(i11);
            view.setClickable(true);
            return;
        }
        if (this.mSummaryList.size() <= i11 || this.mSummaryList.get(i11).getStatus() != -3) {
            return;
        }
        this.mViewModel.p0();
    }

    private final void z(ItemSummaryHistoryBinding itemSummaryHistoryBinding, final SummaryHistoryViewHolder summaryHistoryViewHolder) {
        itemSummaryHistoryBinding.f36771o.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryAdapter.D(this.f25068a, summaryHistoryViewHolder, view);
            }
        });
        itemSummaryHistoryBinding.f36771o.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.g
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return SummaryHistoryAdapter.E(summaryHistoryViewHolder, this, view);
            }
        });
        itemSummaryHistoryBinding.f36763b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryAdapter.F(summaryHistoryViewHolder, this, view);
            }
        });
        itemSummaryHistoryBinding.f36762a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryAdapter.A(summaryHistoryViewHolder, this, view);
            }
        });
        itemSummaryHistoryBinding.f36765d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryAdapter.B(summaryHistoryViewHolder, this, view);
            }
        });
        itemSummaryHistoryBinding.f36764c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.dailysummary.view.adapter.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SummaryHistoryAdapter.C(summaryHistoryViewHolder, this, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SummaryHistoryViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        SummaryItem summaryItem = this.mSummaryList.get(i11);
        kotlin.jvm.internal.j.g(summaryItem, "mSummaryList[position]");
        holder.k(summaryItem, this.mViewModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public SummaryHistoryViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemSummaryHistoryBinding binding = (ItemSummaryHistoryBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mActivity), R.layout.item_summary_history, parent, false);
        binding.setLifecycleOwner(this.mActivity);
        kotlin.jvm.internal.j.g(binding, "binding");
        SummaryHistoryViewHolder summaryHistoryViewHolder = new SummaryHistoryViewHolder(binding);
        z(binding, summaryHistoryViewHolder);
        return summaryHistoryViewHolder;
    }

    public final void L(boolean z11) {
        this.mEditMode = z11;
        if (z11) {
            for (SummaryItem summaryItem : this.mSummaryList) {
                summaryItem.t(true);
                summaryItem.r(false);
                if (summaryItem.getStatus() == 0 || summaryItem.getStatus() == 1) {
                    summaryItem.s(false);
                } else {
                    summaryItem.s(true);
                }
            }
        } else {
            for (SummaryItem summaryItem2 : this.mSummaryList) {
                summaryItem2.t(false);
                summaryItem2.r(false);
                summaryItem2.s(false);
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mSummaryList.size();
    }
}
