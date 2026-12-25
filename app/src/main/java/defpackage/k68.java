package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k68 extends l68 {
    public final byte[] W;
    public final int X;

    public k68(int i, byte[] bArr) {
        l68.k(0, i, bArr.length);
        this.W = bArr;
        this.X = i;
    }

    @Override // defpackage.l68
    public final int b() {
        return this.X;
    }

    @Override // defpackage.l68
    public final l68 c(int i) {
        int iK = l68.k(0, i, this.X);
        return iK == 0 ? l68.V : new k68(iK, this.W);
    }

    @Override // defpackage.l68
    public final void e(int i, byte[] bArr) {
        System.arraycopy(this.W, 0, bArr, 0, i);
    }

    @Override // defpackage.l68
    public final void h(vp vpVar) {
        vpVar.Q(this.X, this.W);
    }

    @Override // defpackage.l68
    public final boolean i(l68 l68Var) {
        boolean z = l68Var instanceof m68;
        if (!z && !(l68Var instanceof k68)) {
            return l68Var.i(this);
        }
        int iB = l68Var.b();
        int i = this.X;
        if (i > iB) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i).length());
            sb.append("Length too large: ");
            sb.append(i);
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i <= l68Var.b()) {
            byte[] bArr = this.W;
            if (z) {
                return l68.l(bArr, ((m68) l68Var).W, i);
            }
            return l68Var instanceof k68 ? l68.l(bArr, ((k68) l68Var).W, i) : l68Var.c(i).equals(c(i));
        }
        int iB2 = l68Var.b();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 27 + String.valueOf(iB2).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(iB2);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zb0(this.X, this.W);
    }

    @Override // defpackage.l68
    public final int j(int i, int i2) {
        return i78.a(this.W, i, i2);
    }
}
