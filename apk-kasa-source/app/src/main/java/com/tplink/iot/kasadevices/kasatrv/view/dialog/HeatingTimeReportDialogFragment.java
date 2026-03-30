package com.tplink.iot.kasadevices.kasatrv.view.dialog;

import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import android.os.Bundle;
import android.view.View;
import com.caverock.androidsvg.SVG;
import com.tplink.iot.databinding.FragmentHeatingTimeReportHelpDialogBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: HeatingTimeReportDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/HeatingTimeReportDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentHeatingTimeReportHelpDialogBinding;", "", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lpf0/j;", "initView", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HeatingTimeReportDialogFragment extends BaseBottomSheetFragment<FragmentHeatingTimeReportHelpDialogBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f43804g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.dialog.HeatingTimeReportDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HeatingTimeReportDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/HeatingTimeReportDialogFragment$a;", "", "", "isMonth", "Lcom/tplink/iot/kasadevices/kasatrv/view/dialog/HeatingTimeReportDialogFragment;", "a", "", "FLAG_IS_MONTH", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final HeatingTimeReportDialogFragment a(boolean isMonth) {
            HeatingTimeReportDialogFragment heatingTimeReportDialogFragment = new HeatingTimeReportDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("is_month", Boolean.valueOf(isMonth));
            heatingTimeReportDialogFragment.setArguments(bundle);
            return heatingTimeReportDialogFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(HeatingTimeReportDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f43804g.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_heating_time_report_help_dialog;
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
        String str;
        Bundle arguments = getArguments();
        boolean z11 = arguments != null ? arguments.getBoolean("is_month") : true;
        Context context = getContext();
        if (context != null) {
            if (z11) {
                str = "svg/trv/kasa_ke110_heating_report_guide_month.svg";
            } else {
                if (z11) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "svg/trv/kasa_ke110_heating_report_guide_year.svg";
            }
            getMBinding().f32904b.setImageDrawable(new PictureDrawable(SVG.g(context.getAssets(), str).m()));
        }
        getMBinding().f32903a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.dialog.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeatingTimeReportDialogFragment.cd(this.f43842a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
