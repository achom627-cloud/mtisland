package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p65 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public /* synthetic */ Object a0;
    public u13 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p65(u13 u13Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = u13Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((p65) v((rp1) obj2, (u13) obj)).x(mm7Var);
            default:
                return ((p65) v((rp1) obj2, obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                p65 p65Var = new p65(2, rp1Var);
                p65Var.a0 = obj;
                return p65Var;
            default:
                p65 p65Var2 = new p65(this.b0, rp1Var);
                p65Var2.a0 = obj;
                return p65Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object g66Var;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        rp1 rp1Var = null;
        switch (i) {
            case 0:
                u13 u13Var = (u13) this.a0;
                int i2 = this.Z;
                int i3 = 2;
                try {
                    if (i2 == 0) {
                        fy9.e(obj);
                        rv7 rv7Var = rv7.a;
                        this.a0 = null;
                        this.b0 = u13Var;
                        this.Z = 1;
                        da2 da2Var = af2.a;
                        obj = t7a.g(o92.W, new xi5(i3, rp1Var), this);
                        if (obj == hr1Var) {
                        }
                        return hr1Var;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u13Var = this.b0;
                    fy9.e(obj);
                    g66Var = (List) obj;
                    break;
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                if (g66Var instanceof g66) {
                    g66Var = kr2.U;
                }
                this.a0 = null;
                this.b0 = null;
                this.Z = 2;
                if (u13Var.b(g66Var, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                Object obj2 = this.a0;
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                u13 u13Var2 = this.b0;
                this.a0 = null;
                this.Z = 1;
                return u13Var2.b(obj2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    public /* synthetic */ p65(int i, rp1 rp1Var) {
        super(i, rp1Var);
    }
}
