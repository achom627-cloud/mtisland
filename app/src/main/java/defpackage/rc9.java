package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.media.MediaPlayer;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rc9 {
    public static kt3 a;

    public static final void a(r45 r45Var, x83 x83Var, n93 n93Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1046619508);
        int i2 = i | (ra3Var.f(r45Var) ? 4 : 2) | (ra3Var.h(n93Var) ? 256 : 128);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(r45Var.b);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(r45Var.c);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            boolean z = (i2 & 896) == 256;
            Object objO3 = ra3Var.O();
            if (z || objO3 == lo8Var) {
                objO3 = new l55(n93Var, oy4Var, oy4Var2, 0);
                ra3Var.k0(objO3);
            }
            d(R.string.note_edit, x83Var, (x83) objO3, i29.c(665478518, new m55(oy4Var, oy4Var2, i3), ra3Var), ra3Var, 3120);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n55(i, 0, r45Var, x83Var, n93Var);
        }
    }

    public static final void b(float f, int i, int i2, long j, ra3 ra3Var, lu4 lu4Var) {
        int i3;
        int i4;
        lu4 lu4Var2;
        ra3Var.c0(75144485);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (ra3Var.c(f) ? 32 : 16);
        }
        int i6 = i4 | (ra3Var.e(j) ? 256 : 128);
        boolean z = true;
        if (ra3Var.R(i6 & 1, (i6 & 147) != 146)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            } else if (i5 != 0) {
                f = 1.0f;
            }
            ra3Var.q();
            lu4Var2 = lu4Var;
            lu4 lu4VarE = nt6.e(nt6.c(lu4Var2, 1.0f), f);
            boolean z2 = (i6 & 112) == 32;
            if ((((i6 & 896) ^ 384) <= 256 || !ra3Var.e(j)) && (i6 & 384) != 256) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objO = ra3Var.O();
            if (z3 || objO == wk1.a) {
                objO = new n41(f, j, 5);
                ra3Var.k0(objO);
            }
            naa.a(lu4VarE, (z83) objO, ra3Var, 0);
        } else {
            lu4Var2 = lu4Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new wf2(lu4Var2, f, j, i, i2);
        }
    }

    public static final void c(x83 x83Var, n93 n93Var, ra3 ra3Var, int i) {
        ra3Var.c0(-244415756);
        int i2 = (ra3Var.h(n93Var) ? 32 : 16) | i;
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k("");
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k("");
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            boolean z = (i2 & 112) == 32;
            Object objO3 = ra3Var.O();
            if (z || objO3 == lo8Var) {
                objO3 = new l55(n93Var, oy4Var, oy4Var2, 1);
                ra3Var.k0(objO3);
            }
            d(R.string.notes_text_note, x83Var, (x83) objO3, i29.c(-758119074, new m55(oy4Var, oy4Var2, i3), ra3Var), ra3Var, 3120);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, x83Var, n93Var, 7);
        }
    }

    public static final void d(int i, x83 x83Var, x83 x83Var2, ij1 ij1Var, ra3 ra3Var, int i2) {
        int i3;
        x83 x83Var3;
        ra3 ra3Var2;
        ra3Var.c0(484637552);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.h(x83Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            x83Var3 = x83Var;
            ra3Var2 = ra3Var;
            gb9.a(x83Var3, 0.0f, true, i29.c(2051863429, new yd(i, ij1Var, x83Var, x83Var2), ra3Var), ra3Var2, ((i3 >> 3) & 14) | 3456, 2);
        } else {
            x83Var3 = x83Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ui(i, x83Var3, x83Var2, ij1Var, i2);
        }
    }

    public static final void e(String str, z83 z83Var, hd7 hd7Var, lu4 lu4Var, boolean z, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        ra3Var.c0(-756345510);
        int i2 = i | (ra3Var.f(str) ? 4 : 2) | (ra3Var.d(R.string.quick_note_title_hint) ? 256 : 128) | (ra3Var.f(hd7Var) ? 2048 : 1024) | 24576;
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            hd7 hd7VarA = hd7.a(u(hd7Var), fg1Var.q, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
            ex6 ex6Var = new ex6(fg1Var.a);
            int i3 = 1;
            if (z) {
                i3 = 6;
            }
            e20.b(str, z83Var, lu4VarC, false, hd7VarA, new j44(3, i3, 118), null, z, 0, 0, null, null, null, ex6Var, i29.c(855395415, new v55(str, hd7Var, fg1Var), ra3Var), ra3Var, (i2 & 126) | 100663296, 196608, 16024);
            lu4Var2 = iu4Var;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new g6(str, z83Var, hd7Var, lu4Var2, z, i);
        }
    }

    public static final void f(String str, z83 z83Var, hd7 hd7Var, lu4 lu4Var, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        ra3Var.c0(2111351146);
        int i2 = i | (ra3Var.f(str) ? 4 : 2) | (ra3Var.d(R.string.quick_note_text_hint) ? 256 : 128) | (ra3Var.f(hd7Var) ? 2048 : 1024) | 24576;
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                int length = str.length();
                objO = a5a.k(new ac7(str, faa.a(length, length), 4));
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new r43();
                ra3Var.k0(objO2);
            }
            r43 r43Var = (r43) objO2;
            bx6 bx6Var = (bx6) ra3Var.j(ol1.q);
            dy7 dy7Var = (dy7) ra3Var.j(ol1.u);
            boolean zF = ra3Var.f(dy7Var) | ra3Var.f(bx6Var);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                objO3 = new hf(bx6Var, dy7Var, r43Var, (rp1) null, 18);
                ra3Var.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var, mm7.a);
            hd7 hd7VarA = hd7.a(u(hd7Var), fg1Var.q, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
            float fP = ((dc2) ra3Var.j(ol1.h)).P(v(hd7Var)) * 9.0f;
            ac7 ac7Var = (ac7) oy4Var.getValue();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = a89.d(nt6.f(nt6.c(iu4Var, 1.0f), fP, Float.NaN), r43Var);
            ex6 ex6Var = new ex6(fg1Var.a);
            j44 j44Var = new j44(3, 0, 126);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = new q54(z83Var, oy4Var);
                ra3Var.k0(objO4);
            }
            e20.a(ac7Var, (z83) objO4, lu4VarD, false, hd7VarA, j44Var, null, false, 0, 0, null, null, ex6Var, i29.c(-249121459, new u55(fg1Var, hd7VarA, oy4Var, i3), ra3Var), ra3Var, 1572864, 196608, 16280);
            lu4Var2 = iu4Var;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vq3(str, z83Var, hd7Var, lu4Var2, i, 16);
        }
    }

    public static final void g(int i, ra3 ra3Var) {
        ra3Var.c0(1280131196);
        if (ra3Var.R(i & 1, i != 0)) {
            h5a.b(ra3Var, nt6.e(iu4.b, 12.0f));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new r05(i, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v53 */
    /* JADX WARN: Type inference failed for: r13v54 */
    public static final void h(final lu4 lu4Var, final r45 r45Var, final boolean z, s45 s45Var, final x83 x83Var, final x83 x83Var2, final z83 z83Var, final boolean z2, boolean z3, x83 x83Var3, final List list, ra3 ra3Var, final int i) {
        s45 s45Var2;
        ra3 ra3Var2;
        z20 z20Var;
        xj1 xj1Var;
        float f;
        iu4 iu4Var;
        ra3 ra3Var3;
        float f2;
        boolean z4;
        iu4 iu4Var2;
        int i2;
        char c;
        rp1 rp1Var;
        ?? r13;
        ra3 ra3Var4;
        iu4 iu4Var3;
        ?? r14;
        ra3 ra3Var5;
        ra3 ra3Var6;
        boolean z5;
        final boolean z6 = z3;
        final x83 x83Var4 = x83Var3;
        ra3Var.c0(-1360657504);
        int i3 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(r45Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.f(s45Var) ? 2048 : 1024) | (ra3Var.h(x83Var) ? 16384 : 8192) | (ra3Var.h(x83Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(z83Var) ? 1048576 : 524288) | (ra3Var.g(z2) ? 8388608 : 4194304) | (ra3Var.g(z6) ? 67108864 : 33554432) | (ra3Var.h(x83Var4) ? 536870912 : 268435456);
        if (ra3Var.R(i3 & 1, ((i3 & 306783379) == 306783378 && ((ra3Var.f(list) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            Resources resources = (Resources) ra3Var.j(id.c);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            mo6 mo6Var = sq1.Y.U;
            lu4 lu4VarL = ze9.l(rk3.e(u58.b(r48.d(ln8.e(rv4.a(nt6.c(lu4Var, 1.0f), null, 3), mo6Var), p58.f(ra3Var).D, mo6Var), false, null, null, x83Var, 15), list, mo6Var), 16.0f, 12.0f, 16.0f, 12.0f);
            z20 z20Var2 = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var2, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarL);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z7 = ra3Var.S;
            x83 x83Var5 = u64.M0;
            if (z7) {
                ra3Var.k(x83Var5);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var2 = m7a.a0;
            t58.e(xj1Var2, ra3Var, hh1VarA);
            xj1 xj1Var3 = m7a.Z;
            t58.e(xj1Var3, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var4 = m7a.b0;
            t58.e(xj1Var4, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var5 = m7a.Y;
            t58.e(xj1Var5, ra3Var, lu4VarD);
            a30 a30Var = ro3.f0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            iu4 iu4Var4 = iu4.b;
            lu4 lu4VarD2 = x29.d(ra3Var, iu4Var4);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var5);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var2, ra3Var, f96VarA);
            t58.e(xj1Var3, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var4, ra3Var);
            t58.e(xj1Var5, ra3Var, lu4VarD2);
            fg1 fg1VarF = p58.f(ra3Var);
            if (z && r45Var.a()) {
                ra3Var.a0(-222356772);
                ra3Var.p(false);
                ra3Var3 = ra3Var;
                xj1Var = xj1Var3;
                z20Var = z20Var2;
                iu4Var = iu4Var4;
                f = 12.0f;
            } else {
                ra3Var.a0(1239738031);
                z20Var = z20Var2;
                xj1Var = xj1Var3;
                f = 12.0f;
                s4a.b(iu4Var4, r45Var.a() ? fg1VarF.d : fg1VarF.m, hw4.h(fg1VarF.F, r45Var.a() ? fg1VarF.c : fg1VarF.l, 0.4f), r45Var.a() ? R.drawable.ic_note_action_voice : R.drawable.ic_note_write, ra3Var, 6);
                iu4Var = iu4Var4;
                ra3Var3 = ra3Var;
                ra3Var3.p(false);
            }
            lu4 lu4VarB = g96.b(iu4Var, 1.0f);
            if (z && r45Var.a()) {
                f2 = 0.0f;
            } else {
                f2 = z ? f : 16.0f;
            }
            lu4 lu4VarM = ze9.m(lu4VarB, f2, 0.0f, 0.0f, 0.0f, 14);
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var3, 0);
            iu4 iu4Var5 = iu4Var;
            int iHashCode3 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL3 = ra3Var3.l();
            lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarM);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(x83Var5);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var2, ra3Var3, hh1VarA2);
            t58.e(xj1Var, ra3Var3, qk5VarL3);
            hi0.r(iHashCode3, ra3Var3, xj1Var4, ra3Var3);
            t58.e(xj1Var5, ra3Var3, lu4VarD3);
            nc7.b(d59.b(r45Var, resources), null, p58.f(ra3Var3).q, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, p58.g(ra3Var3).h, ra3Var3, 0, 24960, 110586);
            StringBuilder sb = new StringBuilder();
            sb.append(DateFormat.getDateTimeInstance(z ? 3 : 2, 3).format(new Date(r45Var.g)));
            if (r45Var.a() && !z) {
                sb.append(" · ");
                sb.append(po8.f(r45Var.e));
            }
            nc7.b(sb.toString(), ze9.m(iu4Var5, 0.0f, 2.0f, 0.0f, 0.0f, 13), p58.f(ra3Var).s, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).n, ra3Var, 48, 0, 131064);
            ra3 ra3Var7 = ra3Var;
            ra3Var7.p(true);
            boolean zA = r45Var.a();
            lo8 lo8Var = wk1.a;
            if (zA) {
                ra3Var7.a0(-220965244);
                boolean z8 = s45Var != null && s45Var.c;
                mo6 mo6Var2 = sq1.Z.U;
                iu4Var2 = iu4Var5;
                boolean z9 = z8;
                lu4 lu4VarD4 = r48.d(ln8.e(nt6.i(ze9.m(iu4Var5, z ? f : 16.0f, 0.0f, 0.0f, 0.0f, 14), st6.x), mo6Var2), p58.f(ra3Var7).a, mo6Var2);
                boolean zH = ra3Var7.h(dt7Var) | ((i3 & 458752) == 131072);
                Object objO = ra3Var7.O();
                if (zH || objO == lo8Var) {
                    objO = new b51(dt7Var, x83Var2, 6);
                    ra3Var7.k0(objO);
                }
                rp1Var = null;
                lu4 lu4VarD5 = u58.d(lu4VarD4, null, (x83) objO, 255);
                b30 b30Var = ro3.Z;
                sn4 sn4VarD = o70.d(b30Var, false);
                int iHashCode4 = Long.hashCode(ra3Var7.T);
                qk5 qk5VarL4 = ra3Var7.l();
                lu4 lu4VarD6 = x29.d(ra3Var7, lu4VarD5);
                ra3Var7.e0();
                if (ra3Var7.S) {
                    ra3Var7.k(x83Var5);
                } else {
                    ra3Var7.n0();
                }
                t58.e(xj1Var2, ra3Var7, sn4VarD);
                t58.e(xj1Var, ra3Var7, qk5VarL4);
                hi0.r(iHashCode4, ra3Var7, xj1Var4, ra3Var7);
                t58.e(xj1Var5, ra3Var7, lu4VarD6);
                Boolean boolValueOf = Boolean.valueOf(z9);
                Object objO2 = ra3Var7.O();
                if (objO2 == lo8Var) {
                    c = 21;
                    objO2 = new i35(21);
                    ra3Var7.k0(objO2);
                } else {
                    c = 21;
                }
                i2 = 6;
                ln4.b(boolValueOf, null, (z83) objO2, b30Var, "notePlayPause", null, t29.g, ra3Var7, 1600896, 34);
                ra3 ra3Var8 = ra3Var7;
                z4 = true;
                ra3Var8.p(true);
                r13 = 0;
                ra3Var8.p(false);
                ra3Var4 = ra3Var8;
            } else {
                z4 = true;
                iu4Var2 = iu4Var5;
                i2 = 6;
                c = 21;
                rp1Var = null;
                r13 = 0;
                ra3Var7.a0(-218605028);
                ra3Var7.p(false);
                ra3Var4 = ra3Var7;
            }
            ra3Var4.p(z4);
            if (r45Var.a()) {
                ra3Var4.a0(1831893308);
                g(r13, ra3Var4);
                String str = r45Var.d;
                boolean zF = ra3Var4.f(str);
                Object objO3 = ra3Var4.O();
                if (zF || objO3 == lo8Var) {
                    objO3 = new e65(str, rp1Var, 1);
                    ra3Var4.k0(objO3);
                }
                oy4 oy4VarL = a5a.l(rp1Var, str, (n93) objO3, ra3Var4, i2);
                f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var4, 48);
                int iHashCode5 = Long.hashCode(ra3Var4.T);
                qk5 qk5VarL5 = ra3Var4.l();
                iu4 iu4Var6 = iu4Var2;
                lu4 lu4VarD7 = x29.d(ra3Var4, iu4Var6);
                ra3Var4.e0();
                if (ra3Var4.S) {
                    ra3Var4.k(x83Var5);
                } else {
                    ra3Var4.n0();
                }
                t58.e(xj1Var2, ra3Var4, f96VarA2);
                t58.e(xj1Var, ra3Var4, qk5VarL5);
                hi0.r(iHashCode5, ra3Var4, xj1Var4, ra3Var4);
                t58.e(xj1Var5, ra3Var4, lu4VarD7);
                s45Var2 = s45Var;
                ra3 ra3Var9 = ra3Var4;
                m49.a(nt6.e(g96.b(iu4Var6, 1.0f), 36.0f), (float[]) oy4VarL.getValue(), s45Var != null ? s45Var2.b : 0.0f, z83Var, ra3Var9, (i3 >> 9) & 7168);
                Boolean bool = Boolean.FALSE;
                String str2 = r45Var.c;
                boolean zF2 = ra3Var9.f(str);
                Object objO4 = ra3Var9.O();
                if (zF2 || objO4 == lo8Var) {
                    objO4 = new e65(str, null, 0);
                    ra3Var9.k0(objO4);
                }
                oy4 oy4VarM = a5a.m(bool, str, str2, (n93) objO4, ra3Var9, 6);
                ra3 ra3Var10 = ra3Var9;
                if (!z2 || (!z3 && ((Boolean) oy4VarM.getValue()).booleanValue())) {
                    z6 = z3;
                    x83Var4 = x83Var3;
                    iu4Var3 = iu4Var6;
                    z5 = false;
                    ra3Var10.a0(652918231);
                    ra3Var10.p(false);
                } else {
                    ra3Var10.a0(713792029);
                    iu4Var3 = iu4Var6;
                    lu4 lu4VarM2 = ze9.m(iu4Var3, 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    boolean zH2 = ra3Var10.h(dt7Var) | ((i3 & 1879048192) == 536870912);
                    Object objO5 = ra3Var10.O();
                    if (zH2 || objO5 == lo8Var) {
                        x83Var4 = x83Var3;
                        objO5 = new b51(dt7Var, x83Var4, 7);
                        ra3Var10.k0(objO5);
                    } else {
                        x83Var4 = x83Var3;
                    }
                    z6 = z3;
                    p((i3 >> 21) & 112, (x83) objO5, ra3Var10, lu4VarM2, z6);
                    z5 = false;
                    ra3Var10.p(false);
                }
                ra3Var10.p(true);
                ra3Var10.p(z5);
                ra3Var5 = ra3Var10;
                r14 = z5;
            } else {
                s45Var2 = s45Var;
                z6 = z3;
                x83Var4 = x83Var3;
                iu4Var3 = iu4Var2;
                ra3Var4.a0(1833150296);
                ra3Var4.p(r13);
                ra3Var5 = ra3Var4;
                r14 = r13;
            }
            String str3 = r45Var.c;
            if (r27.G(str3)) {
                ra3Var5.a0(1833335800);
            } else {
                ra3Var5.a0(1721707571);
                g(r14, ra3Var5);
            }
            ra3Var5.p(r14);
            if (r27.G(str3)) {
                ra3Var5.a0(1833636376);
                ra3Var5.p(false);
                ra3Var6 = ra3Var5;
            } else {
                ra3Var5.a0(1833375945);
                ra3 ra3Var11 = ra3Var5;
                nc7.b(str3, iu4Var3, p58.f(ra3Var5).s, null, 0L, null, null, 0L, null, 0L, 2, false, 4, 0, hd7.a(p58.g(ra3Var5).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var11, 48, 24960, 110584);
                ra3 ra3Var12 = ra3Var11;
                ra3Var12.p(false);
                ra3Var6 = ra3Var12;
            }
            ra3Var6.p(true);
            ra3Var2 = ra3Var6;
        } else {
            ra3 ra3Var13 = ra3Var;
            s45Var2 = s45Var;
            ra3Var13.U();
            ra3Var2 = ra3Var13;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final s45 s45Var3 = s45Var2;
            m16VarT.d = new n93(r45Var, z, s45Var3, x83Var, x83Var2, z83Var, z2, z6, x83Var4, list, i) { // from class: d65
                public final /* synthetic */ r45 V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ s45 X;
                public final /* synthetic */ x83 Y;
                public final /* synthetic */ x83 Z;
                public final /* synthetic */ z83 a0;
                public final /* synthetic */ boolean b0;
                public final /* synthetic */ boolean c0;
                public final /* synthetic */ x83 d0;
                public final /* synthetic */ List e0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    rc9.h(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void i(int i, ra3 ra3Var) {
        int i2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-629645096);
        if (ra3Var2.R(i & 1, i != 0)) {
            lu4 lu4VarK = ze9.k(nt6.c, 32.0f, 0.0f, 2);
            int i3 = st6.a;
            lu4 lu4VarM = ze9.m(lu4VarK, 0.0f, 0.0f, 0.0f, 104.0f, 7);
            hh1 hh1VarA = gh1.a(i18.d, ro3.i0, ra3Var2, 54);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            j(0, ra3Var2);
            String strC = p6a.c(R.string.notes_empty_title, ra3Var2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 24.0f, 0.0f, 0.0f, 13);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarM2, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.c0, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.f, ra3Var, 1572912, 0, 129976);
            nc7.b(p6a.c(R.string.notes_empty_buttons_description, ra3Var), ze9.m(iu4Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), ((hn4) ra3Var.j(i07Var)).a.s, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 48, 0, 130040);
            ra3Var2 = ra3Var;
            i2 = 1;
            ra3Var2.p(true);
        } else {
            i2 = 1;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new r05(i, i2);
        }
    }

    public static final void j(int i, ra3 ra3Var) {
        ra3Var.c0(1383000168);
        if (ra3Var.R(i & 1, i != 0)) {
            fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
            jv3 jv3VarA = q5a.a(q5a.d("notesEmpty", ra3Var, 0), 0.0f, 360.0f, u2a.b(u2a.f(40000, 0, nm2.d, 2), null, 0L, 6), "notesEmptyTurn", ra3Var, 29112, 0);
            z09 z09Var = en4.a;
            fn4 fn4VarG = n58.g(z09.l(), ra3Var);
            long jB = ef1.b(0.7f, fg1Var.h);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarK = nt6.k(iu4Var, 200.0f, 168.0f);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarK);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z = ra3Var.S;
            x83 x83Var = u64.M0;
            if (z) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            b30 b30Var = ro3.Z;
            t70 t70Var = t70.a;
            lu4 lu4VarI = nt6.i(t70Var.a(iu4Var, b30Var), 144.0f);
            boolean zF = ra3Var.f(jv3VarA);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                objO = new yq(jv3VarA, 11);
                ra3Var.k0(objO);
            }
            o70.a(r48.d(ln8.e(j89.b(lu4VarI, (z83) objO), fn4VarG), fg1Var.h, ej9.a), ra3Var, 0);
            lu4 lu4VarI2 = nt6.i(ze9.m(t70Var.a(iu4Var, ro3.X), 0.0f, 4.0f, 6.0f, 0.0f, 9), 30.0f);
            s86 s86Var = t86.a;
            o70.a(r48.d(lu4VarI2, jB, s86Var), ra3Var, 0);
            o70.a(r48.d(nt6.i(ze9.m(t70Var.a(iu4Var, ro3.b0), 12.0f, 0.0f, 0.0f, 22.0f, 6), 20.0f), jB, s86Var), ra3Var, 0);
            o70.a(r48.d(nt6.i(ze9.m(t70Var.a(iu4Var, ro3.d0), 0.0f, 0.0f, 28.0f, 6.0f, 3), 10.0f), jB, s86Var), ra3Var, 0);
            lu4 lu4VarA = t70Var.a(iu4Var, b30Var);
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new i35(20);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarD2 = r48.d(nt6.i(j89.b(lu4VarA, (z83) objO2), 64.0f), fg1Var.a, t86.b(20.0f));
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            uq3.b(r89.b(R.drawable.ic_note_list, ra3Var, 0), null, nt6.i(iu4Var, 34.0f), fg1Var.b, ra3Var, 440, 0);
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new r05(i, 2);
        }
    }

    public static final void k(q05 q05Var, q65 q65Var, ra3 ra3Var, int i) {
        q65 q65Var2;
        String str;
        ra3 ra3Var2;
        boolean z;
        String str2;
        ra3 ra3Var3 = ra3Var;
        q05Var.getClass();
        ra3Var3.c0(768905147);
        int i2 = i | (ra3Var3.h(q05Var) ? 4 : 2) | 16;
        if (ra3Var3.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var3.W();
            if ((i & 1) == 0 || ra3Var3.A()) {
                ju7 ju7VarA = if4.a(ra3Var3);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                q65Var2 = (q65) fz8.c(m26.a(q65.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var3), iz8.c(ju7VarA), ra3Var3);
            } else {
                ra3Var3.U();
                q65Var2 = q65Var;
            }
            ra3Var3.q();
            oy4 oy4VarC = a5a.c(q65Var2.n, ra3Var3);
            oy4 oy4VarC2 = a5a.c(q65Var2.p, ra3Var3);
            oy4 oy4VarC3 = a5a.c(q65Var2.v, ra3Var3);
            oy4 oy4VarC4 = a5a.c(q65Var2.s, ra3Var3);
            oy4 oy4VarC5 = a5a.c(q65Var2.j, ra3Var3);
            oy4 oy4VarC6 = a5a.c(q65Var2.g, ra3Var3);
            boolean zBooleanValue = ((Boolean) ra3Var3.j(dj6.b)).booleanValue();
            oy4 oy4VarC7 = a5a.c(q65Var2.u, ra3Var3);
            oy4 oy4VarC8 = a5a.c(q65Var2.w, ra3Var3);
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var3.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            oy4 oy4VarC9 = a5a.c(q65Var2.y, ra3Var3);
            Boolean bool = Boolean.FALSE;
            List list = (List) oy4VarC.getValue();
            boolean zF = ra3Var3.f(oy4VarC);
            Object objO2 = ra3Var3.O();
            rp1 rp1Var = null;
            if (zF || objO2 == lo8Var) {
                objO2 = new cz1(oy4VarC, rp1Var, 23);
                ra3Var3.k0(objO2);
            }
            oy4 oy4VarL = a5a.l(bool, list, (n93) objO2, ra3Var3, 6);
            boolean z2 = ((g65) oy4VarC6.getValue()) == g65.X;
            boolean z3 = ((g65) oy4VarC6.getValue()) == g65.Y;
            oq oqVar = (oq) ra3Var3.j(nq.a);
            boolean z4 = (oqVar == null || oqVar.b.contains("notes_gestures")) ? false : true;
            Context context = (Context) ra3Var3.j(id.b);
            Resources resources = (Resources) ra3Var3.j(id.c);
            Object objO3 = ra3Var3.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(null);
                ra3Var3.k0(objO3);
            }
            oy4 oy4Var2 = (oy4) objO3;
            oy4 oy4VarC10 = a5a.c(q65Var2.l, ra3Var3);
            Object objO4 = ra3Var3.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(null);
                ra3Var3.k0(objO4);
            }
            oy4 oy4Var3 = (oy4) objO4;
            oy4 oy4VarC11 = a5a.c(q65Var2.i, ra3Var3);
            oy4 oy4VarC12 = a5a.c(q65Var2.h, ra3Var3);
            a55 a55Var = (a55) oy4Var3.getValue();
            if (a55Var == null) {
                ra3Var3.a0(1395069685);
                ra3Var3.p(false);
                str = null;
            } else {
                ra3Var3.a0(1395069686);
                List list2 = (List) oy4VarC11.getValue();
                j21 j21Var = (j21) oy4VarC12.getValue();
                boolean zH = ra3Var3.h(q65Var2) | ra3Var3.d(a55Var.ordinal());
                Object objO5 = ra3Var3.O();
                if (zH || objO5 == lo8Var) {
                    objO5 = new z94(10, q65Var2, a55Var);
                    ra3Var3.k0(objO5);
                }
                z83 z83Var = (z83) objO5;
                boolean zD = ra3Var3.d(a55Var.ordinal()) | ra3Var3.h(q65Var2);
                Object objO6 = ra3Var3.O();
                if (zD || objO6 == lo8Var) {
                    objO6 = new zy2(25, q65Var2, a55Var);
                    ra3Var3.k0(objO6);
                }
                x83 x83Var = (x83) objO6;
                Object objO7 = ra3Var3.O();
                if (objO7 == lo8Var) {
                    objO7 = new l84(oy4Var3, 10);
                    ra3Var3.k0(objO7);
                }
                str = null;
                d55.c(a55Var, list2, j21Var, z83Var, x83Var, (x83) objO7, ra3Var3, 196608);
                ra3Var3 = ra3Var3;
                ra3Var3.p(false);
            }
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var3.a0(1395404114);
                List list3 = (List) oy4VarC8.getValue();
                if (list3 == null) {
                    list3 = kr2.U;
                }
                mv7 mv7Var = (mv7) oy4VarC7.getValue();
                if (mv7Var != null) {
                    String language = mv7Var.a.getLanguage();
                    language.getClass();
                    str2 = language;
                } else {
                    str2 = str;
                }
                boolean zH2 = ra3Var3.h(q65Var2);
                Object objO8 = ra3Var3.O();
                if (zH2 || objO8 == lo8Var) {
                    objO8 = new x55(q65Var2, 0);
                    ra3Var3.k0(objO8);
                }
                z83 z83Var2 = (z83) objO8;
                boolean zH3 = ra3Var3.h(q65Var2);
                Object objO9 = ra3Var3.O();
                if (zH3 || objO9 == lo8Var) {
                    objO9 = new r55(q65Var2, oy4Var, 1);
                    ra3Var3.k0(objO9);
                }
                r(list3, str2, z83Var2, (x83) objO9, ra3Var3, 0);
                ra3Var2 = ra3Var3;
                z = false;
                ra3Var2.p(false);
            } else {
                ra3Var2 = ra3Var3;
                z = false;
                ra3Var2.a0(1395824071);
                ra3Var2.p(false);
            }
            r45 r45Var = (r45) oy4Var2.getValue();
            if (r45Var == null) {
                ra3Var2.a0(1395842763);
                ra3Var2.p(z);
            } else {
                ra3Var2.a0(1395842764);
                Object objO10 = ra3Var2.O();
                if (objO10 == lo8Var) {
                    objO10 = new l84(oy4Var2, 13);
                    ra3Var2.k0(objO10);
                }
                x83 x83Var2 = (x83) objO10;
                boolean zH4 = ra3Var2.h(q65Var2) | ra3Var2.h(r45Var);
                Object objO11 = ra3Var2.O();
                if (zH4 || objO11 == lo8Var) {
                    objO11 = new ow4(9, q65Var2, r45Var);
                    ra3Var2.k0(objO11);
                }
                a(r45Var, x83Var2, (n93) objO11, ra3Var2, 48);
                ra3Var2.p(false);
            }
            Object objO12 = ra3Var2.O();
            if (objO12 == lo8Var) {
                objO12 = a5a.k(bool);
                ra3Var2.k0(objO12);
            }
            oy4 oy4Var4 = (oy4) objO12;
            if (((Boolean) oy4Var4.getValue()).booleanValue()) {
                ra3Var2.a0(1396105954);
                Object objO13 = ra3Var2.O();
                if (objO13 == lo8Var) {
                    objO13 = new l84(oy4Var4, 14);
                    ra3Var2.k0(objO13);
                }
                x83 x83Var3 = (x83) objO13;
                boolean zH5 = ra3Var2.h(q65Var2);
                Object objO14 = ra3Var2.O();
                if (zH5 || objO14 == lo8Var) {
                    objO14 = new aw4(2, q65Var2);
                    ra3Var2.k0(objO14);
                }
                c(x83Var3, (n93) objO14, ra3Var2, 6);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(1396203015);
                ra3Var2.p(false);
            }
            float fH = x79.h(ra3Var2);
            ra3Var3 = ra3Var;
            e39.a(rk3.b.a(new ch2(fH)), i29.c(183546619, new k55(fH, q65Var2, q05Var, oy4VarC7, oy4VarL, oy4Var, oy4VarC6, oy4VarC, z3, z4, z2, oy4VarC2, oy4VarC3, oy4VarC4, zBooleanValue, context, resources, oy4Var2, oy4VarC10, oy4VarC9, oy4VarC5, oy4Var3, oy4Var4, 0), ra3Var3), ra3Var3, 56);
        } else {
            ra3Var3.U();
            q65Var2 = q65Var;
        }
        m16 m16VarT = ra3Var3.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, q05Var, q65Var2, 8);
        }
    }

    public static final void l(ea4 ea4Var, final boolean z, int i, final q65 q65Var, final boolean z2, final qz6 qz6Var, final oy4 oy4Var, final qz6 qz6Var2, final qz6 qz6Var3, final q05 q05Var, final ih1 ih1Var, final Context context, final Resources resources, List list) {
        if (!z) {
            i35 i35Var = new i35(18);
            ea4Var.a.a(list.size(), new da4(new i5(24, i35Var, list), new j5(14, list), null, new ij1(-334987442, true, new f65(list, z, q65Var, z2, qz6Var, oy4Var, qz6Var2, qz6Var3, q05Var, ih1Var, context, resources))));
            return;
        }
        int i2 = i;
        ArrayList arrayListX = df1.x(list, i2);
        int size = arrayListX.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListX.get(i3);
            i3++;
            final List list2 = (List) obj;
            final int i4 = i2;
            ea4.g(ea4Var, "notes_row_".concat(df1.O(list2, "_", null, null, new i35(19), 30)), new ij1(-1143837635, true, new o93() { // from class: y55
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.o93
                public final Object h(Object obj2, Object obj3, Object obj4) {
                    iu4 iu4Var;
                    ga4 ga4Var = (ga4) obj2;
                    ra3 ra3Var = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ga4Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var.f(ga4Var) ? 4 : 2;
                    }
                    int i5 = 0;
                    boolean z3 = true;
                    if (ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float f = 1.0f;
                        lu4 lu4VarC = j99.c(nt6.c(ze9.m(ga4.a(ga4Var), 0.0f, 16.0f, 0.0f, 0.0f, 13), 1.0f));
                        f96 f96VarA = e96.a(new ls(16.0f, true, new ev2(2)), ro3.e0, ra3Var, 0);
                        int iHashCode = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL = ra3Var.l();
                        lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, f96VarA);
                        t58.e(m7a.Z, ra3Var, qk5VarL);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD);
                        ra3Var.a0(1403868981);
                        List list3 = list2;
                        Iterator it = list3.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            iu4Var = iu4.b;
                            if (!zHasNext) {
                                break;
                            }
                            rc9.m(z, q65Var, z2, qz6Var, oy4Var, qz6Var2, qz6Var3, q05Var, ih1Var, context, resources, nt6.b(g96.b(iu4Var, f), f), (r45) it.next(), ra3Var);
                            i5 = i5;
                            f = 1.0f;
                            z3 = true;
                            list3 = list3;
                        }
                        List list4 = list3;
                        boolean z4 = i5;
                        ra3Var.p(z4);
                        ra3Var.a0(1403880887);
                        int size2 = i4 - list4.size();
                        while (i5 < size2) {
                            h5a.b(ra3Var, g96.b(iu4Var, 1.0f));
                            i5++;
                        }
                        ra3Var.p(z4);
                        ra3Var.p(true);
                    } else {
                        ra3Var.U();
                    }
                    return mm7.a;
                }
            }));
            i2 = i;
        }
    }

    public static final void m(boolean z, final q65 q65Var, boolean z2, qz6 qz6Var, final oy4 oy4Var, qz6 qz6Var2, qz6 qz6Var3, q05 q05Var, ih1 ih1Var, Context context, Resources resources, lu4 lu4Var, r45 r45Var, ra3 ra3Var) {
        pd4 pd4Var;
        final q65 q65Var2;
        final r45 r45Var2 = r45Var;
        s45 s45Var = (s45) qz6Var.getValue();
        s45 s45Var2 = (s45Var == null || s45Var.a != r45Var2.a) ? null : s45Var;
        boolean zH = ra3Var.h(r45Var2);
        Object objO = ra3Var.O();
        final int i = 0;
        lo8 lo8Var = wk1.a;
        if (zH || objO == lo8Var) {
            objO = new x83() { // from class: a65
                @Override // defpackage.x83
                public final Object c() {
                    int i2 = i;
                    mm7 mm7Var = mm7.a;
                    oy4 oy4Var2 = oy4Var;
                    r45 r45Var3 = r45Var2;
                    switch (i2) {
                        case 0:
                            oy4Var2.setValue(r45Var3);
                            break;
                        default:
                            oy4Var2.setValue(r45Var3);
                            break;
                    }
                    return mm7Var;
                }
            };
            ra3Var.k0(objO);
        }
        x83 x83Var = (x83) objO;
        boolean zH2 = ra3Var.h(q65Var) | ra3Var.h(r45Var2);
        Object objO2 = ra3Var.O();
        if (zH2 || objO2 == lo8Var) {
            objO2 = new x83() { // from class: b65
                @Override // defpackage.x83
                public final Object c() {
                    Object g66Var;
                    int i2 = i;
                    r45 r45Var3 = r45Var2;
                    mm7 mm7Var = mm7.a;
                    q65 q65Var3 = q65Var;
                    switch (i2) {
                        case 0:
                            tz6 tz6Var = q65Var3.o;
                            r45Var3.getClass();
                            long j = r45Var3.a;
                            String str = r45Var3.d;
                            if (str != null) {
                                s45 s45Var3 = (s45) tz6Var.getValue();
                                MediaPlayer mediaPlayer = q65Var3.q;
                                if (s45Var3 == null || s45Var3.a != j || mediaPlayer == null) {
                                    q65Var3.g();
                                    try {
                                        MediaPlayer mediaPlayer2 = new MediaPlayer();
                                        mediaPlayer2.setDataSource(str);
                                        mediaPlayer2.setOnCompletionListener(new h65(1, q65Var3));
                                        mediaPlayer2.prepare();
                                        mediaPlayer2.start();
                                        g66Var = mediaPlayer2;
                                    } catch (Throwable th) {
                                        g66Var = new g66(th);
                                    }
                                    boolean z3 = g66Var instanceof g66;
                                    Object obj = g66Var;
                                    if (z3) {
                                        obj = null;
                                    }
                                    MediaPlayer mediaPlayer3 = (MediaPlayer) obj;
                                    if (mediaPlayer3 != null) {
                                        q65Var3.q = mediaPlayer3;
                                        tz6Var.l(null, new s45(0.0f, j, true));
                                        q65Var3.h(j);
                                    }
                                } else if (!mediaPlayer.isPlaying()) {
                                    mediaPlayer.start();
                                    tz6Var.l(null, s45.a(s45Var3, true));
                                    q65Var3.h(j);
                                } else {
                                    mediaPlayer.pause();
                                    tz6Var.l(null, s45.a(s45Var3, false));
                                }
                            }
                            break;
                        case 1:
                            r45 r45Var4 = r45Var2;
                            r45Var4.getClass();
                            j55 j55Var = q65Var3.c;
                            x55 x55Var = new x55(q65Var3, 1);
                            tz6 tz6Var2 = j55Var.d;
                            long j2 = r45Var4.a;
                            String str2 = r45Var4.d;
                            if (str2 != null && !((Set) tz6Var2.getValue()).contains(Long.valueOf(j2))) {
                                tz6Var2.l(null, wm6.f((Set) tz6Var2.getValue(), Long.valueOf(j2)));
                                t7a.e(j55Var.c, null, null, new gf(j55Var, r45Var4, str2, x55Var, (rp1) null, 10), 3);
                            }
                            break;
                        default:
                            r45Var3.getClass();
                            s45 s45Var4 = (s45) q65Var3.o.getValue();
                            if (s45Var4 != null && s45Var4.a == r45Var3.a) {
                                q65Var3.g();
                            }
                            q65Var3.e();
                            tz6 tz6Var3 = q65Var3.k;
                            tz6Var3.getClass();
                            tz6Var3.l(null, r45Var3);
                            q65Var3.m = t7a.e(lv9.b(q65Var3), null, null, new i65(q65Var3, null, 0), 3);
                            break;
                    }
                    return mm7Var;
                }
            };
            ra3Var.k0(objO2);
        }
        x83 x83Var2 = (x83) objO2;
        boolean zH3 = ra3Var.h(q65Var) | ra3Var.h(r45Var2);
        Object objO3 = ra3Var.O();
        if (zH3 || objO3 == lo8Var) {
            objO3 = new z94(11, q65Var, r45Var2);
            ra3Var.k0(objO3);
        }
        z83 z83Var = (z83) objO3;
        boolean zBooleanValue = ((Boolean) qz6Var2.getValue()).booleanValue();
        boolean zContains = ((Set) qz6Var3.getValue()).contains(Long.valueOf(r45Var2.a));
        boolean zH4 = ra3Var.h(q65Var) | ra3Var.h(r45Var2);
        Object objO4 = ra3Var.O();
        final int i2 = 1;
        if (zH4 || objO4 == lo8Var) {
            objO4 = new x83() { // from class: b65
                @Override // defpackage.x83
                public final Object c() {
                    Object g66Var;
                    int i3 = i2;
                    r45 r45Var3 = r45Var2;
                    mm7 mm7Var = mm7.a;
                    q65 q65Var3 = q65Var;
                    switch (i3) {
                        case 0:
                            tz6 tz6Var = q65Var3.o;
                            r45Var3.getClass();
                            long j = r45Var3.a;
                            String str = r45Var3.d;
                            if (str != null) {
                                s45 s45Var3 = (s45) tz6Var.getValue();
                                MediaPlayer mediaPlayer = q65Var3.q;
                                if (s45Var3 == null || s45Var3.a != j || mediaPlayer == null) {
                                    q65Var3.g();
                                    try {
                                        MediaPlayer mediaPlayer2 = new MediaPlayer();
                                        mediaPlayer2.setDataSource(str);
                                        mediaPlayer2.setOnCompletionListener(new h65(1, q65Var3));
                                        mediaPlayer2.prepare();
                                        mediaPlayer2.start();
                                        g66Var = mediaPlayer2;
                                    } catch (Throwable th) {
                                        g66Var = new g66(th);
                                    }
                                    boolean z3 = g66Var instanceof g66;
                                    Object obj = g66Var;
                                    if (z3) {
                                        obj = null;
                                    }
                                    MediaPlayer mediaPlayer3 = (MediaPlayer) obj;
                                    if (mediaPlayer3 != null) {
                                        q65Var3.q = mediaPlayer3;
                                        tz6Var.l(null, new s45(0.0f, j, true));
                                        q65Var3.h(j);
                                    }
                                } else if (!mediaPlayer.isPlaying()) {
                                    mediaPlayer.start();
                                    tz6Var.l(null, s45.a(s45Var3, true));
                                    q65Var3.h(j);
                                } else {
                                    mediaPlayer.pause();
                                    tz6Var.l(null, s45.a(s45Var3, false));
                                }
                            }
                            break;
                        case 1:
                            r45 r45Var4 = r45Var2;
                            r45Var4.getClass();
                            j55 j55Var = q65Var3.c;
                            x55 x55Var = new x55(q65Var3, 1);
                            tz6 tz6Var2 = j55Var.d;
                            long j2 = r45Var4.a;
                            String str2 = r45Var4.d;
                            if (str2 != null && !((Set) tz6Var2.getValue()).contains(Long.valueOf(j2))) {
                                tz6Var2.l(null, wm6.f((Set) tz6Var2.getValue(), Long.valueOf(j2)));
                                t7a.e(j55Var.c, null, null, new gf(j55Var, r45Var4, str2, x55Var, (rp1) null, 10), 3);
                            }
                            break;
                        default:
                            r45Var3.getClass();
                            s45 s45Var4 = (s45) q65Var3.o.getValue();
                            if (s45Var4 != null && s45Var4.a == r45Var3.a) {
                                q65Var3.g();
                            }
                            q65Var3.e();
                            tz6 tz6Var3 = q65Var3.k;
                            tz6Var3.getClass();
                            tz6Var3.l(null, r45Var3);
                            q65Var3.m = t7a.e(lv9.b(q65Var3), null, null, new i65(q65Var3, null, 0), 3);
                            break;
                    }
                    return mm7Var;
                }
            };
            ra3Var.k0(objO4);
        }
        x83 x83Var3 = (x83) objO4;
        boolean zF = ra3Var.f(r45Var2) | ra3Var.g(z2);
        Object objO5 = ra3Var.O();
        if (zF || objO5 == lo8Var) {
            pd4 pd4VarG = qz8.g();
            pd4VarG.add(new lk3(R.drawable.ic_edit, R.string.note_edit, false, null, new x83() { // from class: a65
                @Override // defpackage.x83
                public final Object c() {
                    int i3 = i2;
                    mm7 mm7Var = mm7.a;
                    oy4 oy4Var2 = oy4Var;
                    r45 r45Var3 = r45Var2;
                    switch (i3) {
                        case 0:
                            oy4Var2.setValue(r45Var3);
                            break;
                        default:
                            oy4Var2.setValue(r45Var3);
                            break;
                    }
                    return mm7Var;
                }
            }));
            boolean zA = r45Var2.a();
            int i3 = R.drawable.ic_crown_2;
            if (!zA || r27.G(r45Var2.c)) {
                pd4Var = pd4VarG;
                if (z2) {
                    i3 = R.drawable.ic_send_rounded;
                }
                q65Var2 = q65Var;
                r45Var2 = r45Var;
                pd4Var.add(new lk3(i3, R.string.note_share, false, null, new c65(r45Var, z2, q05Var, ih1Var, context, q65Var, resources)));
            } else {
                pd4Var = pd4VarG;
                pd4Var.add(new lk3(z2 ? R.drawable.ic_note_action_voice : R.drawable.ic_crown_2, R.string.note_share_recording, false, null, new c65(z2, q05Var, ih1Var, context, q65Var, r45Var2, resources, 0)));
                if (z2) {
                    i3 = R.drawable.ic_text;
                }
                q65Var2 = q65Var;
                r45Var2 = r45Var;
                pd4Var.add(new lk3(i3, R.string.note_share_text, false, null, new c65(z2, q05Var, ih1Var, context, q65Var2, r45Var2, resources, 1)));
            }
            final int i4 = 2;
            pd4Var.add(new lk3(R.drawable.ic_delete, R.string.note_delete, true, 54, new x83() { // from class: b65
                @Override // defpackage.x83
                public final Object c() {
                    Object g66Var;
                    int i5 = i4;
                    r45 r45Var3 = r45Var2;
                    mm7 mm7Var = mm7.a;
                    q65 q65Var3 = q65Var2;
                    switch (i5) {
                        case 0:
                            tz6 tz6Var = q65Var3.o;
                            r45Var3.getClass();
                            long j = r45Var3.a;
                            String str = r45Var3.d;
                            if (str != null) {
                                s45 s45Var3 = (s45) tz6Var.getValue();
                                MediaPlayer mediaPlayer = q65Var3.q;
                                if (s45Var3 == null || s45Var3.a != j || mediaPlayer == null) {
                                    q65Var3.g();
                                    try {
                                        MediaPlayer mediaPlayer2 = new MediaPlayer();
                                        mediaPlayer2.setDataSource(str);
                                        mediaPlayer2.setOnCompletionListener(new h65(1, q65Var3));
                                        mediaPlayer2.prepare();
                                        mediaPlayer2.start();
                                        g66Var = mediaPlayer2;
                                    } catch (Throwable th) {
                                        g66Var = new g66(th);
                                    }
                                    boolean z3 = g66Var instanceof g66;
                                    Object obj = g66Var;
                                    if (z3) {
                                        obj = null;
                                    }
                                    MediaPlayer mediaPlayer3 = (MediaPlayer) obj;
                                    if (mediaPlayer3 != null) {
                                        q65Var3.q = mediaPlayer3;
                                        tz6Var.l(null, new s45(0.0f, j, true));
                                        q65Var3.h(j);
                                    }
                                } else if (!mediaPlayer.isPlaying()) {
                                    mediaPlayer.start();
                                    tz6Var.l(null, s45.a(s45Var3, true));
                                    q65Var3.h(j);
                                } else {
                                    mediaPlayer.pause();
                                    tz6Var.l(null, s45.a(s45Var3, false));
                                }
                            }
                            break;
                        case 1:
                            r45 r45Var4 = r45Var2;
                            r45Var4.getClass();
                            j55 j55Var = q65Var3.c;
                            x55 x55Var = new x55(q65Var3, 1);
                            tz6 tz6Var2 = j55Var.d;
                            long j2 = r45Var4.a;
                            String str2 = r45Var4.d;
                            if (str2 != null && !((Set) tz6Var2.getValue()).contains(Long.valueOf(j2))) {
                                tz6Var2.l(null, wm6.f((Set) tz6Var2.getValue(), Long.valueOf(j2)));
                                t7a.e(j55Var.c, null, null, new gf(j55Var, r45Var4, str2, x55Var, (rp1) null, 10), 3);
                            }
                            break;
                        default:
                            r45Var3.getClass();
                            s45 s45Var4 = (s45) q65Var3.o.getValue();
                            if (s45Var4 != null && s45Var4.a == r45Var3.a) {
                                q65Var3.g();
                            }
                            q65Var3.e();
                            tz6 tz6Var3 = q65Var3.k;
                            tz6Var3.getClass();
                            tz6Var3.l(null, r45Var3);
                            q65Var3.m = t7a.e(lv9.b(q65Var3), null, null, new i65(q65Var3, null, 0), 3);
                            break;
                    }
                    return mm7Var;
                }
            }));
            objO5 = qz8.f(pd4Var);
            ra3Var.k0(objO5);
        } else {
            s45Var2 = s45Var2;
        }
        h(lu4Var, r45Var2, z, s45Var2, x83Var, x83Var2, z83Var, zBooleanValue, zContains, x83Var3, (List) objO5, ra3Var, 0);
    }

    public static final void n(boolean z, q05 q05Var, Context context, q65 q65Var, r45 r45Var, Resources resources, boolean z2) {
        if (!z) {
            xq7.S(q05Var, "unlock_pro/");
        } else {
            try {
                context.startActivity(q65Var.f(r45Var, d59.b(r45Var, resources), z2));
            } catch (Throwable unused) {
            }
        }
    }

    public static final void o(lu4 lu4Var, g65 g65Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-13715579);
        int i3 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.d(g65Var.ordinal()) ? 32 : 16) | (ra3Var.h(x83Var) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            int iOrdinal = g65Var.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.notes_view_all;
            } else if (iOrdinal == 1) {
                i2 = R.string.notes_view_by_type;
            } else {
                if (iOrdinal != 2) {
                    ev2.m();
                    return;
                }
                i2 = R.string.notes_view_grid;
            }
            String strC = p6a.c(i2, ra3Var);
            dx5 dx5Var = jn4.a;
            lq3 lq3VarD = q4a.d(((hn4) ra3Var.j(dx5Var)).a.H, ((hn4) ra3Var.j(dx5Var)).a.s, ra3Var);
            s86 s86Var = t86.a;
            int i4 = st6.a;
            lu4 lu4VarE = ln8.e(nt6.i(lu4Var, 40.0f), s86Var);
            boolean zF = ra3Var.f(strC);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new m5(strC, 25);
                ra3Var.k0(objO);
            }
            r4a.b(x83Var, pk6.b(lu4VarE, false, (z83) objO), false, lq3VarD, null, s86Var, i29.c(1670104359, new aw4(1, g65Var), ra3Var), ra3Var, ((i3 >> 6) & 14) | 1572864, 20);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n55(lu4Var, g65Var, x83Var, i, 1);
        }
    }

    public static final void p(int i, x83 x83Var, ra3 ra3Var, lu4 lu4Var, boolean z) {
        int i2;
        ra3Var.c0(-1797292900);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(x83Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            mo6 mo6Var = sq1.Z.U;
            String strC = p6a.c(R.string.voice_note_transcribe, ra3Var);
            lu4 lu4VarB = u58.b(r48.d(ln8.e(nt6.i(lu4Var, st6.x), mo6Var), ((hn4) ra3Var.j(jn4.a)).a.F, mo6Var), !z, strC, null, x83Var, 12);
            boolean zF = ra3Var.f(strC);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new m5(strC, 26);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB2 = pk6.b(lu4VarB, false, (z83) objO);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB2);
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
            ln4.b(Boolean.valueOf(z), null, null, null, "transcribeProgress", null, t29.h, ra3Var, ((i2 >> 3) & 14) | 1597440, 46);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ch(lu4Var, z, x83Var, i, 3);
        }
    }

    public static final void q(lu4 lu4Var, String str, x83 x83Var, ra3 ra3Var, int i) {
        ra3Var.c0(-969520319);
        int i2 = 2;
        int i3 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(str) ? 32 : 16);
        byte b = 0;
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            String strC = p6a.c(R.string.notes_transcribe_language, ra3Var);
            dx5 dx5Var = jn4.a;
            lq3 lq3VarD = q4a.d(((hn4) ra3Var.j(dx5Var)).a.H, ((hn4) ra3Var.j(dx5Var)).a.s, ra3Var);
            s86 s86Var = t86.a;
            int i4 = st6.a;
            lu4 lu4VarE = ln8.e(nt6.i(lu4Var, 40.0f), s86Var);
            boolean zF = ra3Var.f(strC) | ((i3 & 112) == 32);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new z55(0, strC, str);
                ra3Var.k0(objO);
            }
            r4a.b(x83Var, pk6.b(lu4VarE, false, (z83) objO), false, lq3VarD, null, s86Var, i29.c(341727587, new ah3(str, i2, b), ra3Var), ra3Var, 1572870, 20);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n55(lu4Var, str, x83Var, i, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(List list, String str, z83 z83Var, x83 x83Var, ra3 ra3Var, int i) {
        boolean z;
        String str2;
        ra3Var.c0(1760291133);
        int i2 = i | (ra3Var.f(list) ? 4 : 2) | (ra3Var.f(str) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128) | (ra3Var.h(x83Var) ? 2048 : 1024);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            String strC = p6a.c(R.string.notes_transcribe_language_current, ra3Var);
            String strC2 = p6a.c(R.string.notes_transcribe_language_download, ra3Var);
            ra3Var.a0(-577323015);
            ArrayList arrayList = new ArrayList(ye1.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mv7 mv7Var = (mv7) it.next();
                String language = mv7Var.a.getLanguage();
                language.getClass();
                Locale locale = mv7Var.a;
                boolean zEquals = language.equals(str);
                String strT = t(locale);
                String displayLanguage = locale.getDisplayLanguage(locale);
                displayLanguage.getClass();
                if (displayLanguage.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    char cCharAt = displayLanguage.charAt(i3);
                    String strValueOf = String.valueOf(cCharAt);
                    strValueOf.getClass();
                    String upperCase = strValueOf.toUpperCase(locale);
                    upperCase.getClass();
                    if (upperCase.length() <= 1) {
                        String strValueOf2 = String.valueOf(cCharAt);
                        strValueOf2.getClass();
                        String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
                        upperCase2.getClass();
                        if (upperCase.equals(upperCase2)) {
                            upperCase = String.valueOf(Character.toTitleCase(cCharAt));
                        }
                    } else if (cCharAt != 329) {
                        char cCharAt2 = upperCase.charAt(0);
                        String lowerCase = upperCase.substring(1).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        upperCase = cCharAt2 + lowerCase;
                    }
                    sb.append((Object) upperCase);
                    z = true;
                    sb.append(displayLanguage.substring(1));
                    displayLanguage = sb.toString();
                } else {
                    z = true;
                }
                String str3 = displayLanguage;
                if (zEquals) {
                    str2 = strC;
                } else {
                    str2 = !mv7Var.b ? strC2 : null;
                }
                boolean zH = ((i2 & 896) == 256 ? z : false) | ra3Var.h(mv7Var);
                Object objO = ra3Var.O();
                if (zH || objO == wk1.a) {
                    objO = new zy2(24, z83Var, mv7Var);
                    ra3Var.k0(objO);
                }
                arrayList.add(new k04(null, null, 0, null, null, str2, false, zEquals, str3, strT, (x83) objO, 383));
                i3 = 0;
            }
            ra3Var.p(i3);
            s6a.b(new n04(R.string.notes_transcribe_language, arrayList, kr2.U), x83Var, ra3Var, (i2 >> 6) & 112);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vq3(list, str, z83Var, x83Var, i, 15);
        }
    }

    public static final kt3 s() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(8.0f, 6.82f));
        arrayList.add(new xj5(10.36f));
        arrayList.add(new qj5(0.0f, 0.79f, 0.87f, 1.27f, 1.54f, 0.84f));
        arrayList.add(new sj5(8.14f, -5.18f));
        arrayList.add(new qj5(0.62f, -0.39f, 0.62f, -1.29f, 0.0f, -1.69f));
        arrayList.add(new kj5(9.54f, 5.98f));
        arrayList.add(new ij5(8.87f, 5.55f, 8.0f, 6.03f, 8.0f, 6.82f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final String t(Locale locale) {
        if (oz3.d(locale.getLanguage(), "uk")) {
            return "UA";
        }
        String language = locale.getLanguage();
        language.getClass();
        Locale locale2 = Locale.ROOT;
        locale2.getClass();
        String upperCase = language.toUpperCase(locale2);
        upperCase.getClass();
        return upperCase;
    }

    public static final hd7 u(hd7 hd7Var) {
        return hd7.a(hd7Var, 0L, 0L, null, null, 0L, v(hd7Var), null, new bd4(yc4.b, 0, 0), 0, 15597567);
    }

    public static final long v(hd7 hd7Var) {
        return kd7.e(hd7Var.b.c) ? hd7Var.b.c : jaa.g(kd7.c(hd7Var.a.b) * 1.5f, 4294967296L);
    }
}
