package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n61 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public int Z;
    public final /* synthetic */ p61 a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n61(p61 p61Var, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = p61Var;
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
        }
        return ((n61) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.b0;
        p61 p61Var = this.a0;
        switch (i) {
            case 0:
                return new n61(z, p61Var, rp1Var);
            default:
                return new n61(p61Var, z, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        tz6 tz6Var;
        Object value;
        Object value2;
        if1 if1VarA;
        Integer num;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        p61 p61Var = this.a0;
        boolean z = this.b0;
        switch (i) {
            case 0:
                tz6 tz6Var2 = p61Var.i;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    if (z) {
                        if1 if1Var = (if1) tz6Var2.getValue();
                        if (if1Var.d == null || if1Var.e == null) {
                            dq6 dq6Var = p61Var.f;
                            this.Z = 1;
                            if (dq6Var.b(rl7.a, this) == hr1Var) {
                                return hr1Var;
                            }
                        }
                    }
                    tz6Var = p61Var.j;
                    do {
                        value = tz6Var.getValue();
                    } while (!tz6Var.j(value, l61.a((l61) value, null, z, false, 5)));
                    p61.e(p61Var);
                    return mm7Var;
                }
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                do {
                    value2 = tz6Var2.getValue();
                    if1VarA = if1.a((if1) value2, 31);
                    if1VarA.d = Integer.valueOf(if1VarA.b);
                    if1VarA.e = Integer.valueOf(if1VarA.c);
                } while (!tz6Var2.j(value2, if1VarA));
                tz6Var = p61Var.j;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, l61.a((l61) value, null, z, false, 5)));
                p61.e(p61Var);
                return mm7Var;
            default:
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
                if1 if1Var2 = (if1) p61Var.n.U.getValue();
                if (((l61) p61Var.k.U.getValue()).b) {
                    num = z ? if1Var2.d : if1Var2.e;
                } else {
                    num = new Integer(z ? if1Var2.b : if1Var2.c);
                }
                dq6 dq6Var2 = p61Var.f;
                List list = rd2.b;
                jl7 jl7Var = new jl7("color_picker/" + (num != null ? num.intValue() : 0) + "/" + z);
                this.Z = 1;
                return dq6Var2.b(jl7Var, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n61(boolean z, p61 p61Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = z;
        this.a0 = p61Var;
    }
}
