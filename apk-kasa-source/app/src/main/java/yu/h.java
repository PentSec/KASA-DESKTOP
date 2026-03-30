package yu;

import com.tplink.libiotcloud.bean.cloudvideo.CloudVideoThumbnailSecure;

/* JADX INFO: compiled from: CloudThumbnailUrlUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {
    public static wo.c a(String str, CloudVideoThumbnailSecure cloudVideoThumbnailSecure) {
        return (cloudVideoThumbnailSecure.getDecryptionInfo() == null || cloudVideoThumbnailSecure.getDecryptionInfo().getKey() == null || cloudVideoThumbnailSecure.getDecryptionInfo().getIv() == null) ? new wo.c(str, cloudVideoThumbnailSecure.getUri()) : new wo.c(str, cloudVideoThumbnailSecure.getUri(), ac0.a.b(cloudVideoThumbnailSecure.getDecryptionInfo().getKey()), ac0.a.b(cloudVideoThumbnailSecure.getDecryptionInfo().getIv()), h00.a.b(cloudVideoThumbnailSecure.getEncryptionMethod()));
    }
}
