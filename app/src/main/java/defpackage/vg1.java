package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vg1 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ fh1 W;

    public /* synthetic */ vg1(u13 u13Var, fh1 fh1Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = fh1Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:81:0x016f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        ug1 ug1Var;
        yg1 yg1Var;
        ah1 ah1Var;
        ch1 ch1Var;
        eh1 eh1Var;
        int i = this.U;
        fh1 fh1Var = this.W;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                if (rp1Var instanceof ug1) {
                    ug1Var = (ug1) rp1Var;
                    int i2 = ug1Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        ug1Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        ug1Var = new ug1(this, rp1Var);
                    }
                } else {
                    ug1Var = new ug1(this, rp1Var);
                }
                Object obj2 = ug1Var.X;
                int i3 = ug1Var.Y;
                if (i3 == 0) {
                    fy9.e(obj2);
                    fh1Var.i.k((List) obj);
                    ug1Var.Y = 1;
                    if (u13Var.b(mm7Var, ug1Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj2);
                }
                return mm7Var;
            case 1:
                if (rp1Var instanceof yg1) {
                    yg1Var = (yg1) rp1Var;
                    int i4 = yg1Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        yg1Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        yg1Var = new yg1(this, rp1Var);
                    }
                } else {
                    yg1Var = new yg1(this, rp1Var);
                }
                Object obj3 = yg1Var.X;
                int i5 = yg1Var.Y;
                if (i5 == 0) {
                    fy9.e(obj3);
                    fh1Var.e.k((List) obj);
                    yg1Var.Y = 1;
                    if (u13Var.b(mm7Var, yg1Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj3);
                }
                return mm7Var;
            case 2:
                if (rp1Var instanceof ah1) {
                    ah1Var = (ah1) rp1Var;
                    int i6 = ah1Var.Y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        ah1Var.Y = i6 - Integer.MIN_VALUE;
                    } else {
                        ah1Var = new ah1(this, rp1Var);
                    }
                } else {
                    ah1Var = new ah1(this, rp1Var);
                }
                Object obj4 = ah1Var.X;
                int i7 = ah1Var.Y;
                if (i7 == 0) {
                    fy9.e(obj4);
                    tz6 tz6Var = fh1Var.g;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : (List) obj) {
                        if (((gf1) obj5).a >= 1000000) {
                            arrayList.add(obj5);
                        }
                    }
                    List listG0 = df1.g0(arrayList, new e53(17));
                    tz6Var.getClass();
                    tz6Var.l(null, listG0);
                    ah1Var.Y = 1;
                    if (u13Var.b(mm7Var, ah1Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i7 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj4);
                }
                return mm7Var;
            case 3:
                if (rp1Var instanceof ch1) {
                    ch1Var = (ch1) rp1Var;
                    int i8 = ch1Var.Y;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        ch1Var.Y = i8 - Integer.MIN_VALUE;
                    } else {
                        ch1Var = new ch1(this, rp1Var);
                    }
                } else {
                    ch1Var = new ch1(this, rp1Var);
                }
                Object obj6 = ch1Var.X;
                int i9 = ch1Var.Y;
                if (i9 == 0) {
                    fy9.e(obj6);
                    tz6 tz6Var2 = fh1Var.c;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj7 : (List) obj) {
                        if (((hf1) obj7).a >= 1000000) {
                            arrayList2.add(obj7);
                        }
                    }
                    List listG1 = df1.g0(arrayList2, new e53(18));
                    tz6Var2.getClass();
                    tz6Var2.l(null, listG1);
                    ch1Var.Y = 1;
                    if (u13Var.b(mm7Var, ch1Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i9 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj6);
                }
                return mm7Var;
            default:
                if (rp1Var instanceof eh1) {
                    eh1Var = (eh1) rp1Var;
                    int i10 = eh1Var.Y;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        eh1Var.Y = i10 - Integer.MIN_VALUE;
                    } else {
                        eh1Var = new eh1(this, rp1Var);
                    }
                } else {
                    eh1Var = new eh1(this, rp1Var);
                }
                Object obj8 = eh1Var.X;
                int i11 = eh1Var.Y;
                if (i11 == 0) {
                    fy9.e(obj8);
                    fh1Var.j.k((pg1) obj);
                    eh1Var.Y = 1;
                    if (u13Var.b(mm7Var, eh1Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i11 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj8);
                }
                return mm7Var;
        }
    }
}
