package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b81 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ v94 a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b81(v94 v94Var, int i, int i2, rp1 rp1Var, int i3) {
        super(2, rp1Var);
        this.Y = i3;
        this.a0 = v94Var;
        this.b0 = i;
        this.c0 = i2;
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
        return ((b81) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new b81(this.a0, this.b0, this.c0, rp1Var, 0);
            case 1:
                return new b81(this.a0, this.b0, this.c0, rp1Var, 1);
            case 2:
                return new b81(this.a0, this.b0, this.c0, rp1Var, 2);
            case 3:
                return new b81(this.a0, this.b0, this.c0, rp1Var, 3);
            case 4:
                return new b81(this.a0, this.b0, this.c0, rp1Var, 4);
            default:
                return new b81(this.a0, this.b0, this.c0, rp1Var, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objF;
        Object objF2;
        Object objF3;
        Object objF4;
        int i = this.Y;
        int i2 = this.c0;
        int i3 = this.b0;
        v94 v94Var = this.a0;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    List list = v94Var.j().l;
                    if (list.isEmpty()) {
                        objF = v94Var.f(i3, i2, this);
                    } else {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                objF = v94Var.f(i3, i2, this);
                            } else if (((p94) it.next()).a == i3) {
                                objF = mm7Var;
                            }
                        }
                    }
                    if (objF == hr1Var) {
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
            case 1:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (v94Var.f(i3, i2, this) == hr1Var) {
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
            case 2:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (v94Var.f(i3, i2, this) == hr1Var) {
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
            case 3:
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    List list2 = v94Var.j().l;
                    if (list2.isEmpty()) {
                        objF2 = v94Var.f(i3, i2, this);
                    } else {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                objF2 = v94Var.f(i3, i2, this);
                            } else if (((p94) it2.next()).a == i3) {
                                objF2 = mm7Var;
                            }
                        }
                    }
                    if (objF2 == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i7 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 4:
                int i8 = this.Z;
                if (i8 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    List list3 = v94Var.j().l;
                    if (!list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((p94) it3.next()).a == i3) {
                                }
                            } else if (i3 >= 0) {
                                objF3 = v94Var.f(i3, i2, this);
                            }
                            objF3 = mm7Var;
                        }
                    } else if (i3 >= 0) {
                        objF3 = v94Var.f(i3, i2, this);
                    } else {
                        objF3 = mm7Var;
                    }
                    if (objF3 == hr1Var) {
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
            default:
                int i9 = this.Z;
                if (i9 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    List list4 = v94Var.j().l;
                    if (!list4.isEmpty()) {
                        Iterator it4 = list4.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                if (((p94) it4.next()).a == i3) {
                                }
                            } else if (i3 >= 0) {
                                objF4 = v94Var.f(i3, i2, this);
                            }
                            objF4 = mm7Var;
                        }
                    } else if (i3 >= 0) {
                        objF4 = v94Var.f(i3, i2, this);
                    } else {
                        objF4 = mm7Var;
                    }
                    if (objF4 == hr1Var) {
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
        }
    }
}
