package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v71 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ oy4 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v71(oy4 oy4Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = oy4Var;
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
        }
        return ((v71) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        oy4 oy4Var = this.a0;
        switch (i) {
            case 0:
                return new v71(oy4Var, rp1Var, 0);
            case 1:
                return new v71(oy4Var, rp1Var, 1);
            case 2:
                return new v71(oy4Var, rp1Var, 2);
            case 3:
                return new v71(oy4Var, rp1Var, 3);
            case 4:
                return new v71(oy4Var, rp1Var, 4);
            case 5:
                return new v71(oy4Var, rp1Var, 5);
            default:
                return new v71(oy4Var, rp1Var, 6);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(500L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ns1 ns1Var = mn1.a;
                oy4Var.setValue(new Integer(300));
                return mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    if (((ch5) oy4Var.getValue()) == null) {
                        return mm7Var;
                    }
                    this.Z = 1;
                    if (u99.b(1500L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                oy4Var.setValue(null);
                return mm7Var;
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    if (((Long) oy4Var.getValue()) == null) {
                        return mm7Var;
                    }
                    this.Z = 1;
                    if (u99.b(2000L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                oy4Var.setValue(null);
                return mm7Var;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(500L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ns1 ns1Var2 = mn1.a;
                oy4Var.setValue(new Integer(300));
                return mm7Var;
            case 4:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(400L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i6 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 5:
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    if (((Boolean) oy4Var.getValue()).booleanValue()) {
                        return mm7Var;
                    }
                    this.Z = 1;
                    if (u99.b(50L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i7 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            default:
                int i8 = this.Z;
                if (i8 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(3000L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i8 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                oy4Var.setValue(null);
                return mm7Var;
        }
    }
}
