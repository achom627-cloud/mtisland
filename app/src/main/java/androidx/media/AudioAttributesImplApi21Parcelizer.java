package androidx.media;

import android.media.AudioAttributes;
import defpackage.vs7;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(vs7 vs7Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) vs7Var.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = vs7Var.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, vs7 vs7Var) {
        vs7Var.getClass();
        vs7Var.k(audioAttributesImplApi21.a, 1);
        vs7Var.j(audioAttributesImplApi21.b, 2);
    }
}
