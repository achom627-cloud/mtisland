package defpackage;

import android.content.Context;
import android.graphics.RectF;
import com.pryshedko.mtisland.CallPermissionActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ a0(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    /* JADX WARN: Code duplicated, block: B:226:0x059e  */
    /* JADX WARN: Code duplicated, block: B:227:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:229:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:230:0x05a8  */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        boolean zH;
        float fAbs;
        int i = this.U;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.V;
        switch (i) {
            case 0:
                c0 c0Var = (c0) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    c0Var.a(0, ra3Var);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                kf6 kf6Var = (kf6) obj3;
                t7a.e(kf6Var.L0(), null, null, new e1(kf6Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case 2:
                ((e6) obj3).f(rg1.X, ((Long) obj).longValue(), ((Boolean) obj2).booleanValue());
                return mm7Var;
            case 3:
                x16 x16VarF = lv9.f((RectF) obj);
                x16 x16VarF2 = lv9.f((RectF) obj2);
                switch (((b66) obj3).U) {
                    case 17:
                        zH = x16VarF.h(x16VarF2);
                        break;
                    default:
                        zH = x16VarF2.a(x16VarF.c());
                        break;
                }
                return Boolean.valueOf(zH);
            case 4:
                ((Integer) obj2).getClass();
                nq.b((lq) obj3, (ra3) obj, hv9.j(7));
                return mm7Var;
            case 5:
                sq6 sq6Var = (sq6) obj3;
                gb gbVar = sq6Var.e;
                float fG = in1.g(((in1) obj2).a);
                float f = (int) (((tx3) obj).a & 4294967295L);
                ds1 ds1Var = new ds1(3);
                tq6 tq6Var = tq6.U;
                ds1Var.s(tq6Var, fG);
                Set set = sq6Var.a;
                tq6 tq6Var2 = tq6.W;
                boolean zContains = set.contains(tq6Var2);
                boolean z = sq6Var.d;
                if (zContains && (z || f > fG / 2.0f)) {
                    ds1Var.s(tq6Var2, fG - (z ? Math.min(fG / 2.0f, f) : fG / 2.0f));
                }
                tq6 tq6Var3 = tq6.V;
                if (f != 0.0f) {
                    ds1Var.s(tq6Var3, Math.max(0.0f, fG - f));
                }
                ArrayList arrayList = (ArrayList) ds1Var.V;
                float[] fArr = (float[]) ds1Var.W;
                int size = arrayList.size();
                fArr.getClass();
                n3a.a(size, fArr.length);
                float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, 0, size);
                fArrCopyOfRange.getClass();
                c92 c92Var = new c92(arrayList, fArrCopyOfRange);
                int iOrdinal = ((tq6) ((mc2) gbVar.h).getValue()).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            ev2.m();
                            return null;
                        }
                        if (z) {
                            c92 c92VarG = gbVar.g();
                            if (c92VarG.c(tq6Var2) && c92VarG.c(tq6Var3) && c92VarG.f(tq6Var2) == c92VarG.f(tq6Var3) && c92Var.c(tq6Var3)) {
                                tq6Var = tq6Var3;
                            } else if (c92Var.c(tq6Var2)) {
                                tq6Var = tq6Var2;
                            } else if (c92Var.c(tq6Var3)) {
                                tq6Var = tq6Var3;
                            }
                        } else if (c92Var.c(tq6Var2)) {
                            tq6Var = tq6Var2;
                        } else if (c92Var.c(tq6Var3)) {
                            tq6Var = tq6Var3;
                        }
                    } else if (c92Var.c(tq6Var3)) {
                        tq6Var = tq6Var3;
                    }
                }
                return new ch5(c92Var, tq6Var);
            case 6:
                CallPermissionActivity callPermissionActivity = (CallPermissionActivity) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = CallPermissionActivity.z0;
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Context context = (Context) ra3Var2.j(id.b);
                    v22 v22Var = callPermissionActivity.y0;
                    if (v22Var == null) {
                        oz3.i("dataStoreRepository");
                        throw null;
                    }
                    oy4 oy4VarB = a5a.b(v22Var.b(), 0, null, ra3Var2, 48, 2);
                    v22 v22Var2 = callPermissionActivity.y0;
                    if (v22Var2 == null) {
                        oz3.i("dataStoreRepository");
                        throw null;
                    }
                    oy4 oy4VarB2 = a5a.b(v22Var2.a(), 0, null, ra3Var2, 48, 2);
                    Object objO = ra3Var2.O();
                    lo8 lo8Var = wk1.a;
                    Object obj4 = objO;
                    if (objO == lo8Var) {
                        ji5 ji5VarK = a5a.k(Boolean.valueOf(aa9.c(context)));
                        ra3Var2.k0(ji5VarK);
                        obj4 = ji5VarK;
                    }
                    oy4 oy4Var = (oy4) obj4;
                    boolean zH2 = ra3Var2.h(context);
                    Object objO2 = ra3Var2.O();
                    Object obj5 = objO2;
                    if (zH2 || objO2 == lo8Var) {
                        td0 td0Var = new td0(oy4Var, context, false ? 1 : 0);
                        ra3Var2.k0(td0Var);
                        obj5 = td0Var;
                    }
                    xq7.c((x83) obj5, ra3Var2, 0);
                    qd7.a(((Number) oy4VarB.getValue()).intValue(), ((Number) oy4VarB2.getValue()).intValue(), callPermissionActivity.getWindow(), false, false, i29.c(-1917844911, new ud0(false ? 1 : 0, oy4Var, callPermissionActivity), ra3Var2), ra3Var2, 196608, 24);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 7:
                hp0 hp0Var = (hp0) obj3;
                dc2 dc2Var = (dc2) obj;
                rs1 rs1Var = (rs1) obj2;
                dc2Var.getClass();
                rs1Var.getClass();
                if (hp0Var.k) {
                    float fC = dc2Var.C(rs1Var.g);
                    String str = pt0.a;
                    fAbs = Math.abs(0.0f) + (fC * 2.0f);
                } else {
                    fAbs = 0.0f;
                }
                return Float.valueOf(Math.max(fAbs, hp0Var.h ? dc2Var.C(hp0Var.g) : 0.0f));
            case 8:
                g21 g21Var = (g21) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else if (g21Var instanceof a21) {
                    ra3Var3.a0(43267903);
                    k21 k21Var = ((a21) g21Var).b;
                    g77 g77Var = k21.h1;
                    ud9.d(k21Var, ra3Var3, 8);
                    ra3Var3.p(false);
                } else if (g21Var instanceof x11) {
                    ra3Var3.a0(43270404);
                    k21 k21Var2 = ((x11) g21Var).b;
                    g77 g77Var2 = k21.h1;
                    no8.a(k21Var2, true, ra3Var3, 56, 0);
                    ra3Var3.p(false);
                } else if (g21Var instanceof v11) {
                    ra3Var3.a0(43273027);
                    k21 k21Var3 = ((v11) g21Var).b;
                    g77 g77Var3 = k21.h1;
                    d9a.b(k21Var3, true, ra3Var3, 56, 0);
                    ra3Var3.p(false);
                } else if (g21Var instanceof d21) {
                    ra3Var3.a0(43276774);
                    lu9.f(((d21) g21Var).b, true, ra3Var3, 48, 0);
                    ra3Var3.p(false);
                } else if (g21Var instanceof z11) {
                    ra3Var3.a0(43280713);
                    w59.a(((z11) g21Var).b, ra3Var3, 8);
                    ra3Var3.p(false);
                } else {
                    if (!(g21Var instanceof b21)) {
                        throw j33.c(43266356, ra3Var3, false);
                    }
                    ra3Var3.a0(43284039);
                    k21 k21Var4 = ((b21) g21Var).b;
                    g77 g77Var4 = k21.h1;
                    ms9.b(k21Var4, true, ra3Var3, 56, 0);
                    ra3Var3.p(false);
                }
                return mm7Var;
            case 9:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ((w41) obj3).k.k(fFloatValue);
                return mm7Var;
            case 10:
                ((Integer) obj2).getClass();
                r58.f((p51) obj3, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 11:
                ((Integer) obj2).getClass();
                ((rk1) obj3).a(hv9.j(1), (ra3) obj);
                return mm7Var;
            case 12:
                ra3 ra3Var4 = (ra3) obj3;
                lu4 lu4Var = (lu4) obj;
                lu4 lu4VarC = (ju4) obj2;
                if (lu4VarC instanceof vk1) {
                    o93 o93Var = ((vk1) lu4VarC).d;
                    qj7.f(3, o93Var);
                    lu4VarC = x29.c(ra3Var4, (lu4) o93Var.h(iu4Var, ra3Var4, 0));
                }
                return lu4Var.c(lu4VarC);
            case 13:
                ev1 ev1Var = (ev1) obj3;
                ((Integer) obj).getClass();
                if (obj2 instanceof fk1) {
                    fk1 fk1Var = (fk1) obj2;
                    iy4 iy4Var = (iy4) ev1Var.h;
                    if (iy4Var == null) {
                        iy4 iy4Var2 = sb6.a;
                        iy4Var = new iy4();
                        ev1Var.h = iy4Var;
                    }
                    iy4Var.k(fk1Var);
                    ((ty4) ev1Var.f).c(fk1Var);
                }
                if (obj2 instanceof va3) {
                    ev1Var.e((va3) obj2);
                }
                if (obj2 instanceof m16) {
                    ((m16) obj2).c();
                }
                return mm7Var;
            case 14:
                ((Integer) obj2).getClass();
                u59.d((rb7) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 15:
                ra3 ra3Var5 = (ra3) obj;
                ((Integer) obj2).getClass();
                ra3Var5.a0(666084174);
                String str2 = ((w97) obj3).b;
                ra3Var5.p(false);
                return str2;
            case 16:
                ((Integer) obj2).getClass();
                ib9.a((od2) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 17:
                ((Integer) obj2).getClass();
                ((md2) obj3).a(hv9.j(1), (ra3) obj);
                return mm7Var;
            case 18:
                float fFloatValue2 = ((Float) obj2).floatValue();
                ((lq5) obj).a();
                ((g26) obj3).U = fFloatValue2;
                return mm7Var;
            case 19:
                float fFloatValue3 = ((Float) obj).floatValue();
                ((Float) obj2).floatValue();
                ((fi5) obj3).k(fFloatValue3);
                return mm7Var;
            case 20:
                tw6 tw6Var = (tw6) obj3;
                obj.getClass();
                obj2.getClass();
                xy6 xy6Var = bl2.b;
                String str3 = obj instanceof String ? (String) obj : null;
                int iK = df1.K(tw6Var, str3 != null ? y27.v(r27.O("dyn_card_", str3)) : null);
                String str4 = obj2 instanceof String ? (String) obj2 : null;
                int iIndexOf = tw6Var.indexOf(str4 != null ? y27.v(r27.O("dyn_card_", str4)) : null);
                if (iK >= 0 && iIndexOf >= 0) {
                    tw6Var.add(iIndexOf, tw6Var.remove(iK));
                }
                return mm7Var;
            case 21:
                y31 y31Var = (y31) obj3;
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (ra3Var6.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uq3.a(y31Var.a.K ? w58.b() : gp8.a(), null, nt6.i(iu4Var, 14.0f), 0L, ra3Var6, 432, 8);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 22:
                ln2 ln2Var = (ln2) obj3;
                xq7.I(ln2Var, new fn2(ln2Var, ((Long) obj).longValue(), ((Boolean) obj2).booleanValue(), null, 0));
                return mm7Var;
            case 23:
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (ra3Var7.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    throw null;
                }
                ra3Var7.U();
                return mm7Var;
            case 24:
                yo3 yo3Var = (yo3) obj;
                Integer num = (Integer) obj2;
                num.getClass();
                yo3Var.getClass();
                return Long.valueOf(Math.max(((Number) ((xj1) obj3).k(yo3Var, num)).longValue(), 0L));
            case 25:
                ((Integer) obj2).getClass();
                ((lv3) obj3).a(hv9.j(1), (ra3) obj);
                return mm7Var;
            case 26:
                ((ka7) obj3).e(((p95) obj2).a);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                ((nt4) obj3).a(hv9.j(1), (ra3) obj);
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                cu4 cu4Var = (cu4) obj3;
                tx3 tx3Var = (tx3) obj;
                float fG2 = in1.g(((in1) obj2).a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Float fValueOf = Float.valueOf(fG2);
                du4 du4Var = du4.U;
                linkedHashMap.put(du4Var, fValueOf);
                float f2 = fG2 / 2.0f;
                boolean z2 = cu4Var.a;
                fb fbVar = cu4Var.b;
                du4 du4Var2 = du4.W;
                if (!z2 && ((int) (tx3Var.a & 4294967295L)) > f2) {
                    linkedHashMap.put(du4Var2, Float.valueOf(f2));
                }
                int i3 = (int) (tx3Var.a & 4294967295L);
                du4 du4Var3 = du4.V;
                if (i3 != 0) {
                    linkedHashMap.put(du4Var3, Float.valueOf(Math.max(0.0f, fG2 - i3)));
                }
                ll4 ll4Var = new ll4(linkedHashMap);
                boolean z3 = fbVar.d().a.size() > 0;
                du4 du4Var4 = (du4) fbVar.g.getValue();
                if (z3 || !linkedHashMap.containsKey(du4Var4)) {
                    int iOrdinal2 = ((du4) fbVar.h.getValue()).ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                            ev2.m();
                            return null;
                        }
                        if (linkedHashMap.containsKey(du4Var2)) {
                            du4Var = du4Var2;
                        } else if (linkedHashMap.containsKey(du4Var3)) {
                            du4Var = du4Var3;
                        }
                    }
                } else {
                    du4Var = du4Var4;
                }
                return new ch5(ll4Var, du4Var);
            default:
                o93 o93Var2 = (o93) obj3;
                ra3 ra3Var8 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (ra3Var8.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var8, 0);
                    int iB = l29.b(ra3Var8);
                    qk5 qk5VarL = ra3Var8.l();
                    lu4 lu4VarD = x29.d(ra3Var8, iu4Var);
                    qk1.h.getClass();
                    ra3Var8.e0();
                    if (ra3Var8.S) {
                        ra3Var8.k(u64.M0);
                    } else {
                        ra3Var8.n0();
                    }
                    t58.e(m7a.a0, ra3Var8, hh1VarA);
                    t58.e(m7a.Z, ra3Var8, qk5VarL);
                    xj1 xj1Var = m7a.b0;
                    if (ra3Var8.S || !oz3.d(ra3Var8.O(), Integer.valueOf(iB))) {
                        ra3Var8.k0(Integer.valueOf(iB));
                        ra3Var8.b(xj1Var, Integer.valueOf(iB));
                    }
                    t58.e(m7a.Y, ra3Var8, lu4VarD);
                    o93Var2.h(ih1.a, ra3Var8, 6);
                    ra3Var8.p(true);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ a0(Object obj, int i, int i2) {
        this.U = i2;
        this.V = obj;
    }
}
