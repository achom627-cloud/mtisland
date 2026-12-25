package androidx.media;

import android.media.AudioAttributes;
import defpackage.vs7;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(vs7 vs7Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) vs7Var.g(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = vs7Var.f(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, vs7 vs7Var) {
        vs7Var.getClass();
        vs7Var.k(audioAttributesImplApi26.a, 1);
        vs7Var.j(audioAttributesImplApi26.b, 2);
    }
}
