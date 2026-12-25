package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o10 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ u10 Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o10(u10 u10Var, boolean z, long j, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.Z = u10Var;
        this.b0 = z;
        this.a0 = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((o10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((o10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((o10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new o10(this.Z, this.b0, this.a0, rp1Var);
            case 1:
                return new o10(this.Z, this.a0, this.b0, rp1Var, 1);
            default:
                return new o10(this.Z, this.a0, this.b0, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        u10 u10Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                g77 g77Var = k21.h1;
                k21 k21VarA = v90.a();
                t41 t41VarM = u10Var.e.m();
                long j = u10Var.w;
                long j2 = this.a0;
                if (!this.b0) {
                    c86 c86Var = t41VarM.a;
                    c86 c86Var2 = t41VarM.a;
                    f89.g(c86Var, false, true, new gn0(2, j2, j));
                    long j3 = u10Var.w;
                    jq3 jq3Var = k21VarA.a1;
                    jq3Var.getClass();
                    f89.g(c86Var2, false, true, new o41(t41VarM, jq3Var, j3, 1));
                    f89.g(c86Var2, false, true, new n41(k21VarA.Y0, u10Var.w, 1));
                } else {
                    c86 c86Var3 = t41VarM.a;
                    c86 c86Var4 = t41VarM.a;
                    f89.g(c86Var3, false, true, new gn0(3, j2, j));
                    long j4 = u10Var.w;
                    jq3 jq3Var2 = k21VarA.Z0;
                    jq3Var2.getClass();
                    f89.g(c86Var4, false, true, new o41(t41VarM, jq3Var2, j4, 0));
                    f89.g(c86Var4, false, true, new n41(k21VarA.X0, u10Var.w, 0));
                }
                break;
            case 1:
                fy9.e(obj);
                boolean z = ((n31) u10Var.o.U.getValue()).b;
                MIRepository mIRepository = u10Var.e;
                if (!z) {
                    f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.b0, u10Var.w, 8));
                } else {
                    f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.b0, u10Var.w, 2));
                }
                break;
            default:
                fy9.e(obj);
                boolean z2 = ((n31) u10Var.o.U.getValue()).b;
                MIRepository mIRepository2 = u10Var.e;
                if (!z2) {
                    f89.g(mIRepository2.m().a, false, true, new g41(this.a0, this.b0, u10Var.w, 1));
                } else {
                    f89.g(mIRepository2.m().a, false, true, new g41(this.a0, this.b0, u10Var.w, 0));
                }
                break;
        }
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o10(u10 u10Var, long j, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = u10Var;
        this.a0 = j;
        this.b0 = z;
    }
}
