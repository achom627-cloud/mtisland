package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ j7 Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7(j7 j7Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = j7Var;
        this.a0 = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((h7) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((h7) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((h7) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.a0;
        j7 j7Var = this.Z;
        switch (i) {
            case 0:
                return new h7(j7Var, z, rp1Var, 0);
            case 1:
                return new h7(j7Var, z, rp1Var, 1);
            default:
                return new h7(j7Var, z, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.a0;
        j7 j7Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                j7Var.p(z);
                break;
            case 1:
                fy9.e(obj);
                MIRepository mIRepository = j7Var.e;
                f89.g(mIRepository.m().a, false, true, new i41(12, j7Var.w, z));
                f89.g(mIRepository.p().a, false, true, new i41(18, j7Var.w, z));
                break;
            default:
                fy9.e(obj);
                MIRepository mIRepository2 = j7Var.e;
                mIRepository2.m().j0(j7Var.w, z);
                f89.g(mIRepository2.p().a, false, true, new i41(17, j7Var.w, z));
                break;
        }
        return mm7Var;
    }
}
