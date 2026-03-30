package ys;

import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.device.devicelist.item.groups.GroupActionMenuBottomSheet;
import com.tplink.iot.kasahome.view.dialog.BoundDeviceRemovePromptBottomSheet;
import com.tplink.iot.kasahome.view.dialog.RemoveGroupBottomSheet;

/* JADX INFO: compiled from: HomeRemoveDialogHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f93452c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RemoveGroupBottomSheet f93453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BoundDeviceRemovePromptBottomSheet f93454b;

    public static c c() {
        if (f93452c == null) {
            synchronized (c.class) {
                if (f93452c == null) {
                    f93452c = new c();
                }
            }
        }
        return f93452c;
    }

    public void a() {
        BoundDeviceRemovePromptBottomSheet boundDeviceRemovePromptBottomSheet = this.f93454b;
        if (boundDeviceRemovePromptBottomSheet != null) {
            boundDeviceRemovePromptBottomSheet.dismissAllowingStateLoss();
        }
    }

    public void b() {
        RemoveGroupBottomSheet removeGroupBottomSheet = this.f93453a;
        if (removeGroupBottomSheet != null) {
            removeGroupBottomSheet.dismissAllowingStateLoss();
        }
    }

    public boolean d() {
        BoundDeviceRemovePromptBottomSheet boundDeviceRemovePromptBottomSheet = this.f93454b;
        if (boundDeviceRemovePromptBottomSheet != null && boundDeviceRemovePromptBottomSheet.isAdded()) {
            this.f93454b.dismissAllowingStateLoss();
            return true;
        }
        RemoveGroupBottomSheet removeGroupBottomSheet = this.f93453a;
        if (removeGroupBottomSheet == null || !removeGroupBottomSheet.isAdded()) {
            return false;
        }
        this.f93453a.dismissAllowingStateLoss();
        return true;
    }

    public void e() {
        a();
        b();
        this.f93454b = null;
        this.f93453a = null;
    }

    public void f(String str, FragmentManager fragmentManager) {
        BoundDeviceRemovePromptBottomSheet boundDeviceRemovePromptBottomSheet = this.f93454b;
        if (boundDeviceRemovePromptBottomSheet != null && boundDeviceRemovePromptBottomSheet.isAdded()) {
            this.f93454b.dismissAllowingStateLoss();
        }
        BoundDeviceRemovePromptBottomSheet boundDeviceRemovePromptBottomSheetCd = BoundDeviceRemovePromptBottomSheet.cd(str);
        this.f93454b = boundDeviceRemovePromptBottomSheetCd;
        boundDeviceRemovePromptBottomSheetCd.show(fragmentManager, "BoundDeviceRemovePromptBottomSheet");
    }

    public void g(String str, FragmentManager fragmentManager) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        RemoveGroupBottomSheet removeGroupBottomSheet = this.f93453a;
        if (removeGroupBottomSheet != null) {
            removeGroupBottomSheet.dismissAllowingStateLoss();
        }
        RemoveGroupBottomSheet removeGroupBottomSheetCd = RemoveGroupBottomSheet.cd(str);
        this.f93453a = removeGroupBottomSheetCd;
        removeGroupBottomSheetCd.show(fragmentManager, GroupActionMenuBottomSheet.f15041p);
    }
}
