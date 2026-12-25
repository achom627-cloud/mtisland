package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class up0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ up0(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0248  */
    /* JADX WARN: Code duplicated, block: B:113:0x0265  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x83
    public final Object c() {
        List listU;
        iv6 iv6VarE;
        ra6 ra6VarA;
        ra6 ra6VarA2;
        int i = this.U;
        char c = 1;
        int i2 = 0;
        b95 b95Var = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        mm7 mm7Var = mm7.a;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                ug5 ug5Var = (ug5) obj;
                return Boolean.valueOf((((List) obj2).size() <= 1 || ug5Var.c() || ug5Var.k.b()) ? false : true);
            case 1:
                dt7 dt7Var = (dt7) obj;
                if (((Boolean) ((qz6) obj2).getValue()).booleanValue()) {
                    dt7Var.i(et7.b0);
                }
                return mm7Var;
            case 2:
                return new ht6((((long) Float.floatToRawIntBits(((fi5) obj2).i())) << 32) | (((long) Float.floatToRawIntBits(((fi5) obj).i())) & 4294967295L));
            case 3:
                f26 f26Var = (f26) obj2;
                x83 x83Var = (x83) obj;
                if (!f26Var.U) {
                    f26Var.U = true;
                    x83Var.c();
                }
                return mm7Var;
            case 4:
                ((z83) obj2).n((h21) obj);
                return mm7Var;
            case 5:
                ((z83) obj2).n((ow5) obj);
                return mm7Var;
            case 6:
                ((z83) obj2).n((uu6) obj);
                return mm7Var;
            case 7:
                ((z83) obj2).n((ev6) obj);
                return mm7Var;
            case 8:
                ((z83) obj2).n((dv6) obj);
                return mm7Var;
            case 9:
                k81 k81Var = (k81) obj;
                Integer numA = xq7.A((q05) obj2);
                if (numA != null) {
                    xq7.I(k81Var, new e10((Object) k81Var, numA.intValue(), (rp1) (objArr == true ? 1 : 0), 6));
                }
                return mm7Var;
            case 10:
                ((z83) obj2).n((w76) obj);
                return mm7Var;
            case 11:
                ((k81) obj2).e((lp0) obj);
                return mm7Var;
            case 12:
                return qz8.k(new ch5((bz2) obj2, (pb1) obj));
            case 13:
                ra3 ra3Var = ((gl1) obj2).U;
                jv6 jv6Var = ra3Var.c;
                iv6 iv6VarE2 = jv6Var.e();
                int i3 = 0;
                while (true) {
                    try {
                        if (i3 < jv6Var.V) {
                            if (iv6VarE2.l(i3)) {
                                Object objN = iv6VarE2.n(i3);
                                if (objN != obj) {
                                    va3 va3Var = objN instanceof va3 ? (va3) objN : null;
                                    if ((va3Var != null ? va3Var.a : null) == obj) {
                                    }
                                }
                                b95 b95Var2 = new b95(i3, null);
                                iv6VarE2.c();
                                b95Var = b95Var2;
                                if (b95Var != null) {
                                    int i4 = b95Var.a;
                                    Integer num = b95Var.b;
                                    iv6VarE = jv6Var.e();
                                    try {
                                        ArrayList arrayListF = r29.f(iv6VarE, i4, num);
                                        iv6VarE.c();
                                        listU = df1.U(arrayListF, ra3Var.H());
                                    } catch (Throwable th) {
                                        iv6VarE.c();
                                        throw th;
                                    }
                                } else {
                                    listU = kr2.U;
                                }
                                return new nk1(listU, ra3Var.C);
                            }
                            int[] iArr = iv6VarE2.b;
                            int i5 = i3 + 1;
                            int iB = (i5 < iv6VarE2.c ? iArr[(i5 * 5) + 4] : iv6VarE2.e) - lv6.b(iArr, i3);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= iB) {
                                    i3 = i5;
                                } else {
                                    Object objH = iv6VarE2.h(i3, i6);
                                    if (objH != obj) {
                                        va3 va3Var2 = objH instanceof va3 ? (va3) objH : null;
                                        if ((va3Var2 != null ? va3Var2.a : null) != obj) {
                                            i6++;
                                        }
                                    }
                                    b95Var = new b95(i3, Integer.valueOf(i6));
                                }
                            }
                        }
                        iv6VarE2.c();
                        if (b95Var != null) {
                            int i7 = b95Var.a;
                            Integer num2 = b95Var.b;
                            iv6VarE = jv6Var.e();
                            ArrayList arrayListF2 = r29.f(iv6VarE, i7, num2);
                            iv6VarE.c();
                            listU = df1.U(arrayListF2, ra3Var.H());
                        } else {
                            listU = kr2.U;
                        }
                        return new nk1(listU, ra3Var.C);
                    } catch (Throwable th2) {
                        iv6VarE2.c();
                        throw th2;
                    }
                }
            case 14:
                q05 q05Var = (q05) obj2;
                xr1 xr1Var = (xr1) obj;
                i07 i07Var = xq7.a;
                q05Var.getClass();
                b05 b05Var = q05Var.b;
                uz4 uz4VarG = b05Var.g();
                String str = (uz4VarG == null || (ra6VarA2 = uz4VarG.a()) == null) ? null : (String) ra6VarA2.b("ICON_EXTRA");
                uz4 uz4VarG2 = b05Var.g();
                Integer num3 = (uz4VarG2 == null || (ra6VarA = uz4VarG2.a()) == null) ? null : (Integer) ra6VarA.b("ICON_TYPE_EXTRA");
                if (str != null && num3 != null) {
                    xq7.I(xr1Var, new ou0(num3.intValue(), (rp1) null, xr1Var, str));
                }
                return mm7Var;
            case 15:
                Boolean bool = Boolean.FALSE;
                ((oy4) obj2).setValue(bool);
                ((z83) obj).n(bool);
                return mm7Var;
            case 16:
                Context context = (Context) obj;
                String str2 = aj5.V;
                context.getClass();
                String absolutePath = new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(((d82) obj2).a)).getAbsolutePath();
                absolutePath.getClass();
                return sv4.l(absolutePath, false);
            case 17:
                return new lx3(h6a.e(((q97) obj2).i((c64) ((x83) obj).c())));
            case 18:
                ((w97) obj2).d.n((ca7) obj);
                return mm7Var;
            case 19:
                ((od2) obj2).f((uz4) obj, false);
                return mm7Var;
            case 20:
                return Float.valueOf(((dc2) obj2).C(((ch2) ((x83) ((oy4) obj).getValue()).c()).U));
            case 21:
                w41 w41Var = (w41) obj2;
                String str3 = (String) obj;
                ji5 ji5Var = w41Var.i;
                if (ji5Var.getValue() == null) {
                    ji5Var.setValue(str3);
                    w41Var.j.setValue(Boolean.TRUE);
                    w41Var.k.k(0.0f);
                    w41Var.o = 0.0f;
                    w41Var.p = false;
                    w41Var.r = t7a.e(w41Var.b, null, null, new v41(w41Var, null), 3);
                }
                return mm7Var;
            case 22:
                k21 k21Var = ((y31) obj).a;
                ((n93) obj2).k(k21Var.c, Long.valueOf(k21Var.a));
                return mm7Var;
            case 23:
                long j = ((y31) obj).a.a;
                tz6 tz6Var = ((sl2) obj2).l;
                Long lValueOf = Long.valueOf(j);
                tz6Var.getClass();
                tz6Var.l(null, lValueOf);
                return mm7Var;
            case 24:
                eo2 eo2Var = (eo2) obj;
                if (((Boolean) ((qz6) obj2).getValue()).booleanValue()) {
                    xq7.I(eo2Var, new co2(eo2Var, objArr3 == true ? 1 : 0, i2));
                } else {
                    xq7.I(eo2Var, new co2(eo2Var, objArr2 == true ? 1 : 0, c == true ? 1 : 0));
                }
                return mm7Var;
            case 25:
                zo2 zo2Var = (zo2) obj;
                Integer numA2 = xq7.A((q05) obj2);
                if (numA2 != null) {
                    xq7.I(zo2Var, new wo2(zo2Var, numA2.intValue(), (rp1) null));
                }
                return mm7Var;
            case 26:
                ln2 ln2Var = (ln2) obj;
                Integer numA3 = xq7.A((q05) obj2);
                if (numA3 != null) {
                    xq7.I(ln2Var, new kn2(ln2Var, numA3.intValue(), (rp1) null));
                }
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                Enum[] enumArr = ((gt2) obj2).a;
                dt2 dt2Var = new dt2((String) obj, enumArr.length);
                for (Enum r0 : enumArr) {
                    dt2Var.l(r0.name(), false);
                }
                return dt2Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                rv2 rv2Var = (rv2) obj2;
                Context context2 = (Context) obj;
                if (rv2Var != null) {
                    i07 i07Var2 = xq7.a;
                    context2.getClass();
                    Intent intent = new Intent("mtcapsule.action.testevent");
                    intent.putExtra("notification_type", rv2Var.ordinal());
                    context2.sendBroadcast(intent);
                }
                return mm7Var;
            default:
                av2 av2Var = (av2) obj;
                Integer numA4 = xq7.A((q05) obj2);
                if (numA4 != null) {
                    xq7.I(av2Var, new uu2(av2Var, numA4.intValue(), (rp1) null));
                }
                return mm7Var;
        }
    }
}
