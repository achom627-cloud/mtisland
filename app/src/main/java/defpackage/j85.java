package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j85 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ m85 a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j85(m85 m85Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = m85Var;
        this.b0 = z;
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((j85) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.b0;
        m85 m85Var = this.a0;
        switch (i) {
            case 0:
                return new j85(m85Var, z, rp1Var, 0);
            case 1:
                return new j85(m85Var, z, rp1Var, 1);
            case 2:
                return new j85(m85Var, z, rp1Var, 2);
            case 3:
                return new j85(m85Var, z, rp1Var, 3);
            case 4:
                return new j85(m85Var, z, rp1Var, 4);
            default:
                return new j85(m85Var, z, rp1Var, 5);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.b0;
        m85 m85Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    d12 d12Var = m85Var.c;
                    this.Z = 1;
                    return d12Var.f(z, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    d12 d12Var2 = m85Var.c;
                    this.Z = 1;
                    return d12Var2.g(z, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1 || i4 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                if (oz3.d(m85Var.q.U.getValue(), Boolean.TRUE) || !z) {
                    d12 d12Var3 = m85Var.c;
                    this.Z = 1;
                    if (d12Var3.q(z, this) != hr1Var) {
                        return mm7Var;
                    }
                } else {
                    dq6 dq6Var = m85Var.h;
                    jl7 jl7Var = new jl7("unlock_pro/");
                    this.Z = 2;
                    if (dq6Var.b(jl7Var, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    d12 d12Var4 = m85Var.c;
                    this.Z = 1;
                    return d12Var4.z(z, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    d12 d12Var5 = m85Var.c;
                    this.Z = 1;
                    return d12Var5.v(z, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    d12 d12Var6 = m85Var.c;
                    this.Z = 1;
                    return d12Var6.A(z, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i7 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
