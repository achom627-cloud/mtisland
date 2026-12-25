package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mj3 implements jb5 {
    public long U;
    public Object V;

    public /* synthetic */ mj3(long j, Object obj) {
        this.V = obj;
        this.U = j;
    }

    public static long a(mj3 mj3Var, long j, float f) {
        long jH = p95.h(mj3Var.U, j);
        mj3Var.U = jH;
        float fD = ((vd5) mj3Var.V) == null ? p95.d(jH) : Math.abs(mj3Var.b(jH));
        if (fD <= 0.0f || fD < f) {
            return 9205357640488583168L;
        }
        vd5 vd5Var = (vd5) mj3Var.V;
        long j2 = mj3Var.U;
        if (vd5Var == null) {
            return p95.g(mj3Var.U, p95.i(f, p95.b(p95.d(j2), j2)));
        }
        float fB = mj3Var.b(j2) - (Math.signum(mj3Var.b(mj3Var.U)) * f);
        long j3 = mj3Var.U;
        vd5 vd5Var2 = (vd5) mj3Var.V;
        vd5 vd5Var3 = vd5.V;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (vd5Var2 == vd5Var3 ? j3 & 4294967295L : j3 >> 32));
        if (((vd5) mj3Var.V) == vd5Var3) {
            return (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fB)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
    }

    public float b(long j) {
        return Float.intBitsToFloat((int) (((vd5) this.V) == vd5.V ? j >> 32 : j & 4294967295L));
    }

    public gj3 c() {
        oj ojVar = new oj(2);
        while (true) {
            String strW = ((s90) this.V).W(this.U);
            this.U -= (long) strW.length();
            if (strW.length() == 0) {
                return ojVar.b();
            }
            int iD = r27.D(strW, ':', 1, 4);
            if (iD != -1) {
                a69.c(ojVar, strW.substring(0, iD), strW.substring(iD + 1));
            } else if (strW.charAt(0) == ':') {
                a69.c(ojVar, "", strW.substring(1));
            } else {
                a69.c(ojVar, "", strW);
            }
        }
    }

    @Override // defpackage.jb5
    public void o(Exception exc) {
        i58 i58Var = (i58) this.V;
        ((AtomicLong) i58Var.V).set(this.U);
    }

    public /* synthetic */ mj3(vd5 vd5Var) {
        this(0L, vd5Var);
    }
}
