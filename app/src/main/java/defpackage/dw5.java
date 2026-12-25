package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dw5 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ dw5(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        int i = this.U;
        iu4 iu4Var = iu4.b;
        int i2 = 18;
        int i3 = 4;
        boolean z = false;
        int i4 = 8;
        int i5 = 2;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj4 = this.W;
        Object obj5 = this.V;
        switch (i) {
            case 0:
                mw5 mw5Var = (mw5) obj5;
                qz6 qz6Var = (qz6) obj4;
                lu4 lu4Var = (lu4) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                lu4Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var.f(lu4Var) ? 4 : 2;
                }
                if (ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    qq qqVar = mw5Var.p;
                    ye yeVar = qqVar != null ? qqVar.b : null;
                    if (yeVar != null) {
                        ra3Var.a0(1214264820);
                        boolean zF = ra3Var.f(yeVar);
                        Object objO = ra3Var.O();
                        if (zF || objO == lo8Var) {
                            objO = new m40(yeVar);
                            ra3Var.k0(objO);
                        }
                        e5a.b((m40) objO, null, lu4Var, null, yo1.a, 0.0f, null, ra3Var, 24632 | ((iIntValue << 6) & 896), 104);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1214574417);
                        uq3.b(r89.b(R.drawable.ic_android_mini_24, ra3Var, 0), null, g0a.b(lu4Var, 0.8f, 0.8f), ((ef1) qz6Var.getValue()).a, ra3Var, 56, 0);
                        ra3Var.p(false);
                    }
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                x83 x83Var = (x83) obj5;
                z83 z83Var = (z83) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                ((Integer) obj3).getClass();
                ra3Var2.a0(759876635);
                Object objO2 = ra3Var2.O();
                Object obj6 = objO2;
                if (objO2 == lo8Var) {
                    mc2 mc2VarE = a5a.e(x83Var);
                    ra3Var2.k0(mc2VarE);
                    obj6 = mc2VarE;
                }
                qz6 qz6Var2 = (qz6) obj6;
                Object objO3 = ra3Var2.O();
                Object obj7 = objO3;
                if (objO3 == lo8Var) {
                    lj ljVar = new lj(new p95(((p95) qz6Var2.getValue()).a), kk6.b, new p95(kk6.c), 8);
                    ra3Var2.k0(ljVar);
                    obj7 = ljVar;
                }
                lj ljVar2 = (lj) obj7;
                boolean zH = ra3Var2.h(ljVar2);
                Object objO4 = ra3Var2.O();
                Object obj8 = objO4;
                if (zH || objO4 == lo8Var) {
                    zx5 zx5Var = new zx5(qz6Var2, ljVar2, z ? 1 : 0, i4);
                    ra3Var2.k0(zx5Var);
                    obj8 = zx5Var;
                }
                f79.c((n93) obj8, ra3Var2, mm7Var);
                bm bmVar = ljVar2.c;
                boolean zF2 = ra3Var2.f(bmVar);
                Object objO5 = ra3Var2.O();
                if (zF2 || objO5 == lo8Var) {
                    objO5 = new fq0(bmVar, 25);
                    ra3Var2.k0(objO5);
                }
                lu4 lu4Var2 = (lu4) z83Var.n((x83) objO5);
                ra3Var2.p(false);
                return lu4Var2;
            case 2:
                Boolean bool = (Boolean) obj5;
                fo6 fo6Var = (fo6) obj4;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    boolean zBooleanValue = bool.booleanValue();
                    boolean zH2 = ra3Var3.h(fo6Var);
                    Object objO6 = ra3Var3.O();
                    if (zH2 || objO6 == lo8Var) {
                        objO6 = new wv5(23, fo6Var);
                        ra3Var3.k0(objO6);
                    }
                    v1a.a(R.string.shade_block_switch, true, zBooleanValue, (z83) objO6, ra3Var3, 48);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                Spannable spannable = (Spannable) obj5;
                xf xfVar = (xf) obj4;
                px6 px6Var = (px6) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) obj3).intValue();
                n53 n53Var = px6Var.f;
                n63 n63Var = px6Var.c;
                if (n63Var == null) {
                    n63Var = n63.a0;
                }
                j63 j63Var = px6Var.d;
                int i6 = j63Var != null ? j63Var.a : 0;
                k63 k63Var = px6Var.e;
                int i7 = k63Var != null ? k63Var.a : 65535;
                yf yfVar = (yf) xfVar.V;
                bk7 bk7VarB = ((o53) yfVar.Y).b(n53Var, n63Var, i6, i7);
                if (bk7VarB instanceof ak7) {
                    Object obj9 = ((ak7) bk7VarB).U;
                    obj9.getClass();
                    typeface = (Typeface) obj9;
                } else {
                    uu4 uu4Var = new uu4(bk7VarB, yfVar.d0);
                    yfVar.d0 = uu4Var;
                    Object obj10 = uu4Var.X;
                    obj10.getClass();
                    typeface = (Typeface) obj10;
                }
                spannable.setSpan(new q53(1, typeface), iIntValue3, iIntValue4, 33);
                return mm7Var;
            case 4:
                dt7 dt7Var = (dt7) obj5;
                oy4 oy4Var = (oy4) obj4;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var4.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    Object objO7 = ra3Var4.O();
                    if (objO7 == lo8Var) {
                        objO7 = j33.h(ln4.i(((Number) oy4Var.getValue()).floatValue() * 10.0f), ra3Var4);
                    }
                    gi5 gi5Var = (gi5) objO7;
                    lu4 lu4VarB = ih1.b(ze9.k(iu4Var, 16.0f, 0.0f, 2));
                    float fFloatValue = ((Number) oy4Var.getValue()).floatValue();
                    be1 be1Var = new be1(-0.7f, 1.45f);
                    boolean zH3 = ra3Var4.h(dt7Var);
                    Object objO8 = ra3Var4.O();
                    if (zH3 || objO8 == lo8Var) {
                        objO8 = new u45(9, dt7Var, gi5Var, oy4Var);
                        ra3Var4.k0(objO8);
                    }
                    ru6.a(fFloatValue, (z83) objO8, lu4VarB, false, be1Var, 0, null, null, ra3Var4, 0, 488);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 5:
                qp2 qp2Var = (qp2) obj5;
                nx4 nx4Var = (nx4) obj4;
                ra3 ra3Var5 = (ra3) obj2;
                ((Integer) obj3).getClass();
                ra3Var5.a0(-102778667);
                Object objO9 = ra3Var5.O();
                Object obj11 = objO9;
                if (objO9 == lo8Var) {
                    gr1 gr1VarJ = f79.j(ra3Var5);
                    ra3Var5.k0(gr1VarJ);
                    obj11 = gr1VarJ;
                }
                gr1 gr1Var = (gr1) obj11;
                Object objO10 = ra3Var5.O();
                Object obj12 = objO10;
                if (objO10 == lo8Var) {
                    ji5 ji5VarK = a5a.k(null);
                    ra3Var5.k0(ji5VarK);
                    obj12 = ji5VarK;
                }
                oy4 oy4Var2 = (oy4) obj12;
                oy4 oy4VarN = a5a.n(qp2Var, ra3Var5);
                boolean zF3 = ra3Var5.f(nx4Var);
                Object objO11 = ra3Var5.O();
                Object obj13 = objO11;
                if (zF3 || objO11 == lo8Var) {
                    qp5 qp5Var = new qp5(21, oy4Var2, nx4Var);
                    ra3Var5.k0(qp5Var);
                    obj13 = qp5Var;
                }
                f79.a(nx4Var, (z83) obj13, ra3Var5);
                boolean zH4 = ra3Var5.h(gr1Var) | ra3Var5.f(nx4Var) | ra3Var5.f(oy4VarN);
                Object objO12 = ra3Var5.O();
                Object obj14 = objO12;
                if (zH4 || objO12 == lo8Var) {
                    hb7 hb7Var = new hb7(gr1Var, oy4Var2, nx4Var, oy4VarN);
                    ra3Var5.k0(hb7Var);
                    obj14 = hb7Var;
                }
                lu4 lu4VarA = h67.a(iu4Var, nx4Var, (PointerInputEventHandler) obj14);
                ra3Var5.p(false);
                return lu4VarA;
            default:
                qc3 qc3Var = (qc3) obj5;
                ex7 ex7Var = (ex7) obj4;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    Context context = (Context) ra3Var6.j(id.b);
                    b4 b4Var = new b4(i3);
                    boolean zH5 = ra3Var6.h(qc3Var);
                    Object objO13 = ra3Var6.O();
                    if (zH5 || objO13 == lo8Var) {
                        objO13 = new p1(qc3Var, i2);
                        ra3Var6.k0(objO13);
                    }
                    cl4 cl4VarQ = pz9.q(b4Var, (z83) objO13, ra3Var6, 0);
                    boolean zH6 = ra3Var6.h(qc3Var);
                    Object objO14 = ra3Var6.O();
                    if (zH6 || objO14 == lo8Var) {
                        objO14 = new qr(qc3Var, 13);
                        ra3Var6.k0(objO14);
                    }
                    x83 x83Var2 = (x83) objO14;
                    boolean zH7 = ra3Var6.h(cl4VarQ) | ra3Var6.h(context);
                    Object objO15 = ra3Var6.O();
                    if (zH7 || objO15 == lo8Var) {
                        objO15 = new uv7(i5, cl4VarQ, context);
                        ra3Var6.k0(objO15);
                    }
                    aj8.a(ex7Var, x83Var2, (x83) objO15, ra3Var6, 8);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
        }
    }
}
