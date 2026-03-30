package com.tplink.iot.kasadevices.kasasensor.view;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.LayoutUncomfortableTipsKasaBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: THSComfortableTipsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/THSComfortableTipsFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/LayoutUncomfortableTipsKasaBinding;", "Lcom/tplink/iot/kasadevices/kasasensor/view/THSComfortableTipsFragment$b;", "l", "kd", "", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lpf0/j;", "initView", "g", "Lcom/tplink/iot/kasadevices/kasasensor/view/THSComfortableTipsFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "()V", "k", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSComfortableTipsFragment extends BaseBottomSheetFragment<LayoutUncomfortableTipsKasaBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f42736i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasasensor.view.THSComfortableTipsFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: THSComfortableTipsFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/THSComfortableTipsFragment$a;", "", "Lcom/tplink/iot/kasadevices/kasasensor/view/THSComfortableTipsFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final THSComfortableTipsFragment a() {
            return new THSComfortableTipsFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: THSComfortableTipsFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/THSComfortableTipsFragment$b;", "", "Lpf0/j;", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(THSComfortableTipsFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(THSComfortableTipsFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.d();
        }
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f42736i.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.layout_uncomfortable_tips_kasa;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        LayoutUncomfortableTipsKasaBinding mBinding = getMBinding();
        mBinding.f38457b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasasensor.view.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSComfortableTipsFragment.gd(this.f42784a, view);
            }
        });
        mBinding.f38456a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasasensor.view.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSComfortableTipsFragment.jd(this.f42786a, view);
            }
        });
    }

    public final THSComfortableTipsFragment kd(b l11) {
        kotlin.jvm.internal.j.h(l11, "l");
        this.listener = l11;
        return this;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
