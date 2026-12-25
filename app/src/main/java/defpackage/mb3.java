package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mb3 {
    public static final mb3 g = new mb3(4201, 4096, 1);
    public static final mb3 h = new mb3(1033, 1024, 1);
    public static final mb3 i = new mb3(67, 64, 1);
    public static final mb3 j = new mb3(19, 16, 1);
    public static final mb3 k = new mb3(285, 256, 0);
    public static final mb3 l = new mb3(301, 256, 1);
    public final int[] a;
    public final int[] b;
    public final nb3 c;
    public final int d;
    public final int e;
    public final int f;

    public mb3(int i2, int i3, int i4) {
        this.e = i2;
        this.d = i3;
        this.f = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 *= 2;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new nb3(this, new int[]{0});
    }

    public final int a(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.b;
        return this.a[(iArr[i2] + iArr[i3]) % (this.d - 1)];
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GF(0x");
        sb.append(Integer.toHexString(this.e));
        sb.append(',');
        return kq5.p(sb, this.d, ')');
    }
}
