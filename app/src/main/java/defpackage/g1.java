package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ g1(int i) {
        this.U = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        bp1 bp1Var;
        int i = this.U;
        int i2 = 3;
        int i3 = 6;
        int i4 = 0;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                tq5 tq5Var = (tq5) obj;
                if (tq5Var != null && tq5Var.a == 2) {
                    i4 = 1;
                }
                return Boolean.valueOf(i4 ^ 1);
            case 1:
                zk6 zk6Var = (zk6) obj;
                zk6Var.getClass();
                xk6.e(zk6Var, "accessibility_dialog");
                return mm7Var;
            case 2:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(1661567978, true, new sj1(i2)), 3);
                return mm7Var;
            case 3:
                lu4 lu4Var = l2.a;
                return mm7Var;
            case 4:
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                j94.g(j94Var2, null, new ij1(-409804140, true, new sj1(i3)), 3);
                return mm7Var;
            case 5:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 6:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(200, 0, null, 6), 2), ts2.g(u2a.f(200, 0, null, 6), 2));
            case 7:
                ((zk6) obj).getClass();
                return mm7Var;
            case 8:
                return mm7Var;
            case 9:
                ((zk6) obj).getClass();
                return mm7Var;
            case 10:
                return Float.valueOf(((Float) obj).floatValue() / 2.0f);
            case 11:
                return Boolean.TRUE;
            case 12:
                ((Integer) obj).getClass();
                return Float.valueOf(Float.NaN);
            case 13:
                return Boolean.TRUE;
            case 14:
                Class cls = uc.B1;
                return Boolean.TRUE;
            case 15:
                return Boolean.valueOf(q1a.b((sk6) obj));
            case 16:
                return (nm5) obj;
            case 17:
                qk5 qk5Var = (qk5) obj;
                ql1 ql1Var = id.a;
                qk5Var.getClass();
                h39.c(qk5Var, ql1Var);
                return ((Context) h39.c(qk5Var, id.b)).getResources();
            case 18:
                return Boolean.valueOf(q1a.b((sk6) obj));
            case 19:
                o34[] o34VarArr = xk6.a;
                ((zk6) obj).b(wk6.y, mm7Var);
                return mm7Var;
            case 20:
                o34[] o34VarArr2 = xk6.a;
                ((zk6) obj).b(wk6.x, mm7Var);
                return mm7Var;
            case 21:
                ri riVar = (ri) obj;
                riVar.getHandler().post(new jc(4, riVar.o0));
                return mm7Var;
            case 22:
                g1 g1Var = ri.x0;
                return mm7Var;
            case 23:
                return mm7Var;
            case 24:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 25:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 26:
                return Integer.valueOf(-((Integer) obj).intValue());
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                xy6 xy6VarE = u2a.e(1.0f, 1500.0f, null, 4);
                xy6 xy6VarE2 = u2a.e(1.0f, 1500.0f, null, 4);
                int i5 = 24;
                if (((Number) mkVar.d()).intValue() > ((Number) mkVar.c()).intValue()) {
                    g1 g1Var2 = new g1(i5);
                    oj7 oj7Var = ts2.a;
                    LinkedHashMap linkedHashMap = null;
                    int i6 = 125;
                    by2 by2Var = null;
                    o81 o81Var = null;
                    lb6 lb6Var = null;
                    bp1Var = new bp1(new ys2(new ei7(by2Var, new tt6(xy6VarE, new ss2(0, g1Var2)), o81Var, lb6Var, linkedHashMap, i6)).a(ts2.e(xy6VarE2, 2)), new zw2(new ei7(by2Var, new tt6(xy6VarE, new ss2(2, new g1(29))), o81Var, lb6Var, linkedHashMap, i6)).a(ts2.g(xy6VarE2, 2)));
                } else {
                    zl zlVar = new zl(i4);
                    oj7 oj7Var2 = ts2.a;
                    LinkedHashMap linkedHashMap2 = null;
                    int i7 = 125;
                    by2 by2Var2 = null;
                    o81 o81Var2 = null;
                    lb6 lb6Var2 = null;
                    bp1Var = new bp1(new ys2(new ei7(by2Var2, new tt6(xy6VarE, new ss2(0, zlVar)), o81Var2, lb6Var2, linkedHashMap2, i7)).a(ts2.e(xy6VarE2, 2)), new zw2(new ei7(by2Var2, new tt6(xy6VarE, new ss2(2, new g1(i5))), o81Var2, lb6Var2, linkedHashMap2, i7)).a(ts2.g(xy6VarE2, 2)));
                }
                return mkVar.a(bp1Var, ln4.d(2));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(200, 0, null, 6), 2), ts2.g(u2a.f(200, 0, null, 6), 2));
            default:
                return Integer.valueOf(-((Integer) obj).intValue());
        }
    }
}
