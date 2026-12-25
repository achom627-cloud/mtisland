package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k10 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ long a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k10(rg1 rg1Var, u10 u10Var, long j, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = rg1Var;
        this.c0 = u10Var;
        this.a0 = j;
        this.Z = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((k10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                break;
            default:
                ((k10) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        switch (i) {
            case 0:
                return new k10((rg1) this.b0, (u10) obj2, this.a0, this.Z, rp1Var);
            default:
                long j = this.a0;
                k10 k10Var = new k10(this.Z, (d12) obj2, j, rp1Var);
                k10Var.b0 = obj;
                return k10Var;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.c0;
        switch (i) {
            case 0:
                u10 u10Var = (u10) obj2;
                MIRepository mIRepository = u10Var.e;
                fy9.e(obj);
                switch (((rg1) this.b0).ordinal()) {
                    case 0:
                        f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.Z, u10Var.w, 5));
                        f89.g(mIRepository.p().a, false, true, new g41(this.a0, this.Z, u10Var.w, 12));
                        return mm7Var;
                    case 1:
                        f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.Z, u10Var.w, 9));
                        return mm7Var;
                    case 2:
                        f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.Z, u10Var.w, 4));
                        return mm7Var;
                    case 3:
                        f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.Z, u10Var.w, 11));
                        return mm7Var;
                    case 4:
                        f89.g(mIRepository.m().a, false, true, new gn0(6, this.a0, u10Var.w));
                        return mm7Var;
                    case 5:
                        f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.Z, u10Var.w, 7));
                        return mm7Var;
                    case 6:
                        f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.Z, u10Var.w, 10));
                        return mm7Var;
                    case 7:
                        f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.Z, u10Var.w, 6));
                        return mm7Var;
                    case 8:
                        f89.g(mIRepository.m().a, false, true, new g41(this.a0, this.Z, u10Var.w, 3));
                        return mm7Var;
                    default:
                        ev2.m();
                        return null;
                }
            default:
                dy4 dy4Var = (dy4) this.b0;
                fy9.e(obj);
                ty1 ty1Var = ((d12) obj2).b;
                dy4Var.e(this.Z ? ty1Var.i1 : ty1Var.j1, new Long(this.a0));
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k10(boolean z, d12 d12Var, long j, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.c0 = d12Var;
        this.a0 = j;
    }
}
