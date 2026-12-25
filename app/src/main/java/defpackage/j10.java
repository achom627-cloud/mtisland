package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j10 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ u10 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j10(u10 u10Var, int i, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = u10Var;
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
                ((j10) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 1:
                return ((j10) v(rp1Var, gr1Var)).x(mm7Var);
            case 2:
                return ((j10) v(rp1Var, gr1Var)).x(mm7Var);
            case 3:
                return ((j10) v(rp1Var, gr1Var)).x(mm7Var);
            case 4:
                return ((j10) v(rp1Var, gr1Var)).x(mm7Var);
            case 5:
                return ((j10) v(rp1Var, gr1Var)).x(mm7Var);
            case 6:
                return ((j10) v(rp1Var, gr1Var)).x(mm7Var);
            case 7:
                return ((j10) v(rp1Var, gr1Var)).x(mm7Var);
            case 8:
                ((j10) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 9:
                ((j10) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            default:
                ((j10) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        u10 u10Var = this.a0;
        switch (i) {
            case 0:
                return new j10(u10Var, this.Z, rp1Var, 0);
            case 1:
                return new j10(u10Var, rp1Var, 1);
            case 2:
                return new j10(u10Var, rp1Var, 2);
            case 3:
                return new j10(u10Var, rp1Var, 3);
            case 4:
                return new j10(u10Var, rp1Var, 4);
            case 5:
                return new j10(u10Var, rp1Var, 5);
            case 6:
                return new j10(u10Var, rp1Var, 6);
            case 7:
                return new j10(u10Var, rp1Var, 7);
            case 8:
                return new j10(u10Var, this.Z, rp1Var, 8);
            case 9:
                return new j10(u10Var, this.Z, rp1Var, 9);
            default:
                return new j10(u10Var, this.Z, rp1Var, 10);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        kl7 kl7Var = kl7.a;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        u10 u10Var = this.a0;
        int i2 = 1;
        switch (i) {
            case 0:
                fy9.e(obj);
                tz6 tz6Var = u10Var.g;
                Integer num = new Integer(this.Z);
                tz6Var.getClass();
                tz6Var.l(null, num);
                return mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    f89.g(u10Var.e.m().a, false, true, new v5(7, u10Var.w));
                    f89.g(u10Var.e.p().a, false, true, new pr6(1, u10Var.w));
                    dq6 dq6Var = u10Var.q;
                    this.Z = 1;
                    if (dq6Var.b(kl7Var, this) == hr1Var) {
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
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    t41 t41VarM = u10Var.e.m();
                    s33 s33VarA = f0a.a(t41VarM.a, true, new String[]{"Shortcut", "carditem"}, new d41(u10Var.w, t41VarM, i2));
                    ef efVar = new ef(1, u10Var);
                    this.Z = 1;
                    if (s33VarA.a(efVar, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var2 = u10Var.q;
                    this.Z = 1;
                    if (dq6Var2.b(kl7Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 4:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var3 = u10Var.q;
                    List list = xc6.b;
                    jl7 jl7Var = new jl7(j33.n(u10Var.w, "select_apps_list/"));
                    this.Z = 1;
                    if (dq6Var3.b(jl7Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i6 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 5:
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    boolean zBooleanValue = ((Boolean) u10Var.l.U.getValue()).booleanValue();
                    dq6 dq6Var4 = u10Var.q;
                    if (zBooleanValue) {
                        List list2 = rd2.b;
                        jl7 jl7Var2 = new jl7(rd2.c(-16777216));
                        this.Z = 1;
                        if (dq6Var4.b(jl7Var2, this) == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        jl7 jl7Var3 = new jl7("unlock_pro/");
                        this.Z = 2;
                        if (dq6Var4.b(jl7Var3, this) == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i7 != 1 && i7 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 6:
                int i8 = this.Z;
                if (i8 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var5 = u10Var.q;
                    tl7 tl7Var = new tl7(R.string.warning_enable_feature_to_change);
                    this.Z = 1;
                    if (dq6Var5.b(tl7Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i8 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 7:
                int i9 = this.Z;
                if (i9 == 0) {
                    fy9.e(obj);
                    dq6 dq6Var6 = u10Var.q;
                    jl7 jl7Var4 = new jl7("unlock_pro/");
                    this.Z = 1;
                    if (dq6Var6.b(jl7Var4, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i9 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 8:
                fy9.e(obj);
                f89.g(u10Var.e.m().a, false, true, new gn0(3, this.Z, u10Var.w));
                return mm7Var;
            case 9:
                fy9.e(obj);
                f89.g(u10Var.e.m().a, false, true, new gn0(2, this.Z, u10Var.w));
                return mm7Var;
            default:
                fy9.e(obj);
                f89.g(u10Var.e.m().a, false, true, new k41(this.Z, 0, u10Var.w));
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j10(u10 u10Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = u10Var;
    }
}
