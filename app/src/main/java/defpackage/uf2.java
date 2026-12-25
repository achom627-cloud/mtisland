package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uf2 {
    public static final String a;
    public static final String b;
    public static final String[] c;
    public static final String[] d;
    public static final String[] e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final float m;

    static {
        String str = ay0.a;
        a = uq1.k(str, (String) ok7.s.getValue());
        b = uq1.k(str, (String) ok7.a.getValue());
        String[] strArr = new String[3];
        for (int i2 = 0; i2 < 3; i2++) {
            strArr[i2] = kq5.n("in_a", i2);
        }
        c = strArr;
        String[] strArr2 = new String[3];
        for (int i3 = 0; i3 < 3; i3++) {
            strArr2[i3] = kq5.n("in_b", i3);
        }
        d = strArr2;
        String[] strArr3 = new String[3];
        for (int i4 = 0; i4 < 3; i4++) {
            strArr3[i4] = kq5.n("in_c", i4);
        }
        e = strArr3;
        f = 18.0f;
        g = 64.0f;
        h = 14.0f;
        i = 2.0f;
        j = 10.0f;
        k = 40.0f;
        l = 1.6f;
        m = 34.0f;
    }

    public static final float a(float f2, float f3) {
        float f4 = f2 * 123.34f;
        float fFloor = f4 - ((float) Math.floor(f4));
        float f5 = f3 * 456.21f;
        float fFloor2 = f5 - ((float) Math.floor(f5));
        float f6 = ((45.32f + fFloor2) * fFloor2) + ((fFloor + 45.32f) * fFloor);
        float f7 = (fFloor2 + f6) * (fFloor + f6);
        return f7 - ((float) Math.floor(f7));
    }

    public static final float b(float f2, float f3, float f4) {
        float fB = xu9.b((f4 - f2) / (f3 - f2), 0.0f, 1.0f);
        return j33.a(fB, 2.0f, 3.0f, fB * fB);
    }
}
