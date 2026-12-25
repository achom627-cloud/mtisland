package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jc3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ qc3 Z;
    public final /* synthetic */ y31 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc3(qc3 qc3Var, y31 y31Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = qc3Var;
        this.a0 = y31Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((jc3) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((jc3) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        y31 y31Var = this.a0;
        qc3 qc3Var = this.Z;
        switch (i) {
            case 0:
                return new jc3(qc3Var, y31Var, rp1Var, 0);
            default:
                return new jc3(qc3Var, y31Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        y31 y31Var = this.a0;
        qc3 qc3Var = this.Z;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                fy9.e(obj);
                MIRepository mIRepository = qc3Var.c;
                k21 k21VarE = qc3.e(qc3Var, y31Var);
                if (k21VarE != null) {
                    t41 t41VarM = mIRepository.m();
                    int i2 = k21VarE.b;
                    j21 j21Var = qc3Var.h;
                    t41VarM.getClass();
                    j21Var.getClass();
                    k21 k21Var = (k21) f89.g(t41VarM.a, true, true, new j41(i2, t41VarM, j21Var, 0));
                    if (k21Var != null) {
                        mIRepository.m().c0(k21.a(k21VarE, k21Var.b, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -3, -1, -1, 32767));
                        mIRepository.m().c0(k21.a(k21Var, k21VarE.b, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -3, -1, -1, 32767));
                    }
                }
                break;
            default:
                fy9.e(obj);
                MIRepository mIRepository2 = qc3Var.c;
                k21 k21VarE2 = qc3.e(qc3Var, y31Var);
                if (k21VarE2 != null) {
                    t41 t41VarM2 = mIRepository2.m();
                    int i3 = k21VarE2.b;
                    j21 j21Var2 = qc3Var.h;
                    t41VarM2.getClass();
                    j21Var2.getClass();
                    k21 k21Var2 = (k21) f89.g(t41VarM2.a, true, true, new j41(i3, t41VarM2, j21Var2, 2));
                    if (k21Var2 != null) {
                        mIRepository2.m().c0(k21.a(k21VarE2, k21Var2.b, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -3, -1, -1, 32767));
                        mIRepository2.m().c0(k21.a(k21Var2, k21VarE2.b, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -3, -1, -1, 32767));
                    }
                }
                break;
        }
        return mm7Var;
    }
}
