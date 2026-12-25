package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wa7 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ wa7(xn7 xn7Var) {
        this.U = 13;
        x31 x31Var = x31.W;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                fb7 fb7Var = (fb7) obj;
                Integer numB = fb7Var.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue = numB.intValue();
                long j = fb7Var.f;
                int i2 = ad7.c;
                return new yb2(0, iIntValue - ((int) (j & 4294967295L)));
            case 1:
                List list = (List) obj;
                Object obj2 = list.get(1);
                obj2.getClass();
                vd5 vd5Var = ((Boolean) obj2).booleanValue() ? vd5.U : vd5.V;
                Object obj3 = list.get(0);
                obj3.getClass();
                return new kb7(vd5Var, ((Float) obj3).floatValue());
            case 2:
                ((Boolean) obj).getClass();
                return mm7Var;
            case 3:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                return mkVar.a(new bp1(ts2.e(u2a.f(220, 0, null, 6), 2), ts2.g(u2a.f(150, 0, null, 6), 2)), ln4.d(2));
            case 4:
                ((h66) obj).getClass();
                return mm7Var;
            case 5:
                ((zk6) obj).getClass();
                return mm7Var;
            case 6:
                s96 s96Var = (s96) obj;
                s96Var.getClass();
                return Boolean.valueOf(s96Var.m0());
            case 7:
                jg6 jg6Var = (jg6) obj;
                long j2 = jg6Var.g;
                xw6 xw6Var = jg6Var.i;
                if (xw6Var != null) {
                    xw6Var.d(jg6Var, lu9.a, jg6Var.h);
                }
                long j3 = jg6Var.g;
                if (j2 != j3) {
                    cg6 cg6Var = jg6Var.p;
                    if (cg6Var != null) {
                        if (cg6Var.a > j3) {
                            jg6Var.M();
                        } else {
                            cg6Var.g = j3;
                            if (cg6Var.b == null) {
                                cg6Var.h = ln4.j((1.0d - ((double) cg6Var.e.a(0))) * jg6Var.g);
                            }
                        }
                    } else if (j3 != 0) {
                        jg6Var.P();
                    }
                }
                return mm7Var;
            case 8:
                s96 s96Var2 = (s96) obj;
                s96Var2.getClass();
                sm6 sm6Var = new sm6();
                while (s96Var2.m0()) {
                    sm6Var.add(Integer.valueOf((int) s96Var2.getLong(0)));
                }
                return wm6.a(sm6Var);
            case 9:
                s34 s34Var = (s34) obj;
                s34Var.getClass();
                u34 u34Var = s34Var.a;
                if (u34Var == null) {
                    return "*";
                }
                q34 q34Var = s34Var.b;
                sj7 sj7Var = q34Var instanceof sj7 ? (sj7) q34Var : null;
                String strD = sj7Var != null ? sj7Var.d(true) : String.valueOf(q34Var);
                int iOrdinal = u34Var.ordinal();
                if (iOrdinal == 0) {
                    return strD;
                }
                if (iOrdinal == 1) {
                    return "in ".concat(strD);
                }
                if (iOrdinal == 2) {
                    return "out ".concat(strD);
                }
                ev2.m();
                return null;
            case 10:
                ch5 ch5Var = (ch5) obj;
                ch5Var.getClass();
                String str = (String) ch5Var.U;
                Object obj4 = ch5Var.V;
                if (obj4 == null) {
                    return str;
                }
                return str + '=' + String.valueOf(obj4);
            case 11:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(200, 0, null, 6), 2), ts2.g(u2a.f(200, 0, null, 6), 2));
            case 12:
                ((zk6) obj).getClass();
                return mm7Var;
            case 13:
                x31 x31Var = x31.W;
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("SELECT u.* FROM unselectedapp u INNER JOIN carditem c ON u.card_id = c.card_id WHERE c.type = ?");
                try {
                    s96VarR0.s("PLAYER", 1);
                    int iE = hz9.e(s96VarR0, "id");
                    int iE2 = hz9.e(s96VarR0, "package_name");
                    int iE3 = hz9.e(s96VarR0, "card_id");
                    ArrayList arrayList = new ArrayList();
                    while (s96VarR0.m0()) {
                        arrayList.add(new wn7(s96VarR0.getLong(iE), s96VarR0.getLong(iE3), s96VarR0.t(iE2)));
                    }
                    s96VarR0.close();
                    return arrayList;
                } catch (Throwable th) {
                    s96VarR0.close();
                    throw th;
                }
            case 14:
                to7 to7Var = (to7) obj;
                to7Var.getClass();
                return to7Var.h;
            case 15:
                l96 l96Var2 = (l96) obj;
                l96Var2.getClass();
                s96 s96VarR1 = l96Var2.r0("SELECT * FROM colorcombinationplayer");
                try {
                    int iE4 = hz9.e(s96VarR1, "id");
                    int iE5 = hz9.e(s96VarR1, "color_one");
                    int iE6 = hz9.e(s96VarR1, "color_two");
                    int iE7 = hz9.e(s96VarR1, "color_three");
                    int iE8 = hz9.e(s96VarR1, "color_one_night");
                    int iE9 = hz9.e(s96VarR1, "color_two_night");
                    int iE10 = hz9.e(s96VarR1, "color_three_night");
                    ArrayList arrayList2 = new ArrayList();
                    while (s96VarR1.m0()) {
                        arrayList2.add(new hf1(s96VarR1.getLong(iE4), (int) s96VarR1.getLong(iE5), (int) s96VarR1.getLong(iE6), (int) s96VarR1.getLong(iE7), s96VarR1.isNull(iE8) ? null : Integer.valueOf((int) s96VarR1.getLong(iE8)), s96VarR1.isNull(iE9) ? null : Integer.valueOf((int) s96VarR1.getLong(iE9)), s96VarR1.isNull(iE10) ? null : Integer.valueOf((int) s96VarR1.getLong(iE10))));
                        break;
                    }
                    return arrayList2;
                } finally {
                    s96VarR1.close();
                }
            case 16:
                l96 l96Var3 = (l96) obj;
                l96Var3.getClass();
                s96 s96VarR2 = l96Var3.r0("SELECT * FROM colorcombinationonedaynight");
                try {
                    int iE11 = hz9.e(s96VarR2, "id");
                    int iE12 = hz9.e(s96VarR2, "color_one_day");
                    int iE13 = hz9.e(s96VarR2, "color_one_night");
                    ArrayList arrayList3 = new ArrayList();
                    while (s96VarR2.m0()) {
                        arrayList3.add(new gf1(s96VarR2.getLong(iE11), (int) s96VarR2.getLong(iE12), s96VarR2.isNull(iE13) ? null : Integer.valueOf((int) s96VarR2.getLong(iE13))));
                        break;
                    }
                    return arrayList3;
                } finally {
                    s96VarR2.close();
                }
            case 17:
                l96 l96Var4 = (l96) obj;
                l96Var4.getClass();
                s96 s96VarR3 = l96Var4.r0("SELECT * FROM colorcombination");
                try {
                    int iE14 = hz9.e(s96VarR3, "id");
                    int iE15 = hz9.e(s96VarR3, "foreground_color_day");
                    int iE16 = hz9.e(s96VarR3, "background_color_day");
                    int iE17 = hz9.e(s96VarR3, "foreground_color_night");
                    int iE18 = hz9.e(s96VarR3, "background_color_night");
                    ArrayList arrayList4 = new ArrayList();
                    while (s96VarR3.m0()) {
                        arrayList4.add(new if1(s96VarR3.getLong(iE14), (int) s96VarR3.getLong(iE15), (int) s96VarR3.getLong(iE16), s96VarR3.isNull(iE17) ? null : Integer.valueOf((int) s96VarR3.getLong(iE17)), s96VarR3.isNull(iE18) ? null : Integer.valueOf((int) s96VarR3.getLong(iE18))));
                        break;
                    }
                    return arrayList4;
                } finally {
                    s96VarR3.close();
                }
            case 18:
                l96 l96Var5 = (l96) obj;
                l96Var5.getClass();
                s96 s96VarR4 = l96Var5.r0("SELECT * FROM colorcombinationsingle");
                try {
                    int iE19 = hz9.e(s96VarR4, "id");
                    int iE20 = hz9.e(s96VarR4, "color_day");
                    ArrayList arrayList5 = new ArrayList();
                    while (s96VarR4.m0()) {
                        arrayList5.add(new ff1((int) s96VarR4.getLong(iE20), s96VarR4.getLong(iE19)));
                    }
                    s96VarR4.close();
                    return arrayList5;
                } catch (Throwable th2) {
                    s96VarR4.close();
                    throw th2;
                }
            case 19:
                z05 z05Var = (z05) obj;
                z05Var.getClass();
                z05Var.b = true;
                return mm7Var;
            case 20:
                return new dm(((Float) obj).floatValue());
            case 21:
                return new dm(((Integer) obj).intValue());
            case 22:
                return Integer.valueOf((int) ((dm) obj).a);
            case 23:
                return new dm(((ch2) obj).U);
            case 24:
                return new ch2(((dm) obj).a);
            case 25:
                eh2 eh2Var = (eh2) obj;
                return new em(Float.intBitsToFloat((int) (eh2Var.a >> 32)), Float.intBitsToFloat((int) (eh2Var.a & 4294967295L)));
            case 26:
                em emVar = (em) obj;
                return new eh2((((long) Float.floatToRawIntBits(emVar.a)) << 32) | (((long) Float.floatToRawIntBits(emVar.b)) & 4294967295L));
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ht6 ht6Var = (ht6) obj;
                return new em(Float.intBitsToFloat((int) (ht6Var.a >> 32)), Float.intBitsToFloat((int) (ht6Var.a & 4294967295L)));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                em emVar2 = (em) obj;
                return new ht6((((long) Float.floatToRawIntBits(emVar2.a)) << 32) | (((long) Float.floatToRawIntBits(emVar2.b)) & 4294967295L));
            default:
                p95 p95Var = (p95) obj;
                return new em(Float.intBitsToFloat((int) (p95Var.a >> 32)), Float.intBitsToFloat((int) (p95Var.a & 4294967295L)));
        }
    }

    public /* synthetic */ wa7(sj7 sj7Var) {
        this.U = 9;
    }

    public /* synthetic */ wa7(int i) {
        this.U = i;
    }
}
