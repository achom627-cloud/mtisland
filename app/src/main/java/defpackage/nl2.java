package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nl2 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ cu7 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl2(long j, rp1 rp1Var, sl2 sl2Var, boolean z, boolean z2) {
        super(2, rp1Var);
        this.b0 = z;
        this.d0 = sl2Var;
        this.c0 = z2;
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
                break;
            case 1:
                break;
        }
        return ((nl2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        cu7 cu7Var = this.d0;
        switch (i) {
            case 0:
                boolean z = this.c0;
                return new nl2(this.a0, rp1Var, (sl2) cu7Var, this.b0, z);
            case 1:
                return new nl2((av2) cu7Var, this.a0, this.b0, this.c0, rp1Var);
            default:
                return new nl2((m85) cu7Var, this.b0, this.a0, this.c0, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        cu7 cu7Var = this.d0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                sl2 sl2Var = (sl2) cu7Var;
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                boolean z = this.b0;
                boolean z2 = this.c0;
                if (!z && !oz3.d(sl2Var.d.U.getValue(), Boolean.TRUE) && z2) {
                    int iIntValue = ((Number) sl2Var.i.U.getValue()).intValue();
                    float f = gn1.a;
                    if (iIntValue >= 2) {
                        dq6 dq6Var = sl2Var.e;
                        jl7 jl7Var = new jl7("unlock_pro/");
                        this.Z = 1;
                        return dq6Var.b(jl7Var, this) == hr1Var ? hr1Var : mm7Var;
                    }
                }
                f89.g(sl2Var.b.m().a, false, true, new i41(14, this.a0, z2));
                return mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                av2 av2Var = (av2) cu7Var;
                s62 s62Var = av2Var.b;
                rv2 rv2Var = av2Var.i;
                this.Z = 1;
                return s62Var.i(this.a0, this.b0, this.c0, rv2Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    d12 d12Var = ((m85) cu7Var).c;
                    this.Z = 1;
                    return d12Var.j(this.b0, this.a0, this.c0, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl2(av2 av2Var, long j, boolean z, boolean z2, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = av2Var;
        this.a0 = j;
        this.b0 = z;
        this.c0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl2(m85 m85Var, boolean z, long j, boolean z2, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = m85Var;
        this.b0 = z;
        this.a0 = j;
        this.c0 = z2;
    }
}
