package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eb6 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ eb6(int i) {
        this.U = i;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        ef1 ef1Var;
        mm mmVar;
        ef1 ef1Var2;
        ef1 ef1Var3;
        int i = 0;
        wq2Var = null;
        wq2 wq2Var = null;
        io6Var = null;
        io6 io6Var = null;
        yc7Var = null;
        yc7 yc7Var = null;
        jd4Var = null;
        jd4 jd4Var = null;
        kd4Var = null;
        kd4 kd4Var = null;
        oo7Var = null;
        oo7 oo7Var = null;
        ts7Var = null;
        ts7 ts7Var = null;
        px6Var = null;
        px6 px6Var = null;
        yh5Var = null;
        yh5 yh5Var = null;
        vc7Var = null;
        vc7 vc7Var = null;
        vc7Var = null;
        vc7 vc7Var2 = null;
        switch (this.U) {
            case 0:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                ld7[] ld7VarArr = kd7.b;
                z83 z83Var = ib6.v.V;
                Boolean bool = Boolean.FALSE;
                oz3.d(obj2, bool);
                kd7 kd7Var = obj2 != null ? (kd7) z83Var.n(obj2) : null;
                kd7Var.getClass();
                long j = kd7Var.a;
                Object obj3 = list.get(1);
                oz3.d(obj3, bool);
                kd7 kd7Var2 = obj3 != null ? (kd7) z83Var.n(obj3) : null;
                kd7Var2.getClass();
                return new ec7(j, kd7Var2.a);
            case 1:
                obj.getClass();
                return new n63(((Integer) obj).intValue());
            case 2:
                obj.getClass();
                return new v10(((Float) obj).floatValue());
            case 3:
                obj.getClass();
                List list2 = (List) obj;
                Object obj4 = list2.get(0);
                Integer num = obj4 != null ? (Integer) obj4 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj5 = list2.get(1);
                Integer num2 = obj5 != null ? (Integer) obj5 : null;
                num2.getClass();
                return new ad7(faa.a(iIntValue, num2.intValue()));
            case 4:
                obj.getClass();
                List list3 = (List) obj;
                Object obj6 = list3.get(0);
                int i2 = ef1.k;
                Boolean bool2 = Boolean.FALSE;
                oz3.d(obj6, bool2);
                if (obj6 != null) {
                    ef1Var = oz3.d(obj6, Boolean.FALSE) ? new ef1(ef1.j) : new ef1(hw4.b(((Integer) obj6).intValue()));
                } else {
                    ef1Var = null;
                }
                ef1Var.getClass();
                long j2 = ef1Var.a;
                Object obj7 = list3.get(1);
                hb6 hb6Var = ib6.x;
                oz3.d(obj7, bool2);
                p95 p95Var = obj7 != null ? (p95) hb6Var.V.n(obj7) : null;
                p95Var.getClass();
                long j3 = p95Var.a;
                Object obj8 = list3.get(2);
                Float f = obj8 != null ? (Float) obj8 : null;
                f.getClass();
                return new io6(j2, j3, f.floatValue());
            case 5:
                obj.getClass();
                return new z87(((Integer) obj).intValue());
            case 6:
                obj.getClass();
                List list4 = (List) obj;
                Object obj9 = list4.get(0);
                String str = obj9 != null ? (String) obj9 : null;
                str.getClass();
                Object obj10 = list4.get(1);
                e26 e26Var = ib6.i;
                if (!oz3.d(obj10, Boolean.FALSE) && obj10 != null) {
                    vc7Var2 = (vc7) ((z83) e26Var.W).n(obj10);
                }
                return new kd4(str, vc7Var2);
            case 7:
                obj.getClass();
                return new ja7(((Integer) obj).intValue());
            case 8:
                obj.getClass();
                return new qp3(((Integer) obj).intValue());
            case 9:
                obj.getClass();
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(list5.size());
                int size = list5.size();
                while (i < size) {
                    Object obj11 = list5.get(i);
                    mm mmVar2 = (oz3.d(obj11, Boolean.FALSE) || obj11 == null) ? null : (mm) ((z83) ib6.b.W).n(obj11);
                    mmVar2.getClass();
                    arrayList.add(mmVar2);
                    i++;
                }
                return arrayList;
            case 10:
                obj.getClass();
                return new j63(((Integer) obj).intValue());
            case 11:
                obj.getClass();
                return new k63(((Integer) obj).intValue());
            case 12:
                Boolean bool3 = Boolean.FALSE;
                if (oz3.d(obj, bool3)) {
                    return new kd7(kd7.c);
                }
                obj.getClass();
                List list6 = (List) obj;
                Object obj12 = list6.get(0);
                Float f2 = obj12 != null ? (Float) obj12 : null;
                f2.getClass();
                float fFloatValue = f2.floatValue();
                Object obj13 = list6.get(1);
                hb6 hb6Var2 = ib6.w;
                oz3.d(obj13, bool3);
                ld7 ld7Var = obj13 != null ? (ld7) hb6Var2.V.n(obj13) : null;
                ld7Var.getClass();
                return new kd7(jaa.g(fFloatValue, ld7Var.a));
            case 13:
                if (oz3.d(obj, 0)) {
                    return new ld7(8589934592L);
                }
                return oz3.d(obj, 1) ? new ld7(4294967296L) : new ld7(0L);
            case 14:
                if (oz3.d(obj, Boolean.FALSE)) {
                    return new p95(9205357640488583168L);
                }
                obj.getClass();
                List list7 = (List) obj;
                Object obj14 = list7.get(0);
                Float f3 = obj14 != null ? (Float) obj14 : null;
                f3.getClass();
                float fFloatValue2 = f3.floatValue();
                Object obj15 = list7.get(1);
                Float f4 = obj15 != null ? (Float) obj15 : null;
                f4.getClass();
                return new p95((((long) Float.floatToRawIntBits(fFloatValue2)) << 32) | (((long) Float.floatToRawIntBits(f4.floatValue())) & 4294967295L));
            case 15:
                obj.getClass();
                List list8 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list8.size());
                int size2 = list8.size();
                while (i < size2) {
                    Object obj16 = list8.get(i);
                    jf4 jf4Var = (oz3.d(obj16, Boolean.FALSE) || obj16 == null) ? null : (jf4) ((z83) ib6.z.W).n(obj16);
                    jf4Var.getClass();
                    arrayList2.add(jf4Var);
                    i++;
                }
                return new kf4(arrayList2);
            case 16:
                obj.getClass();
                String str2 = (String) obj;
                Locale localeForLanguageTag = Locale.forLanguageTag(str2);
                if (oz3.d(localeForLanguageTag.toLanguageTag(), "und")) {
                    System.err.println("The language tag " + str2 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new jf4(localeForLanguageTag);
            case 17:
                obj.getClass();
                List list9 = (List) obj;
                Object obj17 = list9.get(0);
                String str3 = obj17 != null ? (String) obj17 : null;
                str3.getClass();
                Object obj18 = list9.get(1);
                e26 e26Var2 = ib6.i;
                if (!oz3.d(obj18, Boolean.FALSE) && obj18 != null) {
                    vc7Var = (vc7) ((z83) e26Var2.W).n(obj18);
                }
                return new jd4(str3, vc7Var);
            case 18:
                obj.getClass();
                List list10 = (List) obj;
                Object obj19 = list10.get(0);
                float f5 = yc4.b;
                hb6 hb6Var3 = ib6.B;
                Boolean bool4 = Boolean.FALSE;
                oz3.d(obj19, bool4);
                yc4 yc4Var = obj19 != null ? (yc4) hb6Var3.V.n(obj19) : null;
                yc4Var.getClass();
                float f6 = yc4Var.a;
                Object obj20 = list10.get(1);
                hb6 hb6Var4 = ib6.C;
                oz3.d(obj20, bool4);
                ad4 ad4Var = obj20 != null ? (ad4) hb6Var4.V.n(obj20) : null;
                ad4Var.getClass();
                int i3 = ad4Var.a;
                Object obj21 = list10.get(2);
                hb6 hb6Var5 = ib6.D;
                oz3.d(obj21, bool4);
                zc4 zc4Var = obj21 != null ? (zc4) hb6Var5.V.n(obj21) : null;
                zc4Var.getClass();
                return new bd4(f6, i3, zc4Var.a);
            case 19:
                obj.getClass();
                float fFloatValue3 = ((Float) obj).floatValue();
                yc4.a(fFloatValue3);
                return new yc4(fFloatValue3);
            case 20:
                obj.getClass();
                return new ad4(((Integer) obj).intValue());
            case 21:
                obj.getClass();
                List list11 = (List) obj;
                Object obj22 = list11.get(0);
                pm pmVar = obj22 != null ? (pm) obj22 : null;
                pmVar.getClass();
                Object obj23 = list11.get(2);
                Integer num3 = obj23 != null ? (Integer) obj23 : null;
                num3.getClass();
                int iIntValue2 = num3.intValue();
                Object obj24 = list11.get(3);
                Integer num4 = obj24 != null ? (Integer) obj24 : null;
                num4.getClass();
                int iIntValue3 = num4.intValue();
                Object obj25 = list11.get(4);
                String str4 = obj25 != null ? (String) obj25 : null;
                str4.getClass();
                switch (pmVar.ordinal()) {
                    case 0:
                        Object obj26 = list11.get(1);
                        e26 e26Var3 = ib6.g;
                        if (!oz3.d(obj26, Boolean.FALSE) && obj26 != null) {
                            yh5Var = (yh5) ((z83) e26Var3.W).n(obj26);
                        }
                        yh5Var.getClass();
                        mmVar = new mm(yh5Var, iIntValue2, iIntValue3, str4);
                        break;
                    case 1:
                        Object obj27 = list11.get(1);
                        e26 e26Var4 = ib6.h;
                        if (!oz3.d(obj27, Boolean.FALSE) && obj27 != null) {
                            px6Var = (px6) ((z83) e26Var4.W).n(obj27);
                        }
                        px6Var.getClass();
                        mmVar = new mm(px6Var, iIntValue2, iIntValue3, str4);
                        break;
                    case 2:
                        Object obj28 = list11.get(1);
                        e26 e26Var5 = ib6.c;
                        if (!oz3.d(obj28, Boolean.FALSE) && obj28 != null) {
                            ts7Var = (ts7) ((z83) e26Var5.W).n(obj28);
                        }
                        ts7Var.getClass();
                        mmVar = new mm(ts7Var, iIntValue2, iIntValue3, str4);
                        break;
                    case 3:
                        Object obj29 = list11.get(1);
                        e26 e26Var6 = ib6.d;
                        if (!oz3.d(obj29, Boolean.FALSE) && obj29 != null) {
                            oo7Var = (oo7) ((z83) e26Var6.W).n(obj29);
                        }
                        oo7Var.getClass();
                        mmVar = new mm(oo7Var, iIntValue2, iIntValue3, str4);
                        break;
                    case 4:
                        Object obj30 = list11.get(1);
                        e26 e26Var7 = ib6.e;
                        if (!oz3.d(obj30, Boolean.FALSE) && obj30 != null) {
                            kd4Var = (kd4) ((z83) e26Var7.W).n(obj30);
                        }
                        kd4Var.getClass();
                        mmVar = new mm(kd4Var, iIntValue2, iIntValue3, str4);
                        break;
                    case 5:
                        Object obj31 = list11.get(1);
                        e26 e26Var8 = ib6.f;
                        if (!oz3.d(obj31, Boolean.FALSE) && obj31 != null) {
                            jd4Var = (jd4) ((z83) e26Var8.W).n(obj31);
                        }
                        jd4Var.getClass();
                        mmVar = new mm(jd4Var, iIntValue2, iIntValue3, str4);
                        break;
                    case 6:
                        Object obj32 = list11.get(1);
                        String str5 = obj32 != null ? (String) obj32 : null;
                        str5.getClass();
                        mmVar = new mm(new i27(str5), iIntValue2, iIntValue3, str4);
                        break;
                    default:
                        ev2.m();
                        return null;
                }
                return mmVar;
            case 22:
                obj.getClass();
                return new zc4(((Integer) obj).intValue());
            case 23:
                String str6 = obj != null ? (String) obj : null;
                str6.getClass();
                return new ts7(str6);
            case 24:
                String str7 = obj != null ? (String) obj : null;
                str7.getClass();
                return new oo7(str7);
            case 25:
                obj.getClass();
                List list12 = (List) obj;
                Object obj33 = list12.get(0);
                hb6 hb6Var6 = ib6.q;
                Boolean bool5 = Boolean.FALSE;
                oz3.d(obj33, bool5);
                z87 z87Var = obj33 != null ? (z87) hb6Var6.V.n(obj33) : null;
                z87Var.getClass();
                int i4 = z87Var.a;
                Object obj34 = list12.get(1);
                hb6 hb6Var7 = ib6.r;
                oz3.d(obj34, bool5);
                ja7 ja7Var = obj34 != null ? (ja7) hb6Var7.V.n(obj34) : null;
                ja7Var.getClass();
                int i5 = ja7Var.a;
                Object obj35 = list12.get(2);
                ld7[] ld7VarArr2 = kd7.b;
                hb6 hb6Var8 = ib6.v;
                oz3.d(obj35, bool5);
                kd7 kd7Var3 = obj35 != null ? (kd7) hb6Var8.V.n(obj35) : null;
                kd7Var3.getClass();
                long j4 = kd7Var3.a;
                Object obj36 = list12.get(3);
                ec7 ec7Var = ec7.c;
                ec7 ec7Var2 = (oz3.d(obj36, bool5) || obj36 == null) ? null : (ec7) ((z83) ib6.l.W).n(obj36);
                Object obj37 = list12.get(4);
                cm5 cm5Var = (oz3.d(obj37, bool5) || obj37 == null) ? null : (cm5) ((z83) uj9.a.W).n(obj37);
                Object obj38 = list12.get(5);
                bd4 bd4Var = bd4.d;
                bd4 bd4Var2 = (oz3.d(obj38, bool5) || obj38 == null) ? null : (bd4) ((z83) ib6.A.W).n(obj38);
                Object obj39 = list12.get(6);
                vc4 vc4Var = (oz3.d(obj39, bool5) || obj39 == null) ? null : (vc4) ((z83) uj9.c.W).n(obj39);
                vc4Var.getClass();
                int i6 = vc4Var.a;
                Object obj40 = list12.get(7);
                hb6 hb6Var9 = ib6.s;
                oz3.d(obj40, bool5);
                qp3 qp3Var = obj40 != null ? (qp3) hb6Var9.V.n(obj40) : null;
                qp3Var.getClass();
                int i7 = qp3Var.a;
                Object obj41 = list12.get(8);
                boolean zD = oz3.d(obj41, bool5);
                e26 e26Var9 = uj9.d;
                if (!zD && obj41 != null) {
                    yc7Var = (yc7) ((z83) e26Var9.W).n(obj41);
                }
                return new yh5(i4, i5, j4, ec7Var2, cm5Var, bd4Var2, i6, i7, yc7Var);
            case 26:
                obj.getClass();
                List list13 = (List) obj;
                Object obj42 = list13.get(0);
                int i8 = ef1.k;
                Boolean bool6 = Boolean.FALSE;
                oz3.d(obj42, bool6);
                if (obj42 != null) {
                    ef1Var2 = obj42.equals(bool6) ? new ef1(ef1.j) : new ef1(hw4.b(((Integer) obj42).intValue()));
                } else {
                    ef1Var2 = null;
                }
                ef1Var2.getClass();
                long j5 = ef1Var2.a;
                Object obj43 = list13.get(1);
                ld7[] ld7VarArr3 = kd7.b;
                z83 z83Var2 = ib6.v.V;
                oz3.d(obj43, bool6);
                kd7 kd7Var4 = obj43 != null ? (kd7) z83Var2.n(obj43) : null;
                kd7Var4.getClass();
                long j6 = kd7Var4.a;
                Object obj44 = list13.get(2);
                n63 n63Var = n63.V;
                n63 n63Var2 = (oz3.d(obj44, bool6) || obj44 == null) ? null : (n63) ((z83) ib6.m.W).n(obj44);
                Object obj45 = list13.get(3);
                j63 j63Var = (oz3.d(obj45, bool6) || obj45 == null) ? null : (j63) ((z83) ib6.t.W).n(obj45);
                Object obj46 = list13.get(4);
                k63 k63Var = (oz3.d(obj46, bool6) || obj46 == null) ? null : (k63) ((z83) ib6.u.W).n(obj46);
                Object obj47 = list13.get(6);
                String str8 = obj47 != null ? (String) obj47 : null;
                Object obj48 = list13.get(7);
                oz3.d(obj48, bool6);
                kd7 kd7Var5 = obj48 != null ? (kd7) z83Var2.n(obj48) : null;
                kd7Var5.getClass();
                long j7 = kd7Var5.a;
                Object obj49 = list13.get(8);
                v10 v10Var = (oz3.d(obj49, bool6) || obj49 == null) ? null : (v10) ((z83) ib6.n.W).n(obj49);
                Object obj50 = list13.get(9);
                dc7 dc7Var = (oz3.d(obj50, bool6) || obj50 == null) ? null : (dc7) ((z83) ib6.k.W).n(obj50);
                Object obj51 = list13.get(10);
                kf4 kf4Var = kf4.W;
                kf4 kf4Var2 = (oz3.d(obj51, bool6) || obj51 == null) ? null : (kf4) ((z83) ib6.y.W).n(obj51);
                Object obj52 = list13.get(11);
                oz3.d(obj52, bool6);
                if (obj52 != null) {
                    ef1Var3 = obj52.equals(bool6) ? new ef1(ef1.j) : new ef1(hw4.b(((Integer) obj52).intValue()));
                } else {
                    ef1Var3 = null;
                }
                ef1Var3.getClass();
                long j8 = ef1Var3.a;
                Object obj53 = list13.get(12);
                ga7 ga7Var = (oz3.d(obj53, bool6) || obj53 == null) ? null : (ga7) ((z83) ib6.j.W).n(obj53);
                Object obj54 = list13.get(13);
                io6 io6Var2 = io6.d;
                e26 e26Var10 = ib6.o;
                if (!oz3.d(obj54, bool6) && obj54 != null) {
                    io6Var = (io6) ((z83) e26Var10.W).n(obj54);
                }
                return new px6(j5, j6, n63Var2, j63Var, k63Var, (n53) null, str8, j7, v10Var, dc7Var, kf4Var2, j8, ga7Var, io6Var, 49184);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                obj.getClass();
                List list14 = (List) obj;
                Object obj55 = list14.get(0);
                Boolean bool7 = obj55 != null ? (Boolean) obj55 : null;
                bool7.getClass();
                boolean zBooleanValue = bool7.booleanValue();
                Object obj56 = list14.get(1);
                boolean zD2 = oz3.d(obj56, Boolean.FALSE);
                e26 e26Var11 = uj9.b;
                if (!zD2 && obj56 != null) {
                    wq2Var = (wq2) ((z83) e26Var11.W).n(obj56);
                }
                wq2Var.getClass();
                return new cm5(wq2Var.a, zBooleanValue);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return new wq2(((Integer) obj).intValue());
            default:
                obj.getClass();
                return new vc4(((Integer) obj).intValue());
        }
    }
}
