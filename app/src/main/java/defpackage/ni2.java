package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ni2 extends qb2 implements oq5, ev3, kl1, wi2 {
    public th7 A0;
    public mj3 B0;
    public dv3 C0;
    public vd5 k0;
    public z83 l0;
    public boolean m0;
    public nx4 n0;
    public o90 o0;
    public pi2 p0;
    public boolean q0;
    public boolean r0;
    public lh2 s0;
    public long t0 = 0;
    public tc3 u0;
    public tc3 v0;
    public oh2 w0;
    public nh2 x0;
    public mh2 y0;
    public pe9 z0;

    public ni2(z83 z83Var, boolean z, nx4 nx4Var, vd5 vd5Var) {
        this.k0 = vd5Var;
        this.l0 = z83Var;
        this.m0 = z;
        this.n0 = nx4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a1(ni2 ni2Var, sp1 sp1Var) throws Throwable {
        ji2 ji2Var;
        if (sp1Var instanceof ji2) {
            ji2Var = (ji2) sp1Var;
            int i = ji2Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ji2Var.Z = i - Integer.MIN_VALUE;
            } else {
                ji2Var = new ji2(ni2Var, sp1Var);
            }
        } else {
            ji2Var = new ji2(ni2Var, sp1Var);
        }
        Object obj = ji2Var.X;
        int i2 = ji2Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            pi2 pi2Var = ni2Var.p0;
            if (pi2Var != null) {
                nx4 nx4Var = ni2Var.n0;
                if (nx4Var != null) {
                    oi2 oi2Var = new oi2(pi2Var);
                    ji2Var.Z = 1;
                    Object objA = nx4Var.a(oi2Var, ji2Var);
                    hr1 hr1Var = hr1.U;
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                }
            }
            ni2Var.k1(new sh2(0L, false));
            return mm7.a;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        ni2Var.p0 = null;
        ni2Var.k1(new sh2(0L, false));
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b1(ni2 ni2Var, rh2 rh2Var, sp1 sp1Var) {
        ki2 ki2Var;
        nx4 nx4Var;
        pi2 pi2Var;
        rh2 rh2Var2;
        pi2 pi2Var2;
        if (sp1Var instanceof ki2) {
            ki2Var = (ki2) sp1Var;
            int i = ki2Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ki2Var.b0 = i - Integer.MIN_VALUE;
            } else {
                ki2Var = new ki2(ni2Var, sp1Var);
            }
        } else {
            ki2Var = new ki2(ni2Var, sp1Var);
        }
        Object obj = ki2Var.Z;
        int i2 = ki2Var.b0;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj);
            pi2 pi2Var3 = ni2Var.p0;
            if (pi2Var3 != null && (nx4Var = ni2Var.n0) != null) {
                oi2 oi2Var = new oi2(pi2Var3);
                ki2Var.X = rh2Var;
                ki2Var.b0 = 1;
                if (nx4Var.a(oi2Var, ki2Var) != hr1Var) {
                }
                return hr1Var;
            }
            ni2Var.p0 = pi2Var;
            ni2Var.j1(rh2Var.a);
            return mm7.a;
        }
        if (i2 == 1) {
            rh2Var = ki2Var.X;
            fy9.e(obj);
        } else {
            if (i2 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pi2Var2 = ki2Var.Y;
            rh2Var2 = ki2Var.X;
            fy9.e(obj);
        }
        pi2Var = pi2Var2;
        rh2Var = rh2Var2;
        ni2Var.p0 = pi2Var;
        ni2Var.j1(rh2Var.a);
        return mm7.a;
        pi2Var = new pi2();
        nx4 nx4Var2 = ni2Var.n0;
        if (nx4Var2 != null) {
            ki2Var.X = rh2Var;
            ki2Var.Y = pi2Var;
            ki2Var.b0 = 2;
            if (nx4Var2.a(pi2Var, ki2Var) != hr1Var) {
                rh2Var2 = rh2Var;
                pi2Var2 = pi2Var;
                pi2Var = pi2Var2;
                rh2Var = rh2Var2;
            }
            return hr1Var;
        }
        ni2Var.p0 = pi2Var;
        ni2Var.j1(rh2Var.a);
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c1(ni2 ni2Var, sh2 sh2Var, sp1 sp1Var) throws Throwable {
        li2 li2Var;
        if (sp1Var instanceof li2) {
            li2Var = (li2) sp1Var;
            int i = li2Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                li2Var.a0 = i - Integer.MIN_VALUE;
            } else {
                li2Var = new li2(ni2Var, sp1Var);
            }
        } else {
            li2Var = new li2(ni2Var, sp1Var);
        }
        Object obj = li2Var.Y;
        int i2 = li2Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            pi2 pi2Var = ni2Var.p0;
            if (pi2Var != null) {
                nx4 nx4Var = ni2Var.n0;
                if (nx4Var != null) {
                    qi2 qi2Var = new qi2(pi2Var);
                    li2Var.X = sh2Var;
                    li2Var.a0 = 1;
                    Object objA = nx4Var.a(qi2Var, li2Var);
                    hr1 hr1Var = hr1.U;
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                }
            }
            ni2Var.k1(sh2Var);
            return mm7.a;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        sh2Var = li2Var.X;
        fy9.e(obj);
        ni2Var.p0 = null;
        ni2Var.k1(sh2Var);
        return mm7.a;
    }

    public static void h1(ni2 ni2Var, lq5 lq5Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        nh2 nh2Var = ni2Var.x0;
        if (nh2Var == null) {
            nh2Var = new nh2();
            nh2Var.b = null;
            nh2Var.c = Long.MAX_VALUE;
            nh2Var.d = false;
            ni2Var.x0 = nh2Var;
        }
        nh2Var.b = lq5Var;
        nh2Var.c = j;
        mj3 mj3Var = ni2Var.B0;
        vd5 vd5Var = ni2Var.k0;
        if (mj3Var == null) {
            ni2Var.B0 = new mj3(vd5Var);
        } else {
            mj3Var.V = vd5Var;
            mj3Var.U = j2;
        }
        nh2Var.d = false;
        ni2Var.z0 = nh2Var;
    }

    @Override // defpackage.ev3
    public final void F() {
        dv3 dv3Var = this.C0;
        if (dv3Var != null) {
            dv3Var.a();
            ni2 ni2Var = dv3Var.U;
            if (ni2Var.q0) {
                ni2Var.i1(ph2.a);
            }
            dv3Var.a0 = null;
            ts8 ts8Var = dv3Var.d0;
            ts8Var.b = 0;
            ((px4) ts8Var.c).b = 0;
        }
    }

    @Override // defpackage.ev3
    public final void L(cf cfVar, eq5 eq5Var) {
        Object obj;
        Object obj2;
        char c;
        long j;
        float f;
        float fIntBitsToFloat;
        dv3 dv3Var;
        Object obj3;
        dv3 dv3Var2;
        Object obj4;
        Object obj5;
        int i = cfVar.V;
        ArrayList arrayList = (ArrayList) cfVar.W;
        if (this.m0) {
            if (this.C0 == null) {
                this.C0 = new dv3(this);
            }
            if (this.v0 == null) {
                dv3 dv3Var3 = this.C0;
                dv3Var3.getClass();
                tc3 tc3Var = new tc3(dv3Var3);
                X0(tc3Var);
                this.v0 = tc3Var;
            }
            dv3 dv3Var4 = this.C0;
            if (dv3Var4 != null) {
                ni2 ni2Var = dv3Var4.U;
                if (dv3Var4.Z == null) {
                    yu3 yu3Var = dv3Var4.V;
                    if (yu3Var == null) {
                        yu3Var = new yu3();
                        yu3Var.b = xu3.W;
                        yu3Var.c = false;
                        yu3Var.d = false;
                        dv3Var4.V = yu3Var;
                    }
                    dv3Var4.Z = yu3Var;
                }
                l5a l5aVar = dv3Var4.Z;
                if (l5aVar == null) {
                    ev2.o("currentDragState should not be null");
                    return;
                }
                boolean z = l5aVar instanceof yu3;
                eq5 eq5Var2 = eq5.U;
                boolean z2 = true;
                eq5 eq5Var3 = eq5.V;
                if (z) {
                    yu3 yu3Var2 = (yu3) l5aVar;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (!n5a.b((wu3) arrayList.get(i2))) {
                            return;
                        }
                    }
                    wu3 wu3Var = (wu3) df1.F(arrayList);
                    int i3 = cv3.a[yu3Var2.b.ordinal()];
                    xu3 xu3Var = xu3.V;
                    xu3 xu3Var2 = xu3.U;
                    xu3 xu3Var3 = i3 == 1 ? !ni2Var.p1() ? xu3Var2 : xu3Var : yu3Var2.b;
                    yu3Var2.b = xu3Var3;
                    if (eq5Var == eq5Var2) {
                        if (xu3Var3 == xu3Var) {
                            wu3Var.i = true;
                            yu3Var2.c = true;
                        }
                        yu3Var2.d = true;
                    }
                    if (eq5Var == eq5Var3) {
                        if (xu3Var3 == xu3Var2) {
                            dv3.c(dv3Var4, wu3Var, wu3Var.a, 0L, 12);
                            return;
                        }
                        if (yu3Var2.c) {
                            dv3Var4.f(wu3Var, wu3Var, new vu3(i), 0L);
                            dv3Var4.e(wu3Var, new vu3(i), 0L);
                            long j2 = wu3Var.a;
                            bv3 bv3Var = dv3Var4.W;
                            if (bv3Var == null) {
                                bv3Var = new bv3();
                                bv3Var.b = Long.MAX_VALUE;
                                dv3Var4.W = bv3Var;
                            }
                            bv3Var.b = j2;
                            dv3Var4.Z = bv3Var;
                            return;
                        }
                        return;
                    }
                    return;
                }
                boolean z3 = l5aVar instanceof av3;
                eq5 eq5Var4 = eq5.W;
                if (z3) {
                    av3 av3Var = (av3) l5aVar;
                    if (eq5Var == eq5Var2) {
                        return;
                    }
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            dv3Var = dv3Var4;
                            obj3 = null;
                            break;
                        }
                        obj3 = arrayList.get(i4);
                        dv3Var = dv3Var4;
                        if (hg9.c(((wu3) obj3).a, av3Var.c)) {
                            break;
                        }
                        i4++;
                        dv3Var4 = dv3Var;
                    }
                    wu3 wu3Var2 = (wu3) obj3;
                    if (wu3Var2 == null) {
                        int size3 = arrayList.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size3) {
                                obj5 = null;
                                break;
                            }
                            obj5 = arrayList.get(i5);
                            if (((wu3) obj5).d) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        wu3Var2 = (wu3) obj5;
                        if (wu3Var2 == null) {
                            dv3Var.a();
                            return;
                        }
                        av3Var.c = wu3Var2.a;
                    }
                    wu3 wu3Var3 = wu3Var2;
                    if (eq5Var != eq5Var3) {
                        dv3Var2 = dv3Var;
                    } else if (wu3Var3.i) {
                        dv3Var2 = dv3Var;
                        wu3 wu3Var4 = av3Var.b;
                        if (wu3Var4 == null) {
                            ev2.o("AwaitTouchSlop.initialDown was not initialized");
                            return;
                        }
                        long j3 = av3Var.c;
                        mj3 mj3Var = dv3Var2.b0;
                        if (mj3Var == null) {
                            ev2.o("AwaitTouchSlop.touchSlopDetector was not initialized");
                            return;
                        }
                        dv3Var2.b(wu3Var4, j3, mj3Var);
                    } else if (n5a.a(wu3Var3)) {
                        int size4 = arrayList.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size4) {
                                obj4 = null;
                                break;
                            }
                            Object obj6 = arrayList.get(i6);
                            if (((wu3) obj6).d) {
                                obj4 = obj6;
                                break;
                            }
                            i6++;
                        }
                        wu3 wu3Var5 = (wu3) obj4;
                        if (wu3Var5 == null) {
                            dv3Var.a();
                        } else {
                            av3Var.c = wu3Var5.a;
                        }
                        dv3Var2 = dv3Var;
                    } else {
                        yt7 yt7Var = (yt7) d39.b(ni2Var, ol1.t);
                        float f2 = hi2.a;
                        float fD = yt7Var.d();
                        dv3Var2 = dv3Var;
                        mj3 mj3Var2 = dv3Var2.b0;
                        if (mj3Var2 == null) {
                            ev2.o("Touch slop detector not initialized.");
                            return;
                        }
                        long jA = mj3.a(mj3Var2, n5a.e(wu3Var3, ni2Var.k0, new vu3(i), true), fD);
                        if ((9223372034707292159L & jA) != 9205357640488583168L) {
                            wu3Var3.i = true;
                            wu3 wu3Var6 = av3Var.b;
                            wu3Var6.getClass();
                            dv3Var2.f(wu3Var6, wu3Var3, new vu3(i), jA);
                            dv3Var2.e(wu3Var3, new vu3(i), jA);
                            long j4 = wu3Var3.a;
                            bv3 bv3Var2 = dv3Var2.W;
                            if (bv3Var2 == null) {
                                bv3Var2 = new bv3();
                                bv3Var2.b = Long.MAX_VALUE;
                                dv3Var2.W = bv3Var2;
                            }
                            bv3Var2.b = j4;
                            dv3Var2.Z = bv3Var2;
                        } else {
                            av3Var.d = true;
                        }
                    }
                    if (eq5Var == eq5Var4 && av3Var.d) {
                        if (!wu3Var3.i) {
                            av3Var.d = false;
                            return;
                        }
                        wu3 wu3Var7 = av3Var.b;
                        if (wu3Var7 == null) {
                            ev2.o("AwaitTouchSlop.initialDown was not initialized");
                            return;
                        }
                        long j5 = av3Var.c;
                        mj3 mj3Var3 = dv3Var2.b0;
                        if (mj3Var3 != null) {
                            dv3Var2.b(wu3Var7, j5, mj3Var3);
                            return;
                        } else {
                            ev2.o("AwaitTouchSlop.touchSlopDetector was not initialized");
                            return;
                        }
                    }
                    return;
                }
                if (l5aVar instanceof zu3) {
                    zu3 zu3Var = (zu3) l5aVar;
                    if (eq5Var != eq5Var4) {
                        return;
                    }
                    int size5 = arrayList.size();
                    for (int i7 = 0; i7 < size5; i7++) {
                        if (((wu3) arrayList.get(i7)).i) {
                            z2 = false;
                            break;
                        }
                    }
                    int size6 = arrayList.size();
                    for (int i8 = 0; i8 < size6; i8++) {
                        if (((wu3) arrayList.get(i8)).d) {
                            if (arrayList.isEmpty()) {
                                break;
                            }
                            if (z2) {
                                long jF = n5a.f((wu3) df1.F(arrayList), ni2Var.k0, new vu3(i));
                                wu3 wu3Var8 = zu3Var.b;
                                wu3Var8.getClass();
                                long jG = p95.g(jF, n5a.f(wu3Var8, ni2Var.k0, new vu3(i)));
                                wu3 wu3Var9 = zu3Var.b;
                                if (wu3Var9 != null) {
                                    dv3.c(dv3Var4, wu3Var9, zu3Var.c, jG, 8);
                                    return;
                                } else {
                                    ev2.o("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    dv3Var4.a();
                    return;
                }
                if (!(l5aVar instanceof bv3)) {
                    ev2.m();
                    return;
                }
                bv3 bv3Var3 = (bv3) l5aVar;
                if (eq5Var != eq5Var3) {
                    return;
                }
                long j6 = bv3Var3.b;
                int size7 = arrayList.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size7) {
                        obj = null;
                        break;
                    }
                    obj = arrayList.get(i9);
                    if (hg9.c(((wu3) obj).a, j6)) {
                        break;
                    } else {
                        i9++;
                    }
                }
                wu3 wu3Var10 = (wu3) obj;
                if (wu3Var10 == null) {
                    return;
                }
                long j7 = wu3Var10.c;
                boolean zA = n5a.a(wu3Var10);
                ph2 ph2Var = ph2.a;
                if (!zA) {
                    if (wu3Var10.i) {
                        ni2Var.i1(ph2Var);
                        return;
                    } else {
                        if (p95.d(n5a.e(wu3Var10, ni2Var.k0, new vu3(i), true)) == 0.0f) {
                            return;
                        }
                        dv3Var4.e(wu3Var10, new vu3(i), n5a.e(wu3Var10, ni2Var.k0, new vu3(i), false));
                        wu3Var10.i = true;
                        return;
                    }
                }
                int size8 = arrayList.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size8) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i10);
                    if (((wu3) obj2).d) {
                        break;
                    } else {
                        i10++;
                    }
                }
                wu3 wu3Var11 = (wu3) obj2;
                if (wu3Var11 != null) {
                    bv3Var3.b = wu3Var11.a;
                    return;
                }
                if (wu3Var10.i || !n5a.a(wu3Var10)) {
                    ni2Var.i1(ph2Var);
                } else {
                    th7 th7VarD = dv3Var4.d();
                    vd5 vd5Var = ni2Var.k0;
                    ts8 ts8Var = dv3Var4.c0;
                    yx4 yx4Var = (yx4) ts8Var.c;
                    char c2 = ' ';
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j7 >> 32));
                    long j8 = 4294967295L;
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j7 & 4294967295L));
                    if (n5a.b(wu3Var10)) {
                        ts8Var.b = 0;
                        yx4Var.d();
                    }
                    if (n5a.a(wu3Var10) || n5a.b(wu3Var10)) {
                        c = ' ';
                        j = 4294967295L;
                        f = 0.0f;
                    } else {
                        if (yx4Var.b == 3) {
                            int i11 = ts8Var.b;
                            ts8Var.b = i11 + 1;
                            yx4Var.o(i11, wu3Var10);
                        } else {
                            yx4Var.a(wu3Var10);
                        }
                        if (ts8Var.b == 3) {
                            ts8Var.b = 0;
                        }
                        Object[] objArr = yx4Var.a;
                        int i12 = yx4Var.b;
                        int i13 = 0;
                        float fIntBitsToFloat4 = 0.0f;
                        while (i13 < i12) {
                            char c3 = c2;
                            fIntBitsToFloat4 = Float.intBitsToFloat((int) (((wu3) objArr[i13]).c >> c3)) + fIntBitsToFloat4;
                            i13++;
                            c2 = c3;
                        }
                        c = c2;
                        f = 0.0f;
                        int i14 = yx4Var.b;
                        fIntBitsToFloat2 = fIntBitsToFloat4 / i14;
                        Object[] objArr2 = yx4Var.a;
                        float fIntBitsToFloat5 = 0.0f;
                        int i15 = 0;
                        while (i15 < i14) {
                            long j9 = j8;
                            fIntBitsToFloat5 += Float.intBitsToFloat((int) (((wu3) objArr2[i15]).c & j9));
                            i15++;
                            j8 = j9;
                        }
                        j = j8;
                        fIntBitsToFloat3 = fIntBitsToFloat5 / yx4Var.b;
                    }
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & j);
                    if (vd5Var != null) {
                        if (i == 1) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> c));
                        } else if (i == 2) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j));
                        }
                        jFloatToRawIntBits = vd5Var == vd5.V ? (((long) Float.floatToRawIntBits(f)) & j) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << c) : (((long) Float.floatToRawIntBits(f)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j);
                    }
                    ((jj4) th7VarD.V).g(wu3Var10.b, jFloatToRawIntBits);
                    float fA = ((yt7) d39.b(ni2Var, ol1.t)).a();
                    long jK = dv3Var4.d().k(po8.d(fA, fA));
                    jj4 jj4Var = (jj4) dv3Var4.d().V;
                    qs7 qs7Var = (qs7) jj4Var.V;
                    mv1[] mv1VarArr = qs7Var.d;
                    bt.s(0, mv1VarArr.length, null, mv1VarArr);
                    qs7Var.e = 0;
                    qs7 qs7Var2 = (qs7) jj4Var.W;
                    mv1[] mv1VarArr2 = qs7Var2.d;
                    bt.s(0, mv1VarArr2.length, null, mv1VarArr2);
                    qs7Var2.e = 0;
                    jj4Var.U = 0L;
                    ni2Var.i1(new sh2(dj2.b(jK), true));
                }
                dv3Var4.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:95:0x01ab  */
    public void O(dq5 dq5Var, eq5 eq5Var, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean z;
        Object obj4;
        Object obj5;
        boolean z2 = true;
        this.r0 = true;
        if (this.m0) {
            if (this.u0 == null) {
                tc3 tc3Var = new tc3(this);
                X0(tc3Var);
                this.u0 = tc3Var;
            }
            if (this.z0 == null) {
                lh2 lh2Var = this.s0;
                if (lh2Var == null) {
                    lh2Var = new lh2();
                    lh2Var.b = kh2.W;
                    lh2Var.c = false;
                    lh2Var.d = false;
                    this.s0 = lh2Var;
                }
                this.z0 = lh2Var;
            }
            pe9 pe9Var = this.z0;
            if (pe9Var == null) {
                ev2.o("currentDragState should not be null");
                return;
            }
            boolean z3 = pe9Var instanceof lh2;
            eq5 eq5Var2 = eq5.U;
            eq5 eq5Var3 = eq5.V;
            if (z3) {
                lh2 lh2Var2 = (lh2) pe9Var;
                if (!dq5Var.a.isEmpty() && i87.e(dq5Var, false)) {
                    lq5 lq5Var = (lq5) df1.F(dq5Var.a);
                    int i = ii2.a[lh2Var2.b.ordinal()];
                    kh2 kh2Var = kh2.V;
                    kh2 kh2Var2 = kh2.U;
                    kh2 kh2Var3 = i == 1 ? !p1() ? kh2Var2 : kh2Var : lh2Var2.b;
                    lh2Var2.b = kh2Var3;
                    if (eq5Var == eq5Var2) {
                        if (kh2Var3 == kh2Var) {
                            lq5Var.a();
                            lh2Var2.c = true;
                        }
                        lh2Var2.d = true;
                    }
                    if (eq5Var == eq5Var3) {
                        if (kh2Var3 == kh2Var2) {
                            h1(this, lq5Var, lq5Var.a, 0L, 12);
                            return;
                        }
                        if (lh2Var2.c) {
                            o1(lq5Var, lq5Var, 0L);
                            n1(0L, lq5Var);
                            long j2 = lq5Var.a;
                            oh2 oh2Var = this.w0;
                            if (oh2Var == null) {
                                oh2Var = new oh2();
                                oh2Var.b = Long.MAX_VALUE;
                                this.w0 = oh2Var;
                            }
                            oh2Var.b = j2;
                            this.z0 = oh2Var;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            boolean z4 = pe9Var instanceof nh2;
            eq5 eq5Var4 = eq5.W;
            if (!z4) {
                if (pe9Var instanceof mh2) {
                    mh2 mh2Var = (mh2) pe9Var;
                    if (eq5Var != eq5Var4) {
                        return;
                    }
                    List list = dq5Var.a;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (((lq5) list.get(i2)).c()) {
                            z2 = false;
                            break;
                        }
                    }
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (((lq5) list.get(i3)).d) {
                            if (list.isEmpty()) {
                                break;
                            }
                            if (z2) {
                                long j3 = ((lq5) df1.F(list)).c;
                                lq5 lq5Var2 = mh2Var.b;
                                lq5Var2.getClass();
                                long jG = p95.g(j3, lq5Var2.c);
                                lq5 lq5Var3 = mh2Var.b;
                                if (lq5Var3 != null) {
                                    h1(this, lq5Var3, mh2Var.c, jG, 8);
                                    return;
                                } else {
                                    ev2.o("AwaitGesturePickup.initialDown was not initialized.");
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    f1();
                    return;
                }
                if (!(pe9Var instanceof oh2)) {
                    ev2.m();
                    return;
                }
                oh2 oh2Var2 = (oh2) pe9Var;
                if (eq5Var != eq5Var3) {
                    return;
                }
                long j4 = oh2Var2.b;
                List list2 = dq5Var.a;
                int size3 = list2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj = null;
                        break;
                    }
                    obj = list2.get(i4);
                    if (hg9.c(((lq5) obj).a, j4)) {
                        break;
                    } else {
                        i4++;
                    }
                }
                lq5 lq5Var4 = (lq5) obj;
                if (lq5Var4 == null) {
                    return;
                }
                boolean zE = ag9.e(lq5Var4);
                Object obj6 = ph2.a;
                if (!zE) {
                    if (lq5Var4.c()) {
                        l1().c(obj6);
                        return;
                    } else {
                        if (p95.d(ag9.i(lq5Var4, true)) == 0.0f) {
                            return;
                        }
                        n1(ag9.i(lq5Var4, false), lq5Var4);
                        lq5Var4.a();
                        return;
                    }
                }
                List list3 = dq5Var.a;
                int size4 = list3.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list3.get(i5);
                    if (((lq5) obj2).d) {
                        break;
                    } else {
                        i5++;
                    }
                }
                lq5 lq5Var5 = (lq5) obj2;
                if (lq5Var5 != null) {
                    oh2Var2.b = lq5Var5.a;
                    return;
                }
                if (lq5Var4.c() || !ag9.e(lq5Var4)) {
                    l1().c(obj6);
                } else {
                    float fA = ((yt7) d39.b(this, ol1.t)).a();
                    ro8.a(m1(), lq5Var4);
                    long jK = m1().k(po8.d(fA, fA));
                    jj4 jj4Var = (jj4) m1().V;
                    qs7 qs7Var = (qs7) jj4Var.V;
                    mv1[] mv1VarArr = qs7Var.d;
                    bt.s(0, mv1VarArr.length, null, mv1VarArr);
                    qs7Var.e = 0;
                    qs7 qs7Var2 = (qs7) jj4Var.W;
                    mv1[] mv1VarArr2 = qs7Var2.d;
                    bt.s(0, mv1VarArr2.length, null, mv1VarArr2);
                    qs7Var2.e = 0;
                    jj4Var.U = 0L;
                    l1().c(new sh2(dj2.b(jK), false));
                    this.r0 = false;
                }
                f1();
                return;
            }
            nh2 nh2Var = (nh2) pe9Var;
            if (eq5Var == eq5Var2) {
                return;
            }
            List list4 = dq5Var.a;
            int size5 = list4.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size5) {
                    obj3 = null;
                    break;
                }
                obj3 = list4.get(i6);
                if (hg9.c(((lq5) obj3).a, nh2Var.c)) {
                    break;
                } else {
                    i6++;
                }
            }
            lq5 lq5Var6 = (lq5) obj3;
            if (lq5Var6 == null) {
                int size6 = list4.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list4.get(i7);
                    if (((lq5) obj5).d) {
                        break;
                    } else {
                        i7++;
                    }
                }
                lq5Var6 = (lq5) obj5;
                if (lq5Var6 == null) {
                    f1();
                    return;
                }
                nh2Var.c = lq5Var6.a;
            }
            if (eq5Var == eq5Var3) {
                if (lq5Var6.c()) {
                    lq5 lq5Var7 = nh2Var.b;
                    if (lq5Var7 == null) {
                        ev2.o("AwaitTouchSlop.initialDown was not initialized");
                        return;
                    }
                    long j5 = nh2Var.c;
                    mj3 mj3Var = this.B0;
                    if (mj3Var == null) {
                        ev2.o("AwaitTouchSlop.touchSlopDetector was not initialized");
                        return;
                    }
                    g1(lq5Var7, j5, mj3Var);
                } else if (ag9.e(lq5Var6)) {
                    int size7 = list4.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size7) {
                            obj4 = null;
                            break;
                        }
                        Object obj7 = list4.get(i8);
                        if (((lq5) obj7).d) {
                            obj4 = obj7;
                            break;
                        }
                        i8++;
                    }
                    lq5 lq5Var8 = (lq5) obj4;
                    if (lq5Var8 == null) {
                        f1();
                    } else {
                        nh2Var.c = lq5Var8.a;
                    }
                } else {
                    float fK = hi2.k((yt7) d39.b(this, ol1.t), lq5Var6.i);
                    mj3 mj3Var2 = this.B0;
                    if (mj3Var2 == null) {
                        ev2.o("Touch slop detector not initialized.");
                        return;
                    }
                    long jA = mj3.a(mj3Var2, ag9.i(lq5Var6, true), fK);
                    if ((9223372034707292159L & jA) != 9205357640488583168L) {
                        long jH = p95.h(this.t0, ag9.i(lq5Var6, false));
                        this.t0 = jH;
                        float fAtan2 = ((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (this.t0 & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jH >> 32))))) * 57.29578f;
                        vd5 vd5Var = this.k0;
                        if (vd5Var == null) {
                            z = true;
                        } else {
                            xi2 xi2Var = dj2.a;
                            if (vd5Var != vd5.V ? fAtan2 <= 30.0f || fAtan2 > 90.0f : fAtan2 > 30.0f) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        f26 f26Var = new f26();
                        q60 q60Var = new q60(fAtan2, f26Var, 3);
                        xi2 xi2Var2 = dj2.a;
                        i18.f(this, tc3.j0, new u4(28, new ip1(8, q60Var)));
                        if (z || !f26Var.U) {
                            lq5Var6.a();
                            lq5 lq5Var9 = nh2Var.b;
                            lq5Var9.getClass();
                            o1(lq5Var9, lq5Var6, jA);
                            n1(jA, lq5Var6);
                            long j6 = lq5Var6.a;
                            oh2 oh2Var3 = this.w0;
                            if (oh2Var3 == null) {
                                oh2Var3 = new oh2();
                                oh2Var3.b = Long.MAX_VALUE;
                                this.w0 = oh2Var3;
                            }
                            oh2Var3.b = j6;
                            this.z0 = oh2Var3;
                        } else {
                            nh2Var.d = true;
                        }
                    } else {
                        nh2Var.d = true;
                        this.t0 = p95.h(this.t0, ag9.i(lq5Var6, true));
                    }
                }
            }
            if (eq5Var == eq5Var4 && nh2Var.d) {
                if (!lq5Var6.c()) {
                    nh2Var.d = false;
                    return;
                }
                lq5 lq5Var10 = nh2Var.b;
                if (lq5Var10 == null) {
                    ev2.o("AwaitTouchSlop.initialDown was not initialized");
                    return;
                }
                long j7 = nh2Var.c;
                mj3 mj3Var3 = this.B0;
                if (mj3Var3 != null) {
                    g1(lq5Var10, j7, mj3Var3);
                } else {
                    ev2.o("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
            }
        }
    }

    @Override // defpackage.ku4
    public final void Q0() {
        this.q0 = false;
        d1();
        tc3 tc3Var = this.v0;
        if (tc3Var != null) {
            Y0(tc3Var);
        }
        tc3 tc3Var2 = this.u0;
        if (tc3Var2 != null) {
            Y0(tc3Var2);
        }
        this.v0 = null;
        this.u0 = null;
    }

    public final void d1() {
        pi2 pi2Var = this.p0;
        if (pi2Var != null) {
            nx4 nx4Var = this.n0;
            if (nx4Var != null) {
                nx4Var.b(new oi2(pi2Var));
            }
            this.p0 = null;
        }
    }

    public abstract Object e1(mi2 mi2Var, mi2 mi2Var2);

    public final void f1() {
        this.t0 = 0L;
        lh2 lh2Var = this.s0;
        kh2 kh2Var = kh2.W;
        if (lh2Var == null) {
            lh2Var = new lh2();
            lh2Var.b = kh2Var;
            lh2Var.c = false;
            lh2Var.d = false;
            this.s0 = lh2Var;
        }
        lh2Var.b = kh2Var;
        lh2Var.c = false;
        lh2Var.d = false;
        this.z0 = lh2Var;
    }

    public final void g1(lq5 lq5Var, long j, mj3 mj3Var) {
        mh2 mh2Var = this.y0;
        if (mh2Var == null) {
            mh2Var = new mh2();
            mh2Var.b = null;
            mh2Var.c = Long.MAX_VALUE;
            this.y0 = mh2Var;
        }
        mh2Var.b = lq5Var;
        mh2Var.c = j;
        mj3Var.U = 0L;
        this.z0 = mh2Var;
    }

    public final void i1(th2 th2Var) {
        if ((th2Var instanceof rh2) && !this.q0) {
            this.q0 = true;
            q1();
        }
        l1().c(th2Var);
    }

    public abstract void j1(long j);

    public abstract void k1(sh2 sh2Var);

    @Override // defpackage.wi2
    public final vd5 l() {
        return this.k0;
    }

    public final q81 l1() {
        o90 o90Var = this.o0;
        if (o90Var != null) {
            return o90Var;
        }
        ev2.o("Events channel not initialized.");
        return null;
    }

    public final th7 m1() {
        th7 th7Var = this.A0;
        if (th7Var != null) {
            return th7Var;
        }
        ev2.o("Velocity Tracker not initialized.");
        return null;
    }

    @Override // defpackage.oq5
    public final void n0() {
        if (this.r0) {
            f1();
            if (this.q0) {
                l1().c(ph2.a);
            }
            this.A0 = null;
        }
        this.r0 = false;
    }

    public final void n1(long j, lq5 lq5Var) {
        this.t0 = p95.h(this.t0, j);
        ro8.a(m1(), lq5Var);
        l1().c(new qh2(j, false));
    }

    public final void o1(lq5 lq5Var, lq5 lq5Var2, long j) {
        if (this.A0 == null) {
            this.A0 = new th7(4);
        }
        ro8.a(m1(), lq5Var);
        long jG = p95.g(lq5Var2.c, j);
        if (((Boolean) this.l0.n(new tq5(lq5Var.i))).booleanValue()) {
            if (!this.q0) {
                if (this.o0 == null) {
                    this.o0 = d58.a(Integer.MAX_VALUE, null, null, 6);
                }
                q1();
            }
            l1().c(new rh2(jG));
        }
    }

    public abstract boolean p1();

    public final void q1() {
        this.q0 = true;
        if (this.o0 == null) {
            this.o0 = d58.a(Integer.MAX_VALUE, null, null, 6);
        }
        t7a.e(L0(), null, null, new mi2(this, null), 3);
    }

    public final void r1(z83 z83Var, boolean z, nx4 nx4Var, vd5 vd5Var, boolean z2) {
        this.l0 = z83Var;
        boolean z3 = true;
        if (this.m0 != z) {
            this.m0 = z;
            if (!z) {
                tc3 tc3Var = this.v0;
                if (tc3Var != null) {
                    Y0(tc3Var);
                }
                tc3 tc3Var2 = this.u0;
                if (tc3Var2 != null) {
                    Y0(tc3Var2);
                }
                this.v0 = null;
                this.u0 = null;
                d1();
                this.C0 = null;
            }
            z2 = true;
        }
        if (!oz3.d(this.n0, nx4Var)) {
            d1();
            this.n0 = nx4Var;
        }
        if (this.k0 != vd5Var) {
            this.k0 = vd5Var;
        } else {
            z3 = z2;
        }
        if (z3) {
            boolean z4 = this.r0;
            ph2 ph2Var = ph2.a;
            if (z4) {
                f1();
                if (this.q0) {
                    l1().c(ph2Var);
                }
                this.A0 = null;
            }
            dv3 dv3Var = this.C0;
            if (dv3Var != null) {
                dv3Var.a();
                ni2 ni2Var = dv3Var.U;
                if (ni2Var.q0) {
                    ni2Var.i1(ph2Var);
                }
                dv3Var.a0 = null;
                ts8 ts8Var = dv3Var.d0;
                ts8Var.b = 0;
                ((px4) ts8Var.c).b = 0;
            }
        }
    }

    @Override // defpackage.rb3
    public final String z0() {
        if (!this.m0) {
            return "idle";
        }
        pe9 pe9Var = this.z0;
        if (pe9Var instanceof lh2) {
            return ((lh2) pe9Var).d ? "waiting" : "idle";
        }
        if ((pe9Var instanceof nh2) || (pe9Var instanceof mh2)) {
            return "waiting";
        }
        return pe9Var instanceof oh2 ? "recognized" : "idle";
    }
}
