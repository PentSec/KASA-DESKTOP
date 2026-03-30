package com.tplink.iot.robot.widget;

import android.view.View;
import com.tplink.iot.databinding.FragmentNewFirmwareFoundBinding;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotNewFirmwareFoundBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotNewFirmwareFoundBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentNewFirmwareFoundBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lkotlin/Function0;", "g", "Lyf0/a;", "updateListener", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotNewFirmwareFoundBottomFragment extends BaseBottomSheetFragment<FragmentNewFirmwareFoundBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> updateListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f49077i = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(RobotNewFirmwareFoundBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(RobotNewFirmwareFoundBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(RobotNewFirmwareFoundBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        yf0.a<pf0.j> aVar = this$0.updateListener;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f49077i.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_new_firmware_found;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentNewFirmwareFoundBinding mBinding = getMBinding();
        mBinding.f33593b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotNewFirmwareFoundBottomFragment.jd(this.f49239a, view);
            }
        });
        mBinding.f33595d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotNewFirmwareFoundBottomFragment.kd(this.f49240a, view);
            }
        });
        mBinding.f33592a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotNewFirmwareFoundBottomFragment.pd(this.f49241a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
