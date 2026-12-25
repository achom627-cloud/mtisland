package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wx0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ xx0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wx0(xx0 xx0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = xx0Var;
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
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
        }
        return ((wx0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        xx0 xx0Var = this.a0;
        switch (i) {
            case 0:
                return new wx0(xx0Var, rp1Var, 0);
            case 1:
                return new wx0(xx0Var, rp1Var, 1);
            case 2:
                return new wx0(xx0Var, rp1Var, 2);
            case 3:
                return new wx0(xx0Var, rp1Var, 3);
            case 4:
                return new wx0(xx0Var, rp1Var, 4);
            case 5:
                return new wx0(xx0Var, rp1Var, 5);
            case 6:
                return new wx0(xx0Var, rp1Var, 6);
            case 7:
                return new wx0(xx0Var, rp1Var, 7);
            default:
                return new wx0(xx0Var, rp1Var, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0183  */
    /* JADX WARN: Code duplicated, block: B:96:0x018d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0197  */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        xx0 xx0Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                b52 b52Var = xx0Var.c;
                switch (this.Z) {
                    case 0:
                        fy9.e(obj);
                        this.Z = 1;
                        if (b52Var.i(this) != hr1Var) {
                            this.Z = 2;
                            if (b52Var.h(this) != hr1Var) {
                                this.Z = 3;
                                if (b52Var.f(this) != hr1Var) {
                                    this.Z = 4;
                                    if (b52Var.g(this) != hr1Var) {
                                        this.Z = 5;
                                        if (b52Var.l(true, this) != hr1Var) {
                                            this.Z = 6;
                                            if (b52Var.k(this) != hr1Var) {
                                                return mm7Var;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return hr1Var;
                    case 1:
                        fy9.e(obj);
                        this.Z = 2;
                        if (b52Var.h(this) != hr1Var) {
                            this.Z = 3;
                            if (b52Var.f(this) != hr1Var) {
                                this.Z = 4;
                                if (b52Var.g(this) != hr1Var) {
                                    this.Z = 5;
                                    if (b52Var.l(true, this) != hr1Var) {
                                        this.Z = 6;
                                        if (b52Var.k(this) != hr1Var) {
                                            return mm7Var;
                                        }
                                    }
                                }
                            }
                        }
                        return hr1Var;
                    case 2:
                        fy9.e(obj);
                        this.Z = 3;
                        if (b52Var.f(this) != hr1Var) {
                            this.Z = 4;
                            if (b52Var.g(this) != hr1Var) {
                                this.Z = 5;
                                if (b52Var.l(true, this) != hr1Var) {
                                    this.Z = 6;
                                    if (b52Var.k(this) != hr1Var) {
                                        return mm7Var;
                                    }
                                }
                            }
                        }
                        return hr1Var;
                    case 3:
                        fy9.e(obj);
                        this.Z = 4;
                        if (b52Var.g(this) != hr1Var) {
                            this.Z = 5;
                            if (b52Var.l(true, this) != hr1Var) {
                                this.Z = 6;
                                if (b52Var.k(this) != hr1Var) {
                                    return mm7Var;
                                }
                            }
                        }
                        return hr1Var;
                    case 4:
                        fy9.e(obj);
                        this.Z = 5;
                        if (b52Var.l(true, this) != hr1Var) {
                            this.Z = 6;
                            if (b52Var.k(this) != hr1Var) {
                                return mm7Var;
                            }
                        }
                        return hr1Var;
                    case 5:
                        fy9.e(obj);
                        this.Z = 6;
                        if (b52Var.k(this) != hr1Var) {
                            return mm7Var;
                        }
                        return hr1Var;
                    case 6:
                        fy9.e(obj);
                        return mm7Var;
                    default:
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            case 1:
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
                if (((Boolean) xx0Var.e.U.getValue()).booleanValue()) {
                    return mm7Var;
                }
                dq6 dq6Var = xx0Var.h;
                jl7 jl7Var = new jl7("unlock_pro/");
                this.Z = 1;
                return dq6Var.b(jl7Var, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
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
                dq6 dq6Var2 = xx0Var.h;
                jl7 jl7Var2 = new jl7("capsule_animations");
                this.Z = 1;
                return dq6Var2.b(jl7Var2, this) == hr1Var ? hr1Var : mm7Var;
            case 3:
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
                dq6 dq6Var3 = xx0Var.h;
                jl7 jl7Var3 = new jl7("capsule_visibility");
                this.Z = 1;
                return dq6Var3.b(jl7Var3, this) == hr1Var ? hr1Var : mm7Var;
            case 4:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var4 = xx0Var.h;
                List list = pc6.b;
                jl7 jl7Var4 = new jl7("edit_capsule_color/1");
                this.Z = 1;
                return dq6Var4.b(jl7Var4, this) == hr1Var ? hr1Var : mm7Var;
            case 5:
                int i6 = this.Z;
                if (i6 != 0) {
                    if (i6 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var5 = xx0Var.h;
                jl7 jl7Var5 = new jl7("haptic_settings");
                this.Z = 1;
                return dq6Var5.b(jl7Var5, this) == hr1Var ? hr1Var : mm7Var;
            case 6:
                int i7 = this.Z;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var6 = xx0Var.h;
                jl7 jl7Var6 = new jl7("multiple_cards_behavior");
                this.Z = 1;
                return dq6Var6.b(jl7Var6, this) == hr1Var ? hr1Var : mm7Var;
            case 7:
                int i8 = this.Z;
                if (i8 != 0) {
                    if (i8 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var7 = xx0Var.h;
                jl7 jl7Var7 = new jl7("shade_block");
                this.Z = 1;
                return dq6Var7.b(jl7Var7, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i9 = this.Z;
                if (i9 != 0) {
                    if (i9 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var8 = xx0Var.h;
                jl7 jl7Var8 = new jl7("status_bar_hiding");
                this.Z = 1;
                return dq6Var8.b(jl7Var8, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
