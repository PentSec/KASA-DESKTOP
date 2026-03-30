package com.tplink.iot.widget.viewgroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.databinding.ItemFeatureGridBinding;
import com.tplink.iot.databinding.ViewMultiFeaturesGridBinding;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MultiFeaturesGridView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0005\u001f#\u001c\u0005\u0017B'\b\u0007\u0012\u0006\u0010,\u001a\u00020+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\b\b\u0002\u0010/\u001a\u00020\u0002¢\u0006\u0004\b0\u00101J\u0016\u0010\u0005\u001a\b\u0018\u00010\u0004R\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012J\"\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0015J\u000e\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0002J\u0006\u0010\u001a\u001a\u00020\u0002J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0003\u001a\u00020\u0002R\u001c\u0010!\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0018\u0010*\u001a\u00060(R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)¨\u00062"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView;", "Landroid/widget/FrameLayout;", "", "identifier", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$d;", "d", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "setOnFeatureItemClickListener", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "getFeatureData", "data", "setFeatureData", "", AppEnvironment.ALPHA, "setFeatureIconAlpha", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setFeatureGridEnabled", "Lkotlin/Function1;", "updatedAction", "e", "spanCount", "f", "getFirstRowHeight", "Landroid/view/View;", "c", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "a", "Landroid/view/LayoutInflater;", "mLayoutInflater", "Lcom/tplink/iot/databinding/ViewMultiFeaturesGridBinding;", "b", "Lcom/tplink/iot/databinding/ViewMultiFeaturesGridBinding;", "mBinding", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", "mClickListener", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$b;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$b;", "mAdapter", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MultiFeaturesGridView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ViewMultiFeaturesGridBinding mBinding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private e mClickListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b mAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f63975e;

    /* JADX INFO: compiled from: MultiFeaturesGridView.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\b\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0014\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012J\u0016\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000fR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$b;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$d;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "holder", "position", "Lpf0/j;", "n", "getItemCount", "", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "data", "p", "", "m", "pos", "newData", "q", "a", "Ljava/util/List;", "mData", "<init>", "(Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class b extends RecyclerView.Adapter<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<FeatureData> mData = new ArrayList();

        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mData.size();
        }

        public final List<FeatureData> m() {
            return this.mData;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(d holder, int i11) {
            kotlin.jvm.internal.j.h(holder, "holder");
            holder.l(this.mData.get(i11));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public d onCreateViewHolder(ViewGroup parent, int viewType) {
            kotlin.jvm.internal.j.h(parent, "parent");
            MultiFeaturesGridView multiFeaturesGridView = MultiFeaturesGridView.this;
            ItemFeatureGridBinding itemFeatureGridBindingD = ItemFeatureGridBinding.d(multiFeaturesGridView.mLayoutInflater, parent, false);
            kotlin.jvm.internal.j.g(itemFeatureGridBindingD, "inflate(mLayoutInflater, parent, false)");
            return new d(multiFeaturesGridView, itemFeatureGridBindingD);
        }

        public final void p(List<FeatureData> data) {
            kotlin.jvm.internal.j.h(data, "data");
            this.mData.clear();
            this.mData.addAll(data);
            notifyDataSetChanged();
        }

        public final void q(int i11, FeatureData newData) {
            kotlin.jvm.internal.j.h(newData, "newData");
            boolean z11 = false;
            if (i11 >= 0 && i11 < this.mData.size()) {
                z11 = true;
            }
            if (z11) {
                this.mData.set(i11, newData);
                notifyItemChanged(i11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MultiFeaturesGridView.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$d;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "data", "Lpf0/j;", "l", "", "n", "", AppEnvironment.ALPHA, "p", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "o", "Lcom/tplink/iot/databinding/ItemFeatureGridBinding;", "a", "Lcom/tplink/iot/databinding/ItemFeatureGridBinding;", "binding", "<init>", "(Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView;Lcom/tplink/iot/databinding/ItemFeatureGridBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    final class d extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemFeatureGridBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MultiFeaturesGridView f63983b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MultiFeaturesGridView multiFeaturesGridView, ItemFeatureGridBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f63983b = multiFeaturesGridView;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(MultiFeaturesGridView this$0, FeatureData data, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            kotlin.jvm.internal.j.h(data, "$data");
            e eVar = this$0.mClickListener;
            if (eVar != null) {
                eVar.r7(data.getIdentifier());
            }
        }

        public final void l(final FeatureData data) {
            kotlin.jvm.internal.j.h(data, "data");
            this.binding.f36307b.setImageResource(data.getIconRes());
            this.binding.f36310e.setText(data.getNameRes());
            ConstraintLayout constraintLayout = this.binding.f36308c;
            final MultiFeaturesGridView multiFeaturesGridView = this.f63983b;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.widget.viewgroup.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MultiFeaturesGridView.d.m(multiFeaturesGridView, data, view);
                }
            });
            TextView bind$lambda$1 = this.binding.f36309d;
            kotlin.jvm.internal.j.g(bind$lambda$1, "bind$lambda$1");
            String badgeText = data.getBadgeText();
            bind$lambda$1.setVisibility((badgeText == null || badgeText.length() == 0) ^ true ? 0 : 8);
            bind$lambda$1.setText(data.getBadgeText());
            if (eh0.a.c(data.getBadgeText())) {
                kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                String badgeText2 = data.getBadgeText();
                kotlin.jvm.internal.j.e(badgeText2);
                String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(Integer.parseInt(badgeText2))}, 1));
                kotlin.jvm.internal.j.g(str, "format(format, *args)");
                bind$lambda$1.setText(str);
            }
            if (com.tplink.libbaseui.base.core.m.i()) {
                this.binding.f36308c.setBackground(null);
                this.binding.f36310e.setTextSize(2, 11.5f);
            }
        }

        public final int n() {
            return this.binding.f36308c.getMeasuredHeight();
        }

        public final void o(boolean z11) {
            ItemFeatureGridBinding itemFeatureGridBinding = this.binding;
            itemFeatureGridBinding.f36307b.setAlpha(z11 ? 1.0f : 0.5f);
            itemFeatureGridBinding.f36310e.setAlpha(z11 ? 1.0f : 0.5f);
            itemFeatureGridBinding.f36308c.setEnabled(z11);
        }

        public final void p(float f11) {
            this.binding.f36307b.setAlpha(f11);
        }
    }

    /* JADX INFO: compiled from: MultiFeaturesGridView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$e;", "", "", "identifier", "Lpf0/j;", "r7", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface e {
        void r7(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiFeaturesGridView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final d d(int identifier) {
        Iterator<FeatureData> it = this.mAdapter.m().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (it.next().getIdentifier() == identifier) {
                break;
            }
            i11++;
        }
        if (i11 == -1) {
            return null;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.mBinding.f38736a.findViewHolderForAdapterPosition(i11);
        if (viewHolderFindViewHolderForAdapterPosition instanceof d) {
            return (d) viewHolderFindViewHolderForAdapterPosition;
        }
        return null;
    }

    public final View c(int identifier) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        Iterator<FeatureData> it = this.mAdapter.m().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (it.next().getIdentifier() == identifier) {
                break;
            }
            i11++;
        }
        if (i11 == -1 || (viewHolderFindViewHolderForAdapterPosition = this.mBinding.f38736a.findViewHolderForAdapterPosition(i11)) == null) {
            return null;
        }
        return viewHolderFindViewHolderForAdapterPosition.itemView;
    }

    public final void e(int i11, yf0.l<? super FeatureData, FeatureData> updatedAction) {
        kotlin.jvm.internal.j.h(updatedAction, "updatedAction");
        List<FeatureData> listM = this.mAdapter.m();
        Iterator<FeatureData> it = listM.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            } else {
                if (it.next().getIdentifier() == i11) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        if (i12 == -1) {
            return;
        }
        this.mAdapter.q(i12, updatedAction.invoke(listM.get(i12)));
    }

    public final void f(int i11) {
        if (i11 <= 0) {
            return;
        }
        this.mBinding.f38736a.setLayoutManager(new GridLayoutManager(getContext(), i11));
    }

    public final List<FeatureData> getFeatureData() {
        return this.mAdapter.m();
    }

    public final int getFirstRowHeight() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.mBinding.f38736a.findViewHolderForAdapterPosition(0);
        d dVar = viewHolderFindViewHolderForAdapterPosition instanceof d ? (d) viewHolderFindViewHolderForAdapterPosition : null;
        Integer numValueOf = dVar != null ? Integer.valueOf(dVar.n()) : null;
        return (numValueOf == null || numValueOf.intValue() == 0) ? getMeasuredHeight() : numValueOf.intValue();
    }

    public final void setFeatureData(List<FeatureData> data) {
        kotlin.jvm.internal.j.h(data, "data");
        this.mAdapter.p(data);
    }

    public final void setFeatureGridEnabled(int i11, boolean z11) {
        d dVarD = d(i11);
        if (dVarD != null) {
            dVarD.o(z11);
        }
    }

    public final void setFeatureIconAlpha(int i11, float f11) {
        d dVarD = d(i11);
        if (dVarD != null) {
            dVarD.p(f11);
        }
    }

    public final void setOnFeatureItemClickListener(e listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mClickListener = listener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiFeaturesGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiFeaturesGridView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63975e = new LinkedHashMap();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.mLayoutInflater = layoutInflaterFrom;
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(layoutInflaterFrom, R.layout.view_multi_features_grid, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(mLayoutInflater,…eatures_grid, this, true)");
        ViewMultiFeaturesGridBinding viewMultiFeaturesGridBinding = (ViewMultiFeaturesGridBinding) viewDataBindingInflate;
        this.mBinding = viewMultiFeaturesGridBinding;
        b bVar = new b();
        this.mAdapter = bVar;
        RecyclerView _init_$lambda$0 = viewMultiFeaturesGridBinding.f38736a;
        _init_$lambda$0.setLayoutManager(new GridLayoutManager(context, 3));
        _init_$lambda$0.setAdapter(bVar);
        kotlin.jvm.internal.j.g(_init_$lambda$0, "_init_$lambda$0");
        z.m(_init_$lambda$0);
        if (com.tplink.libbaseui.base.core.m.i()) {
            viewMultiFeaturesGridBinding.getRoot().setBackground(null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.widget.viewgroup.MultiFeaturesGridView$c, reason: from toString */
    /* JADX INFO: compiled from: MultiFeaturesGridView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\t\u001a\u00020\u0006HÖ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/widget/viewgroup/MultiFeaturesGridView$c;", "", "", "iconRes", "nameRes", "identifier", "", "badgeText", "a", "toString", "hashCode", "other", "", "equals", "I", "d", "()I", "b", "f", "c", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "<init>", "(IIILjava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class FeatureData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int iconRes;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final int nameRes;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final int identifier;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final String badgeText;

        public FeatureData(@DrawableRes int i11, @StringRes int i12, int i13, String str) {
            this.iconRes = i11;
            this.nameRes = i12;
            this.identifier = i13;
            this.badgeText = str;
        }

        public static /* synthetic */ FeatureData b(FeatureData featureData, int i11, int i12, int i13, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i11 = featureData.iconRes;
            }
            if ((i14 & 2) != 0) {
                i12 = featureData.nameRes;
            }
            if ((i14 & 4) != 0) {
                i13 = featureData.identifier;
            }
            if ((i14 & 8) != 0) {
                str = featureData.badgeText;
            }
            return featureData.a(i11, i12, i13, str);
        }

        public final FeatureData a(@DrawableRes int iconRes, @StringRes int nameRes, int identifier, String badgeText) {
            return new FeatureData(iconRes, nameRes, identifier, badgeText);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getBadgeText() {
            return this.badgeText;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getIconRes() {
            return this.iconRes;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getIdentifier() {
            return this.identifier;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeatureData)) {
                return false;
            }
            FeatureData featureData = (FeatureData) other;
            return this.iconRes == featureData.iconRes && this.nameRes == featureData.nameRes && this.identifier == featureData.identifier && kotlin.jvm.internal.j.c(this.badgeText, featureData.badgeText);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getNameRes() {
            return this.nameRes;
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.iconRes) * 31) + Integer.hashCode(this.nameRes)) * 31) + Integer.hashCode(this.identifier)) * 31;
            String str = this.badgeText;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "FeatureData(iconRes=" + this.iconRes + ", nameRes=" + this.nameRes + ", identifier=" + this.identifier + ", badgeText=" + this.badgeText + ')';
        }

        public /* synthetic */ FeatureData(int i11, int i12, int i13, String str, int i14, kotlin.jvm.internal.f fVar) {
            this(i11, i12, i13, (i14 & 8) != 0 ? null : str);
        }
    }

    public /* synthetic */ MultiFeaturesGridView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
