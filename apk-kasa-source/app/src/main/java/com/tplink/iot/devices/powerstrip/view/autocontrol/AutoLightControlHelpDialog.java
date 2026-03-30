package com.tplink.iot.devices.powerstrip.view.autocontrol;

import android.view.View;
import com.tplink.iot.databinding.FragmentAutoLightControlHelpBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutoLightControlHelpDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devices/powerstrip/view/autocontrol/AutoLightControlHelpDialog;", "Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Lcom/tplink/iot/databinding/FragmentAutoLightControlHelpBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoLightControlHelpDialog extends BaseBottomSheetDialog<FragmentAutoLightControlHelpBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Integer, View> f40754a = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pc(AutoLightControlHelpDialog this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rc(AutoLightControlHelpDialog this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void _$_clearFindViewByIdCache() {
        this.f40754a.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f40754a;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.fragment_auto_light_control_help;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(false).noDim(false).skipCollapsed(true).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        FragmentAutoLightControlHelpBinding mBinding = getMBinding();
        mBinding.f31203b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutoLightControlHelpDialog.Pc(this.f40765a, view);
            }
        });
        mBinding.f31202a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.powerstrip.view.autocontrol.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutoLightControlHelpDialog.Rc(this.f40766a, view);
            }
        });
        mBinding.f31204c.setText(getString(R.string.auto_control_current_luminance_explanation, getString(R.string.plug)));
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
