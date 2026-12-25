package defpackage;

import android.util.Size;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e53 implements Comparator {
    public static final e53 b = new e53(0);
    public static final e53 c = new e53(1);
    public static final e53 d = new e53(2);
    public static final e53 e = new e53(3);
    public static final e53 f = new e53(4);
    public static final /* synthetic */ e53 g = new e53(5);
    public final /* synthetic */ int a;

    public /* synthetic */ e53(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2 = 4;
        switch (this.a) {
            case 0:
                b53 b53Var = (b53) obj;
                b53 b53Var2 = (b53) obj2;
                if (l0a.d(b53Var) && l0a.d(b53Var2)) {
                    u64 u64VarH = x99.h(b53Var);
                    u64 u64VarH2 = x99.h(b53Var2);
                    if (!oz3.d(u64VarH, u64VarH2)) {
                        Object[] objArr = new u64[16];
                        int i3 = 0;
                        while (u64VarH != null) {
                            int i4 = i3 + 1;
                            if (objArr.length < i4) {
                                int length = objArr.length;
                                Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                System.arraycopy(objArr, 0, objArr2, 0, length);
                                objArr = objArr2;
                            }
                            if (i3 != 0) {
                                System.arraycopy(objArr, 0, objArr, 0 + 1, i3 + 0);
                            }
                            objArr[0] = u64VarH;
                            i3++;
                            u64VarH = u64VarH.u();
                        }
                        Object[] objArr3 = new u64[16];
                        int i5 = 0;
                        while (u64VarH2 != null) {
                            int i6 = i5 + 1;
                            if (objArr3.length < i6) {
                                int length2 = objArr3.length;
                                Object[] objArr4 = new Object[Math.max(i6, length2 * 2)];
                                System.arraycopy(objArr3, 0, objArr4, 0, length2);
                                objArr3 = objArr4;
                            }
                            if (i5 != 0) {
                                System.arraycopy(objArr3, 0, objArr3, 0 + 1, i5 + 0);
                            }
                            objArr3[0] = u64VarH2;
                            i5++;
                            u64VarH2 = u64VarH2.u();
                        }
                        int iMin = Math.min(i3 - 1, i5 - 1);
                        if (iMin >= 0) {
                            int i7 = 0;
                            while (oz3.d(objArr[i7], objArr3[i7])) {
                                if (i7 != iMin) {
                                    i7++;
                                }
                            }
                            return oz3.e(((u64) objArr[i7]).v(), ((u64) objArr3[i7]).v());
                        }
                        ev2.r("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (l0a.d(b53Var)) {
                        return -1;
                    }
                    if (l0a.d(b53Var2)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                x16 x16VarH = ((sk6) obj).h();
                x16 x16VarH2 = ((sk6) obj2).h();
                int iCompare = Float.compare(x16VarH.a, x16VarH2.a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(x16VarH.b, x16VarH2.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(x16VarH.d, x16VarH2.d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(x16VarH.c, x16VarH2.c);
            case 2:
                u64 u64Var = (u64) obj;
                u64 u64Var2 = (u64) obj2;
                int iE = oz3.e(u64Var2.j0, u64Var.j0);
                return iE != 0 ? iE : oz3.e(u64Var.hashCode(), u64Var2.hashCode());
            case 3:
                x16 x16VarH3 = ((sk6) obj).h();
                x16 x16VarH4 = ((sk6) obj2).h();
                int iCompare4 = Float.compare(x16VarH4.c, x16VarH3.c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(x16VarH3.b, x16VarH4.b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(x16VarH3.d, x16VarH4.d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(x16VarH4.a, x16VarH3.a);
            case 4:
                ch5 ch5Var = (ch5) obj;
                ch5 ch5Var2 = (ch5) obj2;
                int iCompare7 = Float.compare(((x16) ch5Var.U).b, ((x16) ch5Var2.U).b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((x16) ch5Var.U).d, ((x16) ch5Var2.U).d);
            case 5:
                my2 my2Var = (my2) obj;
                my2 my2Var2 = (my2) obj2;
                return !my2Var.U.equals(my2Var2.U) ? my2Var.U.compareTo(my2Var2.U) : (my2Var.a() > my2Var2.a() ? 1 : (my2Var.a() == my2Var2.a() ? 0 : -1));
            case 6:
                String str = ((oq3) obj).a;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((oq3) obj2).a.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 7:
                return Integer.valueOf(((mm) obj).b).compareTo(Integer.valueOf(((mm) obj2).b));
            case 8:
                return Integer.valueOf(((mm) obj).b).compareTo(Integer.valueOf(((mm) obj2).b));
            case 9:
                return String.CASE_INSENSITIVE_ORDER.compare(((oq3) obj).a, ((oq3) obj2).a);
            case 10:
                ev5 ev5VarA = ((hv5) obj).a();
                Long lValueOf = ev5VarA != null ? Long.valueOf(ev5VarA.b) : null;
                ev5 ev5VarA2 = ((hv5) obj2).a();
                return x19.a(lValueOf, ev5VarA2 != null ? Long.valueOf(ev5VarA2.b) : null);
            case 11:
                return Boolean.valueOf(taa.h(((dm1) obj).c)).compareTo(Boolean.valueOf(taa.h(((dm1) obj2).c)));
            case 12:
                String str2 = ((oq3) obj).a;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str2.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((oq3) obj2).a.toLowerCase(locale2);
                lowerCase4.getClass();
                return lowerCase3.compareTo(lowerCase4);
            case 13:
                String str3 = ((oq3) obj).a;
                Locale locale3 = Locale.ROOT;
                String lowerCase5 = str3.toLowerCase(locale3);
                lowerCase5.getClass();
                String lowerCase6 = ((oq3) obj2).a.toLowerCase(locale3);
                lowerCase6.getClass();
                return lowerCase5.compareTo(lowerCase6);
            case 14:
                String str4 = ((oq3) obj).a;
                Locale locale4 = Locale.ROOT;
                String lowerCase7 = str4.toLowerCase(locale4);
                lowerCase7.getClass();
                String lowerCase8 = ((oq3) obj2).a.toLowerCase(locale4);
                lowerCase8.getClass();
                return lowerCase7.compareTo(lowerCase8);
            case 15:
                String str5 = (String) obj;
                String str6 = (String) obj2;
                str5.getClass();
                str6.getClass();
                int iMin2 = Math.min(str5.length(), str6.length());
                while (i2 < iMin2) {
                    char cCharAt = str5.charAt(i2);
                    char cCharAt2 = str6.charAt(i2);
                    if (cCharAt != cCharAt2) {
                        if (oz3.e(cCharAt, cCharAt2) < 0) {
                            return -1;
                        }
                        return 1;
                    }
                    i2++;
                }
                int length3 = str5.length();
                int length4 = str6.length();
                if (length3 == length4) {
                    return 0;
                }
                if (length3 < length4) {
                    return -1;
                }
                return 1;
            case 16:
                return ((jf1) obj2).b() - ((jf1) obj).b();
            case 17:
                return Long.valueOf(((gf1) obj).a).compareTo(Long.valueOf(((gf1) obj2).a));
            case 18:
                return Long.valueOf(((hf1) obj).a).compareTo(Long.valueOf(((hf1) obj2).a));
            case 19:
                return x19.a((String) ((ch5) obj).U, (String) ((ch5) obj2).U);
            case 20:
                u64 u64Var3 = (u64) obj;
                u64 u64Var4 = (u64) obj2;
                int iE2 = oz3.e(u64Var3.j0, u64Var4.j0);
                return iE2 != 0 ? iE2 : oz3.e(u64Var3.hashCode(), u64Var4.hashCode());
            case 21:
                return Float.valueOf(((pf2) obj).a).compareTo(Float.valueOf(((pf2) obj2).a));
            case 22:
                int iOrdinal = ((xc3) obj).b.ordinal();
                if (iOrdinal == 0) {
                    i = 0;
                } else if (iOrdinal == 1) {
                    i = 1;
                } else if (iOrdinal == 2) {
                    i = 4;
                } else if (iOrdinal != 4) {
                    i = iOrdinal != 5 ? 5 : 3;
                } else {
                    i = 2;
                }
                Integer numValueOf = Integer.valueOf(i);
                int iOrdinal2 = ((xc3) obj2).b.ordinal();
                if (iOrdinal2 == 0) {
                    i2 = 0;
                } else if (iOrdinal2 == 1) {
                    i2 = 1;
                } else if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 4) {
                        i2 = iOrdinal2 != 5 ? 5 : 3;
                    } else {
                        i2 = 2;
                    }
                }
                return numValueOf.compareTo(Integer.valueOf(i2));
            case 23:
                return ((nz6) obj).d - ((nz6) obj2).d;
            case 24:
                Charset charset = (Charset) obj;
                charset.getClass();
                String strName = charset.name();
                strName.getClass();
                Charset charset2 = (Charset) obj2;
                charset2.getClass();
                String strName2 = charset2.name();
                strName2.getClass();
                return strName.compareTo(strName2);
            case 25:
                return x19.a((Float) ((ch5) obj2).V, (Float) ((ch5) obj).V);
            case 26:
                return Integer.valueOf(((k21) obj).b).compareTo(Integer.valueOf(((k21) obj2).b));
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.valueOf(((long) size.getWidth()) * ((long) size.getHeight())).compareTo(Long.valueOf(((long) size2.getWidth()) * ((long) size2.getHeight())));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return Integer.valueOf(((xc3) obj).b.ordinal()).compareTo(Integer.valueOf(((xc3) obj2).b.ordinal()));
            default:
                ((ja5) obj2).getClass();
                Integer num = 2;
                ((ja5) obj).getClass();
                return num.compareTo(num);
        }
    }
}
