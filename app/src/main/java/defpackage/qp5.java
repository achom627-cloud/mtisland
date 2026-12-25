package defpackage;

import android.view.MotionEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qp5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ qp5(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        long jC;
        int i = 0;
        int i2 = 19;
        int i3 = 2;
        rp1 rp1Var = null;
        int i4 = 1;
        switch (this.U) {
            case 0:
                return Integer.valueOf(df9.d((List) this.V, (tw6) this.W, ((Integer) obj).intValue()).a);
            case 1:
                gh5 gh5Var = (gh5) this.V;
                rq5 rq5Var = (rq5) this.W;
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 0) {
                    gh5Var.W = ((Boolean) rq5Var.d().n(motionEvent)).booleanValue() ? qq5.V : qq5.W;
                } else {
                    rq5Var.d().n(motionEvent);
                }
                return mm7.a;
            case 2:
                hy hyVar = (hy) this.V;
                ik1 ik1Var = (ik1) this.W;
                hyVar.a(ik1Var);
                return new my(8, hyVar, ik1Var);
            case 3:
                tl5 tl5Var = (tl5) this.V;
                fy5 fy5Var = (fy5) this.W;
                sl5 sl5Var = (sl5) obj;
                sl5Var.getClass();
                sl5.s(sl5Var, tl5Var, 0, 0, fy5Var.m0, 4);
                return mm7.a;
            case 4:
                s16 s16Var = (s16) this.V;
                Throwable th = (Throwable) this.W;
                Throwable th2 = (Throwable) obj;
                synchronized (s16Var.c) {
                    if (th == null) {
                        th = null;
                    } else if (th2 != null) {
                        try {
                            if (th2 instanceof CancellationException) {
                                th2 = null;
                            }
                            if (th2 != null) {
                                fv9.a(th, th2);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    s16Var.e = th;
                    tz6 tz6Var = s16Var.u;
                    p16 p16Var = p16.U;
                    tz6Var.getClass();
                    tz6Var.l(null, p16Var);
                }
                return mm7.a;
            case 5:
                il1 il1Var = (il1) this.V;
                iy4 iy4Var = (iy4) this.W;
                il1Var.z(obj);
                if (iy4Var != null) {
                    iy4Var.a(obj);
                }
                return mm7.a;
            case 6:
                al4 al4Var = (al4) this.V;
                q05 q05Var = (q05) this.W;
                n05 n05Var = (n05) obj;
                n05Var.getClass();
                d29.a(n05Var, "main_menu", null, new ij1(-1164450068, true, new kd6(al4Var, q05Var)), 254);
                d29.a(n05Var, "capsule_settings", null, new ij1(-1125265757, true, new jd6(q05Var, 17)), 254);
                d29.a(n05Var, "settings", null, new ij1(976562788, true, new jd6(q05Var, 18)), 254);
                return mm7.a;
            case 7:
                vf6 vf6Var = (vf6) this.V;
                wf6 wf6Var = (wf6) this.W;
                qh2 qh2Var = (qh2) obj;
                float f = qh2Var.b ? -1.0f : 1.0f;
                long j = qh2Var.a;
                vf6Var.a(1, p95.i(f, wf6Var.d == vd5.V ? p95.a(j, 0.0f, 0.0f, 1) : p95.a(j, 0.0f, 0.0f, 2)));
                return mm7.a;
            case 8:
                wg6 wg6Var = (wg6) this.V;
                oq3 oq3Var = (oq3) this.W;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str = oq3Var.b;
                t04 t04Var = wg6Var.c;
                rp1 rp1Var2 = null;
                if (t04Var != null) {
                    t04Var.m(null);
                }
                wg6Var.c = xq7.I(wg6Var, new r10(zBooleanValue, wg6Var, str, rp1Var2, 7));
                return mm7.a;
            case 9:
                qz6 qz6Var = (qz6) this.V;
                wg6 wg6Var2 = (wg6) this.W;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                Iterator it = ((Iterable) qz6Var.getValue()).iterator();
                while (true) {
                    int i5 = i;
                    if (!it.hasNext()) {
                        return mm7.a;
                    }
                    Object next = it.next();
                    i = i5 + 1;
                    if (i5 < 0) {
                        qz8.q();
                        throw null;
                    }
                    j94.g(j94Var, null, new ij1(276148316, true, new ug6(i5, 0, qz6Var, (oq3) next, wg6Var2)), 3);
                }
                break;
            case 10:
                lj ljVar = (lj) this.V;
                af6 af6Var = (af6) this.W;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.p(((Number) af6Var.a.getValue()).floatValue() + ((Number) ljVar.e()).floatValue());
                return mm7.a;
            case 11:
                Boolean bool = (Boolean) this.V;
                fo6 fo6Var = (fo6) this.W;
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                j94.g(j94Var2, "switch", new ij1(-1389700404, true, new dw5(i3, bool, fo6Var)), 2);
                j94.g(j94Var2, "info", p49.a, 2);
                return mm7.a;
            case 12:
                qr6 qr6Var = (qr6) this.V;
                mr6 mr6Var = (mr6) this.W;
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                qr6Var.b.e(l96Var, mr6Var);
                return mm7.a;
            case 13:
                zf zfVar = (zf) this.V;
                qz6 qz6Var2 = (qz6) this.W;
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                ic1 ic1Var = w64Var.U.V;
                long jY = ic1Var.y();
                ic1Var.q().m();
                try {
                    ((i36) ic1Var.V).E(zfVar, 1);
                    lj2.G0(w64Var, zfVar, ((ef1) qz6Var2.getValue()).a, 0.0f, null, 60);
                    w64Var.a();
                    return mm7.a;
                } finally {
                    uq1.r(ic1Var, jY);
                }
            case 14:
                sl5.s((sl5) obj, (tl5) this.V, 0, 0, ((ss6) this.W).y0, 4);
                return mm7.a;
            case 15:
                t7a.e((gr1) this.V, null, null, new ge6(((Boolean) obj).booleanValue(), (oy4) this.W, rp1Var, i4), 3);
                return mm7.a;
            case 16:
                List list = (List) this.V;
                pz6 pz6Var = (pz6) this.W;
                Throwable th4 = (Throwable) obj;
                if (th4 != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((ei1) it2.next()).y0(th4);
                    }
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((ei1) it3.next()).e0(mm7.a);
                    }
                }
                synchronized (pz6Var.d) {
                    pz6Var.f.removeAll(list);
                }
                return mm7.a;
            case 17:
                HashMap map = (HashMap) this.V;
                mi0 mi0Var = (mi0) this.W;
                to7 to7Var = (to7) obj;
                to7Var.getClass();
                Object obj2 = map.get(to7Var);
                if (obj2 == null) {
                    ev2.o("Required value was null.");
                    return null;
                }
                cl0 cl0Var = (cl0) obj2;
                qp7 qp7VarO = to7Var.o(mi0Var, cl0Var.a, cl0Var.b);
                qp7VarO.getClass();
                return qp7VarO;
            case 18:
                int[] iArr = (int[]) this.V;
                fi5 fi5Var = (fi5) this.W;
                w64 w64Var2 = (w64) obj;
                w64Var2.getClass();
                float f2 = iArr[0];
                if (f2 <= 0.0f) {
                    w64Var2.a();
                } else {
                    cm0 cm0Var = w64Var2.U;
                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (cm0Var.d() >> 32)) * 0.2f) - (fi5Var.i() * w64Var2.C(32.0f));
                    int iMax = Math.max(0, (int) Math.floor((-fIntBitsToFloat) / f2));
                    while (true) {
                        float f3 = (iMax * f2) + fIntBitsToFloat;
                        if (f3 < Float.intBitsToFloat((int) (cm0Var.d() >> 32))) {
                            ((i36) cm0Var.V.V).U(f3, 0.0f);
                            try {
                                w64Var2.a();
                                ((i36) cm0Var.V.V).U(-f3, -0.0f);
                                iMax++;
                            } catch (Throwable th5) {
                                ((i36) cm0Var.V.V).U(-f3, -0.0f);
                                throw th5;
                            }
                        }
                    }
                }
                return mm7.a;
            case 19:
                oc0 oc0Var = (oc0) obj;
                return oc0Var.a(new x(i2, new qp5(20, ((mo6) this.V).a(oc0Var.U.d(), oc0Var.U.getLayoutDirection(), oc0Var), (oa7) this.W)));
            case 20:
                d89.c((lj2) obj, (c89) this.V, ((oa7) this.W).a(), 60);
                return mm7.a;
            case 21:
                return new my(9, (oy4) this.V, (nx4) this.W);
            case 22:
                ne7 ne7Var = (ne7) this.V;
                ie7 ie7Var = (ie7) this.W;
                ((Integer) obj).getClass();
                ie7Var.getClass();
                ne7Var.j = ie7Var;
                me7 me7Var = (me7) ne7Var.h.getValue();
                int iOrdinal = ie7Var.ordinal();
                if (iOrdinal == 0) {
                    jC = me7Var.a.c(me7Var.b);
                } else if (iOrdinal == 1) {
                    jC = me7Var.a.d(me7Var.b);
                } else {
                    if (iOrdinal != 2) {
                        ev2.m();
                        return null;
                    }
                    jC = me7Var.a.b(me7Var.b);
                }
                xq7.I(ne7Var, new k8(ne7Var, jC, (rp1) null, 6));
                return mm7.a;
            case 23:
                qz6 qz6Var3 = (qz6) this.V;
                qz6 qz6Var4 = (qz6) this.W;
                v66 v66Var2 = (v66) obj;
                v66Var2.r(((Number) qz6Var3.getValue()).floatValue());
                v66Var2.s(((Number) qz6Var3.getValue()).floatValue());
                v66Var2.c(((Number) qz6Var4.getValue()).floatValue());
                return mm7.a;
            case 24:
                t7a.e((gr1) this.V, null, jr1.X, new fy0((fi7) this.W, null), 1);
                return new lg(3);
            case 25:
                fi7 fi7Var = (fi7) this.V;
                di7 di7Var = (di7) this.W;
                fi7Var.j.add(di7Var);
                return new my(12, fi7Var, di7Var);
            case 26:
                p00 p00Var = (p00) this.V;
                ((jg6) p00Var).R(new xw6(new qp5(27, Thread.currentThread(), (gr1) this.W)));
                return new j4(15, p00Var);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                Object obj3 = this.V;
                gr1 gr1Var = (gr1) this.W;
                x83 x83Var = (x83) obj;
                if (obj3 == Thread.currentThread()) {
                    x83Var.c();
                } else {
                    t7a.e(gr1Var, null, null, new i7(x83Var, rp1Var, i2), 3);
                }
                return mm7.a;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                fi7 fi7Var2 = (fi7) this.V;
                fi7 fi7Var3 = (fi7) this.W;
                fi7Var2.k.add(fi7Var3);
                return new my(10, fi7Var2, fi7Var3);
            default:
                return new my(11, (fi7) this.V, (ai7) this.W);
        }
    }
}
