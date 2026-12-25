package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mc4 extends cu7 {
    public final lx4 b;

    public mc4() {
        lx4 lx4Var = kx3.a;
        this.b = new lx4();
    }

    @Override // defpackage.cu7
    public final void d() {
        lx4 lx4Var = this.b;
        int[] iArr = lx4Var.b;
        Object[] objArr = lx4Var.c;
        long[] jArr = lx4Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        yx4 yx4Var = (yx4) objArr[i4];
                        Object[] objArr2 = yx4Var.a;
                        int i6 = yx4Var.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            lc4 lc4Var = (lc4) objArr2[i7];
                            xl0 xl0Var = lc4Var.d;
                            if (xl0Var != null) {
                                xl0Var.cancel();
                            }
                            lc4Var.d = null;
                            dl4 dl4Var = (dl4) lc4Var.a.U;
                            dl4Var.V = true;
                            dl4Var.U = false;
                            dl4Var.a();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
