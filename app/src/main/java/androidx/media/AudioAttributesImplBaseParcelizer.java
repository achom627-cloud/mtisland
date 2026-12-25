package androidx.media;

import defpackage.vs7;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(vs7 vs7Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = 0;
        audioAttributesImplBase.b = 0;
        audioAttributesImplBase.c = 0;
        audioAttributesImplBase.d = -1;
        audioAttributesImplBase.a = vs7Var.f(0, 1);
        audioAttributesImplBase.b = vs7Var.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = vs7Var.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = vs7Var.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, vs7 vs7Var) {
        vs7Var.getClass();
        vs7Var.j(audioAttributesImplBase.a, 1);
        vs7Var.j(audioAttributesImplBase.b, 2);
        vs7Var.j(audioAttributesImplBase.c, 3);
        vs7Var.j(audioAttributesImplBase.d, 4);
    }
}
