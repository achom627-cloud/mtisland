package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rz5 {
    public static final qz5 U = new qz5();
    public static final t0 V;

    static {
        Integer num = q04.a;
        V = (num == null || num.intValue() >= 34) ? new pm5() : new fy2();
    }

    public abstract int a(int i);

    public boolean b() {
        return a(1) != 0;
    }

    public float c() {
        return a(24) / 1.6777216E7f;
    }

    public abstract int d();

    public int e(int i) {
        return f(0, i);
    }

    public int f(int i, int i2) {
        int iD;
        int i3;
        int iA;
        if (i2 <= i) {
            ev2.g("Random range is empty: [" + Integer.valueOf(i) + ", " + Integer.valueOf(i2) + ").");
            return 0;
        }
        int i4 = i2 - i;
        if (i4 > 0 || i4 == Integer.MIN_VALUE) {
            if (((-i4) & i4) == i4) {
                iA = a(31 - Integer.numberOfLeadingZeros(i4));
            } else {
                do {
                    iD = d() >>> 1;
                    i3 = iD % i4;
                } while ((i4 - 1) + (iD - i3) < 0);
                iA = i3;
            }
            return i + iA;
        }
        while (true) {
            int iD2 = d();
            if (i <= iD2 && iD2 < i2) {
                return iD2;
            }
        }
    }

    public long g() {
        return (((long) d()) << 32) + ((long) d());
    }

    public long h() {
        return i();
    }

    public long i() {
        long jG;
        long j;
        do {
            jG = g() >>> 1;
            j = jG % 1000;
        } while ((jG - j) + 999 < 0);
        return j;
    }
}
