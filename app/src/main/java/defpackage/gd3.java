package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gd3 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ gd3(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.U = i;
        this.V = z;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        long jA;
        long jC;
        int i2 = this.U;
        mm7 mm7Var = mm7.a;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.W;
        boolean z = this.V;
        switch (i2) {
            case 0:
                qz6 qz6Var = (qz6) obj7;
                qz6 qz6Var2 = (qz6) obj6;
                final qd3 qd3Var = (qd3) obj5;
                lu4 lu4Var = (lu4) obj;
                final xc3 xc3Var = (xc3) obj2;
                ra3 ra3Var = (ra3) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                lu4Var.getClass();
                xc3Var.getClass();
                j21 j21Var = xc3Var.b;
                int i3 = (iIntValue & 6) == 0 ? (ra3Var.f(lu4Var) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i3 |= (iIntValue & 64) == 0 ? ra3Var.f(xc3Var) : ra3Var.h(xc3Var) ? 32 : 16;
                }
                if (!ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
                    ra3Var.U();
                } else {
                    int iB = i70.b(j21Var);
                    int iF = i70.f(j21Var);
                    int iOrdinal = j21Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.gesture_tap_description;
                    } else if (iOrdinal != 1) {
                        i = R.string.gesture_double_tap_description;
                        if (iOrdinal != 2) {
                            if (iOrdinal == 4) {
                                i = R.string.gesture_swipe_left_description;
                            } else if (iOrdinal == 5) {
                                i = R.string.gesture_swipe_right_description;
                            }
                        }
                    } else {
                        i = R.string.gesture_long_press_description;
                    }
                    int iOrdinal2 = j21Var.ordinal();
                    if (iOrdinal2 == 0) {
                        ra3Var.a0(1890637904);
                        ra3Var.p(false);
                        jA = dx2.ORANGE.a(z);
                    } else if (iOrdinal2 == 1) {
                        ra3Var.a0(1890641200);
                        ra3Var.p(false);
                        jA = dx2.MAUVE.a(z);
                    } else if (iOrdinal2 == 2) {
                        ra3Var.a0(1890644496);
                        ra3Var.p(false);
                        jA = dx2.STEEL.a(z);
                    } else if (iOrdinal2 == 4) {
                        ra3Var.a0(1890647792);
                        ra3Var.p(false);
                        jA = dx2.SAND.a(z);
                    } else if (iOrdinal2 != 5) {
                        ra3Var.a0(1890653958);
                        jA = ((hn4) ra3Var.j(jn4.a)).a.K;
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1890651120);
                        ra3Var.p(false);
                        jA = dx2.SAND.a(z);
                    }
                    int iOrdinal3 = j21Var.ordinal();
                    if (iOrdinal3 == 0) {
                        ra3Var.a0(1890659818);
                        ra3Var.p(false);
                        jC = dx2.ORANGE.c(z);
                    } else if (iOrdinal3 == 1) {
                        ra3Var.a0(1890662922);
                        ra3Var.p(false);
                        jC = dx2.MAUVE.c(z);
                    } else if (iOrdinal3 == 2) {
                        ra3Var.a0(1890666026);
                        ra3Var.p(false);
                        jC = dx2.STEEL.c(z);
                    } else if (iOrdinal3 == 4) {
                        ra3Var.a0(1890669098);
                        ra3Var.p(false);
                        jC = dx2.SAND.c(z);
                    } else if (iOrdinal3 != 5) {
                        ra3Var.a0(1890674856);
                        jC = ((hn4) ra3Var.j(jn4.a)).a.M;
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1890672202);
                        ra3Var.p(false);
                        jC = dx2.SAND.c(z);
                    }
                    j21 j21Var2 = (j21) qz6Var.getValue();
                    boolean zD = ra3Var.d(j21Var2 == null ? -1 : j21Var2.ordinal()) | ra3Var.d(j21Var.ordinal());
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (zD || objO == lo8Var) {
                        objO = Boolean.valueOf(j21Var == qz6Var.getValue());
                        ra3Var.k0(objO);
                    }
                    boolean zBooleanValue = ((Boolean) objO).booleanValue();
                    Boolean bool = (Boolean) qz6Var2.getValue();
                    final boolean z2 = !(bool != null ? bool.booleanValue() : false) && i70.c(j21Var);
                    lu4 lu4VarC = j99.c(lu4Var);
                    boolean z3 = xc3Var.a;
                    int i4 = i3 & 112;
                    boolean zG = (i4 == 32 || ((i3 & 64) != 0 && ra3Var.h(xc3Var))) | ra3Var.g(z2) | ra3Var.h(qd3Var);
                    Object objO2 = ra3Var.O();
                    if (zG || objO2 == lo8Var) {
                        final int i5 = 0;
                        objO2 = new z83() { // from class: hd3
                            @Override // defpackage.z83
                            public final Object n(Object obj8) {
                                int i6 = i5;
                                mm7 mm7Var2 = mm7.a;
                                boolean z4 = z2;
                                Boolean bool2 = (Boolean) obj8;
                                switch (i6) {
                                    case 0:
                                        bool2.getClass();
                                        qd3 qd3Var2 = qd3Var;
                                        if (!z4) {
                                            List list = uc6.b;
                                            j21 j21Var3 = xc3Var.b;
                                            j21Var3.getClass();
                                            xq7.I(qd3Var2, new jn2(qd3Var2, new jl7(kq5.n("gesture_setting_screen/", j21Var3.ordinal())), (rp1) null, 22));
                                        } else {
                                            xq7.I(qd3Var2, new r3(qd3Var2, null, 23));
                                        }
                                        break;
                                    default:
                                        boolean zBooleanValue2 = bool2.booleanValue();
                                        qd3 qd3Var3 = qd3Var;
                                        if (!z4) {
                                            xc3 xc3Var2 = xc3Var;
                                            xc3Var2.getClass();
                                            xq7.I(qd3Var3, new m10(zBooleanValue2, xc3Var2, qd3Var3, (rp1) null, 9));
                                        } else {
                                            xq7.I(qd3Var3, new r3(qd3Var3, null, 23));
                                        }
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var.k0(objO2);
                    }
                    z83 z83Var = (z83) objO2;
                    boolean zG2 = (i4 == 32 || ((i3 & 64) != 0 && ra3Var.h(xc3Var))) | ra3Var.g(z2) | ra3Var.h(qd3Var);
                    Object objO3 = ra3Var.O();
                    if (zG2 || objO3 == lo8Var) {
                        final int i6 = 1;
                        objO3 = new z83() { // from class: hd3
                            @Override // defpackage.z83
                            public final Object n(Object obj8) {
                                int i7 = i6;
                                mm7 mm7Var2 = mm7.a;
                                boolean z4 = z2;
                                Boolean bool2 = (Boolean) obj8;
                                switch (i7) {
                                    case 0:
                                        bool2.getClass();
                                        qd3 qd3Var2 = qd3Var;
                                        if (!z4) {
                                            List list = uc6.b;
                                            j21 j21Var3 = xc3Var.b;
                                            j21Var3.getClass();
                                            xq7.I(qd3Var2, new jn2(qd3Var2, new jl7(kq5.n("gesture_setting_screen/", j21Var3.ordinal())), (rp1) null, 22));
                                        } else {
                                            xq7.I(qd3Var2, new r3(qd3Var2, null, 23));
                                        }
                                        break;
                                    default:
                                        boolean zBooleanValue2 = bool2.booleanValue();
                                        qd3 qd3Var3 = qd3Var;
                                        if (!z4) {
                                            xc3 xc3Var2 = xc3Var;
                                            xc3Var2.getClass();
                                            xq7.I(qd3Var3, new m10(zBooleanValue2, xc3Var2, qd3Var3, (rp1) null, 9));
                                        } else {
                                            xq7.I(qd3Var3, new r3(qd3Var3, null, 23));
                                        }
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var.k0(objO3);
                    }
                    x1a.c(lu4VarC, iB, iF, i, jC, jA, z2, z3, zBooleanValue, z83Var, (z83) objO3, ra3Var, 0);
                }
                break;
            default:
                er3 er3Var = (er3) obj7;
                z83 z83Var2 = (z83) obj6;
                er3 er3Var2 = (er3) obj5;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ra3Var2.g(zBooleanValue2) ? 32 : 16;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    ra3Var2.U();
                } else if (!zBooleanValue2) {
                    ra3Var2.a0(-158205518);
                    a3a.a(R.string.capsule_shape, er3Var, er3Var2, z83Var2, z83Var2, false, ra3Var2, 1572870, 0);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(-158212540);
                    a3a.b(z ? R.string.text_shape : R.string.capsule_shape, er3Var, z83Var2, ra3Var2, 6);
                    ra3Var2.p(false);
                }
                break;
        }
        return mm7Var;
    }
}
