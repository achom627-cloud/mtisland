package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r44 implements sk2 {
    public final q44 a;

    public r44(q44 q44Var) {
        this.a = q44Var;
    }

    @Override // defpackage.sk2, defpackage.yl
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final dc5 a(oj7 oj7Var) {
        int[] iArr;
        Object[] objArr;
        q44 q44Var = this.a;
        lx4 lx4Var = q44Var.b;
        kx4 kx4Var = new kx4(lx4Var.e + 2);
        lx4 lx4Var2 = new lx4(lx4Var.e);
        int[] iArr2 = lx4Var.b;
        Object[] objArr2 = lx4Var.c;
        long[] jArr = lx4Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8;
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr2[i5];
                            p44 p44Var = (p44) objArr2[i5];
                            kx4Var.a(i6);
                            lx4Var2.i(i6, new is7((hm) oj7Var.a.n(p44Var.a), p44Var.b));
                        }
                        j >>= i2;
                        i4++;
                        i2 = i2;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i3 != i2) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i == length) {
                    break;
                }
                i++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!lx4Var.a(0)) {
            int i7 = kx4Var.b;
            if (i7 < 0) {
                ev2.j("Index must be between 0 and size");
                return null;
            }
            kx4Var.b(i7 + 1);
            int[] iArr3 = kx4Var.a;
            int i8 = kx4Var.b;
            if (i8 != 0) {
                bt.j(1, 0, i8, iArr3, iArr3);
            }
            iArr3[0] = 0;
            kx4Var.b++;
        }
        if (!lx4Var.a(q44Var.a)) {
            kx4Var.a(q44Var.a);
        }
        int i9 = kx4Var.b;
        if (i9 != 0) {
            int[] iArr4 = kx4Var.a;
            iArr4.getClass();
            Arrays.sort(iArr4, 0, i9);
        }
        return new dc5(kx4Var, lx4Var2, q44Var.a, nm2.d);
    }
}
