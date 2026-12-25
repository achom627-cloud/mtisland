package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ol1 {
    public static final i07 a = new i07(new gg1(5));
    public static final i07 b = new i07(new gg1(5));
    public static final i07 c = new i07(new gg1(9));
    public static final i07 d = new i07(new gg1(10));
    public static final i07 e = new i07(new gg1(11));
    public static final i07 f = new i07(new gg1(12));
    public static final i07 g = new i07(new gg1(13));
    public static final i07 h = new i07(new gg1(14));
    public static final i07 i = new i07(new gg1(15));
    public static final i07 j = new i07(new gg1(17));
    public static final i07 k = new i07(new gg1(16));
    public static final i07 l = new i07(new gg1(18));
    public static final i07 m = new i07(new gg1(19));
    public static final i07 n = new i07(new gg1(20));
    public static final i07 o = new i07(new gg1(21));
    public static final i07 p = new i07(new gg1(5));
    public static final i07 q = new i07(new gg1(5));
    public static final i07 r = new i07(new gg1(22));
    public static final i07 s = new i07(new gg1(23));
    public static final i07 t = new i07(new gg1(24));
    public static final i07 u = new i07(new gg1(25));
    public static final i07 v = new i07(new gg1(6));
    public static final i07 w = new i07(new gg1(5));
    public static final ql1 x = new ql1(new gg1(7));
    public static final i07 y = new i07(new gg1(8));

    public static final void a(of5 of5Var, gi giVar, ij1 ij1Var, ra3 ra3Var, int i2) {
        ra3Var.c0(1925803616);
        int i3 = i2 | (ra3Var.f(of5Var) ? 4 : 2) | (ra3Var.f(giVar) ? 32 : 16) | (ra3Var.h(ij1Var) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            uc ucVar = (uc) of5Var;
            gx5 gx5VarA = a.a(ucVar.getAccessibilityManager());
            gx5 gx5VarA2 = b.a(ucVar.getAutofill());
            gx5 gx5VarA3 = d.a(ucVar.m19getAutofillManager());
            gx5 gx5VarA4 = c.a(ucVar.getAutofillTree());
            gx5 gx5VarA5 = e.a(ucVar.getClipboardManager());
            gx5 gx5VarA6 = f.a(ucVar.getClipboard());
            gx5 gx5VarA7 = h.a(ucVar.getDensity());
            gx5 gx5VarA8 = i.a(ucVar.getFocusOwner());
            gx5 gx5VarA9 = j.a(ucVar.getFontLoader());
            gx5VarA9.g = false;
            gx5 gx5VarA10 = k.a(ucVar.getFontFamilyResolver());
            gx5VarA10.g = false;
            gx5 gx5VarA11 = l.a(ucVar.getHapticFeedBack());
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new fc(ucVar, 5);
                ra3Var.k0(objO);
            }
            gx5 gx5VarC = m.c((z83) objO);
            gx5 gx5VarA12 = n.a(ucVar.getLayoutDirection());
            boolean z2 = i4 == 4;
            Object objO2 = ra3Var.O();
            if (z2 || objO2 == lo8Var) {
                objO2 = new fc(ucVar, 6);
                ra3Var.k0(objO2);
            }
            gx5 gx5VarC2 = p.c((z83) objO2);
            boolean z3 = i4 == 4;
            Object objO3 = ra3Var.O();
            if (z3 || objO3 == lo8Var) {
                objO3 = new fc(ucVar, 7);
                ra3Var.k0(objO3);
            }
            gx5 gx5VarC3 = q.c((z83) objO3);
            boolean z4 = i4 == 4;
            Object objO4 = ra3Var.O();
            int i5 = 8;
            if (z4 || objO4 == lo8Var) {
                objO4 = new fc(ucVar, i5);
                ra3Var.k0(objO4);
            }
            gx5 gx5VarC4 = r.c((z83) objO4);
            gx5 gx5VarA13 = s.a(giVar);
            gx5 gx5VarA14 = t.a(ucVar.getViewConfiguration());
            gx5 gx5VarA15 = u.a(ucVar.getWindowInfo());
            boolean z5 = i4 == 4;
            Object objO5 = ra3Var.O();
            if (z5 || objO5 == lo8Var) {
                objO5 = new fc(ucVar, 9);
                ra3Var.k0(objO5);
            }
            e39.b(new gx5[]{gx5VarA, gx5VarA2, gx5VarA3, gx5VarA4, gx5VarA5, gx5VarA6, gx5VarA7, gx5VarA8, gx5VarA9, gx5VarA10, gx5VarA11, gx5VarC, gx5VarA12, gx5VarC2, gx5VarC3, gx5VarC4, gx5VarA13, gx5VarA14, gx5VarA15, w.c((z83) objO5), g.a(ucVar.getGraphicsContext()), gf4.a.a(ucVar.getRetainedValuesStore()), o.a(ucVar.getLocaleList())}, ij1Var, ra3Var, 8 | ((i3 >> 3) & 112));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i2, 17, of5Var, giVar, ij1Var);
        }
    }

    public static final i07 b() {
        return h;
    }

    public static final i07 c() {
        return q;
    }

    public static final i07 d() {
        return t;
    }

    public static final void e(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
