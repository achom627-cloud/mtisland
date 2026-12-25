package defpackage;

import android.content.Context;
import android.os.Build;
import com.pryshedko.mtisland.R;
import java.nio.charset.CharsetEncoder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o58 {
    public static final void a(ih1 ih1Var, boolean z, lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ih1Var.getClass();
        ra3Var.c0(-1061272261);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(ih1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        int i4 = i3;
        if (ra3Var.R(i4 & 1, (i4 & 1171) != 1170)) {
            iu4 iu4Var = iu4.b;
            lu4Var = iu4Var;
            do4.b(ih1Var, z, x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, ij1Var, ra3Var, (i4 & 126) | ((i4 << 9) & 3670016), 28);
        } else {
            ra3Var.U();
        }
        lu4 lu4Var2 = lu4Var;
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xz(ih1Var, z, lu4Var2, ij1Var, i);
        }
    }

    public static final void b(x6 x6Var, ra3 ra3Var, int i) {
        iu4 iu4Var;
        int i2;
        boolean z;
        int i3;
        ra3 ra3Var2 = ra3Var;
        x6Var.getClass();
        ra3Var2.c0(1290876015);
        int i4 = (ra3Var2.h(x6Var) ? 4 : 2) | i;
        if (ra3Var2.R(i4 & 1, (i4 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(x6Var.p, ra3Var2);
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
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
            er3 er3Var = ((y31) oy4VarC.getValue()).a.N;
            dn5 dn5Var = dn5.W;
            er3 er3Var2 = er3.U;
            dn5 dn5Var2 = er3Var == er3Var2 ? dn5Var : ((y31) oy4VarC.getValue()).a.g0;
            boolean z2 = dn5Var2 != dn5Var;
            er3 er3Var3 = o().N == er3Var2 ? er3.Z : o().N;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                int iOrdinal = dn5.X.ordinal();
                pd4 pd4VarG = qz8.g();
                for (dn5 dn5Var3 : dn5.g0) {
                    switch (dn5Var3.ordinal()) {
                        case 0:
                            i3 = R.drawable.ic_button_style_0;
                            break;
                        case 1:
                            i3 = R.drawable.ic_button_style_1;
                            break;
                        case 2:
                            i3 = R.drawable.ic_button_style_2;
                            break;
                        case 3:
                            i3 = R.drawable.ic_button_style_3;
                            break;
                        case 4:
                            i3 = R.drawable.ic_button_style_4;
                            break;
                        case 5:
                            i3 = R.drawable.ic_button_style_5;
                            break;
                        case 6:
                            i3 = R.drawable.ic_button_style_6;
                            break;
                        case 7:
                            i3 = R.drawable.ic_button_style_7;
                            break;
                        case 8:
                            i3 = R.drawable.ic_button_style_8;
                            break;
                        default:
                            ev2.m();
                            return;
                    }
                    pd4VarG.add(new dh6(dn5Var3.ordinal(), i3, null, 12));
                    iu4Var2 = iu4Var2;
                }
                iu4Var = iu4Var2;
                eh6 eh6Var = new eh6(R.string.player_buttons_style, iOrdinal, R.string.player_buttons_style, qz8.f(pd4VarG));
                ra3Var2.k0(eh6Var);
                objO = eh6Var;
            } else {
                iu4Var = iu4Var2;
            }
            eh6 eh6Var2 = (eh6) objO;
            int iOrdinal2 = dn5Var2.ordinal();
            int i5 = i4 & 14;
            boolean zF = ra3Var2.f(oy4VarC) | (i5 == 4 || ra3Var2.h(x6Var)) | ra3Var2.d(er3Var3.ordinal());
            Object objO2 = ra3Var2.O();
            int i6 = 8;
            if (zF || objO2 == lo8Var) {
                objO2 = new ni(i6, x6Var, er3Var3, oy4VarC);
                ra3Var2.k0(objO2);
            }
            g58.b(eh6Var2, iOrdinal2, (z83) objO2, ra3Var2, 8);
            lu4 lu4VarE = x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var2, 14);
            ij1 ij1VarC = i29.c(1452943585, new v21(6, er3Var3, x6Var, oy4VarC), ra3Var2);
            ih1 ih1Var = ih1.a;
            boolean z3 = z2;
            do4.b(ih1Var, z3, lu4VarE, null, null, null, ij1VarC, ra3Var, 1572870, 28);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                pd4 pd4VarG2 = qz8.g();
                pd4VarG2.add(new dh6(0, R.drawable.ic_next_default, null, 12));
                pd4VarG2.add(new dh6(1, R.drawable.ic_next_default_outline, null, 12));
                pd4VarG2.add(new dh6(2, R.drawable.ic_next_lines, null, 12));
                i2 = 3;
                pd4VarG2.add(new dh6(3, R.drawable.ic_next_alternative, null, 12));
                z = false;
                eh6 eh6Var3 = new eh6(R.string.player_buttons_icons, 0, R.string.player_buttons_icons, qz8.f(pd4VarG2));
                ra3Var.k0(eh6Var3);
                objO3 = eh6Var3;
            } else {
                i2 = 3;
                z = false;
            }
            eh6 eh6Var4 = (eh6) objO3;
            int iOrdinal3 = ((y31) oy4VarC.getValue()).a.f0.ordinal();
            boolean z4 = (i5 == 4 || ra3Var.h(x6Var)) ? true : z;
            Object objO4 = ra3Var.O();
            if (z4 || objO4 == lo8Var) {
                objO4 = new b31(x6Var, 2);
                ra3Var.k0(objO4);
            }
            g58.b(eh6Var4, iOrdinal3, (z83) objO4, ra3Var, 8);
            int i7 = i2;
            do4.b(ih1Var, (Build.VERSION.SDK_INT < 33 || !z3) ? z : true, x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, i29.c(-1371196150, new a31(x6Var, oy4VarC, i2), ra3Var), ra3Var, 1572870, 28);
            ra3Var2 = ra3Var;
            k21 k21Var = ((y31) oy4VarC.getValue()).a;
            boolean z5 = (k21Var.N == o().N && k21Var.g0 == o().g0 && k21Var.f0 == o().f0 && k21Var.m0 == o().m0) ? false : true;
            boolean z6 = i5 == 4 || ra3Var2.h(x6Var);
            Object objO5 = ra3Var2.O();
            if (z6 || objO5 == lo8Var) {
                objO5 = new w21(x6Var, i7);
                ra3Var2.k0(objO5);
            }
            k(dp5.Z, z5, (x83) objO5, ra3Var2, 54);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new r6(x6Var, i, 5);
        }
    }

    public static final void c(x6 x6Var, ra3 ra3Var, int i) {
        x6 x6Var2;
        Object s7Var;
        int i2;
        x6Var.getClass();
        g06 g06Var = x6Var.p;
        ra3Var.c0(-838078492);
        int i3 = (ra3Var.h(x6Var) ? 4 : 2) | i;
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            Context context = (Context) ra3Var.j(id.b);
            oy4 oy4VarC = a5a.c(x6Var.o, ra3Var);
            oy4 oy4VarC2 = a5a.c(g06Var, ra3Var);
            oy4 oy4VarC3 = a5a.c(g06Var, ra3Var);
            Object[] objArr = new Object[0];
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = new e4(28);
                ra3Var.k0(objO);
            }
            gi5 gi5Var = (gi5) iw9.c(objArr, (x83) objO, ra3Var, 48);
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = Boolean.valueOf(aa9.d(context));
                ra3Var.k0(objO2);
            }
            boolean zBooleanValue = ((Boolean) objO2).booleanValue();
            int i5 = i3 & 14;
            boolean zH = ra3Var.h(context) | ra3Var.f(oy4VarC3) | (i5 == 4 || ra3Var.h(x6Var));
            Object objO3 = ra3Var.O();
            if (zH || objO3 == obj) {
                i2 = i5;
                s7Var = new s7(context, zBooleanValue, x6Var, oy4VarC3, 3);
                ra3Var.k0(s7Var);
            } else {
                s7Var = objO3;
                i2 = i5;
            }
            xq7.c((x83) s7Var, ra3Var, 0);
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(810718495, new c31(r3, oy4VarC, i4), ra3Var);
            ij1 ij1VarC2 = i29.c(1960550782, new d31(oy4VarC, oy4VarC2, pg1Var, (x6) r3), ra3Var);
            boolean zF = ra3Var.f(gi5Var) | (i2 == 4 || ra3Var.h(x6Var));
            Object objO4 = ra3Var.O();
            if (zF || objO4 == obj) {
                objO4 = new n(25, gi5Var, r3);
                ra3Var.k0(objO4);
            }
            x6Var2 = x6Var;
            gf5.c(xz2Var, ij1VarC, ij1VarC2, (z83) objO4, false, null, i29.c(-2030054662, new f31(gi5Var, i4), ra3Var), null, ra3Var, 12586374, 352);
        } else {
            x6Var2 = x6Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new r6(x6Var2, i, 9);
        }
    }

    public static final void d(x6 x6Var, ra3 ra3Var, int i) {
        x6Var.getClass();
        ra3Var.c0(1784714500);
        int i2 = 4;
        int i3 = (ra3Var.h(x6Var) ? 4 : 2) | i;
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(x6Var.p, ra3Var);
            int i5 = 3;
            lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            long j = ((y31) oy4VarC.getValue()).a.u;
            boolean z = ((y31) oy4VarC.getValue()).a.u != 0;
            int i6 = i3 & 14;
            boolean z2 = i6 == 4 || ra3Var.h(x6Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new b31(x6Var, i5);
                ra3Var.k0(objO);
            }
            h1a.c(j, z, 0L, (z83) objO, ra3Var, 6, 8);
            boolean zG = ra3Var.g(((y31) oy4VarC.getValue()).a.A);
            Object objO2 = ra3Var.O();
            if (zG || objO2 == lo8Var) {
                pd4 pd4VarG = qz8.g();
                pd4VarG.add(new tm7(R.string.add_player_use_cover_colors, -1, ((y31) oy4VarC.getValue()).a.A, o().A, true, new z21(x6Var, oy4VarC, i4)));
                objO2 = qz8.f(pd4VarG);
                ra3Var.k0(objO2);
            }
            List list = (List) objO2;
            boolean z3 = i6 == 4 || ra3Var.h(x6Var);
            Object objO3 = ra3Var.O();
            if (z3 || objO3 == lo8Var) {
                objO3 = new w21(x6Var, i2);
                ra3Var.k0(objO3);
            }
            k58.e(R.string.player_additional_color_option, (x83) objO3, list, ra3Var, 0);
            k21 k21Var = ((y31) oy4VarC.getValue()).a;
            boolean z4 = (k21Var.u == o().u && k21Var.A == o().A) ? false : true;
            boolean z5 = i6 == 4 || ra3Var.h(x6Var);
            Object objO4 = ra3Var.O();
            if (z5 || objO4 == lo8Var) {
                objO4 = new w21(x6Var, 5);
                ra3Var.k0(objO4);
            }
            k(dp5.W, z4, (x83) objO4, ra3Var, 54);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new r6(x6Var, i, 6);
        }
    }

    public static final void e(int i, z83 z83Var, ra3 ra3Var, int i2) {
        z83Var.getClass();
        ra3Var.c0(1351863529);
        int i3 = (ra3Var.d(i) ? 32 : 16) | i2 | (ra3Var.h(z83Var) ? 256 : 128);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                r67 r67Var = r67.V;
                Integer num = null;
                int i5 = 470;
                Integer num2 = null;
                String str = null;
                ef1 ef1Var = null;
                objO = qz8.l(new p67(Integer.valueOf(R.drawable.ic_player_main_settings_2), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_player_main_settings_selected), null, 470), new p67(Integer.valueOf(R.drawable.ic_player_cover_settings), num2, str, r67Var, ef1Var, Integer.valueOf(R.drawable.ic_player_cover_settings_selected), num, i5), new p67(Integer.valueOf(R.drawable.ic_player_setting_buttons), num2, str, r67Var, ef1Var, Integer.valueOf(R.drawable.ic_player_setting_buttons_selected), num, i5), new p67(Integer.valueOf(R.drawable.ic_player_slider_settings), num2, str, r67Var, ef1Var, Integer.valueOf(R.drawable.ic_player_slider_settings_selected), num, i5), new p67(Integer.valueOf(R.drawable.ic_player_color_settings), num2, str, r67Var, ef1Var, Integer.valueOf(R.drawable.ic_player_color_settings_selected), num, i5), new p67(Integer.valueOf(R.drawable.ic_player_font_settings), num2, str, r67Var, ef1Var, Integer.valueOf(R.drawable.ic_player_font_settings_selected), num, i5));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i6 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            ra4 ra4Var = new ra4(null, null, null, null, null, new ch2(8.0f), null, false, 447);
            boolean z = (i3 & 896) == 256;
            Object objO2 = ra3Var.O();
            if (z || objO2 == lo8Var) {
                objO2 = new u4(7, z83Var);
                ra3Var.k0(objO2);
            }
            gt9.b(lu4VarE, list, i, ra4Var, false, false, false, (z83) objO2, ra3Var, (i3 << 3) & 896, 112);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new y21(i, i2, i4, z83Var);
        }
    }

    public static final void f(pr1 pr1Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1724197622);
        int i2 = (ra3Var2.d(pr1Var.ordinal()) ? 4 : 2) | i | (ra3Var2.h(z83Var) ? 32 : 16);
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            iu4 iu4Var = iu4.b;
            int i3 = 3;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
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
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z = pr1Var != pr1.V;
            int i4 = i2 & 112;
            boolean z2 = i4 == 32;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new pr0(i3, z83Var);
                ra3Var2.k0(objO);
            }
            wf7.a(lu4VarM, R.string.add_player_album_cover, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                r67 r67Var = r67.U;
                Integer num = null;
                int i5 = 500;
                String str = null;
                ef1 ef1Var = null;
                Integer num2 = null;
                objO2 = qz8.l(new p67(Integer.valueOf(R.drawable.ic_effect2_default), Integer.valueOf(R.string.player_background_none), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_cover_type_0), Integer.valueOf(R.string.card_color_outline), str, r67Var, ef1Var, num2, num, i5), new p67(Integer.valueOf(R.drawable.ic_cover_type_1), Integer.valueOf(R.string.icon_style_plain), str, r67Var, ef1Var, num2, num, i5), new p67(Integer.valueOf(R.drawable.ic_cover_type_2), Integer.valueOf(R.string.cover_style_cut), str, r67Var, ef1Var, num2, num, i5), new p67(Integer.valueOf(R.drawable.ic_cover_type_3), Integer.valueOf(R.string.cover_style_thin_cut), str, r67Var, ef1Var, num2, num, i5));
                ra3Var2.k0(objO2);
            }
            List list = (List) objO2;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i6 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 72.0f);
            int iOrdinal = pr1Var.ordinal();
            ra4 ra4VarC = s7a.c(0, ra3Var2, true);
            boolean z3 = i4 == 32;
            Object objO3 = ra3Var2.O();
            if (z3 || objO3 == lo8Var) {
                objO3 = new u4(8, z83Var);
                ra3Var2.k0(objO3);
            }
            gt9.b(lu4VarE, list, iOrdinal, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, pr1Var, z83Var, 7);
        }
    }

    public static final void g(boolean z, y31 y31Var, x83 x83Var, z83 z83Var, ra3 ra3Var, int i) {
        int i2;
        k21 k21Var;
        xo5 xo5Var;
        ra3Var.c0(-1014977107);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i & 48;
        iu4 iu4Var = iu4.b;
        if (i3 == 0) {
            i2 |= ra3Var.f(iu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(y31Var) : ra3Var.h(y31Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(x83Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(z83Var) ? 16384 : 8192;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 16.0f, 22.0f, 16.0f, 0.0f, 8);
            boolean z2 = (i2 & 7168) == 2048;
            Object objO = ra3Var.O();
            int i4 = 9;
            Object obj = wk1.a;
            if (z2 || objO == obj) {
                objO = new s1(9, x83Var);
                ra3Var.k0(objO);
            }
            oz3.a(lu4VarM, R.string.capsule_player_mode_title, (x83) objO, ra3Var, 3072);
            int iOrdinal = (y31Var == null || (k21Var = y31Var.a) == null || (xo5Var = k21Var.S0) == null) ? 0 : xo5Var.ordinal();
            boolean z3 = (i2 & 14) == 4;
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == obj) {
                r67 r67Var = r67.U;
                objO2 = qz8.l(new p67(Integer.valueOf(R.drawable.player_mode_0), Integer.valueOf(R.string.capsule_player_mode_compact_title), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(z ? R.drawable.player_mode_1 : R.drawable.player_mode_1_locked), Integer.valueOf(R.string.capsule_player_mode_full_title), null, r67Var, null, null, null, 500));
                ra3Var.k0(objO2);
            }
            List list = (List) objO2;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            ra4 ra4VarC = s7a.c(1, ra3Var, false);
            boolean z4 = (i2 & 57344) == 16384;
            Object objO3 = ra3Var.O();
            if (z4 || objO3 == obj) {
                objO3 = new u4(i4, z83Var);
                ra3Var.k0(objO3);
            }
            gt9.b(lu4VarE, list, iOrdinal, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xz(z, y31Var, x83Var, z83Var, i);
        }
    }

    public static final void h(x6 x6Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        x6Var.getClass();
        ra3Var.c0(-1182400007);
        int i2 = 2;
        int i3 = (ra3Var.h(x6Var) ? 4 : 2) | i;
        int i4 = 0;
        int i5 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(x6Var.p, ra3Var);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            pr1 pr1Var = ((y31) oy4VarC.getValue()).a.v0;
            int i6 = i3 & 14;
            boolean zF = (i6 == 4 || ra3Var.h(x6Var)) | ra3Var.f(oy4VarC);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = new z21(x6Var, oy4VarC, i4);
                ra3Var.k0(objO);
            }
            f(pr1Var, (z83) objO, ra3Var, 0);
            boolean z = pr1Var != pr1.U;
            lu4 lu4VarE = x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var, 14);
            ij1 ij1VarC = i29.c(1030056683, new a31(x6Var, oy4VarC, i4), ra3Var);
            ih1 ih1Var = ih1.a;
            do4.b(ih1Var, z, lu4VarE, null, null, null, ij1VarC, ra3Var, 1572870, 28);
            do4.b(ih1Var, Build.VERSION.SDK_INT >= 33 && m69.c(((y31) oy4VarC.getValue()).a), x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, i29.c(361196884, new a31(x6Var, oy4VarC, i5), ra3Var), ra3Var, 1572870, 28);
            do4.b(ih1Var, m69.c(((y31) oy4VarC.getValue()).a), null, null, null, null, i29.c(954685555, new a31(x6Var, oy4VarC, i2), ra3Var), ra3Var, 1572870, 30);
            ra3Var2 = ra3Var;
            k21 k21Var = ((y31) oy4VarC.getValue()).a;
            boolean z2 = (k21Var.M == o().M && k21Var.v0 == o().v0 && k21Var.h0 == o().h0 && k21Var.p0 == o().p0 && k21Var.t0 == o().t0 && k21Var.u0 == o().u0) ? false : true;
            boolean z3 = i6 == 4 || ra3Var2.h(x6Var);
            Object objO2 = ra3Var2.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new w21(x6Var, i5);
                ra3Var2.k0(objO2);
            }
            k(dp5.Y, z2, (x83) objO2, ra3Var2, 54);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new r6(x6Var, i, 3);
        }
    }

    public static final void i(x6 x6Var, ra3 ra3Var, int i) {
        dh6 dh6Var;
        ra3 ra3Var2 = ra3Var;
        x6Var.getClass();
        ra3Var2.c0(1556911003);
        int i2 = (ra3Var2.h(x6Var) ? 4 : 2) | i;
        int i3 = 0;
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(x6Var.l, ra3Var2);
            oy4 oy4VarC2 = a5a.c(x6Var.p, ra3Var2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(nt6.p(iu4Var, 3), 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarC);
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
            boolean zBooleanValue = ((Boolean) oy4VarC.getValue()).booleanValue();
            y31 y31Var = (y31) oy4VarC2.getValue();
            int i4 = i2 & 14;
            boolean z = i4 == 4 || ra3Var2.h(x6Var);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            int i5 = 6;
            if (z || objO == lo8Var) {
                objO = new w21(x6Var, i5);
                ra3Var2.k0(objO);
            }
            x83 x83Var = (x83) objO;
            boolean z2 = i4 == 4 || ra3Var2.h(x6Var);
            Object objO2 = ra3Var2.O();
            if (z2 || objO2 == lo8Var) {
                objO2 = new b31(x6Var, i5);
                ra3Var2.k0(objO2);
            }
            g(zBooleanValue, y31Var, x83Var, (z83) objO2, ra3Var2, (y31.c << 6) | 48);
            boolean zG = ra3Var2.g(((Boolean) oy4VarC.getValue()).booleanValue());
            Object objO3 = ra3Var2.O();
            if (zG || objO3 == lo8Var) {
                g77 g77Var = k21.h1;
                int iOrdinal = v90.a().e0.ordinal();
                pd4 pd4VarG = qz8.g();
                ft2 ft2Var = zm5.e0;
                ft2Var.getClass();
                i0 i0Var = new i0(i3, ft2Var);
                while (i0Var.hasNext()) {
                    zm5 zm5Var = (zm5) i0Var.next();
                    if (zm5Var != zm5.c0 || Build.VERSION.SDK_INT >= 33) {
                        switch (zm5Var.ordinal()) {
                            case 0:
                                dh6Var = new dh6(zm5Var.ordinal(), R.drawable.ic_effect2_default, Integer.valueOf(R.string.player_background_none), 8);
                                break;
                            case 1:
                                dh6Var = new dh6(zm5Var.ordinal(), R.drawable.ic_background2_cover, Integer.valueOf(R.string.player_background_cover), 8);
                                break;
                            case 2:
                                dh6Var = new dh6(zm5Var.ordinal(), R.drawable.ic_background2_cover_fade, Integer.valueOf(R.string.player_background_cover_fade), 8);
                                break;
                            case 3:
                                dh6Var = new dh6(zm5Var.ordinal(), R.drawable.ic_background2_cover_radial_top, Integer.valueOf(R.string.player_background_cover_radial_top), 8);
                                break;
                            case 4:
                                dh6Var = new dh6(zm5Var.ordinal(), R.drawable.ic_background2_cover_radial_bottom, Integer.valueOf(R.string.player_background_cover_radial_bottom), 8);
                                break;
                            case 5:
                                dh6Var = new dh6(zm5Var.ordinal(), R.drawable.ic_background2_waves, Integer.valueOf(R.string.player_background_waves), 8);
                                break;
                            case 6:
                                dh6Var = new dh6(zm5Var.ordinal(), R.drawable.ic_background2_glow, Integer.valueOf(R.string.player_background_glow), 8);
                                break;
                            case 7:
                                dh6Var = new dh6(zm5Var.ordinal(), R.drawable.ic_background2_glow_dots, Integer.valueOf(R.string.player_background_glow_dots), 8);
                                break;
                            case 8:
                                dh6Var = new dh6(zm5Var.ordinal(), R.drawable.ic_background2_rain, Integer.valueOf(R.string.player_background_rain), 8);
                                break;
                            default:
                                ev2.m();
                                return;
                        }
                        pd4VarG.add(dh6Var);
                    }
                }
                eh6 eh6Var = new eh6(R.string.player_card_background, iOrdinal, R.string.player_card_background, qz8.f(pd4VarG));
                ra3Var2.k0(eh6Var);
                objO3 = eh6Var;
            }
            eh6 eh6Var2 = (eh6) objO3;
            int iOrdinal2 = ((y31) oy4VarC2.getValue()).a.e0.ordinal();
            boolean z3 = i4 == 4 || ra3Var2.h(x6Var);
            Object objO4 = ra3Var2.O();
            int i6 = 7;
            if (z3 || objO4 == lo8Var) {
                objO4 = new b31(x6Var, i6);
                ra3Var2.k0(objO4);
            }
            g58.b(eh6Var2, iOrdinal2, (z83) objO4, ra3Var2, 8);
            boolean z4 = ((y31) oy4VarC2.getValue()).a.e0 != zm5.U;
            lu4 lu4VarE = x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var2, 14);
            ij1 ij1VarC = i29.c(935543913, new a31(x6Var, oy4VarC2, 6), ra3Var2);
            ih1 ih1Var = ih1.a;
            do4.b(ih1Var, z4, lu4VarE, null, null, null, ij1VarC, ra3Var, 1572870, 28);
            ra3Var2 = ra3Var;
            a(ih1Var, m69.c(((y31) oy4VarC2.getValue()).a) || ((y31) oy4VarC2.getValue()).a.S0 != xo5.V, null, i29.c(1401499861, new a31(x6Var, oy4VarC2, i6), ra3Var2), ra3Var2, 3078);
            k21 k21Var = ((y31) oy4VarC2.getValue()).a;
            boolean z5 = (k21Var.e0 == o().e0 && k21Var.l0 == o().l0 && k21Var.n0 == o().n0 && k21Var.o0 == o().o0 && k21Var.q0 == o().q0 && k21Var.r0 == o().r0) ? false : true;
            boolean z6 = i4 == 4 || ra3Var2.h(x6Var);
            Object objO5 = ra3Var2.O();
            if (z6 || objO5 == lo8Var) {
                objO5 = new w21(x6Var, i6);
                ra3Var2.k0(objO5);
            }
            k(dp5.V, z5, (x83) objO5, ra3Var2, 54);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new r6(x6Var, i, 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j(x6 x6Var, ra3 ra3Var, int i) {
        x6Var.getClass();
        ra3Var.c0(-90812283);
        int i2 = (ra3Var.h(x6Var) ? 4 : 2) | i;
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(x6Var.p, ra3Var);
            lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            int i4 = ((y31) oy4VarC.getValue()).a.j0;
            int i5 = i2 & 14;
            boolean z = i5 == 4 || ra3Var.h(x6Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new b31(x6Var, i3);
                ra3Var.k0(objO);
            }
            zw3.a(i4, (z83) objO, ra3Var, 0);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                i3 = 0;
                objO2 = new eh6(R.string.player_text_effect, 0, R.string.player_text_effect, qz8.l(new dh6(0, R.drawable.ic_effect2_default, Integer.valueOf(R.string.effect_default), 8), new dh6(1, R.drawable.ic_effect2_glass, Integer.valueOf(R.string.effect_glass), 8), new dh6(2, R.drawable.ic_effect2_light_glass, Integer.valueOf(R.string.effect_light_glass), 8), new dh6(4, R.drawable.ic_effect2_hologram, Integer.valueOf(R.string.effect_hologram), 8), new dh6(5, R.drawable.ic_effect2_sprinkles, Integer.valueOf(R.string.effect_sprinkles), 8), new dh6(8, R.drawable.ic_effect2_glow, Integer.valueOf(R.string.effect_glow), 8), new dh6(9, R.drawable.ic_effect2_vice, Integer.valueOf(R.string.effect_vice), 8)));
                ra3Var.k0(objO2);
            }
            eh6 eh6Var = (eh6) objO2;
            int iOrdinal = ((y31) oy4VarC.getValue()).a.i0.ordinal();
            int i6 = (i5 == 4 || ra3Var.h(x6Var)) ? 1 : i3;
            Object objO3 = ra3Var.O();
            if (i6 != 0 || objO3 == lo8Var) {
                objO3 = new b31(x6Var, 1);
                ra3Var.k0(objO3);
            }
            g58.b(eh6Var, iOrdinal, (z83) objO3, ra3Var, 8);
            k21 k21Var = ((y31) oy4VarC.getValue()).a;
            boolean z2 = (k21Var.j0 == o().j0 && k21Var.i0 == o().i0) ? i3 : 1;
            if (i5 == 4 || ra3Var.h(x6Var)) {
                i3 = 1;
            }
            Object objO4 = ra3Var.O();
            if (i3 != 0 || objO4 == lo8Var) {
                objO4 = new w21(x6Var, 2);
                ra3Var.k0(objO4);
            }
            k(dp5.X, z2, (x83) objO4, ra3Var, 54);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new r6(x6Var, i, 4);
        }
    }

    public static final void k(dp5 dp5Var, boolean z, x83 x83Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1569147139);
        int i2 = (ra3Var.g(z) ? 256 : 128) | i | (ra3Var.h(x83Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            a(ih1.a, z, null, i29.c(1260426553, new d71(14, dp5Var, x83Var), ra3Var), ra3Var, 3078 | ((i2 >> 3) & 112));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new j8(dp5Var, z, x83Var, i, 1);
        }
    }

    public static final void l(lu4 lu4Var, int i, x83 x83Var, ra3 ra3Var, int i2) {
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        x83Var.getClass();
        ra3Var2.c0(-12308649);
        int i3 = i2 | (ra3Var2.d(i) ? 32 : 16) | (ra3Var2.h(x83Var) ? 256 : 128);
        if (ra3Var2.R(i3 & 1, (i3 & 147) != 146)) {
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = ln8.e(nt6.e(nt6.q(ze9.m(iu4Var, 0.0f, 36.0f, 0.0f, 14.0f, 5), 3), 44.0f), t86.a(100));
            i07 i07Var = jn4.a;
            lu4 lu4VarM = ze9.m(w2a.c(r48.d(lu4VarE, ((hn4) ra3Var2.j(i07Var)).a.G, ej9.a), x83Var, ra3Var2), 16.0f, 0.0f, 20.0f, 0.0f, 10);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            uq3.a(no8.e(R.drawable.ic_reset_sync, ra3Var2, 6), null, nt6.i(iu4Var, 20.0f), ((hn4) ra3Var2.j(i07Var)).a.s, ra3Var2, 432, 0);
            nc7.b(p6a.c(i, ra3Var2), ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((hn4) ra3Var2.j(i07Var)).a.s, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.i, ra3Var, 48, 24576, 114680);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new h31(i, i2, 0, x83Var, lu4Var);
        }
    }

    public static final void m(x6 x6Var, ra3 ra3Var, int i) {
        char c;
        ra3 ra3Var2 = ra3Var;
        x6Var.getClass();
        ra3Var2.c0(-1086829837);
        int i2 = (ra3Var2.h(x6Var) ? 4 : 2) | i;
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(x6Var.p, ra3Var2);
            oy4 oy4VarC2 = a5a.c(x6Var.l, ra3Var2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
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
            boolean zG = ra3Var2.g(((Boolean) oy4VarC2.getValue()).booleanValue());
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zG || objO == lo8Var) {
                boolean z = ((Boolean) oy4VarC2.getValue()).booleanValue();
                c = 7;
                List<dh6> listL = qz8.l(new dh6(0, R.drawable.ic_slider_type_normal, null, 12), new dh6(2, R.drawable.ic_slider_normal_dot, null, 12), new dh6(3, R.drawable.ic_slider_type_minimal, null, 12), new dh6(1, R.drawable.ic_slider_type_wavy, null, 12), new dh6(4, R.drawable.ic_slider_type_aurora, null, 12), new dh6(5, R.drawable.ic_slider_type_aurora_dot, null, 12), new dh6(6, R.drawable.ic_slider_type_dots, null, 12), new dh6(7, R.drawable.ic_slider_type_glow, null, 12));
                if (!z) {
                    for (dh6 dh6Var : listL) {
                        if (((gp5) gp5.e0.get(dh6Var.a)).U) {
                            dh6Var.d = true;
                        }
                    }
                }
                objO = new eh6(R.string.add_slider_slider_style, 0, R.string.add_slider_slider_style, listL);
                ra3Var2.k0(objO);
            } else {
                c = 7;
            }
            eh6 eh6Var = (eh6) objO;
            int iOrdinal = ((y31) oy4VarC.getValue()).a.T0.ordinal();
            int i3 = i2 & 14;
            boolean z2 = i3 == 4 || ra3Var2.h(x6Var);
            Object objO2 = ra3Var2.O();
            if (z2 || objO2 == lo8Var) {
                objO2 = new b31(x6Var, 4);
                ra3Var2.k0(objO2);
            }
            g58.b(eh6Var, iOrdinal, (z83) objO2, ra3Var2, 8);
            xo5 xo5Var = ((y31) oy4VarC.getValue()).a.S0;
            xo5 xo5Var2 = xo5.V;
            boolean z3 = xo5Var == xo5Var2;
            lu4 lu4VarE = x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var2, 14);
            ij1 ij1VarC = i29.c(-1220149183, new a31(x6Var, oy4VarC, 4), ra3Var2);
            ih1 ih1Var = ih1.a;
            do4.b(ih1Var, z3, lu4VarE, null, null, null, ij1VarC, ra3Var, 1572870, 28);
            if (Build.VERSION.SDK_INT >= 33) {
                ra3Var.a0(1359839650);
                Object objO3 = ra3Var.O();
                if (objO3 == lo8Var) {
                    objO3 = new eh6(R.string.player_slider_effect, 0, R.string.player_slider_effect, qz8.l(new dh6(0, R.drawable.ic_effect2_default, Integer.valueOf(R.string.effect_default), 8), new dh6(1, R.drawable.ic_effect2_glass, Integer.valueOf(R.string.effect_glass), 8), new dh6(2, R.drawable.ic_effect2_light_glass, Integer.valueOf(R.string.effect_light_glass), 8), new dh6(3, R.drawable.ic_effect2_color_shift, Integer.valueOf(R.string.effect_color_shift), 8), new dh6(4, R.drawable.ic_effect2_hologram, Integer.valueOf(R.string.effect_hologram), 8), new dh6(5, R.drawable.ic_effect2_sprinkles, Integer.valueOf(R.string.effect_sprinkles), 8), new dh6(6, R.drawable.ic_effect2_dither, Integer.valueOf(R.string.effect_dither), 8), new dh6(7, R.drawable.ic_effect2_pixelate, Integer.valueOf(R.string.effect_pixelate), 8), new dh6(8, R.drawable.ic_effect2_glow, Integer.valueOf(R.string.effect_glow), 8), new dh6(9, R.drawable.ic_effect2_vice, Integer.valueOf(R.string.effect_vice), 8)));
                    ra3Var.k0(objO3);
                }
                eh6 eh6Var2 = (eh6) objO3;
                int iOrdinal2 = ((y31) oy4VarC.getValue()).a.k0.ordinal();
                boolean z4 = i3 == 4 || ra3Var.h(x6Var);
                Object objO4 = ra3Var.O();
                if (z4 || objO4 == lo8Var) {
                    objO4 = new b31(x6Var, 5);
                    ra3Var.k0(objO4);
                }
                g58.b(eh6Var2, iOrdinal2, (z83) objO4, ra3Var, 8);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1360138521);
                ra3Var.p(false);
            }
            do4.b(ih1Var, ((y31) oy4VarC.getValue()).a.S0 == xo5.U, x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, i29.c(-479966472, new a31(oy4VarC, x6Var), ra3Var), ra3Var, 1572870, 28);
            ra3Var2 = ra3Var;
            k21 k21Var = ((y31) oy4VarC.getValue()).a;
            boolean z5 = (k21Var.T0 == o().T0 && k21Var.k0 == o().k0 && (k21Var.S0 != xo5Var2 || k21Var.c1 == o().c1) && k21Var.O0 == o().O0) ? false : true;
            boolean zF = (i3 == 4 || ra3Var2.h(x6Var)) | ra3Var2.f(oy4VarC);
            Object objO5 = ra3Var2.O();
            if (zF || objO5 == lo8Var) {
                objO5 = new e31(x6Var, oy4VarC, 0);
                ra3Var2.k0(objO5);
            }
            k(dp5.a0, z5, (x83) objO5, ra3Var2, 54);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new r6(x6Var, i, 7);
        }
    }

    public static final byte[] n(CharsetEncoder charsetEncoder, String str, int i, int i2) {
        charsetEncoder.getClass();
        str.getClass();
        if (i == 0 && i2 == str.length()) {
            byte[] bytes = str.getBytes(charsetEncoder.charset());
            bytes.getClass();
            return bytes;
        }
        byte[] bytes2 = str.substring(i, i2).getBytes(charsetEncoder.charset());
        bytes2.getClass();
        return bytes2;
    }

    public static final k21 o() {
        return (k21) k21.i1.getValue();
    }

    public static final ix2 p(dx2 dx2Var, boolean z) {
        dx2Var.getClass();
        long j = z ? dx2Var.V : dx2Var.U;
        long j2 = z ? dx2Var.X : dx2Var.W;
        return new ix2(hw4.h(j, j2, 0.25f), j2, j);
    }

    public static final double q(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static final String r(int i, long j) {
        if (j >= 0) {
            n58.b(i);
            String string = Long.toString(j, i);
            string.getClass();
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        n58.b(i);
        String string2 = Long.toString(j3, i);
        string2.getClass();
        n58.b(i);
        String string3 = Long.toString(j4, i);
        string3.getClass();
        return string2.concat(string3);
    }
}
