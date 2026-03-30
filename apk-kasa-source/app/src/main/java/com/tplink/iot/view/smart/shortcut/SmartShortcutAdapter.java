package com.tplink.iot.view.smart.shortcut;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.databinding.ItemSmartShortcutBinding;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.RunShortCutResultBean;
import com.tplink.libtpnetwork.enumerate.EnumSmartAvailability;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import uo.w;

/* JADX INFO: compiled from: SmartShortcutAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002%<B\u0017\u0012\u0006\u0010'\u001a\u00020$\u0012\u0006\u0010+\u001a\u00020(¢\u0006\u0004\b:\u0010;J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0014\u0010\t\u001a\u00020\u00042\n\u0010\u0003\u001a\u00060\u0002R\u00020\u0000H\u0002J\u001c\u0010\f\u001a\u00020\u00042\n\u0010\u0003\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\u001c\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u001c\u0010\u0015\u001a\u00020\u00042\n\u0010\u0003\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\u0014\u0010\u001a\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\nJ\u000e\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R&\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u00060/j\b\u0012\u0004\u0012\u00020\u0006`08\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006="}, d2 = {"Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter$ViewHolder;", "holder", "Lpf0/j;", "z", "", "position", "y", "H", "", FirebaseAnalytics.Param.SUCCESS, "w", "", "smartInfoId", "L", ExifInterface.LONGITUDE_EAST, "Landroid/view/ViewGroup;", "parent", "viewType", "G", "F", "getItemCount", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "shortcutList", "J", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/RunShortCutResultBean;", "resultBean", "O", "D", "edit", "v", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "K", "Landroidx/fragment/app/FragmentActivity;", "a", "Landroidx/fragment/app/FragmentActivity;", "mContext", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "b", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mActionViewModel", "c", "Ljava/util/List;", "mShorcutList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "mShorcutStatusList", "e", "Z", "mEditShortcutMode", "f", "Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter$a;", "mOnEditShortcutModeChangedListener", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartShortcutAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FragmentActivity mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SmartActionViewModel mActionViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> mShorcutList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Integer> mShorcutStatusList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mEditShortcutMode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a mOnEditShortcutModeChangedListener;

    /* JADX INFO: compiled from: SmartShortcutAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "m", "", "l", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Lpf0/j;", "n", "Lcom/tplink/iot/databinding/ItemSmartShortcutBinding;", "a", "Lcom/tplink/iot/databinding/ItemSmartShortcutBinding;", "k", "()Lcom/tplink/iot/databinding/ItemSmartShortcutBinding;", "binding", "<init>", "(Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter;Lcom/tplink/iot/databinding/ItemSmartShortcutBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemSmartShortcutBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartShortcutAdapter f57678b;

        /* JADX INFO: compiled from: SmartShortcutAdapter.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f57679a;

            static {
                int[] iArr = new int[EnumSmartAvailability.values().length];
                try {
                    iArr[EnumSmartAvailability.UNAVAILABLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumSmartAvailability.PART_AVAILABLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f57679a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SmartShortcutAdapter smartShortcutAdapter, ItemSmartShortcutBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f57678b = smartShortcutAdapter;
            this.binding = binding;
            if (com.tplink.libbaseui.base.core.m.i()) {
                binding.f36722b.setRadius(wb0.a.a(smartShortcutAdapter.mContext, 8.0f));
                binding.f36724d.setImageResource(R.drawable.ic_shortcut_done_kasaui);
            } else {
                binding.f36722b.setRadius(wb0.a.a(smartShortcutAdapter.mContext, 13.0f));
            }
            binding.f36722b.setCardElevation(l());
            CardView cardView = binding.f36722b;
            kotlin.jvm.internal.j.g(cardView, "binding.cardViewShortcutItem");
            ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(m(), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            cardView.setLayoutParams(marginLayoutParams);
        }

        private final float l() {
            if (com.tplink.libbaseui.base.core.m.i()) {
                return 0.0f;
            }
            return wb0.a.a(this.f57678b.mContext, 2.0f);
        }

        private final int m() {
            return com.tplink.libbaseui.base.core.m.i() ? wb0.a.a(this.f57678b.mContext, 8.0f) : wb0.a.a(this.f57678b.mContext, 5.0f);
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemSmartShortcutBinding getBinding() {
            return this.binding;
        }

        public final void n(SmartInfo smartInfo) {
            kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
            ItemSmartShortcutBinding itemSmartShortcutBinding = this.binding;
            itemSmartShortcutBinding.e(smartInfo);
            itemSmartShortcutBinding.executePendingBindings();
            int i11 = a.f57679a[this.f57678b.mActionViewModel.j0(smartInfo.getId()).getActionAvailability().ordinal()];
            if (i11 == 1) {
                ItemSmartShortcutBinding itemSmartShortcutBinding2 = this.binding;
                SmartShortcutAdapter smartShortcutAdapter = this.f57678b;
                TextView textView = itemSmartShortcutBinding2.f36730o;
                textView.setText(R.string.smart_action_invalid_actions);
                textView.setVisibility(0);
                itemSmartShortcutBinding2.f36728i.setBackground(ContextCompat.getDrawable(smartShortcutAdapter.mContext, com.tplink.libbaseui.base.core.m.i() ? R.drawable.shortcut_card_unable_bg_kasa : R.drawable.shortcut_card_unable_bg));
                itemSmartShortcutBinding2.f36722b.setCardElevation(0.0f);
                TextView textView2 = itemSmartShortcutBinding2.f36731p;
                textView2.setAlpha(0.3f);
                textView2.setMaxLines(1);
                itemSmartShortcutBinding2.f36725e.setAlpha(0.3f);
            } else if (i11 != 2) {
                ItemSmartShortcutBinding itemSmartShortcutBinding3 = this.binding;
                SmartShortcutAdapter smartShortcutAdapter2 = this.f57678b;
                TextView textView3 = itemSmartShortcutBinding3.f36730o;
                textView3.setText("");
                textView3.setVisibility(8);
                itemSmartShortcutBinding3.f36728i.setBackground(ContextCompat.getDrawable(smartShortcutAdapter2.mContext, R.drawable.shortcut_card_enable_bg));
                itemSmartShortcutBinding3.f36722b.setCardElevation(l());
                TextView textView4 = itemSmartShortcutBinding3.f36731p;
                textView4.setMaxLines(2);
                textView4.setAlpha(1.0f);
                itemSmartShortcutBinding3.f36725e.setAlpha(1.0f);
            } else {
                ItemSmartShortcutBinding itemSmartShortcutBinding4 = this.binding;
                SmartShortcutAdapter smartShortcutAdapter3 = this.f57678b;
                TextView textView5 = itemSmartShortcutBinding4.f36730o;
                textView5.setText(R.string.smart_action_some_actions_invalid);
                textView5.setVisibility(0);
                itemSmartShortcutBinding4.f36722b.setCardElevation(l());
                itemSmartShortcutBinding4.f36728i.setBackground(ContextCompat.getDrawable(smartShortcutAdapter3.mContext, R.drawable.shortcut_card_enable_bg));
                TextView textView6 = itemSmartShortcutBinding4.f36731p;
                textView6.setAlpha(1.0f);
                textView6.setMaxLines(1);
                itemSmartShortcutBinding4.f36725e.setAlpha(1.0f);
            }
            ItemSmartShortcutBinding itemSmartShortcutBinding5 = this.binding;
            SmartShortcutAdapter smartShortcutAdapter4 = this.f57678b;
            ImageView imageView = itemSmartShortcutBinding5.f36726f;
            imageView.setImageResource(smartShortcutAdapter4.mEditShortcutMode ? R.mipmap.icon_shortcut_delete : R.mipmap.shortcut_more_info);
            ImageView ivShortcutRunning = itemSmartShortcutBinding5.f36727g;
            kotlin.jvm.internal.j.g(ivShortcutRunning, "ivShortcutRunning");
            if (!(ivShortcutRunning.getVisibility() == 0)) {
                ImageView ivShortcutDone = itemSmartShortcutBinding5.f36724d;
                kotlin.jvm.internal.j.g(ivShortcutDone, "ivShortcutDone");
                if (!(ivShortcutDone.getVisibility() == 0)) {
                    return;
                }
            }
            imageView.setVisibility(4);
        }
    }

    /* JADX INFO: compiled from: SmartShortcutAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/view/smart/shortcut/SmartShortcutAdapter$a;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();
    }

    public SmartShortcutAdapter(FragmentActivity mContext, SmartActionViewModel mActionViewModel) {
        kotlin.jvm.internal.j.h(mContext, "mContext");
        kotlin.jvm.internal.j.h(mActionViewModel, "mActionViewModel");
        this.mContext = mContext;
        this.mActionViewModel = mActionViewModel;
        List<SmartInfo> value = mActionViewModel.h0().getValue();
        this.mShorcutList = value == null ? new ArrayList<>() : value;
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (SmartInfo smartInfo : this.mShorcutList) {
            arrayList.add(0);
        }
        this.mShorcutStatusList = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(SmartShortcutAdapter this$0, ViewHolder it, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        if (!this$0.mEditShortcutMode) {
            this$0.y(it.getLayoutPosition());
            return;
        }
        String id2 = this$0.mActionViewModel.f0().get(it.getLayoutPosition()).getId();
        kotlin.jvm.internal.j.g(id2, "shortcut.id");
        this$0.L(id2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(SmartShortcutAdapter this$0, ViewHolder it, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "$it");
        if (this$0.mEditShortcutMode) {
            return;
        }
        if (this$0.mActionViewModel.j0(this$0.mShorcutList.get(it.getLayoutPosition()).getId()).isAvailable()) {
            this$0.H(it);
        } else {
            this$0.y(it.getLayoutPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(SmartShortcutAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (!this$0.mEditShortcutMode) {
            this$0.v(true);
            a aVar = this$0.mOnEditShortcutModeChangedListener;
            if (aVar != null) {
                aVar.a();
            }
        }
        return true;
    }

    private final void E() {
        w.e();
        zo.a.p();
    }

    private final void H(ViewHolder viewHolder) {
        this.mShorcutStatusList.set(viewHolder.getLayoutPosition(), 1);
        ItemSmartShortcutBinding binding = viewHolder.getBinding();
        View view = binding.f36732q;
        view.setVisibility(0);
        if (!view.hasOnClickListeners()) {
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.view.smart.shortcut.f
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return SmartShortcutAdapter.I(this.f57708a, view2);
                }
            });
        }
        binding.f36726f.setVisibility(4);
        binding.f36721a.setVisibility(4);
        ImageView imageView = binding.f36727g;
        imageView.setVisibility(0);
        imageView.startAnimation(AnimationUtils.loadAnimation(this.mContext, R.anim.anim_common_roate));
        binding.f36724d.setVisibility(8);
        this.mActionViewModel.A(this.mShorcutList.get(viewHolder.getLayoutPosition()).getId());
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I(SmartShortcutAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.v(true);
        a aVar = this$0.mOnEditShortcutModeChangedListener;
        if (aVar != null) {
            aVar.a();
        }
        return true;
    }

    private final void L(final String str) {
        new TPMaterialDialogV2.Builder(this.mContext).j(this.mContext.getString(R.string.smart_action_delete_shortcut)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_delete, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.smart.shortcut.e
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                SmartShortcutAdapter.M(this.f57706a, str, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(SmartShortcutAdapter this$0, String smartInfoId, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(smartInfoId, "$smartInfoId");
        f0.w(this$0.mContext);
        this$0.mActionViewModel.w(smartInfoId);
    }

    private final void w(ViewHolder viewHolder, boolean z11) {
        final ItemSmartShortcutBinding binding = viewHolder.getBinding();
        ImageView imageView = binding.f36727g;
        imageView.clearAnimation();
        imageView.setVisibility(8);
        if (z11) {
            final ImageView imageView2 = binding.f36724d;
            imageView2.setVisibility(0);
            imageView2.postDelayed(new Runnable() { // from class: com.tplink.iot.view.smart.shortcut.a
                @Override // java.lang.Runnable
                public final void run() {
                    SmartShortcutAdapter.x(binding, imageView2);
                }
            }, 2000L);
            binding.f36726f.setVisibility(4);
            binding.f36721a.setVisibility(4);
        } else {
            binding.f36724d.setVisibility(8);
            binding.f36726f.setVisibility(0);
            binding.f36721a.setVisibility(0);
        }
        binding.f36732q.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(ItemSmartShortcutBinding this_run, ImageView this_run$1) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this_run$1, "$this_run$1");
        ImageView ivShortcutRunning = this_run.f36727g;
        kotlin.jvm.internal.j.g(ivShortcutRunning, "ivShortcutRunning");
        if (ivShortcutRunning.getVisibility() == 8) {
            this_run$1.setVisibility(8);
            this_run.f36726f.setVisibility(0);
            this_run.f36721a.setVisibility(0);
        }
    }

    private final void y(int i11) {
        r10.d.H0().k("new_smart_info", null);
        SmartActionDetailActivity.Companion.c(SmartActionDetailActivity.INSTANCE, this.mContext, i11, 3, false, 8, null);
    }

    private final void z(final ViewHolder viewHolder) {
        ItemSmartShortcutBinding binding = viewHolder.getBinding();
        binding.f36721a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.shortcut.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartShortcutAdapter.A(this.f57701a, viewHolder, view);
            }
        });
        binding.f36728i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.shortcut.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartShortcutAdapter.B(this.f57703a, viewHolder, view);
            }
        });
        binding.f36728i.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.view.smart.shortcut.d
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return SmartShortcutAdapter.C(this.f57705a, view);
            }
        });
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final boolean getMEditShortcutMode() {
        return this.mEditShortcutMode;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.n(this.mShorcutList.get(i11));
        if (i11 < this.mShorcutStatusList.size()) {
            Integer num = this.mShorcutStatusList.get(i11);
            kotlin.jvm.internal.j.g(num, "mShorcutStatusList[position]");
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                w(holder, false);
            } else {
                if (iIntValue != 2) {
                    return;
                }
                this.mShorcutStatusList.set(i11, 0);
                w(holder, true);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemSmartShortcutBinding binding = (ItemSmartShortcutBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_smart_shortcut, parent, false);
        binding.setLifecycleOwner(this.mContext);
        binding.d(this.mActionViewModel);
        kotlin.jvm.internal.j.g(binding, "binding");
        ViewHolder viewHolder = new ViewHolder(this, binding);
        z(viewHolder);
        return viewHolder;
    }

    public final void J(List<? extends SmartInfo> shortcutList) {
        kotlin.jvm.internal.j.h(shortcutList, "shortcutList");
        this.mShorcutList = shortcutList;
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (SmartInfo smartInfo : this.mShorcutList) {
            arrayList.add(0);
        }
        this.mShorcutStatusList = arrayList;
        notifyDataSetChanged();
    }

    public final void K(a listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mOnEditShortcutModeChangedListener = listener;
    }

    public final void O(RunShortCutResultBean resultBean) {
        Integer num;
        kotlin.jvm.internal.j.h(resultBean, "resultBean");
        int size = this.mShorcutList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.mShorcutList.get(i11).getId().equals(resultBean.getSmartId()) && i11 < this.mShorcutStatusList.size() && (num = this.mShorcutStatusList.get(i11)) != null && num.intValue() == 1) {
                if (resultBean.isSuccess()) {
                    this.mShorcutStatusList.set(i11, 2);
                } else {
                    this.mShorcutStatusList.set(i11, 0);
                }
                notifyItemChanged(i11);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mShorcutList.size();
    }

    public final void v(boolean z11) {
        this.mEditShortcutMode = z11;
        notifyDataSetChanged();
    }
}
