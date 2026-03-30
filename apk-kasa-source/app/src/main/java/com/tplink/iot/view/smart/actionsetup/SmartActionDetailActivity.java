package com.tplink.iot.view.smart.actionsetup;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.manager.SupportRequestManagerFragment;
import com.tplink.iot.base.LocationPrepareActivity;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.view.smart.SmartFragment;
import com.tplink.iot.view.smart.actionsetup.ActionSetupFragment;
import com.tplink.iot.view.smart.actionsetup.ConditionAddFragment;
import com.tplink.iot.view.smart.actionsetup.ConditionDeviceChooseFragment;
import com.tplink.iot.view.smart.actionsetup.ConditionTerminalChooseFragment;
import com.tplink.iot.view.smart.actionsetup.ConditionTriggerTimerFragment;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.actionsetup.TaskAddFragment;
import com.tplink.iot.view.smart.actionsetup.TaskAutomationEnableFragment;
import com.tplink.iot.view.smart.actionsetup.TaskAutomationFragment;
import com.tplink.iot.view.smart.actionsetup.TaskDeviceChooseFragment;
import com.tplink.iot.view.smart.actionsetup.TaskDeviceControlFragment;
import com.tplink.iot.view.smart.actionsetup.TaskShortcutFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.TerminalTriggerContainerFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.ActionNameAndIconFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment;
import com.tplink.iot.view.smart.actionsetup.taskgroup.GroupControlFragment;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: SmartActionDetailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 i2\u00020\u0001:\u00014B\u0007¢\u0006\u0004\bg\u0010hJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0002J\b\u0010\u0012\u001a\u00020\u0002H\u0002J\b\u0010\u0013\u001a\u00020\u0002H\u0002J\b\u0010\u0014\u001a\u00020\u0002H\u0002J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0002H\u0002J\u0012\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0002J\b\u0010\u001b\u001a\u00020\u0002H\u0002J\b\u0010\u001c\u001a\u00020\u0002H\u0002J\b\u0010\u001d\u001a\u00020\u0002H\u0002J\b\u0010\u001e\u001a\u00020\u0002H\u0002J\b\u0010\u001f\u001a\u00020\u0002H\u0002J\b\u0010 \u001a\u00020\u0002H\u0002J\u0010\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\fH\u0002J\n\u0010#\u001a\u0004\u0018\u00010\fH\u0002J\u0012\u0010$\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0016J\"\u0010,\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010!\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016J\"\u00101\u001a\u00020\u00022\u0006\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020(2\b\u00100\u001a\u0004\u0018\u00010/H\u0014J\b\u00102\u001a\u00020\u0002H\u0014R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010^\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010a\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`R\u0016\u0010f\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006j"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "Ah", "Bh", "Landroid/os/Bundle;", "savedInstanceState", "Mh", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment;", "Ch", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/TerminalTriggerContainerFragment;", "Dh", "Landroidx/fragment/app/Fragment;", "Gh", "Eh", "", "Wh", "Hh", "initData", "Lh", "Xh", "Lcom/tplink/iot/view/smart/actionsetup/ActionSetupFragment;", "actionSetupFragment", "Oh", "Ph", "toAddTimeTrigger", "Jh", "Qh", "Vh", "Th", "Uh", "Rh", "Nh", "fragment", "Zh", "Ih", "onCreate", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "", "containerViewId", "", "tag", "switchToFragment", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "onDestroy", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "a", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/ActionNameAndIconFragment;", "b", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/ActionNameAndIconFragment;", "actionNameAndIconFragment", "Lcom/tplink/iot/view/smart/actionsetup/ConditionAddFragment;", "c", "Lcom/tplink/iot/view/smart/actionsetup/ConditionAddFragment;", "conditionAddFragment", "Lcom/tplink/iot/view/smart/actionsetup/TaskAddFragment;", "d", "Lcom/tplink/iot/view/smart/actionsetup/TaskAddFragment;", "taskAddFragment", "Lcom/tplink/iot/view/smart/actionsetup/TaskShortcutFragment;", "e", "Lcom/tplink/iot/view/smart/actionsetup/TaskShortcutFragment;", "taskShortcutFragment", "Lcom/tplink/iot/view/smart/actionsetup/TaskAutomationFragment;", "f", "Lcom/tplink/iot/view/smart/actionsetup/TaskAutomationFragment;", "taskAutomationFragment", "Lcom/tplink/iot/view/smart/actionsetup/TaskAutomationEnableFragment;", "g", "Lcom/tplink/iot/view/smart/actionsetup/TaskAutomationEnableFragment;", "taskAutomationEnableFragment", "Lcom/tplink/iot/view/smart/actionsetup/TaskDeviceChooseFragment;", "i", "Lcom/tplink/iot/view/smart/actionsetup/TaskDeviceChooseFragment;", "taskDeviceChooseFragment", "Lcom/tplink/iot/view/smart/actionsetup/ConditionTriggerTimerFragment;", "k", "Lcom/tplink/iot/view/smart/actionsetup/ConditionTriggerTimerFragment;", "mConditionTriggerTimeFragment", "Lcom/tplink/iot/view/smart/actionsetup/ConditionDeviceChooseFragment;", "o", "Lcom/tplink/iot/view/smart/actionsetup/ConditionDeviceChooseFragment;", "mTriggerDeviceChooseFragment", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailFragment;", "p", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailFragment;", "mSmartActionDetailFragment", "q", "I", "mActionIndex", "r", "mActionEditType", "s", "Z", "mFromFeaturedAction", "<init>", "()V", "w", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartActionDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActionSetupViewModel mActionSetupViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActionNameAndIconFragment actionNameAndIconFragment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ConditionAddFragment conditionAddFragment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TaskAddFragment taskAddFragment;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TaskShortcutFragment taskShortcutFragment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TaskAutomationFragment taskAutomationFragment;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TaskAutomationEnableFragment taskAutomationEnableFragment;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TaskDeviceChooseFragment taskDeviceChooseFragment;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ConditionTriggerTimerFragment mConditionTriggerTimeFragment;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private ConditionDeviceChooseFragment mTriggerDeviceChooseFragment;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private SmartActionDetailFragment mSmartActionDetailFragment;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean mFromFeaturedAction;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f57091v = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mActionIndex = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mActionEditType = 1;

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007J(\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fJ\u001e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fJ(\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "actionIndex", "actionDetailType", "", "fromTemplate", "Lpf0/j;", "b", "Landroid/content/Intent;", "e", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "d", "a", "f", "", "ACTION_DETAIL_TYPE", "Ljava/lang/String;", "ACTION_FROM_DEVICE_SETTING", "ACTION_FROM_FEATURED_ACTION", "ACTION_FROM_TEMPLATE", "ACTION_ITEM_INDEX", "ACTION_SMART_INFO", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ void c(Companion companion, Context context, int i11, int i12, boolean z11, int i13, Object obj) {
            if ((i13 & 8) != 0) {
                z11 = false;
            }
            companion.b(context, i11, i12, z11);
        }

        public final void a(Context context, int i11, SmartInfo smartInfo) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
            Intent intentE = e(context, -1, i11, false);
            intentE.putExtra("action_smart_info", xc0.b.g(smartInfo));
            context.startActivity(intentE);
        }

        public final void b(Context context, int i11, int i12, boolean z11) {
            if (context != null) {
                Intent intent = new Intent(context, (Class<?>) SmartActionDetailActivity.class);
                intent.putExtra("action_item_index", i11);
                intent.putExtra("action_detail_type", i12);
                intent.putExtra("action_from_template", z11);
                context.startActivity(intent);
            }
        }

        public final void d(Fragment fragment, SmartInfo smartInfo) {
            kotlin.jvm.internal.j.h(fragment, "fragment");
            kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
            Intent intent = new Intent(fragment.getContext(), (Class<?>) SmartActionDetailActivity.class);
            intent.putExtra("action_smart_info", xc0.b.g(smartInfo));
            intent.putExtra("action_from_featured_action", true);
            fragment.startActivityForResult(intent, 1180);
        }

        public final Intent e(Context context, int actionIndex, int actionDetailType, boolean fromTemplate) {
            Intent intent = new Intent(context, (Class<?>) SmartActionDetailActivity.class);
            intent.putExtra("action_item_index", actionIndex);
            intent.putExtra("action_detail_type", actionDetailType);
            intent.putExtra("action_from_template", fromTemplate);
            return intent;
        }

        public final Intent f(Context context, int actionDetailType, SmartInfo smartInfo, boolean fromTemplate) {
            kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
            Intent intent = new Intent(context, (Class<?>) SmartActionDetailActivity.class);
            intent.putExtra("action_smart_info", xc0.b.g(smartInfo));
            intent.putExtra("action_detail_type", actionDetailType);
            intent.putExtra("action_from_template", fromTemplate);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$b", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment$a;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements DeviceTriggerContainerFragment.a {
        b() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment.a
        public void a() {
            SmartActionDetailActivity.this.clearFragmentBackStack();
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$c", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/TerminalTriggerContainerFragment$b;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TerminalTriggerContainerFragment.b {
        c() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.conditionterminal.TerminalTriggerContainerFragment.b
        public void a() {
            SmartActionDetailActivity.this.clearFragmentBackStack();
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$d", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlContainerFragment$a;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements DeviceControlContainerFragment.a {
        d() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment.a
        public void a() {
            SmartActionDetailActivity.this.clearFragmentBackStack();
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$e", "Lcom/tplink/iot/view/smart/actionsetup/taskgroup/GroupControlFragment$a;", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements GroupControlFragment.a {
        e() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.taskgroup.GroupControlFragment.a
        public void a() {
            SmartActionDetailActivity.this.clearFragmentBackStack();
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$f", "Lcom/tplink/iot/view/smart/actionsetup/ConditionTriggerTimerFragment$b;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements ConditionTriggerTimerFragment.b {
        f() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ConditionTriggerTimerFragment.b
        public void a() {
            SmartActionDetailActivity.this.clearFragmentBackStack();
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ConditionTriggerTimerFragment.b
        public void b() {
            SmartActionDetailActivity.this.Ah();
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$g", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/ActionNameAndIconFragment$a;", "Lpf0/j;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g implements ActionNameAndIconFragment.a {
        g() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.ActionNameAndIconFragment.a
        public void b() {
            SmartActionDetailActivity.this.Zh(new EffectiveTimeFragment());
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0002H\u0016J\b\u0010\u0010\u001a\u00020\u0002H\u0016¨\u0006\u0011"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$h", "Lcom/tplink/iot/view/smart/actionsetup/ActionSetupFragment$c;", "Lpf0/j;", "i", "e", "j", "a", "c", "l", "", "showQuitDialog", "d", "f", "h", "g", "k", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class h implements ActionSetupFragment.c {
        h() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void a() {
            SmartActionDetailActivity.this.Jh(false);
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void b() {
            SmartActionDetailActivity.this.Zh(new EffectiveTimeFragment());
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void c() {
            SmartActionDetailActivity smartActionDetailActivity = SmartActionDetailActivity.this;
            smartActionDetailActivity.Zh(smartActionDetailActivity.Dh());
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void d(boolean z11) {
            if (z11) {
                SmartActionDetailActivity.this.Xh();
            } else {
                SmartActionDetailActivity.this.finish();
            }
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void e() {
            ConditionAddFragment conditionAddFragment = SmartActionDetailActivity.this.conditionAddFragment;
            if (conditionAddFragment != null) {
                SmartActionDetailActivity.this.Zh(conditionAddFragment);
            }
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void f() {
            int i11 = SmartActionDetailActivity.this.mActionEditType;
            SmartActionDetailActivity.this.setResult(-1, SmartFragment.le((i11 == 2 || i11 == 4) ? 200 : 100));
            SmartActionDetailActivity.this.finish();
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void g() {
            SmartActionDetailActivity smartActionDetailActivity = SmartActionDetailActivity.this;
            smartActionDetailActivity.Zh(smartActionDetailActivity.Hh());
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void h() {
            SmartActionDetailActivity smartActionDetailActivity = SmartActionDetailActivity.this;
            smartActionDetailActivity.Zh(smartActionDetailActivity.Gh());
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void i() {
            ActionNameAndIconFragment actionNameAndIconFragment = SmartActionDetailActivity.this.actionNameAndIconFragment;
            if (actionNameAndIconFragment != null) {
                SmartActionDetailActivity.this.Zh(actionNameAndIconFragment);
            }
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void j() {
            SmartActionDetailActivity smartActionDetailActivity = SmartActionDetailActivity.this;
            smartActionDetailActivity.Zh(smartActionDetailActivity.Ch());
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void k() {
            TaskAutomationEnableFragment taskAutomationEnableFragment = SmartActionDetailActivity.this.taskAutomationEnableFragment;
            if (taskAutomationEnableFragment != null) {
                SmartActionDetailActivity.this.Zh(taskAutomationEnableFragment);
            }
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ActionSetupFragment.c
        public void l() {
            TaskAddFragment taskAddFragment = SmartActionDetailActivity.this.taskAddFragment;
            if (taskAddFragment != null) {
                SmartActionDetailActivity.this.Zh(taskAddFragment);
            }
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$i", "Lcom/tplink/iot/view/smart/actionsetup/ConditionAddFragment$e;", "Lpf0/j;", "a", "b", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class i implements ConditionAddFragment.e {

        /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$i$a", "Lcom/tplink/iot/view/smart/actionsetup/ConditionTerminalChooseFragment$a;", "", "isArrive", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a implements ConditionTerminalChooseFragment.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SmartActionDetailActivity f57100a;

            a(SmartActionDetailActivity smartActionDetailActivity) {
                this.f57100a = smartActionDetailActivity;
            }

            @Override // com.tplink.iot.view.smart.actionsetup.ConditionTerminalChooseFragment.a
            public void a(boolean z11) {
                ActionSetupViewModel actionSetupViewModel = this.f57100a.mActionSetupViewModel;
                ActionSetupViewModel actionSetupViewModel2 = null;
                if (actionSetupViewModel == null) {
                    kotlin.jvm.internal.j.y("mActionSetupViewModel");
                    actionSetupViewModel = null;
                }
                actionSetupViewModel.o1(z11);
                ActionSetupViewModel actionSetupViewModel3 = this.f57100a.mActionSetupViewModel;
                if (actionSetupViewModel3 == null) {
                    kotlin.jvm.internal.j.y("mActionSetupViewModel");
                    actionSetupViewModel3 = null;
                }
                actionSetupViewModel3.E1(null);
                ActionSetupViewModel actionSetupViewModel4 = this.f57100a.mActionSetupViewModel;
                if (actionSetupViewModel4 == null) {
                    kotlin.jvm.internal.j.y("mActionSetupViewModel");
                    actionSetupViewModel4 = null;
                }
                actionSetupViewModel4.G1(-1);
                ActionSetupViewModel actionSetupViewModel5 = this.f57100a.mActionSetupViewModel;
                if (actionSetupViewModel5 == null) {
                    kotlin.jvm.internal.j.y("mActionSetupViewModel");
                } else {
                    actionSetupViewModel2 = actionSetupViewModel5;
                }
                actionSetupViewModel2.m1(true);
                SmartActionDetailActivity smartActionDetailActivity = this.f57100a;
                smartActionDetailActivity.Zh(smartActionDetailActivity.Dh());
            }
        }

        i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(SmartActionDetailActivity this$0) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.Zh(this$0.Ch());
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ConditionAddFragment.e
        public void a() {
            SmartActionDetailActivity.Kh(SmartActionDetailActivity.this, false, 1, null);
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ConditionAddFragment.e
        public void b() {
            SmartActionDetailActivity smartActionDetailActivity = SmartActionDetailActivity.this;
            ConditionDeviceChooseFragment conditionDeviceChooseFragment = new ConditionDeviceChooseFragment();
            final SmartActionDetailActivity smartActionDetailActivity2 = SmartActionDetailActivity.this;
            conditionDeviceChooseFragment.Gd(new ConditionDeviceChooseFragment.a() { // from class: com.tplink.iot.view.smart.actionsetup.q0
                @Override // com.tplink.iot.view.smart.actionsetup.ConditionDeviceChooseFragment.a
                public final void a() {
                    SmartActionDetailActivity.i.e(smartActionDetailActivity2);
                }
            });
            smartActionDetailActivity2.Zh(conditionDeviceChooseFragment);
            smartActionDetailActivity.mTriggerDeviceChooseFragment = conditionDeviceChooseFragment;
        }

        @Override // com.tplink.iot.view.smart.actionsetup.ConditionAddFragment.e
        public void c() {
            ConditionTerminalChooseFragment conditionTerminalChooseFragment = new ConditionTerminalChooseFragment();
            SmartActionDetailActivity smartActionDetailActivity = SmartActionDetailActivity.this;
            conditionTerminalChooseFragment.gd(new a(smartActionDetailActivity));
            smartActionDetailActivity.Zh(conditionTerminalChooseFragment);
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$j", "Lcom/tplink/iot/view/smart/actionsetup/TaskAddFragment$f;", "Lpf0/j;", "c", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class j implements TaskAddFragment.f {
        j() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TaskAddFragment.f
        public void a() {
            TaskAutomationFragment taskAutomationFragment = SmartActionDetailActivity.this.taskAutomationFragment;
            if (taskAutomationFragment != null) {
                SmartActionDetailActivity.this.Zh(taskAutomationFragment);
            }
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TaskAddFragment.f
        public void b() {
            TaskDeviceChooseFragment taskDeviceChooseFragment = SmartActionDetailActivity.this.taskDeviceChooseFragment;
            if (taskDeviceChooseFragment != null) {
                SmartActionDetailActivity.this.Zh(taskDeviceChooseFragment);
            }
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TaskAddFragment.f
        public void c() {
            TaskShortcutFragment taskShortcutFragment = SmartActionDetailActivity.this.taskShortcutFragment;
            if (taskShortcutFragment != null) {
                SmartActionDetailActivity.this.Zh(taskShortcutFragment);
            }
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$k", "Lcom/tplink/iot/view/smart/actionsetup/TaskAutomationFragment$c;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class k implements TaskAutomationFragment.c {
        k() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TaskAutomationFragment.c
        public void a() {
            TaskAutomationEnableFragment taskAutomationEnableFragment = SmartActionDetailActivity.this.taskAutomationEnableFragment;
            if (taskAutomationEnableFragment != null) {
                SmartActionDetailActivity.this.Zh(taskAutomationEnableFragment);
            }
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TaskAutomationFragment.c
        public void b() {
            SmartActionDetailFragment smartActionDetailFragment = SmartActionDetailActivity.this.mSmartActionDetailFragment;
            if (smartActionDetailFragment != null) {
                SmartActionDetailActivity.this.Zh(smartActionDetailFragment);
            }
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$l", "Lcom/tplink/iot/view/smart/actionsetup/TaskDeviceChooseFragment$a;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class l implements TaskDeviceChooseFragment.a {
        l() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TaskDeviceChooseFragment.a
        public void a() {
            SmartActionDetailActivity smartActionDetailActivity = SmartActionDetailActivity.this;
            smartActionDetailActivity.Zh(smartActionDetailActivity.Gh());
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TaskDeviceChooseFragment.a
        public void b() {
            SmartActionDetailActivity smartActionDetailActivity = SmartActionDetailActivity.this;
            smartActionDetailActivity.Zh(smartActionDetailActivity.Hh());
        }
    }

    /* JADX INFO: compiled from: SmartActionDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity$m", "Lcom/tplink/iot/view/smart/actionsetup/TaskShortcutFragment$c;", "Lpf0/j;", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class m implements TaskShortcutFragment.c {
        m() {
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TaskShortcutFragment.c
        public void a() {
            SmartActionDetailActivity.this.clearFragmentBackStack();
        }

        @Override // com.tplink.iot.view.smart.actionsetup.TaskShortcutFragment.c
        public void b() {
            SmartActionDetailFragment smartActionDetailFragment = SmartActionDetailActivity.this.mSmartActionDetailFragment;
            if (smartActionDetailFragment != null) {
                SmartActionDetailActivity.this.Zh(smartActionDetailFragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah() {
        if (m00.a.a(this)) {
            Bh();
        } else {
            startActivity(new Intent(this, (Class<?>) LocationPrepareActivity.class));
        }
    }

    private final void Bh() {
        ConditionTriggerTimerFragment conditionTriggerTimerFragment = this.mConditionTriggerTimeFragment;
        kotlin.jvm.internal.j.e(conditionTriggerTimerFragment);
        conditionTriggerTimerFragment.cd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceTriggerContainerFragment Ch() {
        DeviceTriggerContainerFragment deviceTriggerContainerFragment = new DeviceTriggerContainerFragment();
        deviceTriggerContainerFragment.de(new b());
        return deviceTriggerContainerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TerminalTriggerContainerFragment Dh() {
        TerminalTriggerContainerFragment terminalTriggerContainerFragment = new TerminalTriggerContainerFragment();
        terminalTriggerContainerFragment.yd(new c());
        return terminalTriggerContainerFragment;
    }

    private final Fragment Eh() {
        TaskDeviceControlFragment taskDeviceControlFragment = new TaskDeviceControlFragment();
        taskDeviceControlFragment.Ff(new TaskDeviceControlFragment.e() { // from class: com.tplink.iot.view.smart.actionsetup.p0
            @Override // com.tplink.iot.view.smart.actionsetup.TaskDeviceControlFragment.e
            public final void a() {
                SmartActionDetailActivity.Fh(this.f57402a);
            }
        });
        return taskDeviceControlFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(SmartActionDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.clearFragmentBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Fragment Gh() {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        BaseALIoTDevice baseALIoTDevice = actionSetupViewModel.getBaseALIoTDevice();
        if (baseALIoTDevice == null) {
            return Eh();
        }
        boolean z11 = baseALIoTDevice.isTapoBulb() || baseALIoTDevice.isTapoProtocolPlug() || baseALIoTDevice.isTapoProtocolSwitch();
        boolean z12 = baseALIoTDevice.isKasaBulb() || qz.a.d(baseALIoTDevice);
        boolean zWh = Wh();
        if ((z11 || z12) && !zWh) {
            return Eh();
        }
        DeviceControlContainerFragment deviceControlContainerFragment = new DeviceControlContainerFragment();
        deviceControlContainerFragment.Wc(baseALIoTDevice.getDeviceIdMD5());
        deviceControlContainerFragment.Od(new d());
        return deviceControlContainerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Fragment Hh() {
        GroupControlFragment groupControlFragment = new GroupControlFragment();
        groupControlFragment.Cd(new e());
        return groupControlFragment;
    }

    private final Fragment Ih() {
        kotlin.jvm.internal.j.g(getSupportFragmentManager().beginTransaction(), "supportFragmentManager.beginTransaction()");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        kotlin.jvm.internal.j.g(fragments, "supportFragmentManager.fragments");
        if (fragments.isEmpty()) {
            return null;
        }
        return fragments.get(fragments.size() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Jh(boolean z11) {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        actionSetupViewModel.n1(z11);
        ConditionTriggerTimerFragment conditionTriggerTimerFragment = new ConditionTriggerTimerFragment();
        conditionTriggerTimerFragment.qd(new f());
        Zh(conditionTriggerTimerFragment);
        this.mConditionTriggerTimeFragment = conditionTriggerTimerFragment;
    }

    static /* synthetic */ void Kh(SmartActionDetailActivity smartActionDetailActivity, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        smartActionDetailActivity.Jh(z11);
    }

    private final void Lh() {
        ActionSetupFragment actionSetupFragment = (ActionSetupFragment) findOrCreateFragment(ActionSetupFragment.class, ActionSetupFragment.class.getSimpleName());
        this.actionNameAndIconFragment = (ActionNameAndIconFragment) findOrCreateFragment(ActionNameAndIconFragment.class, ActionNameAndIconFragment.class.getSimpleName());
        this.conditionAddFragment = (ConditionAddFragment) findOrCreateFragment(ConditionAddFragment.class, ConditionAddFragment.class.getSimpleName());
        this.taskAddFragment = (TaskAddFragment) findOrCreateFragment(TaskAddFragment.class, TaskAddFragment.class.getSimpleName());
        this.taskShortcutFragment = (TaskShortcutFragment) findOrCreateFragment(TaskShortcutFragment.class, TaskShortcutFragment.class.getSimpleName());
        this.taskAutomationFragment = (TaskAutomationFragment) findOrCreateFragment(TaskAutomationFragment.class, TaskAutomationFragment.class.getSimpleName());
        this.taskAutomationEnableFragment = (TaskAutomationEnableFragment) findOrCreateFragment(TaskAutomationEnableFragment.class, TaskAutomationEnableFragment.class.getSimpleName());
        this.taskDeviceChooseFragment = (TaskDeviceChooseFragment) findOrCreateFragment(TaskDeviceChooseFragment.class, TaskDeviceChooseFragment.class.getSimpleName());
        this.mSmartActionDetailFragment = (SmartActionDetailFragment) findOrCreateFragment(SmartActionDetailFragment.class, SmartActionDetailFragment.class.getSimpleName());
        kotlin.jvm.internal.j.g(actionSetupFragment, "actionSetupFragment");
        Zh(actionSetupFragment);
        Oh(actionSetupFragment);
        Ph();
        Qh();
        Vh();
        Th();
        Uh();
        Rh();
        Nh();
    }

    private final void Mh(Bundle bundle) {
        if (bundle != null) {
            bundle.remove("android:support:fragments");
            bundle.remove("android:fragments");
        }
    }

    private final void Nh() {
        ActionNameAndIconFragment actionNameAndIconFragment = this.actionNameAndIconFragment;
        if (actionNameAndIconFragment != null) {
            actionNameAndIconFragment.Cd(new g());
        }
    }

    private final void Oh(ActionSetupFragment actionSetupFragment) {
        actionSetupFragment.Lf(new h());
    }

    private final void Ph() {
        ConditionAddFragment conditionAddFragment = this.conditionAddFragment;
        if (conditionAddFragment != null) {
            conditionAddFragment.Dd(new i());
        }
    }

    private final void Qh() {
        TaskAddFragment taskAddFragment = this.taskAddFragment;
        if (taskAddFragment != null) {
            taskAddFragment.Gd(new j());
        }
    }

    private final void Rh() {
        TaskAutomationEnableFragment taskAutomationEnableFragment = this.taskAutomationEnableFragment;
        if (taskAutomationEnableFragment != null) {
            taskAutomationEnableFragment.Wc(new TaskAutomationEnableFragment.a() { // from class: com.tplink.iot.view.smart.actionsetup.n0
                @Override // com.tplink.iot.view.smart.actionsetup.TaskAutomationEnableFragment.a
                public final void a() {
                    SmartActionDetailActivity.Sh(this.f57396a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(SmartActionDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.clearFragmentBackStack();
    }

    private final void Th() {
        TaskAutomationFragment taskAutomationFragment = this.taskAutomationFragment;
        if (taskAutomationFragment != null) {
            taskAutomationFragment.cd(new k());
        }
    }

    private final void Uh() {
        TaskDeviceChooseFragment taskDeviceChooseFragment = this.taskDeviceChooseFragment;
        if (taskDeviceChooseFragment != null) {
            taskDeviceChooseFragment.Gd(new l());
        }
    }

    private final void Vh() {
        TaskShortcutFragment taskShortcutFragment = this.taskShortcutFragment;
        if (taskShortcutFragment != null) {
            taskShortcutFragment.gd(new m());
        }
    }

    private final boolean Wh() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Xh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).j(getString(R.string.smart_action_quit_edit)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_leave, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.smart.actionsetup.o0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                SmartActionDetailActivity.Yh(this.f57399a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "Builder(this)\n          …se)\n            .create()");
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(SmartActionDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Zh(Fragment fragment) {
        switchToFragment(R.id.container, fragment, fragment.getTag());
    }

    private final void initData() {
        pf0.j jVar;
        Intent intent = getIntent();
        if (intent != null) {
            boolean z11 = false;
            this.mFromFeaturedAction = intent.getBooleanExtra("action_from_featured_action", false);
            this.mActionIndex = intent.getIntExtra("action_item_index", -1);
            this.mActionEditType = intent.getIntExtra("action_detail_type", 1);
            boolean booleanExtra = intent.getBooleanExtra("action_from_template", false);
            intent.getBooleanExtra("action_from_device_setting", false);
            ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
            ActionSetupViewModel actionSetupViewModel2 = null;
            if (actionSetupViewModel == null) {
                kotlin.jvm.internal.j.y("mActionSetupViewModel");
                actionSetupViewModel = null;
            }
            actionSetupViewModel.x1(this.mFromFeaturedAction);
            if (!this.mFromFeaturedAction) {
                if (!intent.hasExtra("action_smart_info")) {
                    ActionSetupViewModel actionSetupViewModel3 = this.mActionSetupViewModel;
                    if (actionSetupViewModel3 == null) {
                        kotlin.jvm.internal.j.y("mActionSetupViewModel");
                    } else {
                        actionSetupViewModel2 = actionSetupViewModel3;
                    }
                    actionSetupViewModel2.y1(booleanExtra);
                    actionSetupViewModel2.k1(this.mActionIndex);
                    actionSetupViewModel2.j1(this.mActionEditType);
                    return;
                }
                String stringExtra = intent.getStringExtra("action_smart_info");
                if (stringExtra != null) {
                    SmartInfo smartInfo = (SmartInfo) xc0.b.d(stringExtra, SmartInfo.class);
                    ActionSetupViewModel actionSetupViewModel4 = this.mActionSetupViewModel;
                    if (actionSetupViewModel4 == null) {
                        kotlin.jvm.internal.j.y("mActionSetupViewModel");
                    } else {
                        actionSetupViewModel2 = actionSetupViewModel4;
                    }
                    actionSetupViewModel2.y1(booleanExtra);
                    actionSetupViewModel2.k1(this.mActionIndex);
                    actionSetupViewModel2.j1(this.mActionEditType);
                    if (smartInfo != null) {
                        actionSetupViewModel2.N1(smartInfo);
                        return;
                    }
                    return;
                }
                return;
            }
            String stringExtra2 = intent.getStringExtra("action_smart_info");
            if (stringExtra2 != null) {
                SmartInfo smartInfo2 = (SmartInfo) xc0.b.d(stringExtra2, SmartInfo.class);
                if (smartInfo2 != null) {
                    ActionSetupViewModel actionSetupViewModel5 = this.mActionSetupViewModel;
                    if (actionSetupViewModel5 == null) {
                        kotlin.jvm.internal.j.y("mActionSetupViewModel");
                        actionSetupViewModel5 = null;
                    }
                    actionSetupViewModel5.k1(-1);
                    SmartTrigger triggerSetting = smartInfo2.getTriggerSetting();
                    if (triggerSetting != null && triggerSetting.isManual()) {
                        z11 = true;
                    }
                    actionSetupViewModel5.j1(z11 ? 3 : 4);
                    actionSetupViewModel5.J(smartInfo2);
                    actionSetupViewModel5.N1(smartInfo2);
                    jVar = pf0.j.f86523a;
                } else {
                    jVar = null;
                }
                if (jVar == null) {
                    ActionSetupViewModel actionSetupViewModel6 = this.mActionSetupViewModel;
                    if (actionSetupViewModel6 == null) {
                        kotlin.jvm.internal.j.y("mActionSetupViewModel");
                    } else {
                        actionSetupViewModel2 = actionSetupViewModel6;
                    }
                    actionSetupViewModel2.k1(-1);
                    actionSetupViewModel2.j1(2);
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        Fragment fragmentIh = Ih();
        if (fragmentIh == null) {
            return;
        }
        fragmentIh.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Mh(bundle);
        super.onCreate(bundle);
        setContentView(R.layout.activity_smart_action_detail);
        this.mActionSetupViewModel = (ActionSetupViewModel) new ViewModelProvider(this).get(ActionSetupViewModel.class);
        initData();
        Lh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        actionSetupViewModel.K();
        super.onDestroy();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        return false;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity
    public void switchToFragment(int i11, Fragment fragment, String str) {
        Fragment fragmentPrevious;
        kotlin.jvm.internal.j.h(fragment, "fragment");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        kotlin.jvm.internal.j.g(fragments, "supportFragmentManager.fragments");
        if (fragments.size() > 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right);
            ListIterator<Fragment> listIterator = fragments.listIterator(fragments.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    fragmentPrevious = null;
                    break;
                } else {
                    fragmentPrevious = listIterator.previous();
                    if (!(fragmentPrevious instanceof SupportRequestManagerFragment)) {
                        break;
                    }
                }
            }
            Fragment fragment2 = fragmentPrevious;
            if (fragment2 == null) {
                fragment2 = fragments.get(fragments.size() - 1);
            }
            fragmentTransactionBeginTransaction.hide(fragment2).addToBackStack(fragment2.getTag());
        }
        if (fragment.isAdded()) {
            fragmentTransactionBeginTransaction.show(fragment);
        } else {
            try {
                fragmentTransactionBeginTransaction.add(i11, fragment, str);
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
                String message = e11.getMessage();
                if (message != null && StringsKt__StringsKt.F(message, "Fragment already added", false, 2, null)) {
                    fragmentTransactionBeginTransaction.show(fragment);
                }
            }
        }
        fragmentTransactionBeginTransaction.commit();
    }
}
