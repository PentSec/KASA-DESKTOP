package com.tplink.iot.kasahome.view.dialog;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.groups.manage.delete.RemoveGroupPromptFragment;
import com.tplink.iot.databinding.FragmentKasaDeviceRemoveBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class RemoveGroupBottomSheet extends BaseBottomSheetFragment<FragmentKasaDeviceRemoveBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f45751g;

    public RemoveGroupBottomSheet(String str) {
        this.f45751g = str;
    }

    private void Zc() {
        gd(RemoveGroupPromptFragment.Ld(this.f45751g), RemoveGroupPromptFragment.f17773v);
    }

    public static RemoveGroupBottomSheet cd(String str) {
        return new RemoveGroupBottomSheet(str);
    }

    public void gd(Fragment fragment, String str) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (fragment.isAdded()) {
            childFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            childFragmentManager.beginTransaction().add(R.id.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_device_remove;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        BottomSheetOptions bottomSheetOptions = new BottomSheetOptions();
        bottomSheetOptions.cancelable(true);
        bottomSheetOptions.fullscreen(true);
        return bottomSheetOptions;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        Zc();
    }
}
