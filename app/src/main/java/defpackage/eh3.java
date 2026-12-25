package defpackage;

import android.os.Build;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eh3 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ p93 X;

    public /* synthetic */ eh3(boolean z, x83 x83Var, p93 p93Var) {
        this.V = z;
        this.W = x83Var;
        this.X = p93Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    boolean z2 = Build.VERSION.SDK_INT >= 33;
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        objO = a5a.k(Boolean.valueOf(z));
                        ra3Var.k0(objO);
                    }
                    final oy4 oy4Var = (oy4) objO;
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = a5a.k(Boolean.TRUE);
                        ra3Var.k0(objO2);
                    }
                    final oy4 oy4Var2 = (oy4) objO2;
                    Object objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = a5a.k(Boolean.valueOf(z2));
                        ra3Var.k0(objO3);
                    }
                    final oy4 oy4Var3 = (oy4) objO3;
                    Object objO4 = ra3Var.O();
                    if (objO4 == lo8Var) {
                        objO4 = a5a.k(Boolean.TRUE);
                        ra3Var.k0(objO4);
                    }
                    final oy4 oy4Var4 = (oy4) objO4;
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var, iu4Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    boolean z3 = ra3Var.S;
                    e04 e04Var = u64.M0;
                    if (z3) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var, hh1VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var, numValueOf);
                    t58.d(ra3Var);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var, lu4VarD);
                    k2a.b(R.string.apply_design_for_cards_confirmation, ra3Var, 0);
                    x6a.a(R.drawable.ic_player_main_settings_2, dx2.BLUE, R.string.group_edit_content, oy4Var, sq1.V, ra3Var, 27696);
                    dx2 dx2Var = dx2.PURPLE;
                    sq1 sq1Var = sq1.W;
                    x6a.a(R.drawable.ic_event_style_settings, dx2Var, R.string.apply_design_style, oy4Var2, sq1Var, ra3Var, 27696);
                    if (z2) {
                        ra3Var.a0(1705333130);
                        x6a.a(R.drawable.ic_effect2_glass, dx2.TEAL, R.string.icon_effect, oy4Var3, sq1Var, ra3Var, 27696);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1325882850);
                        ra3Var.p(false);
                    }
                    x6a.a(R.drawable.ic_player_color_settings, dx2.PISTACHIO, R.string.apply_design_colors, oy4Var4, sq1.X, ra3Var, 27696);
                    lu4 lu4VarJ = ze9.j(iu4Var, 20.0f, 16.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarJ);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, f96VarA);
                    t58.e(xj1Var2, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD2);
                    final x83 x83Var = this.W;
                    boolean zF = ra3Var.f(x83Var);
                    Object objO5 = ra3Var.O();
                    if (zF || objO5 == lo8Var) {
                        objO5 = new xs1(16, x83Var);
                        ra3Var.k0(objO5);
                    }
                    x7a.c((x83) objO5, ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), false, null, null, null, null, b19.b, ra3Var, 805306368, 508);
                    h5a.b(ra3Var, new k74(1.0f, true));
                    final p93 p93Var = this.X;
                    boolean zF2 = ra3Var.f(p93Var) | ra3Var.g(z2) | ra3Var.f(x83Var);
                    Object objO6 = ra3Var.O();
                    if (zF2 || objO6 == lo8Var) {
                        final boolean z4 = z2;
                        x83 x83Var2 = new x83() { // from class: fh3
                            @Override // defpackage.x83
                            public final Object c() {
                                p93Var.s(oy4Var2.getValue(), Boolean.valueOf(((Boolean) oy4Var3.getValue()).booleanValue() && z4), oy4Var4.getValue(), oy4Var.getValue());
                                x83Var.c();
                                return mm7.a;
                            }
                        };
                        ra3Var.k0(x83Var2);
                        objO6 = x83Var2;
                    }
                    x7a.a((x83) objO6, null, false, null, null, null, null, null, b19.c, ra3Var, 805306368, 510);
                    ra3Var.p(true);
                    ra3Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                k2a.c(z, this.W, this.X, (ra3) obj, hv9.j(49));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ eh3(boolean z, x83 x83Var, p93 p93Var, int i) {
        this.V = z;
        this.W = x83Var;
        this.X = p93Var;
    }
}
