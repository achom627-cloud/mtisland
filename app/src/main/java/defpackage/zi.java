package defpackage;

import com.pryshedko.mtisland.R;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zi implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ float W;

    public /* synthetic */ zi(float f, bv6 bv6Var) {
        this.U = 2;
        this.W = f;
        this.V = bv6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int iW;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj4 = this.V;
        float f = this.W;
        boolean z = false;
        switch (i) {
            case 0:
                z83 z83Var = (z83) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Object objO = ra3Var.O();
                    Object objG = objO;
                    if (objO == lo8Var) {
                        objG = j33.g(xu9.b(f, 0.3f, 1.3f), ra3Var);
                    }
                    fi5 fi5Var = (fi5) objG;
                    Object objO2 = ra3Var.O();
                    Object objG2 = objO2;
                    if (objO2 == lo8Var) {
                        objG2 = j33.g(f, ra3Var);
                    }
                    fi5 fi5Var2 = (fi5) objG2;
                    oy4 oy4VarN = a5a.n(z83Var, ra3Var);
                    Float fValueOf = Float.valueOf(f);
                    boolean zC = ra3Var.c(f);
                    Object objO3 = ra3Var.O();
                    rp1 rp1Var = null;
                    Object obj5 = objO3;
                    if (zC || objO3 == lo8Var) {
                        cj cjVar = new cj(f, fi5Var2, fi5Var, (rp1) null);
                        ra3Var.k0(cjVar);
                        obj5 = cjVar;
                    }
                    f79.c((n93) obj5, ra3Var, fValueOf);
                    boolean zF = ra3Var.f(oy4VarN);
                    Object objO4 = ra3Var.O();
                    if (zF || objO4 == lo8Var) {
                        q qVar = new q(fi5Var, fi5Var2, oy4VarN, rp1Var, 5);
                        ra3Var.k0(qVar);
                        objO4 = qVar;
                    }
                    f79.c((n93) objO4, ra3Var, mm7Var);
                    dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
                    boolean zH = ra3Var.h(dt7Var);
                    Object objO5 = ra3Var.O();
                    Object obj6 = objO5;
                    if (zH || objO5 == lo8Var) {
                        gj gjVar = new gj(fi5Var, dt7Var, rp1Var, z ? 1 : 0);
                        ra3Var.k0(gjVar);
                        obj6 = gjVar;
                    }
                    f79.c((n93) obj6, ra3Var, mm7Var);
                    float fC = q2a.c(fi5Var.i());
                    String strK = uq1.k(r27.a0(r27.a0(String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fC)}, 1)), '0'), '.', ','), "×");
                    Object objO6 = ra3Var.O();
                    Object obj7 = objO6;
                    if (objO6 == lo8Var) {
                        bj bjVar = new bj(fi5Var, 0);
                        ra3Var.k0(bjVar);
                        obj7 = bjVar;
                    }
                    e0a.d(null, R.string.anim_speed_title, fC, 1.0f, 0.3f, 1.3f, 0.1f, strK, (z83) obj7, ra3Var, 102460416, 1);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                z83 z83Var2 = (z83) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    lu4 lu4VarP = nt6.p(ln8.e(nt6.r(ze9.m(iu4.b, 0.0f, 0.0f, 0.0f, 0.0f, 11)), t86.a(100)), 2);
                    boolean zF2 = ra3Var2.f(z83Var2) | ra3Var2.c(f);
                    Object objO7 = ra3Var2.O();
                    if (zF2 || objO7 == lo8Var) {
                        objO7 = new g81(z83Var2, f, 2);
                        ra3Var2.k0(objO7);
                    }
                    lu4 lu4VarK = ze9.k(w2a.c(lu4VarP, (x83) objO7, ra3Var2), 8.0f, 0.0f, 2);
                    String strC = p6a.c(R.string.edit_screen_btn_reset, ra3Var2);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarK, ((hn4) ra3Var2.j(i07Var)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var2, 0, 0, 131064);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            default:
                bv6 bv6Var = (bv6) obj4;
                vn4 vn4Var = (vn4) obj;
                tl5 tl5VarE = ((nn4) obj2).e(((in1) obj3).a);
                if (ch2.b(f, Float.NaN)) {
                    iW = bv6Var.e() ? tl5VarE.U / 2 : tl5VarE.V / 2;
                } else {
                    iW = vn4Var.W(f);
                }
                int i2 = tl5VarE.U;
                int i3 = tl5VarE.V;
                Map mapSingletonMap = Collections.singletonMap(ru6.a, Integer.valueOf(iW));
                mapSingletonMap.getClass();
                return vn4Var.p0(i2, i3, mapSingletonMap, new d0(tl5VarE, 20));
        }
    }

    public /* synthetic */ zi(z83 z83Var, float f, int i) {
        this.U = i;
        this.V = z83Var;
        this.W = f;
    }
}
