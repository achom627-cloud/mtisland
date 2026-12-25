package defpackage;

import android.R;
import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zw3 {
    public static Context a;
    public static Boolean b;
    public static final int[] c = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] d = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] e = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] f = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] g = {R.attr.drawable};
    public static final int[] h = {R.attr.name, R.attr.animation};
    public static kt3 i;
    public static final /* synthetic */ int j = 0;

    public static final void a(int i2, z83 z83Var, ra3 ra3Var, int i3) {
        ra3 ra3Var2 = ra3Var;
        z83Var.getClass();
        ra3Var2.c0(-250959359);
        int i4 = 4;
        int i5 = (ra3Var2.d(i2) ? 4 : 2) | i3 | (ra3Var2.h(z83Var) ? 32 : 16);
        int i6 = 1;
        if (ra3Var2.R(i5 & 1, (i5 & 19) != 18)) {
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
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z = i2 != 0;
            int i7 = i5 & 112;
            boolean z2 = i7 == 32;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new pr0(i4, z83Var);
                ra3Var2.k0(objO);
            }
            wf7.a(lu4VarM, com.pryshedko.mtisland.R.string.player_text_size, hi0.q(z, com.pryshedko.mtisland.R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                Integer numValueOf = Integer.valueOf(com.pryshedko.mtisland.R.drawable.ic_txt_size_small);
                Integer numValueOf2 = Integer.valueOf(com.pryshedko.mtisland.R.string.player_text_size_small);
                r67 r67Var = r67.U;
                objO2 = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(com.pryshedko.mtisland.R.drawable.ic_txt_size_default), Integer.valueOf(com.pryshedko.mtisland.R.string.player_text_size_default), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(com.pryshedko.mtisland.R.drawable.ic_txt_size_large), Integer.valueOf(com.pryshedko.mtisland.R.string.player_text_size_big), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO2);
            }
            List list = (List) objO2;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i8 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 72.0f);
            int i9 = i2 + 1;
            ra4 ra4VarC = s7a.c(0, ra3Var2, true);
            boolean z3 = i7 == 32;
            Object objO3 = ra3Var2.O();
            if (z3 || objO3 == lo8Var) {
                objO3 = new u4(14, z83Var);
                ra3Var2.k0(objO3);
            }
            gt9.b(lu4VarE, list, i9, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new y21(i2, i3, i6, z83Var);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = i;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Looks4", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(19.04f, 3.0f, -14.0f);
        bj5VarV.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarV.o(14.0f);
        bj5VarV.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarV.g(14.0f);
        bj5VarV.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarV.h(21.04f, 5.0f);
        bj5VarV.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarV.c();
        bj5VarV.j(14.04f, 17.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.o(-3.0f);
        bj5VarV.g(-3.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.h(9.04f, 8.0f);
        bj5VarV.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarV.m(1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.o(3.0f);
        bj5VarV.g(2.0f);
        bj5VarV.h(13.04f, 8.0f);
        bj5VarV.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarV.m(1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.o(8.0f);
        bj5VarV.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        i = kt3VarB;
        return kt3VarB;
    }
}
