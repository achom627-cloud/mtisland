package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ku0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ qx0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ku0(int i, qx0 qx0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = qx0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((ku0) v((rp1) obj2, (String) obj)).x(mm7Var);
                return mm7Var;
            case 1:
                ((ku0) v((rp1) obj2, (List) obj)).x(mm7Var);
                return mm7Var;
            case 2:
                ((ku0) v((rp1) obj2, (j21) obj)).x(mm7Var);
                return mm7Var;
            case 3:
                ((ku0) v((rp1) obj2, (um0) obj)).x(mm7Var);
                return mm7Var;
            case 4:
                ((ku0) v((rp1) obj2, (gr0) obj)).x(mm7Var);
                return mm7Var;
            case 5:
                ((ku0) v((rp1) obj2, (gr0) obj)).x(mm7Var);
                return mm7Var;
            case 6:
                return ((ku0) v((rp1) obj2, (us6) obj)).x(mm7Var);
            default:
                ((ku0) v((rp1) obj2, (List) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qx0 qx0Var = this.a0;
        switch (i) {
            case 0:
                ku0 ku0Var = new ku0(0, qx0Var, rp1Var);
                ku0Var.Z = obj;
                return ku0Var;
            case 1:
                ku0 ku0Var2 = new ku0(1, qx0Var, rp1Var);
                ku0Var2.Z = obj;
                return ku0Var2;
            case 2:
                ku0 ku0Var3 = new ku0(2, qx0Var, rp1Var);
                ku0Var3.Z = obj;
                return ku0Var3;
            case 3:
                ku0 ku0Var4 = new ku0(3, qx0Var, rp1Var);
                ku0Var4.Z = obj;
                return ku0Var4;
            case 4:
                ku0 ku0Var5 = new ku0(4, qx0Var, rp1Var);
                ku0Var5.Z = obj;
                return ku0Var5;
            case 5:
                ku0 ku0Var6 = new ku0(5, qx0Var, rp1Var);
                ku0Var6.Z = obj;
                return ku0Var6;
            case 6:
                ku0 ku0Var7 = new ku0(6, qx0Var, rp1Var);
                ku0Var7.Z = obj;
                return ku0Var7;
            default:
                ku0 ku0Var8 = new ku0(7, qx0Var, rp1Var);
                ku0Var8.Z = obj;
                return ku0Var8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01ec  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        us6 us6Var;
        Object[] objArr;
        int i = 1;
        int i2 = 0;
        int i3 = 3;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (this.Y) {
            case 0:
                String str = (String) this.Z;
                fy9.e(obj);
                qx0 qx0Var = this.a0;
                tz6 tz6Var = qx0Var.w0;
                er0 er0Var = (er0) tz6Var.getValue();
                if ((er0Var instanceof hr0) && oz3.d(((hr0) er0Var).b.a, str)) {
                    dz6 dz6Var = qx0Var.I0;
                    if (dz6Var != null) {
                        dz6Var.m(null);
                    }
                    tz6Var.j(er0Var, null);
                }
                hr0 hr0Var = (hr0) qx0Var.y0.getValue();
                if (oz3.d((hr0Var == null || (us6Var = hr0Var.b) == null) ? null : us6Var.a, str)) {
                    dz6 dz6Var2 = qx0Var.I0;
                    if (dz6Var2 != null) {
                        dz6Var2.m(null);
                    }
                    qx0Var.t(str);
                }
                zz0 zz0Var = (zz0) qx0Var.I.U.getValue();
                if (zz0Var instanceof xz0) {
                    g21 g21Var = ((xz0) zz0Var).a;
                    if (g21Var instanceof z11) {
                        us6 us6Var2 = ((z11) g21Var).b;
                        if (oz3.d(us6Var2.a, str) && us6Var2.r == null) {
                            qx0Var.o();
                        }
                    }
                }
                return mm7.a;
            case 1:
                List list = (List) this.Z;
                fy9.e(obj);
                this.a0.O.k(list);
                return mm7.a;
            case 2:
                j21 j21Var = (j21) this.Z;
                fy9.e(obj);
                qx0 qx0Var2 = this.a0;
                j21Var.getClass();
                qx0Var2.n(new m10((Object) qx0Var2, (Object) j21Var, true, (rp1) null, 1));
                return mm7.a;
            case 3:
                qx0 qx0Var3 = this.a0;
                um0 um0Var = (um0) this.Z;
                fy9.e(obj);
                int iOrdinal = um0Var.ordinal();
                if (iOrdinal == 0) {
                    qx0Var3.n(new ju0(i3, qx0Var3, objArr2 == true ? 1 : 0));
                } else {
                    if (iOrdinal != 1) {
                        ev2.m();
                        return null;
                    }
                    qx0Var3.o();
                }
                return mm7.a;
            case 4:
                rv2 rv2Var = rv2.g0;
                gr0 gr0Var = (gr0) this.Z;
                fy9.e(obj);
                qx0 qx0Var4 = this.a0;
                gr0Var.getClass();
                tz6 tz6Var2 = qx0Var4.w0;
                if (tz6Var2.getValue() instanceof gr0) {
                    Object value = tz6Var2.getValue();
                    value.getClass();
                    if (((gr0) value).a.b == rv2Var) {
                        objArr = true;
                    } else {
                        objArr = false;
                    }
                } else {
                    objArr = false;
                }
                i = gr0Var.a.b == rv2Var ? 0 : 1;
                if (objArr == false || i == 0) {
                    dz6 dz6Var3 = qx0Var4.H0;
                    if (dz6Var3 != null) {
                        dz6Var3.m(null);
                    }
                    qx0Var4.H0 = t7a.e(qx0Var4.a, null, null, new hw0(qx0Var4, gr0Var, objArr3 == true ? 1 : 0, i2), 3);
                }
                return mm7.a;
            case 5:
                gr0 gr0Var2 = (gr0) this.Z;
                fy9.e(obj);
                qx0 qx0Var5 = this.a0;
                dz6 dz6Var4 = qx0Var5.H0;
                if (dz6Var4 != null) {
                    dz6Var4.m(null);
                }
                qx0Var5.H0 = t7a.e(qx0Var5.a, null, null, new hw0(qx0Var5, gr0Var2, objArr4 == true ? 1 : 0, i), 3);
                return mm7.a;
            case 6:
                us6 us6Var3 = (us6) this.Z;
                fy9.e(obj);
                if (((Boolean) this.a0.P.getValue()).booleanValue() && !((rt0) this.a0.r0.U.getValue()).e) {
                    Log.d("NotifPipe", "skip " + (us6Var3 != null ? us6Var3.b : null) + ": device locked, lock screen off in settings");
                    return mm7.a;
                }
                if (us6Var3 != null) {
                    c85 c85Var = ((rt0) this.a0.r0.U.getValue()).b;
                    c85 c85Var2 = c85.U;
                    qx0 qx0Var6 = this.a0;
                    if (c85Var == c85Var2) {
                        Object value2 = qx0Var6.I.U.getValue();
                        xz0 xz0Var = value2 instanceof xz0 ? (xz0) value2 : null;
                        g21 g21Var2 = xz0Var != null ? xz0Var.a : null;
                        if (g21Var2 != null && !oz3.d(this.a0.r(), us6Var3.a)) {
                            Log.d("NotifPipe", "mini " + us6Var3.b + " under expanded " + m26.a(g21Var2.getClass()).d());
                        }
                        qx0 qx0Var7 = this.a0;
                        Log.i("TESTING notification", "notification: " + us6Var3.j);
                        if (oz3.d(qx0Var7.r(), us6Var3.a)) {
                            qx0.q(qx0Var7, us6Var3);
                        } else {
                            dz6 dz6Var5 = qx0Var7.I0;
                            if (dz6Var5 != null) {
                                dz6Var5.m(null);
                            }
                            hr0 hr0Var2 = new hr0((rt0) qx0Var7.r0.U.getValue(), us6Var3);
                            boolean z = ((Boolean) qx0Var7.y.U.getValue()).booleanValue() && !qx0Var7.b0.isEmpty();
                            if (z) {
                                er0 er0Var2 = (er0) qx0Var7.w0.getValue();
                                if (er0Var2 instanceof hr0) {
                                    qx0Var7.w0.j(er0Var2, null);
                                }
                                synchronized (qx0Var7.d0) {
                                    try {
                                        List list2 = qx0Var7.c0;
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj2 : list2) {
                                            if (((Number) obj2).longValue() != Long.MIN_VALUE) {
                                                arrayList.add(obj2);
                                            }
                                        }
                                        qx0Var7.c0 = arrayList;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                tz6 tz6Var3 = qx0Var7.y0;
                                tz6Var3.getClass();
                                tz6Var3.l(null, hr0Var2);
                                qx0Var7.s();
                            } else {
                                qx0Var7.t(null);
                            }
                            qx0Var7.I0 = t7a.e(qx0Var7.a, null, null, new on(z, qx0Var7, hr0Var2, us6Var3, null, 2), 3);
                        }
                    } else {
                        qx0Var6.n(new gw0(qx0Var6, us6Var3, true, ((rt0) qx0Var6.r0.U.getValue()).d, null));
                    }
                }
                return mm7.a;
            default:
                List list3 = (List) this.Z;
                fy9.e(obj);
                this.a0.b0 = list3;
                this.a0.s();
                return mm7.a;
        }
    }
}
