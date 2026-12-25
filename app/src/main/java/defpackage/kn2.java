package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kn2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ ln2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn2(ln2 ln2Var, int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = ln2Var;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((kn2) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 1:
                return ((kn2) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                return ((kn2) v(rp1Var, gr1Var)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        ln2 ln2Var = this.a0;
        switch (i) {
            case 0:
                return new kn2(ln2Var, this.Z, rp1Var);
            case 1:
                return new kn2(ln2Var, rp1Var, 1);
            default:
                return new kn2(ln2Var, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        ln2 ln2Var = this.a0;
        switch (i) {
            case 0:
                fy9.e(obj);
                ln2Var.d.r().b(new ff1(this.Z, 1));
                return mm7Var;
            case 1:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var = ln2Var.f;
                    List list = rd2.b;
                    jl7 jl7Var = new jl7(rd2.c(-16777216));
                    this.Z = 1;
                    if (dq6Var.b(jl7Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var2 = ln2Var.f;
                    jl7 jl7Var2 = new jl7("unlock_pro/");
                    this.Z = 1;
                    if (dq6Var2.b(jl7Var2, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kn2(ln2 ln2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = ln2Var;
    }
}
