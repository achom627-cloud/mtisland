package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z89 {
    public static final z89 f = new z89(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public z89(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static z89 b() {
        return new z89(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iT;
        int iU;
        int iT2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iE = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = i4 << 3;
                        kz8 kz8Var = (kz8) this.c[i2];
                        int iT3 = vp.T(i6);
                        int iE2 = kz8Var.e();
                        iE = zi8.e(iE2, iE2, iT3, iE);
                    } else if (i5 == 3) {
                        int iT4 = vp.T(i4 << 3);
                        iT = iT4 + iT4;
                        iU = ((z89) this.c[i2]).a();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(new z39());
                        }
                        ((Integer) this.c[i2]).getClass();
                        iT2 = vp.T(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iT2 = vp.T(i4 << 3) + 8;
                }
                iE = iT2 + iE;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.c[i2]).longValue();
                iT = vp.T(i7);
                iU = vp.U(jLongValue);
            }
            iE = iU + iT + iE;
        }
        this.d = iE;
        return iE;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            b66.b();
            return;
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(zw7 zw7Var) throws ae1 {
        vp vpVar = (vp) zw7Var.V;
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    vpVar.P(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    vpVar.C(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    kz8 kz8Var = (kz8) obj;
                    vpVar.N((i3 << 3) | 2);
                    vpVar.N(kz8Var.e());
                    kz8Var.j(vpVar);
                } else if (i4 == 3) {
                    vpVar.K(i3, 3);
                    ((z89) obj).d(zw7Var);
                    vpVar.K(i3, 4);
                } else {
                    if (i4 != 5) {
                        e83.r(new z39());
                        return;
                    }
                    vpVar.A(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof z89)) {
            z89 z89Var = (z89) obj;
            int i = this.a;
            if (i == z89Var.a) {
                int[] iArr = this.b;
                int[] iArr2 = z89Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (iArr[i2] == iArr2[i2]) {
                    }
                }
                Object[] objArr = this.c;
                Object[] objArr2 = z89Var.c;
                int i3 = this.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (objArr[i4].equals(objArr2[i4])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
