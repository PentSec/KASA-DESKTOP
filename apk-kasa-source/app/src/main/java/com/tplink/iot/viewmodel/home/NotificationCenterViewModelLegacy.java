package com.tplink.iot.viewmodel.home;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.model.notification.NotificationCenterManager;
import com.tplink.iot.privacypolicy.repository.TapoCarePrivacyPolicyRepository;
import com.tplink.iot.view.home.message.filter.MsgFilterData;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class NotificationCenterViewModelLegacy extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TapoCarePrivacyPolicyRepository f58443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CloudVideoRepository f58444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private NotificationCenterManager f58445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediatorLiveData<List<NotificationMsgBean>> f58446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MutableLiveData<Boolean> f58447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<String> f58448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MutableLiveData<Boolean> f58449g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MsgFilterData f58450i;

    class a implements Observer<List<NotificationMsgBean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<NotificationMsgBean> list) {
            MediatorLiveData mediatorLiveData = NotificationCenterViewModelLegacy.this.f58446d;
            NotificationCenterViewModelLegacy notificationCenterViewModelLegacy = NotificationCenterViewModelLegacy.this;
            mediatorLiveData.postValue(notificationCenterViewModelLegacy.q(list, notificationCenterViewModelLegacy.f58450i));
        }
    }

    public NotificationCenterViewModelLegacy(@NonNull Application application) {
        super(application);
        this.f58446d = new MediatorLiveData<>();
        this.f58447e = new MutableLiveData<>();
        this.f58448f = new MutableLiveData<>();
        this.f58449g = new MutableLiveData<>();
        zp.a aVarG = u10.a.g();
        this.f58443a = (TapoCarePrivacyPolicyRepository) s7.b.a(aVarG, TapoCarePrivacyPolicyRepository.class);
        this.f58444b = (CloudVideoRepository) s7.b.a(aVarG, CloudVideoRepository.class);
        NotificationCenterManager notificationCenterManager = (NotificationCenterManager) s7.b.a(aVarG, NotificationCenterManager.class);
        this.f58445c = notificationCenterManager;
        this.f58450i = notificationCenterManager.D();
        this.f58446d.addSource(this.f58445c.E(), new a());
    }

    public List<NotificationMsgBean> q(List<NotificationMsgBean> list, MsgFilterData msgFilterData) {
        if (msgFilterData == null || !msgFilterData.isValid()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        if (msgFilterData.isValid()) {
            for (NotificationMsgBean notificationMsgBean : list) {
                if (msgFilterData.isMatchFilter(notificationMsgBean)) {
                    arrayList.add(notificationMsgBean);
                }
            }
        }
        return arrayList;
    }
}
