package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t48 {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Code duplicated, block: B:110:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:112:0x02af  */
    public static final void a(qx0 qx0Var, lu4 lu4Var, y31 y31Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2;
        oy4 oy4Var;
        boolean z;
        Object obj;
        lo8 lo8Var;
        k21 k21Var;
        float f;
        xj1 xj1Var;
        iu4 iu4Var;
        i07 i07Var;
        b30 b30Var;
        s86 s86Var;
        if1 if1Var;
        xj1 xj1Var2;
        xj1 xj1Var3;
        e04 e04Var;
        boolean z2;
        qx0 qx0Var2;
        boolean z3;
        Object objO;
        Object obj2;
        float f2;
        xj1 xj1Var4;
        boolean z4;
        ra3Var.c0(-18752456);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(qx0Var) : ra3Var.h(qx0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(y31Var) : ra3Var.h(y31Var) ? 256 : 128;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            Context context = (Context) ra3Var.j(id.b);
            Object objO2 = ra3Var.O();
            lo8 lo8Var2 = wk1.a;
            Object obj3 = objO2;
            if (objO2 == lo8Var2) {
                ji5 ji5VarK = a5a.k(new ch2(0.0f));
                ra3Var.k0(ji5VarK);
                obj3 = ji5VarK;
            }
            oy4 oy4Var2 = (oy4) obj3;
            float f3 = st6.z;
            int iH = xq7.h(f3, context) * 2;
            k21 k21Var2 = y31Var.a;
            if1 if1VarB = pg1Var.b(Boolean.valueOf(k21Var2.J), Long.valueOf(k21Var2.I));
            Object objO3 = ra3Var.O();
            Object obj4 = objO3;
            if (objO3 == lo8Var2) {
                s86 s86VarB = t86.b(f3);
                ra3Var.k0(s86VarB);
                obj4 = s86VarB;
            }
            s86 s86Var2 = (s86) obj4;
            Object objO4 = ra3Var.O();
            Object obj5 = objO4;
            if (objO4 == lo8Var2) {
                s86 s86VarA = t86.a(100);
                ra3Var.k0(s86VarA);
                obj5 = s86VarA;
            }
            s86 s86Var3 = (s86) obj5;
            Object objO5 = ra3Var.O();
            Object obj6 = objO5;
            if (objO5 == lo8Var2) {
                ji5 ji5VarK2 = a5a.k(null);
                ra3Var.k0(ji5VarK2);
                obj6 = ji5VarK2;
            }
            oy4 oy4Var3 = (oy4) obj6;
            Object objO6 = ra3Var.O();
            Object obj7 = objO6;
            if (objO6 == lo8Var2) {
                ra3Var.k0(-16777216);
                obj7 = -16777216;
            }
            int iIntValue = ((Number) obj7).intValue();
            Object objO7 = ra3Var.O();
            Object obj8 = objO7;
            if (objO7 == lo8Var2) {
                ra3Var.k0(-1);
                obj8 = -1;
            }
            int iIntValue2 = ((Number) obj8).intValue();
            boolean zH = ra3Var.h(context);
            Object objO8 = ra3Var.O();
            if (zH || objO8 == lo8Var2) {
                oy4Var = oy4Var2;
                z = false;
                mz mzVar = new mz(oy4Var, context, (int) (false ? 1 : 0));
                ra3Var.k0(mzVar);
                obj = mzVar;
            } else {
                oy4Var = oy4Var2;
                z = false;
                obj = objO8;
            }
            lu4 lu4VarC = ld9.c(lu4Var, (z83) obj);
            b30 b30Var2 = ro3.Z;
            sn4 sn4VarD = o70.d(b30Var2, z);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            oy4 oy4Var4 = oy4Var;
            boolean z5 = ra3Var.S;
            e04 e04Var2 = u64.M0;
            if (z5) {
                ra3Var.k(e04Var2);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var5 = m7a.a0;
            t58.e(xj1Var5, ra3Var, sn4VarD);
            xj1 xj1Var6 = m7a.Z;
            t58.e(xj1Var6, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var7 = m7a.b0;
            t58.e(xj1Var7, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var8 = m7a.Y;
            t58.e(xj1Var8, ra3Var, lu4VarD);
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarD2 = r48.d(nt6.e(nt6.c(iu4Var2, 1.0f), 48.0f), ef1.e, s86Var2);
            float f4 = st6.t;
            i07 i07Var2 = jn4.a;
            lu4 lu4VarD3 = s27.d(lu4VarD2, f4, ((hn4) ra3Var.j(i07Var2)).a.B, s86Var2);
            boolean zD = ra3Var.d(iH) | ((((i3 & 896) ^ 384) > 256 && ra3Var.h(y31Var)) || (i3 & 384) == 256);
            Object objO9 = ra3Var.O();
            if (zD || objO9 == lo8Var2) {
                lo8Var = lo8Var2;
                nz nzVar = new nz(iH, y31Var, iIntValue, iIntValue2, oy4Var3, 0);
                ra3Var.k0(nzVar);
                objO9 = nzVar;
            } else {
                lo8Var = lo8Var2;
            }
            lu4 lu4VarC2 = ld9.c(lu4VarD3, (z83) objO9);
            sn4 sn4VarD2 = o70.d(b30Var2, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarC2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var2);
            } else {
                ra3Var.n0();
            }
            t58.e(r27, ra3Var, sn4VarD2);
            t58.e(xj1Var6, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, r29, ra3Var);
            t58.e(r28, ra3Var, lu4VarD4);
            if (oy4Var3.getValue() != null) {
                ra3Var.a0(1759354828);
                ye yeVar = (ye) oy4Var3.getValue();
                if (yeVar == null) {
                    ra3Var.a0(1759354827);
                    z4 = false;
                    ra3Var.p(false);
                    ra3Var2 = ra3Var;
                    xj1Var4 = xj1Var7;
                    f2 = 2.0f;
                } else {
                    ra3Var.a0(1759354828);
                    lu4 lu4VarD5 = ny9.d(nt6.c, k21Var2.F ? 180.0f : 0.0f);
                    if ((i3 & 14) != 4) {
                        if ((i3 & 8) != 0) {
                            qx0Var2 = qx0Var;
                            if (ra3Var.h(qx0Var2)) {
                            }
                            objO = ra3Var.O();
                            if (z3) {
                                oz ozVar = new oz(qx0Var2, 0);
                                ra3Var.k0(ozVar);
                                obj2 = ozVar;
                            } else {
                                obj2 = objO;
                                if (objO == lo8Var) {
                                    oz ozVar2 = new oz(qx0Var2, 0);
                                    ra3Var.k0(ozVar2);
                                    obj2 = ozVar2;
                                }
                            }
                            f2 = 2.0f;
                            ra3Var2 = ra3Var;
                            xj1Var4 = r29;
                            e5a.c(yeVar, null, u58.b(lu4VarD5, false, null, null, (x83) obj2, 15), null, null, ra3Var2, 48, 248);
                            z4 = false;
                            ra3Var2.p(false);
                        } else {
                            qx0Var2 = qx0Var;
                        }
                        z3 = false;
                        objO = ra3Var.O();
                        if (z3) {
                            obj2 = objO;
                            if (objO == lo8Var) {
                                oz ozVar3 = new oz(qx0Var2, 0);
                                ra3Var.k0(ozVar3);
                                obj2 = ozVar3;
                            }
                        } else {
                            oz ozVar4 = new oz(qx0Var2, 0);
                            ra3Var.k0(ozVar4);
                            obj2 = ozVar4;
                        }
                        f2 = 2.0f;
                        ra3Var2 = ra3Var;
                        xj1Var4 = r29;
                        e5a.c(yeVar, null, u58.b(lu4VarD5, false, null, null, (x83) obj2, 15), null, null, ra3Var2, 48, 248);
                        z4 = false;
                        ra3Var2.p(false);
                    } else {
                        qx0Var2 = qx0Var;
                    }
                    z3 = true;
                    objO = ra3Var.O();
                    if (z3) {
                        obj2 = objO;
                        if (objO == lo8Var) {
                            oz ozVar5 = new oz(qx0Var2, 0);
                            ra3Var.k0(ozVar5);
                            obj2 = ozVar5;
                        }
                    } else {
                        oz ozVar6 = new oz(qx0Var2, 0);
                        ra3Var.k0(ozVar6);
                        obj2 = ozVar6;
                    }
                    f2 = 2.0f;
                    ra3Var2 = ra3Var;
                    xj1Var4 = r29;
                    e5a.c(yeVar, null, u58.b(lu4VarD5, false, null, null, (x83) obj2, 15), null, null, ra3Var2, 48, 248);
                    z4 = false;
                    ra3Var2.p(false);
                }
                ra3Var2.p(z4);
                xj1Var2 = xj1Var4;
                f = f2;
                iu4Var = iu4Var2;
                b30Var = b30Var2;
                e04Var = e04Var2;
                k21Var = k21Var2;
                s86Var = s86Var3;
                if1Var = if1VarB;
                xj1Var = xj1Var8;
                i07Var = i07Var2;
                xj1Var3 = xj1Var5;
                z2 = z4;
            } else {
                ra3Var.a0(1759789541);
                k21Var = k21Var2;
                f = 2.0f;
                xj1Var = r28;
                iu4Var = iu4Var2;
                i07Var = r30;
                b30Var = b30Var2;
                s86Var = s86Var3;
                if1Var = if1VarB;
                xj1Var2 = r29;
                xj1Var3 = r27;
                e04Var = e04Var2;
                z2 = false;
                nc7.b(p6a.c(R.string.add_barcode_error_size, ra3Var), t70.a.a(ze9.j(r48.d(nt6.q(iu4Var2, 3), ((hn4) ra3Var.j(r30)).a.h, s86Var3), st6.A / 2.0f, 2.0f), b30Var2), ((hn4) ra3Var.j(r30)).a.i, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(r30)).b.n, ra3Var, 0, 24576, 114680);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            lu4 lu4VarM = ze9.m(nt6.c, 0.0f, ((ch2) oy4Var4.getValue()).U, 0.0f, 0.0f, 13);
            sn4 sn4VarD3 = o70.d(b30Var, z2);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD6 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var3, ra3Var2, sn4VarD3);
            t58.e(xj1Var6, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD6);
            boolean zD2 = j89.d(ra3Var2);
            k21 k21Var3 = k21Var;
            if (k21Var3.H.length() > 0) {
                ra3Var2.a0(2130449644);
                if1 if1Var2 = if1Var;
                nc7.b(k21Var3.H, ze9.j(r48.d(nt6.q(iu4Var, 3), if1Var2.c(zD2), s86Var), st6.A / f, 4.0f), if1Var2.b(zD2), null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ze9.n(((hn4) ra3Var2.j(i07Var)).b.n, k21Var3.j0), ra3Var, 0, 0, 131064);
                ra3Var2 = ra3Var;
                ra3Var2.p(z2);
            } else {
                ra3Var2.a0(2130942637);
                ra3Var2.p(z2);
            }
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new pz(qx0Var, lu4Var, y31Var, i, 0);
        }
    }

    public static final Object[] b(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        bt.o(0, i, 6, objArr, objArr2);
        bt.k(i + 2, i, objArr.length, objArr, objArr2);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final Object[] c(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        bt.o(0, i, 6, objArr, objArr2);
        bt.k(i, i + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] d(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        bt.o(0, i, 6, objArr, objArr2);
        bt.k(i, i + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final int e(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final ui4 f(vi4[] vi4VarArr, ra3 ra3Var) {
        ra3Var.b0(-395574495);
        int iHashCode = Arrays.hashCode(vi4VarArr);
        ra3Var.b0(34468001);
        boolean zD = ra3Var.d(iHashCode);
        Object objO = ra3Var.O();
        if (zD || objO == wk1.a) {
            objO = new ui4(bt.I(vi4VarArr));
            ra3Var.k0(objO);
        }
        ui4 ui4Var = (ui4) objO;
        ra3Var.p(false);
        ra3Var.p(false);
        return ui4Var;
    }

    public static final vi4 g(Object obj, Object obj2, String[] strArr, ra3 ra3Var) {
        ra3Var.b0(-1788530187);
        ra3Var.b0(1613443961);
        boolean zF = ra3Var.f(strArr);
        Object objO = ra3Var.O();
        Object obj3 = wk1.a;
        if (zF || objO == obj3) {
            objO = new d44((String[]) Arrays.copyOf(strArr, strArr.length));
            ra3Var.k0(objO);
        }
        d44 d44Var = (d44) objO;
        ra3Var.p(false);
        ra3Var.b0(1613444012);
        boolean zF2 = ra3Var.f(d44Var) | ra3Var.f(obj2);
        Object objO2 = ra3Var.O();
        if (zF2 || objO2 == obj3) {
            objO2 = new vi4(obj, d44Var, obj2);
            ra3Var.k0(objO2);
        }
        vi4 vi4Var = (vi4) objO2;
        ra3Var.p(false);
        ra3Var.p(false);
        return vi4Var;
    }
}
