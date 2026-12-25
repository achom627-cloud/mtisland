package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rv0 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;

    public /* synthetic */ rv0(u13 u13Var, int i) {
        this.U = i;
        this.V = u13Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object a(rp1 rp1Var, Object obj) {
        yo2 yo2Var;
        if (rp1Var instanceof yo2) {
            yo2Var = (yo2) rp1Var;
            int i = yo2Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                yo2Var.Y = i - Integer.MIN_VALUE;
            } else {
                yo2Var = new yo2(this, rp1Var);
            }
        } else {
            yo2Var = new yo2(this, rp1Var);
        }
        Object obj2 = yo2Var.X;
        int i2 = yo2Var.Y;
        if (i2 == 0) {
            fy9.e(obj2);
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(ye1.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((y31) it.next()).a);
            }
            yo2Var.Y = 1;
            Object objB = this.V.b(arrayList, yo2Var);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj2);
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01de  */
    /* JADX WARN: Code duplicated, block: B:125:0x0239  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:193:0x0393  */
    /* JADX WARN: Code duplicated, block: B:222:0x041b  */
    /* JADX WARN: Code duplicated, block: B:247:0x047a  */
    /* JADX WARN: Code duplicated, block: B:278:0x04db  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:296:0x051b  */
    /* JADX WARN: Code duplicated, block: B:314:0x055c  */
    /* JADX WARN: Code duplicated, block: B:334:0x059c  */
    /* JADX WARN: Code duplicated, block: B:349:0x05da  */
    /* JADX WARN: Code duplicated, block: B:364:0x0618  */
    /* JADX WARN: Code duplicated, block: B:377:0x0644  */
    /* JADX WARN: Code duplicated, block: B:393:0x0687  */
    /* JADX WARN: Code duplicated, block: B:414:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:435:0x070c  */
    /* JADX WARN: Code duplicated, block: B:467:0x0776  */
    /* JADX WARN: Code duplicated, block: B:488:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:509:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:526:0x083b  */
    /* JADX WARN: Code duplicated, block: B:549:0x0887  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:571:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:591:0x0911  */
    /* JADX WARN: Code duplicated, block: B:613:0x095a  */
    /* JADX WARN: Code duplicated, block: B:631:0x0999  */
    /* JADX WARN: Code duplicated, block: B:73:0x0130  */
    /* JADX WARN: Code duplicated, block: B:91:0x017b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0035  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) throws Throwable {
        qv0 qv0Var;
        wv0 wv0Var;
        cw0 cw0Var;
        mz4 mz4Var;
        mw0 mw0Var;
        ow0 ow0Var;
        qw0 qw0Var;
        Object objN;
        sw0 sw0Var;
        vw0 vw0Var;
        yw0 yw0Var;
        ax0 ax0Var;
        cx0 cx0Var;
        ex0 ex0Var;
        gx0 gx0Var;
        boolean z;
        f51 f51Var;
        i51 i51Var;
        hd1 hd1Var;
        td1 td1Var;
        ld1 ld1Var;
        qd1 qd1Var;
        bz1 bz1Var;
        x22 x22Var;
        oy3 oy3Var;
        h52 h52Var;
        j52 j52Var;
        m52 m52Var;
        a72 a72Var;
        c72 c72Var;
        u72 u72Var;
        z72 z72Var;
        rl2 rl2Var;
        d33 d33Var;
        int i = this.U;
        yj0 yj0Var = yj0.U;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        i = 0;
        int i2 = 0;
        z = false;
        boolean z4 = false;
        z = false;
        z = false;
        boolean z5 = false;
        z = false;
        boolean z6 = false;
        z = false;
        boolean z7 = false;
        mm7 mm7Var = mm7.a;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof qv0) {
                    qv0Var = (qv0) rp1Var;
                    int i3 = qv0Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        qv0Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        qv0Var = new qv0(this, rp1Var);
                    }
                } else {
                    qv0Var = new qv0(this, rp1Var);
                }
                Object obj2 = qv0Var.X;
                int i4 = qv0Var.Y;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj2);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj2);
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((wn7) it.next()).b);
                }
                Set setR0 = df1.r0(arrayList);
                qv0Var.Y = 1;
                return u13Var.b(setR0, qv0Var) == hr1Var ? hr1Var : mm7Var;
            case 1:
                if (rp1Var instanceof wv0) {
                    wv0Var = (wv0) rp1Var;
                    int i5 = wv0Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        wv0Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        wv0Var = new wv0(this, rp1Var);
                    }
                } else {
                    wv0Var = new wv0(this, rp1Var);
                }
                Object obj3 = wv0Var.X;
                int i6 = wv0Var.Y;
                if (i6 == 0) {
                    fy9.e(obj3);
                    Boolean boolValueOf = Boolean.valueOf(((lv7) obj) != null);
                    wv0Var.Y = 1;
                    return u13Var.b(boolValueOf, wv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj3);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (rp1Var instanceof cw0) {
                    cw0Var = (cw0) rp1Var;
                    int i7 = cw0Var.Y;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        cw0Var.Y = i7 - Integer.MIN_VALUE;
                    } else {
                        cw0Var = new cw0(this, rp1Var);
                    }
                } else {
                    cw0Var = new cw0(this, rp1Var);
                }
                Object obj4 = cw0Var.X;
                int i8 = cw0Var.Y;
                if (i8 != 0) {
                    if (i8 == 1) {
                        fy9.e(obj4);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj4);
                ps1 ps1Var = (ps1) obj;
                if (ps1Var != null && ((mz4Var = ps1Var.v) == mz4.U || mz4Var == mz4.W)) {
                    z7 = true;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z7);
                cw0Var.Y = 1;
                return u13Var.b(boolValueOf2, cw0Var) == hr1Var ? hr1Var : mm7Var;
            case 3:
                if (rp1Var instanceof mw0) {
                    mw0Var = (mw0) rp1Var;
                    int i9 = mw0Var.Y;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        mw0Var.Y = i9 - Integer.MIN_VALUE;
                    } else {
                        mw0Var = new mw0(this, rp1Var);
                    }
                } else {
                    mw0Var = new mw0(this, rp1Var);
                }
                Object obj5 = mw0Var.X;
                int i10 = mw0Var.Y;
                if (i10 != 0) {
                    if (i10 == 1) {
                        fy9.e(obj5);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj5);
                vd6 vd6Var = (vd6) obj;
                if (vd6Var != null && vd6Var.z != yj0Var) {
                    z6 = true;
                }
                Boolean boolValueOf3 = Boolean.valueOf(z6);
                mw0Var.Y = 1;
                return u13Var.b(boolValueOf3, mw0Var) == hr1Var ? hr1Var : mm7Var;
            case 4:
                if (rp1Var instanceof ow0) {
                    ow0Var = (ow0) rp1Var;
                    int i11 = ow0Var.Y;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        ow0Var.Y = i11 - Integer.MIN_VALUE;
                    } else {
                        ow0Var = new ow0(this, rp1Var);
                    }
                } else {
                    ow0Var = new ow0(this, rp1Var);
                }
                Object obj6 = ow0Var.X;
                int i12 = ow0Var.Y;
                if (i12 != 0) {
                    if (i12 == 1) {
                        fy9.e(obj6);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj6);
                vd6 vd6Var2 = (vd6) obj;
                if (vd6Var2 != null && vd6Var2.z != yj0Var && vd6Var2.y) {
                    z5 = true;
                }
                Boolean boolValueOf4 = Boolean.valueOf(z5);
                ow0Var.Y = 1;
                return u13Var.b(boolValueOf4, ow0Var) == hr1Var ? hr1Var : mm7Var;
            case 5:
                if (rp1Var instanceof qw0) {
                    qw0Var = (qw0) rp1Var;
                    int i13 = qw0Var.Y;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        qw0Var.Y = i13 - Integer.MIN_VALUE;
                    } else {
                        qw0Var = new qw0(this, rp1Var);
                    }
                } else {
                    qw0Var = new qw0(this, rp1Var);
                }
                Object obj7 = qw0Var.X;
                int i14 = qw0Var.Y;
                if (i14 != 0) {
                    if (i14 == 1) {
                        fy9.e(obj7);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj7);
                ps1 ps1Var2 = (ps1) obj;
                objN = (ps1Var2 != null && r27.G(ps1Var2.c) && r27.G(ps1Var2.b)) ? null : ps1Var2;
                qw0Var.Y = 1;
                return u13Var.b(objN, qw0Var) == hr1Var ? hr1Var : mm7Var;
            case 6:
                if (rp1Var instanceof sw0) {
                    sw0Var = (sw0) rp1Var;
                    int i15 = sw0Var.Y;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        sw0Var.Y = i15 - Integer.MIN_VALUE;
                    } else {
                        sw0Var = new sw0(this, rp1Var);
                    }
                } else {
                    sw0Var = new sw0(this, rp1Var);
                }
                Object obj8 = sw0Var.X;
                int i16 = sw0Var.Y;
                if (i16 != 0) {
                    if (i16 == 1) {
                        fy9.e(obj8);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj8);
                if (r27.G((String) obj)) {
                    return mm7Var;
                }
                sw0Var.Y = 1;
                return u13Var.b(obj, sw0Var) == hr1Var ? hr1Var : mm7Var;
            case 7:
                if (rp1Var instanceof vw0) {
                    vw0Var = (vw0) rp1Var;
                    int i17 = vw0Var.Y;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        vw0Var.Y = i17 - Integer.MIN_VALUE;
                    } else {
                        vw0Var = new vw0(this, rp1Var);
                    }
                } else {
                    vw0Var = new vw0(this, rp1Var);
                }
                Object obj9 = vw0Var.X;
                int i18 = vw0Var.Y;
                if (i18 != 0) {
                    if (i18 == 1) {
                        fy9.e(obj9);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj9);
                cp5 cp5Var = (cp5) obj;
                if ((cp5Var != null ? cp5Var.b : 0L) <= 0) {
                    return mm7Var;
                }
                vw0Var.Y = 1;
                return u13Var.b(obj, vw0Var) == hr1Var ? hr1Var : mm7Var;
            case 8:
                if (rp1Var instanceof yw0) {
                    yw0Var = (yw0) rp1Var;
                    int i19 = yw0Var.Y;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        yw0Var.Y = i19 - Integer.MIN_VALUE;
                    } else {
                        yw0Var = new yw0(this, rp1Var);
                    }
                } else {
                    yw0Var = new yw0(this, rp1Var);
                }
                Object obj10 = yw0Var.X;
                int i20 = yw0Var.Y;
                if (i20 != 0) {
                    if (i20 == 1) {
                        fy9.e(obj10);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj10);
                tc1 tc1Var = (tc1) obj;
                Boolean boolValueOf5 = Boolean.valueOf((tc1Var != null ? tc1Var.b : 0L) >= 3600000);
                yw0Var.Y = 1;
                return u13Var.b(boolValueOf5, yw0Var) == hr1Var ? hr1Var : mm7Var;
            case 9:
                if (rp1Var instanceof ax0) {
                    ax0Var = (ax0) rp1Var;
                    int i21 = ax0Var.Y;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        ax0Var.Y = i21 - Integer.MIN_VALUE;
                    } else {
                        ax0Var = new ax0(this, rp1Var);
                    }
                } else {
                    ax0Var = new ax0(this, rp1Var);
                }
                Object obj11 = ax0Var.X;
                int i22 = ax0Var.Y;
                if (i22 != 0) {
                    if (i22 == 1) {
                        fy9.e(obj11);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj11);
                jd0 jd0Var = (jd0) obj;
                boolean z8 = (jd0Var != null ? jd0Var.b : 0L) >= 3600000;
                objN = jd0Var != null ? jd0Var.a : null;
                fs4 fs4Var = new fs4(z8, null, objN == null ? "" : objN, null, null, (jd0Var == null || jd0Var.f) ? false : true, 26);
                ax0Var.Y = 1;
                return u13Var.b(fs4Var, ax0Var) == hr1Var ? hr1Var : mm7Var;
            case 10:
                if (rp1Var instanceof cx0) {
                    cx0Var = (cx0) rp1Var;
                    int i23 = cx0Var.Y;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        cx0Var.Y = i23 - Integer.MIN_VALUE;
                    } else {
                        cx0Var = new cx0(this, rp1Var);
                    }
                } else {
                    cx0Var = new cx0(this, rp1Var);
                }
                Object obj12 = cx0Var.X;
                int i24 = cx0Var.Y;
                if (i24 != 0) {
                    if (i24 == 1) {
                        fy9.e(obj12);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj12);
                ps1 ps1Var3 = (ps1) obj;
                objN = ps1Var3 != null ? ps1Var3.p : null;
                Object obj13 = objN != null ? objN : "";
                cx0Var.Y = 1;
                return u13Var.b(obj13, cx0Var) == hr1Var ? hr1Var : mm7Var;
            case 11:
                if (rp1Var instanceof ex0) {
                    ex0Var = (ex0) rp1Var;
                    int i25 = ex0Var.Y;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        ex0Var.Y = i25 - Integer.MIN_VALUE;
                    } else {
                        ex0Var = new ex0(this, rp1Var);
                    }
                } else {
                    ex0Var = new ex0(this, rp1Var);
                }
                Object obj14 = ex0Var.X;
                int i26 = ex0Var.Y;
                if (i26 != 0) {
                    if (i26 == 1) {
                        fy9.e(obj14);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj14);
                cp5 cp5Var2 = (cp5) obj;
                Boolean boolValueOf6 = Boolean.valueOf((cp5Var2 != null ? cp5Var2.b : 0L) >= 3600000);
                ex0Var.Y = 1;
                return u13Var.b(boolValueOf6, ex0Var) == hr1Var ? hr1Var : mm7Var;
            case 12:
                if (rp1Var instanceof gx0) {
                    gx0Var = (gx0) rp1Var;
                    int i27 = gx0Var.Y;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        gx0Var.Y = i27 - Integer.MIN_VALUE;
                    } else {
                        gx0Var = new gx0(this, rp1Var);
                    }
                } else {
                    gx0Var = new gx0(this, rp1Var);
                }
                Object obj15 = gx0Var.X;
                int i28 = gx0Var.Y;
                if (i28 != 0) {
                    if (i28 == 1) {
                        fy9.e(obj15);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj15);
                mw5 mw5Var = (mw5) obj;
                ye yeVar = mw5Var.j;
                Long l = mw5Var.i;
                if (yeVar == null) {
                    qq qqVar = mw5Var.p;
                    z = (qqVar != null ? qqVar.c : null) != null;
                }
                String strE = taa.e(z, l, mw5Var.h, ln4.i(mw5Var.l * 100.0f));
                objN = l != null ? taa.n(po8.f(l.longValue())) : null;
                ch5 ch5Var = new ch5(strE, objN != null ? objN : "");
                gx0Var.Y = 1;
                return u13Var.b(ch5Var, gx0Var) == hr1Var ? hr1Var : mm7Var;
            case 13:
                if (rp1Var instanceof f51) {
                    f51Var = (f51) rp1Var;
                    int i29 = f51Var.Y;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        f51Var.Y = i29 - Integer.MIN_VALUE;
                    } else {
                        f51Var = new f51(this, rp1Var);
                    }
                } else {
                    f51Var = new f51(this, rp1Var);
                }
                Object obj16 = f51Var.X;
                int i30 = f51Var.Y;
                if (i30 == 0) {
                    fy9.e(obj16);
                    Boolean boolValueOf7 = Boolean.valueOf(((xc3) obj).a);
                    f51Var.Y = 1;
                    return u13Var.b(boolValueOf7, f51Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i30 == 1) {
                    fy9.e(obj16);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (rp1Var instanceof i51) {
                    i51Var = (i51) rp1Var;
                    int i31 = i51Var.Y;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        i51Var.Y = i31 - Integer.MIN_VALUE;
                    } else {
                        i51Var = new i51(this, rp1Var);
                    }
                } else {
                    i51Var = new i51(this, rp1Var);
                }
                Object obj17 = i51Var.X;
                int i32 = i51Var.Y;
                if (i32 == 0) {
                    fy9.e(obj17);
                    Boolean boolValueOf8 = Boolean.valueOf(((xc3) obj).a);
                    i51Var.Y = 1;
                    return u13Var.b(boolValueOf8, i51Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i32 == 1) {
                    fy9.e(obj17);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (rp1Var instanceof hd1) {
                    hd1Var = (hd1) rp1Var;
                    int i33 = hd1Var.Y;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        hd1Var.Y = i33 - Integer.MIN_VALUE;
                    } else {
                        hd1Var = new hd1(this, rp1Var);
                    }
                } else {
                    hd1Var = new hd1(this, rp1Var);
                }
                Object obj18 = hd1Var.X;
                int i34 = hd1Var.Y;
                if (i34 != 0) {
                    if (i34 == 1) {
                        fy9.e(obj18);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj18);
                tc1 tc1Var2 = (tc1) obj;
                if (tc1Var2 == null || (td1Var = tc1Var2.a) == null) {
                    td1Var = td1.V;
                }
                hd1Var.Y = 1;
                return u13Var.b(td1Var, hd1Var) == hr1Var ? hr1Var : mm7Var;
            case 16:
                if (rp1Var instanceof ld1) {
                    ld1Var = (ld1) rp1Var;
                    int i35 = ld1Var.Y;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        ld1Var.Y = i35 - Integer.MIN_VALUE;
                    } else {
                        ld1Var = new ld1(this, rp1Var);
                    }
                } else {
                    ld1Var = new ld1(this, rp1Var);
                }
                Object obj19 = ld1Var.X;
                int i36 = ld1Var.Y;
                if (i36 != 0) {
                    if (i36 == 1) {
                        fy9.e(obj19);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj19);
                tc1 tc1Var3 = (tc1) obj;
                Long l2 = new Long(tc1Var3 != null ? tc1Var3.b : 0L);
                ld1Var.Y = 1;
                return u13Var.b(l2, ld1Var) == hr1Var ? hr1Var : mm7Var;
            case 17:
                if (rp1Var instanceof qd1) {
                    qd1Var = (qd1) rp1Var;
                    int i37 = qd1Var.Y;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        qd1Var.Y = i37 - Integer.MIN_VALUE;
                    } else {
                        qd1Var = new qd1(this, rp1Var);
                    }
                } else {
                    qd1Var = new qd1(this, rp1Var);
                }
                Object obj20 = qd1Var.X;
                int i38 = qd1Var.Y;
                if (i38 != 0) {
                    if (i38 == 1) {
                        fy9.e(obj20);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj20);
                tc1 tc1Var4 = (tc1) obj;
                String strF = po8.f(tc1Var4 != null ? tc1Var4.b : 0L);
                qd1Var.Y = 1;
                return u13Var.b(strF, qd1Var) == hr1Var ? hr1Var : mm7Var;
            case 18:
                if (rp1Var instanceof bz1) {
                    bz1Var = (bz1) rp1Var;
                    int i39 = bz1Var.Y;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        bz1Var.Y = i39 - Integer.MIN_VALUE;
                    } else {
                        bz1Var = new bz1(this, rp1Var);
                    }
                } else {
                    bz1Var = new bz1(this, rp1Var);
                }
                Object obj21 = bz1Var.X;
                int i40 = bz1Var.Y;
                if (i40 == 0) {
                    fy9.e(obj21);
                    mz6 mz6Var = (mz6) obj;
                    if (mz6Var instanceof yz5) {
                        throw ((yz5) mz6Var).b;
                    }
                    if (mz6Var instanceof iv1) {
                        Object obj22 = ((iv1) mz6Var).b;
                        bz1Var.Y = 1;
                        return u13Var.b(obj22, bz1Var) == hr1Var ? hr1Var : mm7Var;
                    }
                    if ((mz6Var instanceof b03) || (mz6Var instanceof yl7) || (mz6Var instanceof t35)) {
                        ev2.r("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    } else {
                        ev2.m();
                    }
                } else {
                    if (i40 == 1) {
                        fy9.e(obj21);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 19:
                if (rp1Var instanceof x22) {
                    x22Var = (x22) rp1Var;
                    int i41 = x22Var.Y;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        x22Var.Y = i41 - Integer.MIN_VALUE;
                    } else {
                        x22Var = new x22(this, rp1Var);
                    }
                } else {
                    x22Var = new x22(this, rp1Var);
                }
                Object obj23 = x22Var.X;
                int i42 = x22Var.Y;
                if (i42 == 0) {
                    fy9.e(obj23);
                    Boolean bool = (Boolean) ((dy4) obj).c(n72.d);
                    if (oz3.d(bool, Boolean.TRUE)) {
                        oy3Var = oy3.V;
                    } else if (oz3.d(bool, Boolean.FALSE)) {
                        oy3Var = oy3.W;
                    } else if (bool == null) {
                        oy3Var = oy3.U;
                    } else {
                        ev2.m();
                    }
                    x22Var.Y = 1;
                    return u13Var.b(oy3Var, x22Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i42 == 1) {
                    fy9.e(obj23);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                if (rp1Var instanceof h52) {
                    h52Var = (h52) rp1Var;
                    int i43 = h52Var.Y;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        h52Var.Y = i43 - Integer.MIN_VALUE;
                    } else {
                        h52Var = new h52(this, rp1Var);
                    }
                } else {
                    h52Var = new h52(this, rp1Var);
                }
                Object obj24 = h52Var.X;
                int i44 = h52Var.Y;
                if (i44 != 0) {
                    if (i44 == 1) {
                        fy9.e(obj24);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj24);
                vy3<a85> vy3VarU = ((x9) obj).u();
                vy3VarU.getClass();
                ArrayList arrayList2 = new ArrayList(ye1.r(vy3VarU, 10));
                for (a85 a85Var : vy3VarU) {
                    a85Var.getClass();
                    arrayList2.add(e58.f(a85Var));
                }
                if (!arrayList2.isEmpty()) {
                    int size = arrayList2.size();
                    int i45 = 0;
                    while (i45 < size) {
                        Object obj25 = arrayList2.get(i45);
                        i45++;
                        nv2 nv2Var = (nv2) obj25;
                        if (!nv2Var.a && nv2Var.b != rv2.g0) {
                            z4 = true;
                        }
                    }
                }
                Boolean boolValueOf9 = Boolean.valueOf(z4);
                h52Var.Y = 1;
                return u13Var.b(boolValueOf9, h52Var) == hr1Var ? hr1Var : mm7Var;
            case 21:
                if (rp1Var instanceof j52) {
                    j52Var = (j52) rp1Var;
                    int i46 = j52Var.Y;
                    if ((i46 & Integer.MIN_VALUE) != 0) {
                        j52Var.Y = i46 - Integer.MIN_VALUE;
                    } else {
                        j52Var = new j52(this, rp1Var);
                    }
                } else {
                    j52Var = new j52(this, rp1Var);
                }
                Object obj26 = j52Var.X;
                int i47 = j52Var.Y;
                if (i47 != 0) {
                    if (i47 == 1) {
                        fy9.e(obj26);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj26);
                vy3<a85> vy3VarU2 = ((x9) obj).u();
                vy3VarU2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (a85 a85Var2 : vy3VarU2) {
                    ch5 ch5Var2 = new ch5(e58.g(a85Var2.z0()), e58.f(a85Var2));
                    linkedHashMap.put(ch5Var2.U, ch5Var2.V);
                }
                int size2 = linkedHashMap.size();
                Map map = linkedHashMap;
                if (size2 == 0) {
                    map = lr2.U;
                } else if (size2 == 1) {
                    Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                    Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
                    mapSingletonMap.getClass();
                    map = mapSingletonMap;
                }
                ft2 ft2Var = rv2.D0;
                int iD = xl4.d(ye1.r(ft2Var, 10));
                if (iD < 16) {
                    iD = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iD);
                i0 i0Var = new i0(z2 ? 1 : 0, ft2Var);
                while (i0Var.hasNext()) {
                    Object next = i0Var.next();
                    rv2 rv2Var = (rv2) next;
                    nv2 nv2Var2 = (nv2) map.get(rv2Var);
                    if (nv2Var2 == null) {
                        nv2Var2 = new nv2(rv2Var);
                    }
                    linkedHashMap2.put(next, nv2Var2);
                }
                j52Var.Y = 1;
                return u13Var.b(linkedHashMap2, j52Var) == hr1Var ? hr1Var : mm7Var;
            case 22:
                if (rp1Var instanceof m52) {
                    m52Var = (m52) rp1Var;
                    int i48 = m52Var.Y;
                    if ((i48 & Integer.MIN_VALUE) != 0) {
                        m52Var.Y = i48 - Integer.MIN_VALUE;
                    } else {
                        m52Var = new m52(this, rp1Var);
                    }
                } else {
                    m52Var = new m52(this, rp1Var);
                }
                Object obj27 = m52Var.X;
                int i49 = m52Var.Y;
                if (i49 != 0) {
                    if (i49 == 1) {
                        fy9.e(obj27);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj27);
                vy3 vy3VarU3 = ((x9) obj).u();
                vy3VarU3.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj28 : vy3VarU3) {
                    if (((a85) obj28).z0() != b85.V) {
                        arrayList3.add(obj28);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    int size3 = arrayList3.size();
                    int i50 = 0;
                    while (i50 < size3) {
                        Object obj29 = arrayList3.get(i50);
                        i50++;
                        if (((a85) obj29).s0() && (i2 = i2 + 1) < 0) {
                            qz8.p();
                            throw null;
                        }
                    }
                }
                Integer num = new Integer(i2);
                m52Var.Y = 1;
                return u13Var.b(num, m52Var) == hr1Var ? hr1Var : mm7Var;
            case 23:
                if (rp1Var instanceof a72) {
                    a72Var = (a72) rp1Var;
                    int i51 = a72Var.Y;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        a72Var.Y = i51 - Integer.MIN_VALUE;
                    } else {
                        a72Var = new a72(this, rp1Var);
                    }
                } else {
                    a72Var = new a72(this, rp1Var);
                }
                Object obj30 = a72Var.X;
                int i52 = a72Var.Y;
                if (i52 != 0) {
                    if (i52 == 1) {
                        fy9.e(obj30);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj30);
                v9 v9Var = (v9) obj;
                rd3 rd3Var = new rd3(h72.a(v9Var, j21.U), h72.a(v9Var, j21.W), h72.a(v9Var, j21.V), h72.a(v9Var, j21.Y), h72.a(v9Var, j21.Z));
                a72Var.Y = 1;
                return u13Var.b(rd3Var, a72Var) == hr1Var ? hr1Var : mm7Var;
            case 24:
                if (rp1Var instanceof c72) {
                    c72Var = (c72) rp1Var;
                    int i53 = c72Var.Y;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        c72Var.Y = i53 - Integer.MIN_VALUE;
                    } else {
                        c72Var = new c72(this, rp1Var);
                    }
                } else {
                    c72Var = new c72(this, rp1Var);
                }
                Object obj31 = c72Var.X;
                int i54 = c72Var.Y;
                if (i54 != 0) {
                    if (i54 == 1) {
                        fy9.e(obj31);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj31);
                vy3<vc3> vy3VarW = ((v9) obj).w();
                vy3VarW.getClass();
                ArrayList arrayList4 = new ArrayList(ye1.r(vy3VarW, 10));
                for (vc3 vc3Var : vy3VarW) {
                    vc3Var.getClass();
                    arrayList4.add(e58.h(vc3Var));
                }
                c72Var.Y = 1;
                return u13Var.b(arrayList4, c72Var) == hr1Var ? hr1Var : mm7Var;
            case 25:
                if (rp1Var instanceof u72) {
                    u72Var = (u72) rp1Var;
                    int i55 = u72Var.Y;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        u72Var.Y = i55 - Integer.MIN_VALUE;
                    } else {
                        u72Var = new u72(this, rp1Var);
                    }
                } else {
                    u72Var = new u72(this, rp1Var);
                }
                Object obj32 = u72Var.X;
                int i56 = u72Var.Y;
                if (i56 != 0) {
                    if (i56 == 1) {
                        fy9.e(obj32);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj32);
                vy3 vy3VarX = ((z9) obj).x();
                vy3VarX.getClass();
                ud6 ud6Var = (ud6) df1.H(vy3VarX);
                objN = ud6Var != null ? e58.l(ud6Var) : null;
                u72Var.Y = 1;
                return u13Var.b(objN, u72Var) == hr1Var ? hr1Var : mm7Var;
            case 26:
                if (rp1Var instanceof z72) {
                    z72Var = (z72) rp1Var;
                    int i57 = z72Var.Y;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        z72Var.Y = i57 - Integer.MIN_VALUE;
                    } else {
                        z72Var = new z72(this, rp1Var);
                    }
                } else {
                    z72Var = new z72(this, rp1Var);
                }
                Object obj33 = z72Var.X;
                int i58 = z72Var.Y;
                if (i58 != 0) {
                    if (i58 == 1) {
                        fy9.e(obj33);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj33);
                vy3<ud6> vy3VarX2 = ((z9) obj).x();
                vy3VarX2.getClass();
                ArrayList arrayList5 = new ArrayList(ye1.r(vy3VarX2, 10));
                for (ud6 ud6Var2 : vy3VarX2) {
                    ud6Var2.getClass();
                    arrayList5.add(e58.l(ud6Var2));
                }
                z72Var.Y = 1;
                return u13Var.b(arrayList5, z72Var) == hr1Var ? hr1Var : mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                if (rp1Var instanceof rl2) {
                    rl2Var = (rl2) rp1Var;
                    int i59 = rl2Var.Y;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        rl2Var.Y = i59 - Integer.MIN_VALUE;
                    } else {
                        rl2Var = new rl2(this, rp1Var);
                    }
                } else {
                    rl2Var = new rl2(this, rp1Var);
                }
                Object obj34 = rl2Var.X;
                int i60 = rl2Var.Y;
                if (i60 != 0) {
                    if (i60 == 1) {
                        fy9.e(obj34);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj34);
                List list2 = (List) obj;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (!((y31) it2.next()).a.K) {
                            z3 = true;
                        }
                    }
                }
                Boolean boolValueOf10 = Boolean.valueOf(z3);
                rl2Var.Y = 1;
                return u13Var.b(boolValueOf10, rl2Var) == hr1Var ? hr1Var : mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return a(rp1Var, obj);
            default:
                if (rp1Var instanceof d33) {
                    d33Var = (d33) rp1Var;
                    int i61 = d33Var.Y;
                    if ((i61 & Integer.MIN_VALUE) != 0) {
                        d33Var.Y = i61 - Integer.MIN_VALUE;
                    } else {
                        d33Var = new d33(this, rp1Var);
                    }
                } else {
                    d33Var = new d33(this, rp1Var);
                }
                Object obj35 = d33Var.X;
                int i62 = d33Var.Y;
                if (i62 != 0) {
                    if (i62 == 1) {
                        fy9.e(obj35);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj35);
                if (obj == null) {
                    return mm7Var;
                }
                d33Var.Y = 1;
                return u13Var.b(obj, d33Var) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
