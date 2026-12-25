package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ls implements ks, ms {
    public final float U;
    public final boolean V;
    public final ev2 W;
    public final float X;

    public ls(float f, boolean z, ev2 ev2Var) {
        this.U = f;
        this.V = z;
        this.W = ev2Var;
        this.X = f;
    }

    @Override // defpackage.ks, defpackage.ms
    public final float b() {
        return this.X;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls)) {
            return false;
        }
        ls lsVar = (ls) obj;
        return ch2.b(this.U, lsVar.U) && this.V == lsVar.V && oz3.d(this.W, lsVar.W);
    }

    public final int hashCode() {
        int iG = kq5.g(Float.hashCode(this.U) * 31, 31, this.V);
        ev2 ev2Var = this.W;
        return iG + (ev2Var == null ? 0 : ev2Var.hashCode());
    }

    @Override // defpackage.ks
    public final void k(dc2 dc2Var, int i, int[] iArr, d64 d64Var, int[] iArr2) {
        int i2;
        int iRound;
        if (iArr.length == 0) {
            return;
        }
        int iW = dc2Var.W(this.U);
        boolean z = this.V && d64Var == d64.V;
        if (z) {
            int length = iArr.length;
            int i3 = 0;
            int iMin = 0;
            int i4 = 0;
            while (i3 < length) {
                int iMax = Math.max(0, i - iArr[i3]);
                iArr2[i4] = iMax;
                iMin = Math.min(iW, iMax);
                i = iArr2[i4] - iMin;
                i3++;
                i4++;
            }
            i2 = i + iMin;
        } else {
            int length2 = iArr.length;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i5 < length2) {
                int i9 = iArr[i5];
                int iMin2 = Math.min(i6, i - i9);
                iArr2[i8] = iMin2;
                int iMin3 = Math.min(iW, (i - iMin2) - i9);
                int i10 = iArr2[i8] + i9 + iMin3;
                i5++;
                i7 = iMin3;
                i6 = i10;
                i8++;
            }
            i2 = i - (i6 - i7);
        }
        ev2 ev2Var = this.W;
        if (ev2Var == null || i2 <= 0) {
            return;
        }
        int i11 = ev2Var.U;
        d64 d64Var2 = d64.U;
        switch (i11) {
            case 1:
                iRound = Math.round((1.0f + (d64Var == d64Var2 ? 1.0f : (-1.0f) * 1.0f)) * ((i2 + 0) / 2.0f));
                break;
            default:
                iRound = Math.round((1.0f + (d64Var != d64Var2 ? 1.0f : -1.0f)) * (i2 / 2.0f));
                break;
        }
        if (z) {
            iRound -= i2;
        }
        if (iRound != 0) {
            int length3 = iArr2.length;
            for (int i12 = 0; i12 < length3; i12++) {
                iArr2[i12] = iArr2[i12] + iRound;
            }
        }
    }

    @Override // defpackage.ms
    public final void m(dc2 dc2Var, int i, int[] iArr, int[] iArr2) {
        k(dc2Var, i, iArr, d64.U, iArr2);
    }

    public final String toString() {
        return (this.V ? "" : "Absolute") + "Arrangement#spacedAligned(" + ch2.c(this.U) + ", " + this.W + ")";
    }
}
