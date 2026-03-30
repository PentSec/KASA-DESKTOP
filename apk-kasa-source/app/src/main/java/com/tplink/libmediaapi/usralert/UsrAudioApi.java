package com.tplink.libmediaapi.usralert;

import android.text.TextUtils;
import com.tplink.libmediaapi.common.apicallback.UsrAudioCallback;
import com.tplink.libmediaapi.usralert.repo.UsrAudioMediaRepository;
import com.tplink.libtpmediamanager.base.d;

/* JADX INFO: loaded from: classes6.dex */
public class UsrAudioApi {
    public static void createUsrAudioClient(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).createUsrAudioClient(deviceIdMD5, null);
    }

    public static void deleteRecordAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).deleteRecordAudio();
    }

    public static void destroyUsrAudioClient(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).destroyUsrAudioClient(deviceIdMD5);
    }

    public static void openUsrAudioClient(String deviceIdMD5, String name, String type, String audioFilePath) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).openUsrAudioClient(deviceIdMD5, name, type, audioFilePath);
    }

    public static void pausePlayRecordAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).pausePlayRecordAudio();
    }

    public static void reopenUsrAudioClient(String deviceIdMD5, String name, String type, String audioID) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).reopenUsrAudioClient(deviceIdMD5, name, type, audioID);
    }

    public static void resumePlayRecordAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).resumePlayRecordAudio();
    }

    public static void setUsrAudioStreamCallback(String deviceIdMD5, UsrAudioCallback callback) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).setUsrAudioStreamCallback(deviceIdMD5, callback);
    }

    public static void startPlayRecordAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).startPlayRecordAudio();
    }

    public static void startRecordAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).startRecordAudio();
    }

    public static void startSendAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).startSendAudio();
    }

    public static void stopPlayRecordAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).stopPlayRecordAudio();
    }

    public static void stopRecordAudio(String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).stopRecordAudio();
    }

    public static void createUsrAudioClient(String deviceIdMD5, String audioFilePath) {
        if (TextUtils.isEmpty(deviceIdMD5)) {
            return;
        }
        ((UsrAudioMediaRepository) d.b(deviceIdMD5, UsrAudioMediaRepository.class)).createUsrAudioClient(deviceIdMD5, audioFilePath);
    }
}
