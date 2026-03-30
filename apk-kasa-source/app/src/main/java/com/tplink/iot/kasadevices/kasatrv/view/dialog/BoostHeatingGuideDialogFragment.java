package com.tplink.iot.kasadevices.kasatrv.view.dialog;

import android.view.View;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.FragmentBoostHeatingGuideDialogBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BoostHeatingGuideDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BoostHeatingGuideDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentBoostHeatingGuideDialogBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BoostHeatingGuideDialogFragment extends BaseBottomSheetFragment<FragmentBoostHeatingGuideDialogBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f43801g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.dialog.BoostHeatingGuideDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BoostHeatingGuideDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BoostHeatingGuideDialogFragment$a;", "", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/BoostHeatingGuideDialogFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final BoostHeatingGuideDialogFragment a() {
            return new BoostHeatingGuideDialogFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(BoostHeatingGuideDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(BoostHeatingGuideDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f43801g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_boost_heating_guide_dialog;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        BottomSheetOptions bottomSheetOptions = new BottomSheetOptions();
        bottomSheetOptions.fullscreen(false);
        bottomSheetOptions.cancelable(true);
        bottomSheetOptions.skipCollapsed(true);
        bottomSheetOptions.draggable(false);
        return bottomSheetOptions;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        TextViewPlus textViewPlus = getMBinding().f31477c;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.boost_guide_content);
        kotlin.jvm.internal.j.g(string, "getString(R.string.boost_guide_content)");
        String str = String.format(string, Arrays.copyOf(new Object[]{30}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        textViewPlus.setText(str);
        getMBinding().f31476b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BoostHeatingGuideDialogFragment.gd(this.f43839a, view);
            }
        });
        getMBinding().f31475a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BoostHeatingGuideDialogFragment.jd(this.f43840a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
