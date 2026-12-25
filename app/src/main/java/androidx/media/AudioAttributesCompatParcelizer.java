package androidx.media;

import defpackage.vs7;
import defpackage.xs7;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(vs7 vs7Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        xs7 xs7VarH = audioAttributesCompat.a;
        if (vs7Var.e(1)) {
            xs7VarH = vs7Var.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) xs7VarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, vs7 vs7Var) {
        vs7Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        vs7Var.i(1);
        vs7Var.l(audioAttributesImpl);
    }
}
