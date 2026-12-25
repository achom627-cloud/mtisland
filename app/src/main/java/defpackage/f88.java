package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f88 {
    public static final f88 f = new f88(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public f88(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public final void a(th7 th7Var) throws ae1 {
        vp vpVar = (vp) th7Var.V;
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    vpVar.y(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    vpVar.z(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    l68 l68Var = (l68) obj;
                    vpVar.I((i3 << 3) | 2);
                    vpVar.I(l68Var.b());
                    l68Var.h(vpVar);
                } else if (i4 == 3) {
                    vpVar.t(i3, 3);
                    ((f88) obj).a(th7Var);
                    vpVar.t(i3, 4);
                } else {
                    if (i4 != 5) {
                        e83.r(new k78());
                        return;
                    }
                    vpVar.x(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final int b() {
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iNumberOfLeadingZeros3;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.c[i3]).getClass();
                    iNumberOfLeadingZeros3 = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    l68 l68Var = (l68) this.c[i3];
                    int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i7) * 9;
                    int iB = l68Var.b();
                    iNumberOfLeadingZeros3 = ((352 - iNumberOfLeadingZeros4) >>> 6) + (hi0.a(iB, 9, 352) >>> 6) + iB;
                } else if (i6 == 3) {
                    int iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i5 << 3) * 9;
                    iNumberOfLeadingZeros2 = ((f88) this.c[i3]).b();
                    int i8 = (352 - iNumberOfLeadingZeros5) >>> 6;
                    iNumberOfLeadingZeros = i8 + i8;
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new k78());
                    }
                    ((Integer) this.c[i3]).getClass();
                    iNumberOfLeadingZeros3 = ((352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6) + 4;
                }
                i2 = iNumberOfLeadingZeros3 + i2;
            } else {
                long jLongValue = ((Long) this.c[i3]).longValue();
                iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i5 << 3) * 9)) >>> 6;
                iNumberOfLeadingZeros2 = (640 - (Long.numberOfLeadingZeros(jLongValue) * 9)) >>> 6;
            }
            iNumberOfLeadingZeros3 = iNumberOfLeadingZeros + iNumberOfLeadingZeros2;
            i2 = iNumberOfLeadingZeros3 + i2;
        }
        this.d = i2;
        return i2;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            b66.b();
            return;
        }
        d(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(int i) {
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
        if (obj != null && (obj instanceof f88)) {
            f88 f88Var = (f88) obj;
            int i = this.a;
            if (i == f88Var.a) {
                int[] iArr = this.b;
                int[] iArr2 = f88Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (iArr[i2] == iArr2[i2]) {
                    }
                }
                Object[] objArr = this.c;
                Object[] objArr2 = f88Var.c;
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
