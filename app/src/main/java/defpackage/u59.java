package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u59 {
    public static final ij1 a = new ij1(-993896160, false, new xj1(1, (byte) 0));

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v32 ab4
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void a(final defpackage.ac7 r62, defpackage.z83 r63, defpackage.lu4 r64, final defpackage.hd7 r65, final defpackage.b66 r66, defpackage.z83 r67, defpackage.nx4 r68, defpackage.ex6 r69, final boolean r70, final int r71, final int r72, defpackage.qt3 r73, defpackage.h44 r74, boolean r75, final defpackage.ij1 r76, defpackage.ra3 r77, int r78, int r79) {
        /*
            Method dump skipped, instruction units count: 2569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u59.a(ac7, z83, lu4, hd7, b66, z83, nx4, ex6, boolean, int, int, qt3, h44, boolean, ij1, ra3, int, int):void");
    }

    public static final void b(lu4 lu4Var, rb7 rb7Var, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(2036174316);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i | (ra3Var.h(rb7Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            sn4 sn4VarD = o70.d(ro3.V, true);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            q59.a(rb7Var, ij1Var, ra3Var, (i2 >> 3) & 126);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 18, lu4Var, rb7Var, ij1Var);
        }
    }

    public static final void c(rb7 rb7Var, boolean z, ra3 ra3Var, int i) {
        tc7 tc7VarD;
        ra3Var.c0(626339208);
        int i2 = 2;
        int i3 = (ra3Var.h(rb7Var) ? 4 : 2) | i | (ra3Var.g(z) ? 32 : 16);
        if (!ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.U();
        } else if (z) {
            ra3Var.a0(1530097388);
            hb4 hb4Var = rb7Var.d;
            sc7 sc7Var = null;
            if (hb4Var != null && (tc7VarD = hb4Var.d()) != null) {
                sc7 sc7Var2 = tc7VarD.a;
                hb4 hb4Var2 = rb7Var.d;
                if (!(hb4Var2 != null ? hb4Var2.p : true)) {
                    sc7Var = sc7Var2;
                }
            }
            if (sc7Var == null) {
                ra3Var.a0(1530097387);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1530097388);
                if (ad7.c(rb7Var.n().b)) {
                    ra3Var.a0(2110860558);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(2109807302);
                    int iL = rb7Var.b.l((int) (rb7Var.n().b >> 32));
                    int iL2 = rb7Var.b.l((int) (rb7Var.n().b & 4294967295L));
                    k56 k56VarA = sc7Var.a(iL);
                    k56 k56VarA2 = sc7Var.a(Math.max(iL2 - 1, 0));
                    hb4 hb4Var3 = rb7Var.d;
                    if (hb4Var3 == null || !((Boolean) hb4Var3.m.getValue()).booleanValue()) {
                        ra3Var.a0(2110490542);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(2110225306);
                        q9a.b(true, k56VarA, rb7Var, ra3Var, ((i3 << 6) & 896) | 6);
                        ra3Var.p(false);
                    }
                    hb4 hb4Var4 = rb7Var.d;
                    if (hb4Var4 == null || !((Boolean) hb4Var4.n.getValue()).booleanValue()) {
                        ra3Var.a0(2110838734);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(2110574459);
                        q9a.b(false, k56VarA2, rb7Var, ra3Var, ((i3 << 6) & 896) | 6);
                        ra3Var.p(false);
                    }
                    ra3Var.p(false);
                }
                hb4 hb4Var5 = rb7Var.d;
                if (hb4Var5 != null) {
                    ji5 ji5Var = hb4Var5.l;
                    if (!oz3.d(rb7Var.t.a.V, rb7Var.n().a.V)) {
                        ji5Var.setValue(Boolean.FALSE);
                    }
                    if (hb4Var5.b()) {
                        if (((Boolean) ji5Var.getValue()).booleanValue()) {
                            rb7Var.r();
                        } else {
                            rb7Var.o();
                        }
                    }
                }
                ra3Var.p(false);
            }
            ra3Var.p(false);
        } else {
            ra3Var.a0(1989076778);
            ra3Var.p(false);
            rb7Var.o();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fn(rb7Var, z, i, i2);
        }
    }

    public static final void d(rb7 rb7Var, ra3 ra3Var, int i) {
        nm nmVarM;
        ra3Var.c0(-1436003720);
        int i2 = (ra3Var.h(rb7Var) ? 4 : 2) | i;
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            hb4 hb4Var = rb7Var.d;
            if (hb4Var == null || !((Boolean) hb4Var.o.getValue()).booleanValue() || (nmVarM = rb7Var.m()) == null || nmVarM.V.length() <= 0) {
                ra3Var.a0(-2111042550);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-2112351432);
                boolean zF = ra3Var.f(rb7Var);
                Object objO = ra3Var.O();
                lo8 lo8Var = wk1.a;
                if (zF || objO == lo8Var) {
                    objO = new nb7(rb7Var);
                    ra3Var.k0(objO);
                }
                ka7 ka7Var = (ka7) objO;
                dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
                s95 s95Var = rb7Var.b;
                long j = rb7Var.n().b;
                int i4 = ad7.c;
                int iL = s95Var.l((int) (j >> 32));
                hb4 hb4Var2 = rb7Var.d;
                tc7 tc7VarD = hb4Var2 != null ? hb4Var2.d() : null;
                tc7VarD.getClass();
                sc7 sc7Var = tc7VarD.a;
                x16 x16VarC = sc7Var.c(xu9.c(iL, 0, sc7Var.a.a.V.length()));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((dc2Var.C(2.0f) / 2.0f) + x16VarC.a)) << 32) | (((long) Float.floatToRawIntBits(x16VarC.d)) & 4294967295L);
                boolean zE = ra3Var.e(jFloatToRawIntBits);
                Object objO2 = ra3Var.O();
                if (zE || objO2 == lo8Var) {
                    objO2 = new iq1(jFloatToRawIntBits);
                    ra3Var.k0(objO2);
                }
                u95 u95Var = (u95) objO2;
                boolean zH = ra3Var.h(ka7Var) | ra3Var.h(rb7Var);
                Object objO3 = ra3Var.O();
                if (zH || objO3 == lo8Var) {
                    objO3 = new aa0(i3, ka7Var, rb7Var);
                    ra3Var.k0(objO3);
                }
                lu4 lu4VarA = h67.a(iu4.b, ka7Var, (PointerInputEventHandler) objO3);
                boolean zE2 = ra3Var.e(jFloatToRawIntBits);
                Object objO4 = ra3Var.O();
                if (zE2 || objO4 == lo8Var) {
                    objO4 = new v5(16, jFloatToRawIntBits);
                    ra3Var.k0(objO4);
                }
                td.a(u95Var, pk6.b(lu4VarA, false, (z83) objO4), 0L, ra3Var, 0);
                ra3Var.p(false);
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new a0(rb7Var, i, 14);
        }
    }

    public static final LinkedHashMap e(ArrayList arrayList) {
        String str = aj5.V;
        aj5 aj5VarL = sv4.l("/", false);
        ch5[] ch5VarArr = {new ch5(aj5VarL, new w08(aj5VarL, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(xl4.d(1));
        xl4.g(linkedHashMap, ch5VarArr);
        for (w08 w08Var : df1.g0(arrayList, new x06(10))) {
            if (((w08) linkedHashMap.put(w08Var.a, w08Var)) == null) {
                while (true) {
                    aj5 aj5Var = w08Var.a;
                    aj5 aj5VarC = aj5Var.c();
                    if (aj5VarC == null) {
                        break;
                    }
                    w08 w08Var2 = (w08) linkedHashMap.get(aj5VarC);
                    if (w08Var2 != null) {
                        w08Var2.q.add(aj5Var);
                        break;
                    }
                    w08 w08Var3 = new w08(aj5VarC, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMap.put(aj5VarC, w08Var3);
                    w08Var3.q.add(aj5Var);
                    w08Var = w08Var3;
                }
            }
        }
        return linkedHashMap;
    }

    public static final void f(hb4 hb4Var) {
        jc7 jc7Var = hb4Var.e;
        if (jc7Var != null) {
            hb4Var.v.n(ac7.a((ac7) hb4Var.d.V, null, 0L, 3));
            fc7 fc7Var = jc7Var.a;
            AtomicReference atomicReference = fc7Var.b;
            while (!atomicReference.compareAndSet(jc7Var, null)) {
                if (atomicReference.get() != jc7Var) {
                }
            }
            fc7Var.a.g();
        }
        hb4Var.e = null;
    }

    public static final String g(int i) {
        n58.b(16);
        String string = Integer.toString(i, 16);
        string.getClass();
        return "0x".concat(string);
    }

    public static List h() {
        return qz8.l(n(0L, R.drawable.ic_contact_icon, iu0.m0), n(1L, R.drawable.ic_capsule_text_person, iu0.I0), n(2L, R.drawable.ic_text_variant, iu0.J0));
    }

    public static final void i(hb4 hb4Var, ac7 ac7Var, s95 s95Var) {
        dw6 dw6VarD = x4a.d();
        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
        dw6 dw6VarE = x4a.e(dw6VarD);
        try {
            tc7 tc7VarD = hb4Var.d();
            if (tc7VarD == null) {
                return;
            }
            jc7 jc7Var = hb4Var.e;
            if (jc7Var == null) {
                return;
            }
            c64 c64VarC = hb4Var.c();
            if (c64VarC == null) {
                return;
            }
            k9a.d(ac7Var, hb4Var.a, tc7VarD.a, c64VarC, jc7Var, hb4Var.b(), s95Var);
        } finally {
            x4a.g(dw6VarD, dw6VarE, z83VarE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b6 A[Catch: all -> 0x014a, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x014a, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:66:0x0149, B:62:0x0142, B:69:0x014e, B:97:0x01a9, B:100:0x01b6, B:95:0x01a4, B:107:0x01c2, B:110:0x01ce, B:111:0x01d5, B:112:0x01d6, B:113:0x01d9, B:114:0x01da, B:115:0x01ef, B:59:0x013d, B:92:0x019f, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:50:0x012c, B:46:0x0125, B:53:0x0130, B:54:0x0135, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:104:0x01ba, B:105:0x01bf), top: B:131:0x000d, inners: #0, #1, #6, #10 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a9 A[Catch: all -> 0x014a, TRY_LEAVE, TryCatch #4 {all -> 0x014a, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:66:0x0149, B:62:0x0142, B:69:0x014e, B:97:0x01a9, B:100:0x01b6, B:95:0x01a4, B:107:0x01c2, B:110:0x01ce, B:111:0x01d5, B:112:0x01d6, B:113:0x01d9, B:114:0x01da, B:115:0x01ef, B:59:0x013d, B:92:0x019f, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:50:0x012c, B:46:0x0125, B:53:0x0130, B:54:0x0135, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:104:0x01ba, B:105:0x01bf), top: B:131:0x000d, inners: #0, #1, #6, #10 }] */
    public static final x08 j(aj5 aj5Var, tz2 tz2Var, z83 z83Var) {
        k06 k06Var;
        Throwable th;
        Throwable th2;
        Throwable th3;
        tz2Var.getClass();
        d34 d34VarI = tz2Var.I(aj5Var);
        try {
            long size = d34VarI.size();
            long j = size - 22;
            long j2 = 0;
            if (j < 0) {
                throw new IOException("not a zip: size=" + d34VarI.size());
            }
            long jMax = Math.max(size - 65558, 0L);
            do {
                k06 k06Var2 = new k06(d34VarI.h(j));
                try {
                    if (k06Var2.m() == 101010256) {
                        int iV = k06Var2.v() & 65535;
                        int iV2 = k06Var2.v() & 65535;
                        long jV = k06Var2.v() & 65535;
                        if (jV != (k06Var2.v() & 65535) || iV != 0 || iV2 != 0) {
                            throw new IOException("unsupported zip: spanned");
                        }
                        k06Var2.skip(4L);
                        long jM = ((long) k06Var2.m()) & 4294967295L;
                        int iV3 = k06Var2.v() & 65535;
                        dt dtVar = new dt(iV3, jV, jM);
                        k06Var2.y(iV3);
                        k06Var2.close();
                        long j3 = j - 20;
                        if (j3 > 0) {
                            k06 k06Var3 = new k06(d34VarI.h(j3));
                            try {
                                if (k06Var3.m() == 117853008) {
                                    int iM = k06Var3.m();
                                    long jR = k06Var3.r();
                                    if (k06Var3.m() != 1 || iM != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    k06 k06Var4 = new k06(d34VarI.h(jR));
                                    try {
                                        int iM2 = k06Var4.m();
                                        if (iM2 != 101075792) {
                                            throw new IOException("bad zip: expected " + g(101075792) + " but was " + g(iM2));
                                        }
                                        k06Var4.skip(12L);
                                        int iM3 = k06Var4.m();
                                        int iM4 = k06Var4.m();
                                        long jR2 = k06Var4.r();
                                        if (jR2 != k06Var4.r() || iM3 != 0 || iM4 != 0) {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                        k06Var4.skip(8L);
                                        dt dtVar2 = new dt(iV3, jR2, k06Var4.r());
                                        try {
                                            k06Var4.close();
                                            th3 = null;
                                        } catch (Throwable th4) {
                                            th3 = th4;
                                        }
                                        dtVar = dtVar2;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th5) {
                                        try {
                                            k06Var4.close();
                                        } catch (Throwable th6) {
                                            fv9.a(th5, th6);
                                        }
                                        th3 = th5;
                                    }
                                }
                                try {
                                    k06Var3.close();
                                    th2 = null;
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } catch (Throwable th8) {
                                try {
                                    k06Var3.close();
                                } catch (Throwable th9) {
                                    fv9.a(th8, th9);
                                }
                                th2 = th8;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        k06 k06Var5 = new k06(d34VarI.h(dtVar.b));
                        try {
                            long j4 = dtVar.a;
                            while (j2 < j4) {
                                w08 w08VarK = k(k06Var5);
                                k06Var = k06Var5;
                                try {
                                    if (w08VarK.h >= dtVar.b) {
                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                    }
                                    if (((Boolean) z83Var.n(w08VarK)).booleanValue()) {
                                        arrayList.add(w08VarK);
                                    }
                                    j2++;
                                    k06Var5 = k06Var;
                                } catch (Throwable th10) {
                                    th = th10;
                                    th = th;
                                    try {
                                        k06Var.close();
                                    } catch (Throwable th11) {
                                        fv9.a(th, th11);
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    x08 x08Var = new x08(aj5Var, tz2Var, e(arrayList));
                                    try {
                                        d34VarI.close();
                                    } catch (Throwable unused) {
                                    }
                                    return x08Var;
                                }
                            }
                            try {
                                k06Var5.close();
                                th = null;
                            } catch (Throwable th12) {
                                th = th12;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            k06Var = k06Var5;
                        }
                        if (th == null) {
                            throw th;
                        }
                        x08 x08Var2 = new x08(aj5Var, tz2Var, e(arrayList));
                        d34VarI.close();
                        return x08Var2;
                    }
                    k06Var2.close();
                    j--;
                } catch (Throwable th14) {
                    k06Var2.close();
                    throw th14;
                }
            } while (j >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th15) {
            if (d34VarI == null) {
                throw th15;
            }
            try {
                d34VarI.close();
                throw th15;
            } catch (Throwable th16) {
                fv9.a(th15, th16);
                throw th15;
            }
        }
    }

    public static final w08 k(final k06 k06Var) throws IOException {
        int iM = k06Var.m();
        if (iM != 33639248) {
            throw new IOException("bad zip: expected " + g(33639248) + " but was " + g(iM));
        }
        k06Var.skip(4L);
        short sV = k06Var.v();
        int i = sV & 65535;
        if ((sV & 1) != 0) {
            e83.i("unsupported zip: general purpose bit flag=".concat(g(i)));
            return null;
        }
        int iV = k06Var.v() & 65535;
        int iV2 = k06Var.v() & 65535;
        int iV3 = k06Var.v() & 65535;
        long jM = ((long) k06Var.m()) & 4294967295L;
        final i26 i26Var = new i26();
        i26Var.U = ((long) k06Var.m()) & 4294967295L;
        final i26 i26Var2 = new i26();
        i26Var2.U = ((long) k06Var.m()) & 4294967295L;
        int iV4 = k06Var.v() & 65535;
        int iV5 = k06Var.v() & 65535;
        int iV6 = k06Var.v() & 65535;
        k06Var.skip(8L);
        final i26 i26Var3 = new i26();
        i26Var3.U = ((long) k06Var.m()) & 4294967295L;
        String strY = k06Var.y(iV4);
        if (r27.x(strY, (char) 0)) {
            e83.i("bad zip: filename contains 0x00");
            return null;
        }
        long j = i26Var2.U == 4294967295L ? 8L : 0L;
        if (i26Var.U == 4294967295L) {
            j += 8;
        }
        if (i26Var3.U == 4294967295L) {
            j += 8;
        }
        final long j2 = j;
        final j26 j26Var = new j26();
        final j26 j26Var2 = new j26();
        final j26 j26Var3 = new j26();
        final f26 f26Var = new f26();
        l(k06Var, iV5, new n93() { // from class: z08
            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) throws IOException {
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                k06 k06Var2 = k06Var;
                if (iIntValue == 1) {
                    f26 f26Var2 = f26Var;
                    if (f26Var2.U) {
                        e83.i("bad zip: zip64 extra repeated");
                        return null;
                    }
                    f26Var2.U = true;
                    if (jLongValue < j2) {
                        e83.i("bad zip: zip64 extra too short");
                        return null;
                    }
                    i26 i26Var4 = i26Var2;
                    long jR = i26Var4.U;
                    if (jR == 4294967295L) {
                        jR = k06Var2.r();
                    }
                    i26Var4.U = jR;
                    i26 i26Var5 = i26Var;
                    i26Var5.U = i26Var5.U == 4294967295L ? k06Var2.r() : 0L;
                    i26 i26Var6 = i26Var3;
                    i26Var6.U = i26Var6.U == 4294967295L ? k06Var2.r() : 0L;
                } else if (iIntValue == 10) {
                    if (jLongValue < 4) {
                        e83.i("bad zip: NTFS extra too short");
                        return null;
                    }
                    k06Var2.skip(4L);
                    u59.l(k06Var2, (int) (jLongValue - 4), new y08(j26Var, k06Var2, j26Var2, j26Var3));
                }
                return mm7.a;
            }
        });
        if (j2 > 0 && !f26Var.U) {
            e83.i("bad zip: zip64 extra required but absent");
            return null;
        }
        String strY2 = k06Var.y(iV6);
        String str = aj5.V;
        return new w08(sv4.l("/", false).e(strY), y27.m(strY, "/", false), strY2, jM, i26Var.U, i26Var2.U, iV, i26Var3.U, iV3, iV2, (Long) j26Var.U, (Long) j26Var2.U, (Long) j26Var3.U, 57344);
    }

    public static final void l(k06 k06Var, int i, n93 n93Var) throws IOException {
        c90 c90Var = k06Var.V;
        long j = i;
        while (j != 0) {
            if (j < 4) {
                e83.i("bad zip: truncated header in extra field");
                return;
            }
            int iV = k06Var.v() & 65535;
            long jV = ((long) k06Var.v()) & 65535;
            long j2 = j - 4;
            if (j2 < jV) {
                e83.i("bad zip: truncated value in extra field");
                return;
            }
            k06Var.n(jV);
            long j3 = c90Var.V;
            n93Var.k(Integer.valueOf(iV), Long.valueOf(jV));
            long j4 = (c90Var.V + jV) - j3;
            if (j4 < 0) {
                e83.i(kq5.n("unsupported zip: too many bytes processed for ", iV));
                return;
            } else {
                if (j4 > 0) {
                    c90Var.skip(j4);
                }
                j = j2 - jV;
            }
        }
    }

    public static final w08 m(k06 k06Var, w08 w08Var) throws IOException {
        int iM = k06Var.m();
        if (iM != 67324752) {
            throw new IOException("bad zip: expected " + g(67324752) + " but was " + g(iM));
        }
        k06Var.skip(2L);
        short sV = k06Var.v();
        int i = sV & 65535;
        if ((sV & 1) != 0) {
            e83.i("unsupported zip: general purpose bit flag=".concat(g(i)));
            return null;
        }
        k06Var.skip(18L);
        long jV = ((long) k06Var.v()) & 65535;
        int iV = k06Var.v() & 65535;
        k06Var.skip(jV);
        if (w08Var == null) {
            k06Var.skip(iV);
            return null;
        }
        j26 j26Var = new j26();
        j26 j26Var2 = new j26();
        j26 j26Var3 = new j26();
        l(k06Var, iV, new y08(k06Var, j26Var, j26Var2, j26Var3));
        return new w08(w08Var.a, w08Var.b, w08Var.c, w08Var.d, w08Var.e, w08Var.f, w08Var.g, w08Var.h, w08Var.i, w08Var.j, w08Var.k, w08Var.l, w08Var.m, (Integer) j26Var.U, (Integer) j26Var2.U, (Integer) j26Var3.U);
    }

    public static dm1 n(long j, int i, iu0 iu0Var) {
        return new dm1(j, i, iu0Var, 0, 0, null, null, 4088);
    }

    public static final void o(fc7 fc7Var, hb4 hb4Var, ac7 ac7Var, qt3 qt3Var, s95 s95Var) {
        ds1 ds1Var = hb4Var.d;
        bq1 bq1Var = hb4Var.v;
        bq1 bq1Var2 = hb4Var.w;
        j26 j26Var = new j26();
        u45 u45Var = new u45(14, ds1Var, bq1Var, j26Var);
        nm5 nm5Var = fc7Var.a;
        nm5Var.b(ac7Var, qt3Var, u45Var, bq1Var2);
        jc7 jc7Var = new jc7(fc7Var, nm5Var);
        fc7Var.b.set(jc7Var);
        j26Var.U = jc7Var;
        hb4Var.e = jc7Var;
        i(hb4Var, ac7Var, s95Var);
    }
}
