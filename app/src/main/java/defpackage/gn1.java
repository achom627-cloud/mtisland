package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gn1 {
    public static final float a = 0.31333333f;
    public static final float b = 0.15666667f;
    public static final float c = 2.304348f;
    public static final float d = 0.40661335f;
    public static final float e = 0.06079483f;
    public static final List f = qz8.l(1, 2, 11, 13, 14, 15, 16, 17, 18, 19, 21, 22, 23);

    public static float a(float f2, float f3, float f4) {
        float f5 = f3 - f2;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        return (xu9.b(f4, 0.0f, 1.0f) * f5) + f2;
    }
}
