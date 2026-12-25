package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m68 extends l68 {
    public final byte[] W;

    public m68(byte[] bArr) {
        bArr.getClass();
        this.W = bArr;
    }

    @Override // defpackage.l68
    public final int b() {
        return this.W.length;
    }

    @Override // defpackage.l68
    public final l68 c(int i) {
        byte[] bArr = this.W;
        int iK = l68.k(0, i, bArr.length);
        return iK == 0 ? l68.V : new k68(iK, bArr);
    }

    @Override // defpackage.l68
    public final void e(int i, byte[] bArr) {
        System.arraycopy(this.W, 0, bArr, 0, i);
    }

    @Override // defpackage.l68
    public final void h(vp vpVar) {
        byte[] bArr = this.W;
        vpVar.Q(bArr.length, bArr);
    }

    @Override // defpackage.l68
    public final boolean i(l68 l68Var) {
        boolean z = l68Var instanceof m68;
        byte[] bArr = this.W;
        if (z) {
            return Arrays.equals(bArr, ((m68) l68Var).W);
        }
        boolean z2 = l68Var instanceof k68;
        if (!z2) {
            return l68Var.i(this);
        }
        k68 k68Var = (k68) l68Var;
        int i = k68Var.X;
        int length = bArr.length;
        if (length > i) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= i) {
            if (z) {
                return l68.l(bArr, ((m68) l68Var).W, length);
            }
            return z2 ? l68.l(bArr, k68Var.W, length) : l68Var.c(length).equals(c(length));
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(i).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(i);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte[] bArr = this.W;
        return new zb0(bArr.length, bArr);
    }

    @Override // defpackage.l68
    public final int j(int i, int i2) {
        return i78.a(this.W, i, i2);
    }
}
