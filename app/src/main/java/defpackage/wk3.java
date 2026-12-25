package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wk3 extends ku4 implements kj2 {
    public float i0;
    public ed4 k0;
    public final sf j0 = j2a.b();
    public long l0 = 9205357640488583168L;

    public wk3(float f) {
        this.i0 = f;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        cm0 cm0Var = w64Var.U;
        ed4 ed4Var = this.k0;
        if (ed4Var == null) {
            List listL = qz8.l(new ef1(ef1.b(this.i0 * 0.3f, ef1.f)), new ef1(ef1.b(this.i0 * 0.3f, ef1.g)), new ef1(ef1.b(this.i0 * 0.3f, ef1.h)));
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cm0Var.d() >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L));
            ed4 ed4Var2 = new ed4(listL, null, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
            this.k0 = ed4Var2;
            this.l0 = cm0Var.d();
            ed4Var = ed4Var2;
        } else {
            if (!ht6.a(this.l0, cm0Var.d())) {
                ed4Var = null;
            }
            if (ed4Var == null) {
                List listL2 = qz8.l(new ef1(ef1.b(this.i0 * 0.3f, ef1.f)), new ef1(ef1.b(this.i0 * 0.3f, ef1.g)), new ef1(ef1.b(this.i0 * 0.3f, ef1.h)));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (cm0Var.d() >> 32));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L));
                ed4 ed4Var3 = new ed4(listL2, null, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L));
                this.k0 = ed4Var3;
                this.l0 = cm0Var.d();
                ed4Var = ed4Var3;
            }
        }
        am0 am0VarQ = cm0Var.V.q();
        am0VarQ.p(new x16(0.0f, 0.0f, Float.intBitsToFloat((int) (cm0Var.d() >> 32)), Float.intBitsToFloat((int) (4294967295L & cm0Var.d()))), this.j0);
        w64Var.a();
        lj2.h0(w64Var, ed4Var, 0L, 0L, 0.0f, null, 9, 62);
        am0VarQ.j();
    }
}
