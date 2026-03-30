package sc;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplinkra.iot.devices.hub.impl.AudioFile;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AlertSoundPlaylist.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, AudioFile> f88848a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, String> f88849b = new LinkedHashMap();

    public a() {
        c();
    }

    @Nullable
    private AudioFile b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (AudioFile audioFile : f88848a.values()) {
            if (audioFile.getId().equalsIgnoreCase(str)) {
                return audioFile;
            }
        }
        return null;
    }

    private void c() {
        AudioFile audioFile = new AudioFile();
        audioFile.setName("TV Comedy");
        audioFile.setId("file_0");
        audioFile.setLength(8);
        audioFile.setType("builtIn");
        AudioFile audioFile2 = new AudioFile();
        audioFile2.setName("Get Out");
        audioFile2.setId("file_1");
        audioFile2.setLength(5);
        audioFile2.setType("builtIn");
        AudioFile audioFile3 = new AudioFile();
        audioFile3.setName("Dog bark");
        audioFile3.setId("file_2");
        audioFile3.setLength(29);
        audioFile3.setType("builtIn");
        AudioFile audioFile4 = new AudioFile();
        audioFile4.setName("Police Whistle");
        audioFile4.setId("file_3");
        audioFile4.setLength(31);
        audioFile4.setType("builtIn");
        Map<String, AudioFile> map = f88848a;
        map.put(audioFile.getName(), audioFile);
        Map<String, String> map2 = f88849b;
        map2.put(audioFile.getName(), audioFile.getId());
        map.put(audioFile2.getName(), audioFile2);
        map2.put(audioFile2.getName(), audioFile2.getId());
        map.put(audioFile3.getName(), audioFile3);
        map2.put(audioFile3.getName(), audioFile3.getId());
    }

    @Nullable
    public AudioFile a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        AudioFile audioFile = f88848a.get(str);
        return audioFile != null ? audioFile : b(f88849b.get(str));
    }

    public void d(List<AudioFile> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (AudioFile audioFile : list) {
            f88848a.put(audioFile.getName(), audioFile);
        }
    }
}
