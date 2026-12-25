package defpackage;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ea5 extends ln3 {
    public static final g77 d0 = new g77(new ba5(0));
    public final aa5 Y;
    public final Set Z = bt.K(new mn3[]{jp3.a, bx7.a, t96.a});
    public final xq1 a0;
    public final xq1 b0;
    public final Map c0;

    public ea5(aa5 aa5Var) {
        this.Y = aa5Var;
        Map mapSynchronizedMap = Collections.synchronizedMap(new o54(new p(1, this, ea5.class, "createOkHttpClient", "createOkHttpClient(Lio/ktor/client/plugins/HttpTimeoutConfig;)Lokhttp3/OkHttpClient;", 0, 0, 7), new p75(5), aa5Var.b));
        mapSynchronizedMap.getClass();
        this.c0 = mapSynchronizedMap;
        if (System.getProperty("kotlinx.io.pool.size.bytes") == null && oz3.d(System.getProperty("java.vm.name"), "Dalvik") && Runtime.getRuntime().maxMemory() > 10000000) {
            System.setProperty("kotlinx.io.pool.size.bytes", "2097152");
        }
        xq1 xq1VarH = e69.h(new y37(u6a.e(super.g())), new lr1(g68.X, 0));
        this.a0 = xq1VarH;
        this.b0 = super.g().F(xq1VarH);
        t7a.d(me3.U, super.g(), jr1.W, new yk3(this, null, 10));
    }

    @Override // defpackage.ln3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        vq1 vq1VarQ = this.a0.Q(m7a.d0);
        vq1VarQ.getClass();
        ((v04) vq1VarQ).y0();
    }

    @Override // defpackage.ln3, defpackage.gr1
    public final xq1 g() {
        return this.b0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object h(uw uwVar, sp1 sp1Var) {
        ca5 ca5Var;
        uw uwVar2;
        Object obj;
        String strE;
        String strE2;
        p46 o46Var;
        v17 v17Var;
        qp4 qp4VarA;
        if (sp1Var instanceof ca5) {
            ca5Var = (ca5) sp1Var;
            int i = ca5Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ca5Var.a0 = i - Integer.MIN_VALUE;
            } else {
                ca5Var = new ca5(this, sp1Var);
            }
        } else {
            ca5Var = new ca5(this, sp1Var);
        }
        ca5 ca5Var2 = ca5Var;
        Object obj2 = ca5Var2.Y;
        int i2 = ca5Var2.a0;
        Object obj3 = hr1.U;
        if (i2 == 0) {
            fy9.e(obj2);
            uwVar2 = uwVar;
            ca5Var2.X = uwVar2;
            ca5Var2.a0 = 1;
            Set set = yq7.a;
            xq1 xq1Var = ca5Var2.V;
            xq1Var.getClass();
            vq1 vq1VarQ = xq1Var.Q(j54.V);
            vq1VarQ.getClass();
            obj = ((j54) vq1VarQ).U;
            if (obj != obj3) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(obj2);
                return obj2;
            }
            if (i2 == 3) {
                fy9.e(obj2);
                return obj2;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        uw uwVar3 = ca5Var2.X;
        fy9.e(obj2);
        obj = obj2;
        uwVar2 = uwVar3;
        xq1 xq1Var2 = (xq1) obj;
        kf1 kf1Var = new kf1(12);
        no7 no7Var = (no7) uwVar2.c;
        be5 be5Var = (be5) uwVar2.b;
        kf1Var.O(no7Var.Z);
        yn3 yn3Var = (yn3) uwVar2.d;
        Set set2 = zn3.a;
        yn3Var.getClass();
        String str = yn3Var.a;
        int i3 = 0;
        boolean z = zn3.a.contains(yn3Var) && (be5Var instanceof fr2);
        lj3 lj3Var = (lj3) uwVar2.e;
        ha5 ha5Var = new ha5(z, kf1Var);
        Set set3 = yq7.a;
        ij3 ij3Var = new ij3(0);
        ij3Var.i(lj3Var);
        ij3Var.i(be5Var.c());
        ij3Var.H().d(new aw4(24, ha5Var));
        if (lj3Var.e("User-Agent") == null && be5Var.c().e("User-Agent") == null) {
            int i4 = qm5.a;
            ha5Var.k("User-Agent", "ktor-client");
        }
        gp1 gp1VarB = be5Var.b();
        if (gp1VarB != null) {
            strE = gp1VarB.toString();
        } else {
            strE = be5Var.c().e("Content-Type");
            if (strE == null) {
                strE = lj3Var.e("Content-Type");
            }
        }
        Long lA = be5Var.a();
        if ((lA == null || (strE2 = String.valueOf(lA.longValue())) == null) && (strE2 = be5Var.c().e("Content-Length")) == null) {
            strE2 = lj3Var.e("Content-Length");
        }
        if (strE != null) {
            ha5Var.k("Content-Type", strE);
        }
        if (strE2 != null) {
            ha5Var.k("Content-Length", strE2);
        }
        if (m4a.d(str)) {
            xq1Var2.getClass();
            this.Y.getClass();
            if (be5Var instanceof ae5) {
                byte[] bArrD = ((ae5) be5Var).d();
                int i5 = p46.a;
                p26 p26Var = qp4.b;
                try {
                    qp4VarA = v58.a(String.valueOf(be5Var.b()));
                } catch (IllegalArgumentException unused) {
                    qp4VarA = null;
                }
                int length = bArrD.length;
                l18.a(bArrD.length, 0L, length);
                o46Var = new o46(qp4VarA, length, bArrD);
            } else {
                if (be5Var instanceof wa2) {
                    v17Var = new v17(xq1Var2, be5Var.a(), new fa5(i3, be5Var));
                } else if (be5Var instanceof e91) {
                    v17Var = new v17(xq1Var2, null, new ga5(i3, xq1Var2, be5Var));
                } else {
                    if (!(be5Var instanceof fr2)) {
                        ev2.m();
                        return null;
                    }
                    int i6 = p46.a;
                    l18.a(0L, 0L, 0L);
                    o46Var = new o46(null, 0, new byte[0]);
                }
                o46Var = v17Var;
            }
        } else {
            o46Var = null;
        }
        kf1Var.H(str, o46Var);
        l46 l46Var = new l46(kf1Var);
        z95 z95Var = (z95) this.c0.get(uwVar2.b());
        if (z95Var == null) {
            ev2.r("OkHttpClient can't be constructed because HttpTimeout plugin is not installed");
            return null;
        }
        pu puVar = oo3.a;
        ca5Var2.X = null;
        ca5Var2.a0 = 3;
        Object objM = m(z95Var, l46Var, xq1Var2, uwVar2, ca5Var2);
        return objM == obj3 ? obj3 : objM;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object m(z95 z95Var, l46 l46Var, xq1 xq1Var, uw uwVar, sp1 sp1Var) {
        da5 da5Var;
        xq1 xq1Var2;
        la3 la3Var;
        uw uwVar2 = uwVar;
        if (sp1Var instanceof da5) {
            da5Var = (da5) sp1Var;
            int i = da5Var.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                da5Var.c0 = i - Integer.MIN_VALUE;
            } else {
                da5Var = new da5(this, sp1Var);
            }
        } else {
            da5Var = new da5(this, sp1Var);
        }
        Object obj = da5Var.a0;
        int i2 = da5Var.c0;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(obj);
            la3 la3VarA = g82.a(null);
            da5Var.X = xq1Var;
            da5Var.Y = uwVar2;
            da5Var.Z = la3VarA;
            da5Var.c0 = 1;
            wl0 wl0Var = new wl0(1, o6a.c(da5Var));
            wl0Var.x();
            z95Var.getClass();
            l46Var.getClass();
            o06 o06Var = new o06(z95Var, l46Var, false);
            vq1 vq1VarQ = xq1Var.Q(m7a.d0);
            vq1VarQ.getClass();
            ((t04) vq1VarQ).v(true, true, new ne0(o06Var, 1));
            o06Var.e(new ds1(uwVar2, wl0Var));
            Object objV = wl0Var.v();
            hr1 hr1Var = hr1.U;
            if (objV == hr1Var) {
                return hr1Var;
            }
            xq1Var2 = xq1Var;
            la3Var = la3VarA;
            obj = objV;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            la3 la3Var2 = da5Var.Z;
            uwVar2 = da5Var.Y;
            xq1 xq1Var3 = da5Var.X;
            fy9.e(obj);
            la3Var = la3Var2;
            xq1Var2 = xq1Var3;
        }
        w56 w56Var = (w56) obj;
        z56 z56Var = w56Var.a0;
        t7a.e(l69.a(this.a0.F((zq1) this.U.getValue()).F(new cr1("okhttp-response-body-close"))), null, jr1.W, new cz1(xq1Var2, z56Var, rp1Var, 26), 1);
        s90 s90VarK0 = z56Var.k0();
        eb0 eb0Var = new eb0(false);
        eb0 eb0Var2 = (eb0) a58.e(me3.U, xq1Var2, eb0Var, new ia5(s90VarK0, xq1Var2, eb0Var, uwVar2, null)).V;
        ip3 ip3Var = new ip3(w56Var.W, w56Var.X);
        cx5 cx5Var = w56Var.V;
        cx5Var.getClass();
        int iOrdinal = cx5Var.ordinal();
        go3 go3Var = go3.e;
        switch (iOrdinal) {
            case 0:
                go3Var = go3.g;
                break;
            case 1:
                go3Var = go3.f;
                break;
            case 2:
                go3Var = go3.h;
                break;
            case 3:
            case 4:
                break;
            case 5:
                go3Var = go3.i;
                break;
            case 6:
                go3Var = go3.d;
                break;
            default:
                ev2.m();
                return null;
        }
        go3 go3Var2 = go3Var;
        ka5 ka5Var = new ka5(w56Var.Z);
        if (eb0Var2 == null || ((wl1) uwVar2.g).d(oo3.a) == null) {
            return new wo3(ip3Var, la3Var, ka5Var, go3Var2, eb0Var2, xq1Var2);
        }
        e83.s();
        return null;
    }
}
