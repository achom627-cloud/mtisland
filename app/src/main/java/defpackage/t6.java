package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t6 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(boolean z, x6 x6Var, boolean z2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.b0 = x6Var;
        this.a0 = z2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((t6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((t6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        boolean z = this.a0;
        boolean z2 = this.Z;
        switch (i) {
            case 0:
                return new t6(z2, (x6) obj2, z, rp1Var);
            default:
                return new t6(z2, z, (oy4) obj2, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.b0;
        boolean z = this.a0;
        boolean z2 = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                x6 x6Var = (x6) obj2;
                MIRepository mIRepository = x6Var.e;
                if (!z2) {
                    f89.g(mIRepository.m().a, false, true, new i41(7, x6Var.w, z));
                } else {
                    f89.g(mIRepository.m().a, false, true, new i41(4, x6Var.w, z));
                }
                break;
            default:
                fy9.e(obj);
                if (z2 && !z) {
                    ((oy4) obj2).setValue(Boolean.TRUE);
                }
                break;
        }
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(boolean z, boolean z2, oy4 oy4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.a0 = z2;
        this.b0 = oy4Var;
    }
}
