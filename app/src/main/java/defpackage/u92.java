package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u92 implements y15 {
    public final ug5 U;
    public final vd5 V;
    public final d64 W;

    public u92(ug5 ug5Var, vd5 vd5Var, d64 d64Var) {
        this.U = ug5Var;
        this.V = vd5Var;
        this.W = d64Var;
    }

    @Override // defpackage.y15
    public final long S(int i, long j, long j2) {
        if (i != 2) {
            return 0L;
        }
        if (Float.intBitsToFloat((int) (this.V == vd5.V ? j2 >> 32 : 4294967295L & j2)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // defpackage.y15
    public final Object l0(long j, long j2, rp1 rp1Var) {
        return new ns7(this.V == vd5.U ? ns7.a(j2, 0.0f, 0.0f, 2) : ns7.a(j2, 0.0f, 0.0f, 1));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009a  */
    @Override // defpackage.y15
    public final long u0(int i, long j) {
        float fIntBitsToFloat;
        if (i != 1) {
            return 0L;
        }
        ug5 ug5Var = this.U;
        ng5 ng5Var = ug5Var.d;
        ha2 ha2Var = ug5Var.k;
        ng5 ng5Var2 = ug5Var.d;
        if (Math.abs(((fi5) ng5Var.Y).i()) <= 1.0E-6d) {
            return 0L;
        }
        vd5 vd5Var = this.V;
        vd5 vd5Var2 = vd5.V;
        if (Math.abs(Float.intBitsToFloat((int) (vd5Var == vd5Var2 ? j >> 32 : j & 4294967295L))) <= 0.0f) {
            return 0L;
        }
        lg5 lg5VarL = ug5Var.l();
        float fI = ((fi5) ng5Var2.Y).i() * ug5Var.n();
        float f = ((lg5VarL.b + lg5VarL.c) * (-Math.signum(((fi5) ng5Var2.Y).i()))) + fI;
        if (((fi5) ng5Var2.Y).i() > 0.0f) {
            fI = f;
            f = fI;
        }
        float fB = xu9.b(Float.intBitsToFloat((int) (vd5Var == vd5Var2 ? j >> 32 : j & 4294967295L)), fI, f);
        if (vd5Var != vd5Var2) {
            fIntBitsToFloat = -ha2Var.e(-fB);
        } else {
            if (this.W == d64.V) {
                fIntBitsToFloat = ha2Var.e(fB);
            } else {
                fIntBitsToFloat = -ha2Var.e(-fB);
            }
        }
        float fIntBitsToFloat2 = vd5Var == vd5Var2 ? fIntBitsToFloat : Float.intBitsToFloat((int) (j >> 32));
        if (vd5Var != vd5.U) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
    }
}
