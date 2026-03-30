package com.tplink.iot.view.home.message;

import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.base.BaseAutoSizeActivity;
import com.tplink.iot.databinding.ActivityNotificationAboutBinding;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationAboutActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/view/home/message/NotificationAboutActivity;", "Lcom/tplink/iot/base/BaseAutoSizeActivity;", "Lcom/tplink/iot/databinding/ActivityNotificationAboutBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "setupDataBinding", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "c", "Lpf0/f;", "fh", "()Lcom/tplink/iot/viewmodel/notification/MessagePushViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NotificationAboutActivity extends BaseAutoSizeActivity<ActivityNotificationAboutBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f50820d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<MessagePushViewModel>() { // from class: com.tplink.iot.view.home.message.NotificationAboutActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final MessagePushViewModel invoke() {
            return (MessagePushViewModel) new ViewModelProvider(this.this$0).get(MessagePushViewModel.class);
        }
    });

    private final MessagePushViewModel fh() {
        return (MessagePushViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public int getLayoutId() {
        return R.layout.activity_notification_about;
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f28491c);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_back) {
            finish();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.card_faq) {
            WssAmazonInstrWebActivity.jh(this, "https://www.tp-link.com/en/support/faq/3449/");
        }
    }

    @Override // com.tplink.iot.base.BaseAutoSizeActivity
    public void setupDataBinding() {
        ActivityNotificationAboutBinding mBinding = getMBinding();
        mBinding.e(fh());
        mBinding.d(this);
        mBinding.setLifecycleOwner(this);
    }
}
