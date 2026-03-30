package com.tplinkra.activitycenter.notifications;

import com.tplinkra.common.helpers.StringKeyValue;
import com.tplinkra.common.media.Image;
import com.tplinkra.common.media.Link;
import com.tplinkra.common.media.Video;
import com.tplinkra.iot.notifications.model.ActionOptions;
import com.tplinkra.iot.notifications.model.DeepLink;
import com.tplinkra.iot.notifications.model.NotificationCategories;
import com.tplinkra.iot.notifications.model.NotificationContext;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultActivityNotificationContract extends AbstractActivityNotificationContract {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Locale f72116d = Locale.getDefault();

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public String getCategory() {
        return NotificationCategories.ACTIVITY_DEFAULT;
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public DeepLink getDeepLink() {
        return null;
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public String getDescription() {
        return this.f72115c.getDescription(f72116d, this.f72113a);
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public List<Image> getImages() {
        return null;
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public List<StringKeyValue> getKeys() {
        return null;
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public List<Link> getLinks() {
        return null;
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public List<String> getLocalizationDescriptionArgs() {
        return this.f72115c.getDescriptionArgs(this.f72113a);
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public String getLocalizationDescriptionKey() {
        return this.f72115c.getDescriptionKey();
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public List<String> getLocalizationTitleArgs() {
        return this.f72115c.getTitleArgs(this.f72113a);
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public String getLocalizationTitleKey() {
        return this.f72115c.getTitleKey();
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public NotificationContext getNotificationContext() {
        return NotificationContext.builder().activity(this.f72114b).device(this.f72113a.extractor().getDeviceContext()).event(this.f72113a).build();
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public ActionOptions getPrimaryAction() {
        return null;
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public List<ActionOptions> getSecondaryActions() {
        return null;
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public String getTitle() {
        return this.f72115c.getTitle(f72116d, this.f72113a);
    }

    @Override // com.tplinkra.iot.notifications.NotificationContract
    public List<Video> getVideos() {
        return null;
    }
}
