package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mn extends y93 implements n93 {
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mn(int i, Object obj, Class cls, String str, String str2, int i2, int i3, int i4) {
        super(i, obj, cls, str, str2, i2, i3);
        this.b0 = i4;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:233:0x00bc A[EDGE_INSN: B:233:0x00bc->B:33:0x00bc BREAK  A[LOOP:2: B:27:0x00a7->B:31:0x00b0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0 A[LOOP:2: B:27:0x00a7->B:31:0x00b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0171  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0175  */
    /* JADX WARN: Code duplicated, block: B:83:0x0177  */
    /* JADX WARN: Code duplicated, block: B:95:0x019c  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        boolean zB;
        boolean zB2;
        int size;
        int size2;
        int i;
        int i2;
        Object objY;
        int i3;
        int length;
        int i4 = this.b0;
        int i5 = 2;
        boolean z = false;
        iMin = 0;
        int iMin = 0;
        z = false;
        mm7 mm7Var = mm7.a;
        s84 s84Var = null;
        Object[] objArr = 0;
        Object obj3 = this.V;
        switch (i4) {
            case 0:
                String str = (String) obj;
                uj6 uj6Var = (uj6) obj2;
                str.getClass();
                uj6Var.getClass();
                xj4 xj4Var = (xj4) obj3;
                xj4Var.getClass();
                xq7.I(xj4Var, new cz1(xj4Var, str, uj6Var, (rp1) null, 18));
                return mm7Var;
            case 1:
                x43 x43Var = (x43) obj;
                x43 x43Var2 = (x43) obj2;
                z43 z43Var = (z43) obj3;
                if (z43Var.h0 && (zB = x43Var2.b()) != x43Var.b()) {
                    if (zB) {
                        j26 j26Var = new j26();
                        b79.a(z43Var, new zy2(i5, j26Var, z43Var));
                        s84 s84Var2 = (s84) j26Var.U;
                        if (s84Var2 != null) {
                            s84Var2.a();
                            s84Var = s84Var2;
                        }
                        z43Var.l0 = s84Var;
                    } else {
                        s84 s84Var3 = z43Var.l0;
                        if (s84Var3 != null) {
                            s84Var3.b();
                        }
                        z43Var.l0 = null;
                    }
                }
                return mm7Var;
            case 2:
                x43 x43Var3 = (x43) obj;
                x43 x43Var4 = (x43) obj2;
                g53 g53Var = (g53) obj3;
                if (g53Var.h0 && (zB2 = x43Var4.b()) != x43Var3.b()) {
                    z83 z83Var = g53Var.l0;
                    if (z83Var != null) {
                        z83Var.n(Boolean.valueOf(zB2));
                    }
                    if (zB2) {
                        t7a.e(g53Var.L0(), null, jr1.X, new r3(g53Var, objArr == true ? 1 : 0, 21), 1);
                        j26 j26Var2 = new j26();
                        b79.a(g53Var, new zy2(4, j26Var2, g53Var));
                        s84 s84Var4 = (s84) j26Var2.U;
                        if (s84Var4 != null) {
                            s84Var4.a();
                        } else {
                            s84Var4 = null;
                        }
                        g53Var.n0 = s84Var4;
                        z35 z35Var = g53Var.o0;
                        if (z35Var != null && z35Var.f1().h0) {
                            g53Var.b1();
                        }
                    } else {
                        s84 s84Var5 = g53Var.n0;
                        if (s84Var5 != null) {
                            s84Var5.b();
                        }
                        g53Var.n0 = null;
                        g53Var.b1();
                    }
                    o1a.c(g53Var);
                    nx4 nx4Var = g53Var.k0;
                    if (nx4Var != null) {
                        c43 c43Var = g53Var.m0;
                        if (zB2) {
                            if (c43Var != null) {
                                g53Var.a1(nx4Var, new d43(c43Var));
                                g53Var.m0 = null;
                            }
                            c43 c43Var2 = new c43();
                            g53Var.a1(nx4Var, c43Var2);
                            g53Var.m0 = c43Var2;
                        } else if (c43Var != null) {
                            g53Var.a1(nx4Var, new d43(c43Var));
                            g53Var.m0 = null;
                        }
                    }
                }
                return mm7Var;
            case 3:
                List list = (List) obj;
                rp1 rp1Var = (rp1) obj2;
                fg3 fg3Var = (fg3) obj3;
                fg3Var.getClass();
                tf3 tf3Var = tf3.c;
                tf3 tf3Var2 = tf3.b;
                tf3 tf3Var3 = tf3.a;
                tf3 tf3Var4 = tf3.d;
                if (list.size() == 1) {
                    size = 0;
                } else {
                    size = list.size() - 1;
                    if (size >= 0) {
                        int i6 = -1;
                        while (true) {
                            int i7 = size - 1;
                            ag3 ag3Var = (ag3) list.get(size);
                            if (!oz3.d(ag3Var, tf3Var3) && !oz3.d(ag3Var, tf3Var2) && !oz3.d(ag3Var, tf3Var4) && !oz3.d(ag3Var, tf3Var)) {
                                if ((ag3Var instanceof yf3) && i6 < 0) {
                                    i6 = size;
                                }
                                if (i7 < 0) {
                                    size = i6;
                                } else {
                                    size = i7;
                                }
                            }
                        }
                    } else {
                        size = -1;
                    }
                    if (size < 0) {
                        int size3 = list.size();
                        int i8 = -1;
                        int i9 = -1;
                        for (int i10 = 0; i10 < size3; i10++) {
                            ag3 ag3Var2 = (ag3) list.get(i10);
                            if (ag3Var2 instanceof wf3) {
                                i8 = i10;
                            } else if (ag3Var2 instanceof vf3) {
                                i9 = i10;
                            } else if (!(ag3Var2 instanceof xf3)) {
                                if (i8 >= 0) {
                                    size = i8;
                                } else if (i9 >= 0) {
                                    size = i9;
                                } else if (fg3Var.h0 == null && fg3Var.g0.b()) {
                                    int size4 = list.size();
                                    size = 0;
                                    while (true) {
                                        if (size < size4) {
                                            ag3 ag3Var3 = (ag3) list.get(size);
                                            if (!(ag3Var3 instanceof uf3) && !(ag3Var3 instanceof zf3)) {
                                                size++;
                                            }
                                        } else {
                                            size2 = list.size();
                                            i2 = -1;
                                            while (i < size2) {
                                                i2 = i;
                                            }
                                            if (i2 >= 0) {
                                                size = i2;
                                            } else {
                                                size = 0;
                                            }
                                        }
                                    }
                                } else {
                                    size2 = list.size();
                                    i2 = -1;
                                    for (i = 0; i < size2 && (((ag3) list.get(i)) instanceof xf3); i++) {
                                        i2 = i;
                                    }
                                    if (i2 >= 0) {
                                        size = i2;
                                    } else {
                                        size = 0;
                                    }
                                }
                            }
                        }
                        if (i8 >= 0) {
                            size = i8;
                        } else if (i9 >= 0) {
                            size = i9;
                        } else if (fg3Var.h0 == null) {
                            size2 = list.size();
                            i2 = -1;
                            while (i < size2) {
                                i2 = i;
                            }
                            if (i2 >= 0) {
                                size = i2;
                            } else {
                                size = 0;
                            }
                        } else {
                            size2 = list.size();
                            i2 = -1;
                            while (i < size2) {
                                i2 = i;
                            }
                            if (i2 >= 0) {
                                size = i2;
                            } else {
                                size = 0;
                            }
                        }
                    }
                }
                ag3 ag3Var4 = (ag3) list.get(size);
                if (oz3.d(ag3Var4, tf3Var2)) {
                    list.remove(size);
                    return mm7Var;
                }
                boolean zD = oz3.d(ag3Var4, tf3Var);
                hr1 hr1Var = hr1.U;
                if (zD) {
                    objY = fg3Var.z(list, rp1Var);
                    if (objY != hr1Var) {
                        return mm7Var;
                    }
                } else {
                    if (oz3.d(ag3Var4, tf3Var3)) {
                        p01 p01Var = fg3Var.m0;
                        if (p01Var != null) {
                            p01Var.a();
                        }
                        fg3Var.h0 = null;
                        list.remove(size);
                        int i11 = 0;
                        while (i11 < size) {
                            ag3 ag3Var5 = (ag3) list.get(i11);
                            if (!oz3.d(ag3Var5, tf3Var4) && !oz3.d(ag3Var5, tf3Var3) && !(ag3Var5 instanceof xf3) && !(ag3Var5 instanceof zf3)) {
                                if (ag3Var5 instanceof uf3) {
                                    fg3Var.g(null);
                                } else {
                                    i11++;
                                }
                            }
                            list.remove(i11);
                            size--;
                        }
                        return mm7Var;
                    }
                    if (oz3.d(ag3Var4, tf3Var4)) {
                        p01 p01Var2 = fg3Var.m0;
                        if (p01Var2 != null) {
                            p01Var2.m();
                        }
                        fg3Var.h0 = null;
                        list.remove(size);
                        int i12 = 0;
                        while (i12 < size) {
                            ag3 ag3Var6 = (ag3) list.get(i12);
                            if (oz3.d(ag3Var6, tf3Var4) || (ag3Var6 instanceof xf3)) {
                                list.remove(i12);
                                size--;
                            } else {
                                i12++;
                            }
                        }
                        return mm7Var;
                    }
                    if (!(ag3Var4 instanceof yf3)) {
                        if (ag3Var4 instanceof uf3) {
                            fg3Var.r(list, size, (uf3) ag3Var4, true);
                            return mm7Var;
                        }
                        if (ag3Var4 instanceof zf3) {
                            fg3Var.E(list, size, (zf3) ag3Var4);
                            return mm7Var;
                        }
                        if (!(ag3Var4 instanceof wf3)) {
                            if (ag3Var4 instanceof vf3) {
                                throw null;
                            }
                            if (ag3Var4 instanceof xf3) {
                                fg3Var.v(list, size, true);
                                return mm7Var;
                            }
                            ev2.m();
                            return null;
                        }
                        wf3 wf3Var = (wf3) ag3Var4;
                        Map mapB = fg3Var.W;
                        fg3Var.i0 = wf3Var.a;
                        Map map = wf3Var.b;
                        fg3Var.j0 = map;
                        if (!map.isEmpty()) {
                            jl4 jl4Var = new jl4();
                            jl4Var.putAll(map);
                            mapB.getClass();
                            jl4Var.putAll(mapB);
                            mapB = jl4Var.b();
                        }
                        fg3Var.k0 = mapB;
                        list.remove(size);
                        int i13 = 0;
                        while (i13 < size) {
                            if (((ag3) list.get(i13)) instanceof wf3) {
                                list.remove(i13);
                                size--;
                            } else {
                                i13++;
                            }
                        }
                        fg3Var.F();
                        return mm7Var;
                    }
                    objY = fg3Var.y(list, size, (yf3) ag3Var4, rp1Var);
                    if (objY != hr1Var) {
                        return mm7Var;
                    }
                }
                return objY;
            case 4:
                rl6 rl6Var = (rl6) obj;
                int iIntValue = ((Number) obj2).intValue();
                rl6Var.getClass();
                b24 b24Var = (b24) obj3;
                b24Var.getClass();
                if (!rl6Var.k(iIntValue) && rl6Var.j(iIntValue).h()) {
                    z = true;
                }
                b24Var.b = z;
                return Boolean.valueOf(z);
            case 5:
                int iIntValue2 = ((Number) obj).intValue();
                int iIntValue3 = ((Number) obj2).intValue();
                va4 va4Var = (va4) obj3;
                cf cfVar = va4Var.e;
                int[] iArr = new int[iIntValue3];
                if (((oa4) va4Var.d.getValue()).j.P(iIntValue2)) {
                    bt.t(iIntValue2, 0, 6, iArr);
                } else {
                    cfVar.g(iIntValue2 + iIntValue3);
                    int iN = cfVar.n(iIntValue2);
                    if (iN != -2 && iN != -1) {
                        if (iN < 0) {
                            yv3.a("Expected positive lane number, got " + iN + " instead.");
                        }
                        iMin = Math.min(iN, iIntValue3);
                    }
                    int iH = iIntValue2;
                    for (int i14 = iMin - 1; -1 < i14; i14--) {
                        iH = cfVar.h(iH, i14);
                        iArr[i14] = iH;
                        if (iH == -1) {
                            bt.t(-1, i14, 2, iArr);
                            iArr[iMin] = iIntValue2;
                            for (i3 = iMin + 1; i3 < iIntValue3; i3++) {
                                iIntValue2++;
                                length = cfVar.V + ((int[]) cfVar.W).length;
                                while (true) {
                                    if (iIntValue2 < length) {
                                        iIntValue2 = cfVar.V + ((int[]) cfVar.W).length;
                                    }
                                    if (cfVar.c(iIntValue2, i3)) {
                                    }
                                    iIntValue2++;
                                    break;
                                    break;
                                }
                                iArr[i3] = iIntValue2;
                            }
                        }
                    }
                    iArr[iMin] = iIntValue2;
                    while (i3 < iIntValue3) {
                        iIntValue2++;
                        length = cfVar.V + ((int[]) cfVar.W).length;
                        while (true) {
                            if (iIntValue2 < length) {
                                iIntValue2 = cfVar.V + ((int[]) cfVar.W).length;
                            }
                            if (cfVar.c(iIntValue2, i3)) {
                            }
                            iIntValue2++;
                            break;
                            break;
                        }
                        iArr[i3] = iIntValue2;
                    }
                }
                return iArr;
            case 6:
                return ly9.D((c86) obj3, (z83) obj, (rp1) obj2);
            default:
                return ly9.D((c86) obj3, (z83) obj, (rp1) obj2);
        }
    }
}
