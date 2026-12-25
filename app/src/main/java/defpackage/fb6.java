package defpackage;

import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fb6 implements n93 {
    public final /* synthetic */ int U;

    public /* synthetic */ fb6(int i) {
        this.U = 27;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        pm pmVar;
        Object objA;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                p95 p95Var = (p95) obj2;
                return p95Var != null ? p95.c(p95Var.a, 9205357640488583168L) : false ? Boolean.FALSE : qz8.d(Float.valueOf(Float.intBitsToFloat((int) (p95Var.a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (p95Var.a & 4294967295L))));
            case 1:
                ga6 ga6Var = (ga6) obj;
                mm mmVar = (mm) obj2;
                Object obj3 = mmVar.a;
                if (obj3 instanceof yh5) {
                    pmVar = pm.U;
                } else if (obj3 instanceof px6) {
                    pmVar = pm.V;
                } else if (obj3 instanceof ts7) {
                    pmVar = pm.W;
                } else if (obj3 instanceof oo7) {
                    pmVar = pm.X;
                } else if (obj3 instanceof kd4) {
                    pmVar = pm.Y;
                } else if (obj3 instanceof jd4) {
                    pmVar = pm.Z;
                } else {
                    if (!(obj3 instanceof i27)) {
                        b66.b();
                        return null;
                    }
                    pmVar = pm.a0;
                }
                switch (pmVar.ordinal()) {
                    case 0:
                        obj3.getClass();
                        objA = ib6.a((yh5) obj3, ib6.g, ga6Var);
                        break;
                    case 1:
                        obj3.getClass();
                        objA = ib6.a((px6) obj3, ib6.h, ga6Var);
                        break;
                    case 2:
                        obj3.getClass();
                        objA = ib6.a((ts7) obj3, ib6.c, ga6Var);
                        break;
                    case 3:
                        obj3.getClass();
                        objA = ib6.a((oo7) obj3, ib6.d, ga6Var);
                        break;
                    case 4:
                        obj3.getClass();
                        objA = ib6.a((kd4) obj3, ib6.e, ga6Var);
                        break;
                    case 5:
                        obj3.getClass();
                        objA = ib6.a((jd4) obj3, ib6.f, ga6Var);
                        break;
                    case 6:
                        obj3.getClass();
                        objA = ((i27) obj3).a;
                        break;
                    default:
                        ev2.m();
                        return null;
                }
                return qz8.d(pmVar, objA, Integer.valueOf(mmVar.b), Integer.valueOf(mmVar.c), mmVar.d);
            case 2:
                ga6 ga6Var2 = (ga6) obj;
                List list = ((kf4) obj2).U;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(ib6.a((jf4) list.get(i2), ib6.z, ga6Var2));
                }
                return arrayList;
            case 3:
                return ((jf4) obj2).a.toLanguageTag();
            case 4:
                ga6 ga6Var3 = (ga6) obj;
                bd4 bd4Var = (bd4) obj2;
                return qz8.d(ib6.a(new yc4(bd4Var.a), ib6.B, ga6Var3), ib6.a(new ad4(bd4Var.b), ib6.C, ga6Var3), ib6.a(new zc4(bd4Var.c), ib6.D, ga6Var3));
            case 5:
                return Float.valueOf(((yc4) obj2).a);
            case 6:
                return Integer.valueOf(((ad4) obj2).a);
            case 7:
                return Integer.valueOf(((zc4) obj2).a);
            case 8:
                return ((ts7) obj2).a;
            case 9:
                ga6 ga6Var4 = (ga6) obj;
                yh5 yh5Var = (yh5) obj2;
                Object objA2 = ib6.a(new z87(yh5Var.a), ib6.q, ga6Var4);
                Object objA3 = ib6.a(new ja7(yh5Var.b), ib6.r, ga6Var4);
                Object objA4 = ib6.a(new kd7(yh5Var.c), ib6.v, ga6Var4);
                ec7 ec7Var = yh5Var.d;
                ec7 ec7Var2 = ec7.c;
                Object objA5 = ib6.a(ec7Var, ib6.l, ga6Var4);
                Object objA6 = ib6.a(yh5Var.e, uj9.a, ga6Var4);
                bd4 bd4Var2 = yh5Var.f;
                bd4 bd4Var3 = bd4.d;
                return qz8.d(objA2, objA3, objA4, objA5, objA6, ib6.a(bd4Var2, ib6.A, ga6Var4), ib6.a(new vc4(yh5Var.g), uj9.c, ga6Var4), ib6.a(new qp3(yh5Var.h), ib6.s, ga6Var4), ib6.a(yh5Var.i, uj9.d, ga6Var4));
            case 10:
                return ((oo7) obj2).a;
            case 11:
                ga6 ga6Var5 = (ga6) obj;
                px6 px6Var = (px6) obj2;
                ef1 ef1Var = new ef1(px6Var.a.a());
                hb6 hb6Var = ib6.p;
                Object objA7 = ib6.a(ef1Var, hb6Var, ga6Var5);
                kd7 kd7Var = new kd7(px6Var.b);
                hb6 hb6Var2 = ib6.v;
                Object objA8 = ib6.a(kd7Var, hb6Var2, ga6Var5);
                n63 n63Var = px6Var.c;
                n63 n63Var2 = n63.V;
                Object objA9 = ib6.a(n63Var, ib6.m, ga6Var5);
                Object objA10 = ib6.a(px6Var.d, ib6.t, ga6Var5);
                Object objA11 = ib6.a(px6Var.e, ib6.u, ga6Var5);
                String str = px6Var.g;
                Object objA12 = ib6.a(new kd7(px6Var.h), hb6Var2, ga6Var5);
                Object objA13 = ib6.a(px6Var.i, ib6.n, ga6Var5);
                Object objA14 = ib6.a(px6Var.j, ib6.k, ga6Var5);
                kf4 kf4Var = px6Var.k;
                kf4 kf4Var2 = kf4.W;
                Object objA15 = ib6.a(kf4Var, ib6.y, ga6Var5);
                Object objA16 = ib6.a(new ef1(px6Var.l), hb6Var, ga6Var5);
                Object objA17 = ib6.a(px6Var.m, ib6.j, ga6Var5);
                io6 io6Var = px6Var.n;
                io6 io6Var2 = io6.d;
                return qz8.d(objA7, objA8, objA9, objA10, objA11, -1, str, objA12, objA13, objA14, objA15, objA16, objA17, ib6.a(io6Var, ib6.o, ga6Var5));
            case 12:
                ga6 ga6Var6 = (ga6) obj;
                vc7 vc7Var = (vc7) obj2;
                px6 px6Var2 = vc7Var.a;
                e26 e26Var = ib6.h;
                return qz8.d(ib6.a(px6Var2, e26Var, ga6Var6), ib6.a(vc7Var.b, e26Var, ga6Var6), ib6.a(vc7Var.c, e26Var, ga6Var6), ib6.a(vc7Var.d, e26Var, ga6Var6));
            case 13:
                cm5 cm5Var = (cm5) obj2;
                Boolean boolValueOf = Boolean.valueOf(cm5Var.a);
                e26 e26Var2 = ib6.a;
                return qz8.d(boolValueOf, ib6.a(new wq2(cm5Var.b), uj9.b, (ga6) obj));
            case 14:
                return Integer.valueOf(((wq2) obj2).a);
            case 15:
                return Integer.valueOf(((vc4) obj2).a);
            case 16:
                yc7 yc7Var = (yc7) obj2;
                return qz8.d(ib6.a(new xc7(yc7Var.a), uj9.e, (ga6) obj), Boolean.valueOf(yc7Var.b));
            case 17:
                return Integer.valueOf(((xc7) obj2).a);
            case 18:
                ((Float) obj2).floatValue();
                ((lq5) obj).a();
                return mm7Var;
            case 19:
                return Integer.valueOf(((ze6) obj2).a.a());
            case 20:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uq3.a(no8.e(R.drawable.ic_search, ra3Var, 6), null, j33.f(nt6.q(iu4.b, 3)), ((hn4) ra3Var.j(jn4.a)).a.s, ra3Var, 48, 0);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 21:
                ((Integer) obj).intValue();
                ff1 ff1Var = (ff1) obj2;
                ff1Var.getClass();
                return j33.n(ff1Var.a, "d_");
            case 22:
                ((Integer) obj).intValue();
                ff1 ff1Var2 = (ff1) obj2;
                ff1Var2.getClass();
                return j33.n(ff1Var2.a, "u_");
            case 23:
                return u2a.e(0.68f, 400.0f, null, 4);
            case 24:
                return u2a.e(0.68f, 400.0f, null, 4);
            case 25:
                int iIntValue2 = ((Integer) obj).intValue();
                gf1 gf1Var = (gf1) obj2;
                gf1Var.getClass();
                return gf1Var.a + "_" + iIntValue2;
            case 26:
                int iIntValue3 = ((Integer) obj).intValue();
                gf1 gf1Var2 = (gf1) obj2;
                gf1Var2.getClass();
                return gf1Var2.a + "_" + iIntValue3;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                dj6.b(hv9.j(1), (ra3) obj);
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return u2a.e(0.68f, 400.0f, null, 4);
            default:
                ((Integer) obj).intValue();
                hf1 hf1Var = (hf1) obj2;
                hf1Var.getClass();
                return j33.n(hf1Var.a, "t_");
        }
    }

    public /* synthetic */ fb6(int i, byte b) {
        this.U = i;
    }
}
