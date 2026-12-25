package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vx0 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ vx0(List list, Object obj, Object obj2, Object obj3, int i) {
        this.U = i;
        this.V = list;
        this.X = obj;
        this.W = obj2;
        this.Y = obj3;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        sq1 sq1Var;
        int i = this.U;
        iu4 iu4Var = iu4.b;
        int i2 = 3;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj5 = this.X;
        List list = this.V;
        Object obj6 = this.W;
        Object obj7 = this.Y;
        switch (i) {
            case 0:
                q74 q74Var = (q74) obj;
                int iIntValue = ((Number) obj2).intValue();
                ra3 ra3Var = (ra3) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                xx0 xx0Var = (xx0) obj7;
                q05 q05Var = (q05) obj6;
                int i3 = (iIntValue2 & 6) == 0 ? iIntValue2 | (ra3Var.f(q74Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i3 |= ra3Var.d(iIntValue) ? 32 : 16;
                }
                if (!ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
                    ra3Var.U();
                } else {
                    vd6 vd6Var = (vd6) list.get(iIntValue);
                    ra3Var.a0(2031538975);
                    sd6 sd6Var = (sd6) ((qz6) obj5).getValue();
                    boolean zA = sd6Var != null ? sd6Var.a(vd6Var.a) : false;
                    lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 0.0f, 14.0f, 0.0f, 0.0f, 13);
                    boolean zH = ra3Var.h(q05Var) | ra3Var.h(vd6Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new jr(1, q05Var, vd6Var);
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    boolean zH2 = ra3Var.h(xx0Var) | ra3Var.h(vd6Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new i5(5, xx0Var, vd6Var);
                        ra3Var.k0(objO2);
                    }
                    n0a.a(lu4VarM, zA, vd6Var, x83Var, (z83) objO2, ra3Var, 512);
                    ra3Var.p(false);
                }
                break;
            case 1:
                q74 q74Var2 = (q74) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                List list2 = (List) obj7;
                q05 q05Var2 = (q05) obj6;
                qc3 qc3Var = (qc3) obj5;
                int i4 = (iIntValue4 & 6) == 0 ? iIntValue4 | (ra3Var2.f(q74Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i4 |= ra3Var2.d(iIntValue3) ? 32 : 16;
                }
                int i5 = i4;
                if (!ra3Var2.R(i5 & 1, (i5 & 147) != 146)) {
                    ra3Var2.U();
                } else {
                    y31 y31Var = (y31) list.get(iIntValue3);
                    ra3Var2.a0(-1174156860);
                    pg1 pg1Var = (pg1) ra3Var2.j(xq7.a);
                    float f = 0.0f;
                    if (iIntValue3 == 0) {
                        ch2 ch2Var = new ch2(14.0f - (20.0f - (st6.l / 2.0f)));
                        ch2 ch2Var2 = new ch2(0.0f);
                        if (ch2Var.compareTo(ch2Var2) < 0) {
                            ch2Var = ch2Var2;
                        }
                        f = ch2Var.U;
                    }
                    lu4 lu4VarA = q74.a(q74Var2, ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 0.0f, f, 0.0f, 0.0f, 13));
                    boolean zH3 = ra3Var2.h(y31Var) | ra3Var2.h(qc3Var) | ra3Var2.h(q05Var2);
                    Object objO3 = ra3Var2.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new h5(1, y31Var, qc3Var, q05Var2);
                        ra3Var2.k0(objO3);
                    }
                    x83 x83Var2 = (x83) objO3;
                    boolean zD = ra3Var2.d(list2.size()) | ((((i5 & 112) ^ 48) > 32 && ra3Var2.d(iIntValue3)) || (i5 & 48) == 32) | ra3Var2.f(y31Var);
                    Object objO4 = ra3Var2.O();
                    if (zD || objO4 == lo8Var) {
                        pd4 pd4VarG = qz8.g();
                        if (iIntValue3 > 0) {
                            pd4VarG.add(new lk3(R.drawable.ic_move_up, R.string.card_control_dialog_move_up, false, null, new z31(qc3Var, y31Var, 0)));
                        }
                        if (iIntValue3 < list2.size() - 1) {
                            pd4VarG.add(new lk3(R.drawable.ic_move_down, R.string.card_control_dialog_move_down, false, null, new z31(qc3Var, y31Var, 1)));
                        }
                        if (y31Var.a.R0) {
                            pd4VarG.add(new lk3(R.drawable.ic_remove_start_position, R.string.gesture_remove_start_position, false, null, new z31(qc3Var, y31Var, 2)));
                        } else {
                            pd4VarG.add(new lk3(R.drawable.ic_start_position, R.string.gesture_set_start_position, false, null, new z31(qc3Var, y31Var, 3)));
                        }
                        pd4VarG.add(new lk3(R.drawable.ic_delete, R.string.card_control_dialog_delete, true, 54, new z31(qc3Var, y31Var, 4)));
                        objO4 = qz8.f(pd4VarG);
                        ra3Var2.k0(objO4);
                    }
                    r58.b(lu4VarA, y31Var, x83Var2, (List) objO4, i29.c(-116626197, new a41(0, y31Var, pg1Var), ra3Var2), ra3Var2, (y31.c << 3) | 24576);
                    ra3Var2.p(false);
                }
                break;
            case 2:
                q74 q74Var3 = (q74) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                ra3 ra3Var3 = (ra3) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                x83 x83Var3 = (x83) obj7;
                n04 n04Var = (n04) obj6;
                List list3 = (List) obj5;
                int i6 = (iIntValue6 & 6) == 0 ? iIntValue6 | (ra3Var3.f(q74Var3) ? 4 : 2) : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i6 |= ra3Var3.d(iIntValue5) ? 32 : 16;
                }
                if (!ra3Var3.R(i6 & 1, (i6 & 147) != 146)) {
                    ra3Var3.U();
                } else {
                    k04 k04Var = (k04) list.get(iIntValue5);
                    ra3Var3.a0(-1210069479);
                    boolean zContains = list3.contains(Integer.valueOf(iIntValue5));
                    boolean zContains2 = list3.contains(Integer.valueOf(iIntValue5 + 1));
                    boolean z = iIntValue5 == n04Var.b.size() - 1;
                    boolean z2 = iIntValue5 == 0;
                    if ((iIntValue5 == 0 && n04Var.b.size() == 1) || ((z2 && zContains2) || ((z && zContains) || (zContains && zContains2)))) {
                        sq1Var = sq1.Y;
                    } else if (z2 || (zContains && !z)) {
                        sq1Var = sq1.V;
                    } else {
                        sq1Var = (zContains2 || z) ? sq1.X : sq1.W;
                    }
                    if (sq1Var != sq1.Y || zContains) {
                        ra3Var3.a0(-1209166605);
                        h5a.b(ra3Var3, nt6.e(iu4Var, zContains ? 16.0f : 2.0f));
                        ra3Var3.p(false);
                    } else {
                        ra3Var3.a0(-1209024377);
                        ra3Var3.p(false);
                    }
                    Integer num = k04Var.a;
                    Integer num2 = k04Var.b;
                    int i7 = k04Var.c;
                    Integer num3 = k04Var.d;
                    n53 n53Var = k04Var.e;
                    boolean zH4 = ra3Var3.h(k04Var) | ra3Var3.f(x83Var3);
                    Object objO5 = ra3Var3.O();
                    if (zH4 || objO5 == lo8Var) {
                        objO5 = new jr(7, k04Var, x83Var3);
                        ra3Var3.k0(objO5);
                    }
                    s6a.a(num, num2, i7, num3, sq1Var, n53Var, (x83) objO5, k04Var.f, k04Var.g, k04Var.h, k04Var.i, k04Var.j, ra3Var3, 6);
                    ra3Var3.p(false);
                }
                break;
            case 3:
                q74 q74Var4 = (q74) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                ra3 ra3Var4 = (ra3) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                vw6 vw6Var = (vw6) obj7;
                int i8 = (iIntValue8 & 6) == 0 ? iIntValue8 | (ra3Var4.f(q74Var4) ? 4 : 2) : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i8 |= ra3Var4.d(iIntValue7) ? 32 : 16;
                }
                if (!ra3Var4.R(i8 & 1, (i8 & 147) != 146)) {
                    ra3Var4.U();
                } else {
                    ez ezVar = (ez) list.get(iIntValue7);
                    ra3Var4.a0(-897457100);
                    sq1 sq1Var2 = iIntValue7 == 0 ? sq1.V : iIntValue7 == qz8.i((et2) obj5) ? sq1.X : sq1.W;
                    boolean zContains3 = ((Set) obj6).contains(ezVar);
                    boolean zD2 = oz3.d(vw6Var.get(ezVar), Boolean.TRUE);
                    boolean zD3 = ra3Var4.d(ezVar.ordinal());
                    Object objO6 = ra3Var4.O();
                    if (zD3 || objO6 == lo8Var) {
                        objO6 = new i5(25, vw6Var, ezVar);
                        ra3Var4.k0(objO6);
                    }
                    dy9.b(ezVar, zContains3, zD2, sq1Var2, (z83) objO6, ra3Var4, 0);
                    ra3Var4.p(false);
                }
                break;
            default:
                q74 q74Var5 = (q74) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                ra3 ra3Var5 = (ra3) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                oy4 oy4Var = (oy4) obj7;
                Context context = (Context) obj6;
                int i9 = (iIntValue10 & 6) == 0 ? iIntValue10 | (ra3Var5.f(q74Var5) ? 4 : 2) : iIntValue10;
                if ((iIntValue10 & 48) == 0) {
                    i9 |= ra3Var5.d(iIntValue9) ? 32 : 16;
                }
                if (!ra3Var5.R(i9 & 1, (i9 & 147) != 146)) {
                    ra3Var5.U();
                } else {
                    sd7 sd7Var = (sd7) list.get(iIntValue9);
                    ra3Var5.a0(126395231);
                    boolean z3 = iIntValue9 == 0;
                    boolean z4 = iIntValue9 == ((wd7) obj5).b.size() - 1;
                    boolean zF = ra3Var5.f(sd7Var) | ra3Var5.h(context) | ra3Var5.f(oy4Var);
                    Object objO7 = ra3Var5.O();
                    if (zF || objO7 == lo8Var) {
                        objO7 = new h5(i2, sd7Var, context, oy4Var);
                        ra3Var5.k0(objO7);
                    }
                    vd7.c(sd7Var, z3, z4, (x83) objO7, ra3Var5, 0);
                    ra3Var5.p(false);
                }
                break;
        }
        return mm7Var;
    }
}
