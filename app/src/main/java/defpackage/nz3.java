package defpackage;

import android.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nz3 {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData};
    public static final /* synthetic */ int e = 0;
    public static kt3 f;

    public static final void a(boolean z, z83 z83Var, ra3 ra3Var, int i) {
        z83Var.getClass();
        ra3Var.c0(39521954);
        int i2 = (ra3Var.d(com.pryshedko.mtisland.R.string.add_color_palette_title) ? 4 : 2) | i | (ra3Var.g(z) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            x6a.b(com.pryshedko.mtisland.R.string.add_color_palette_title, i29.c(-319638260, new xo0(z83Var, z), ra3Var), ra3Var, ((i2 << 3) & 112) | 390);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xo0(i, 5, z83Var, z);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = f;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Looks4", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(19.04f, 3.0f, -14.0f);
        bj5VarV.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarV.o(14.0f);
        bj5VarV.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarV.g(14.0f);
        bj5VarV.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarV.h(21.04f, 5.0f);
        bj5VarV.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.t(bj5VarV, 19.04f, 19.0f, -14.0f);
        uq1.A(bj5VarV, 5.04f, 5.0f, 14.0f, 14.0f);
        bj5VarV.j(13.04f, 17.0f);
        uq1.C(bj5VarV, 2.0f, 15.04f, 7.0f, -2.0f);
        bj5VarV.o(4.0f);
        bj5VarV.g(-2.0f);
        bj5VarV.h(11.04f, 7.0f);
        bj5VarV.g(-2.0f);
        bj5VarV.o(6.0f);
        bj5VarV.g(4.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        f = kt3VarB;
        return kt3VarB;
    }
}
