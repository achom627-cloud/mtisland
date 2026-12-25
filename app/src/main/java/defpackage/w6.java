package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ u10 Z;
    public final /* synthetic */ float a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w6(u10 u10Var, float f, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = u10Var;
        this.a0 = f;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((w6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((w6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((w6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        float f = this.a0;
        u10 u10Var = this.Z;
        switch (i) {
            case 0:
                return new w6((x6) u10Var, f, rp1Var, 0);
            case 1:
                return new w6((x6) u10Var, f, rp1Var, 1);
            default:
                return new w6((j7) u10Var, f, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        float f = this.a0;
        u10 u10Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                x6 x6Var = (x6) u10Var;
                f89.g(x6Var.e.m().a, false, true, new n41(f, x6Var.w, 3));
                break;
            case 1:
                fy9.e(obj);
                x6 x6Var2 = (x6) u10Var;
                f89.g(x6Var2.e.m().a, false, true, new n41(f, x6Var2.w, 2));
                break;
            default:
                fy9.e(obj);
                j7 j7Var = (j7) u10Var;
                MIRepository mIRepository = j7Var.e;
                f89.g(mIRepository.m().a, false, true, new n41(f, j7Var.w, 4));
                f89.g(mIRepository.p().a, false, true, new n41(f, j7Var.w, 11));
                break;
        }
        return mm7Var;
    }
}
