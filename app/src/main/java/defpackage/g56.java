package defpackage;

import android.util.Rational;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g56 implements Comparator {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ g56(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2 = this.a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                Rational rational = (Rational) obj2;
                Rational rational2 = (Rational) obj3;
                float fFloatValue = ((Rational) obj).floatValue();
                float fFloatValue2 = rational2.floatValue();
                float f = fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
                float fFloatValue3 = rational.floatValue();
                float fFloatValue4 = rational2.floatValue();
                return Float.compare(fFloatValue3 > fFloatValue4 ? fFloatValue4 / fFloatValue3 : fFloatValue3 / fFloatValue4, f);
            case 1:
                int iCompare = ((Comparator) obj3).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                u64 u64Var = ((sk6) obj).c;
                u64 u64Var2 = ((sk6) obj2).c;
                return u64Var.x() == u64Var2.x() ? oz3.e(u64Var.v(), u64Var2.v()) : Float.compare(u64Var.x(), u64Var2.x());
            case 2:
                int iCompare2 = ((g56) obj3).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : Integer.valueOf(((sk6) obj).f).compareTo(Integer.valueOf(((sk6) obj2).f));
            case 3:
                ArrayList arrayList = ((t17) obj3).a0;
                Iterator it = ((r17) obj).l.iterator();
                if (it.hasNext()) {
                    Integer numValueOf = Integer.valueOf(arrayList.indexOf((sk0) it.next()));
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(arrayList.indexOf((sk0) it.next()));
                        if (numValueOf.compareTo(numValueOf2) > 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    Iterator it2 = ((r17) obj2).l.iterator();
                    if (it2.hasNext()) {
                        Integer numValueOf3 = Integer.valueOf(arrayList.indexOf((sk0) it2.next()));
                        while (it2.hasNext()) {
                            Integer numValueOf4 = Integer.valueOf(arrayList.indexOf((sk0) it2.next()));
                            if (numValueOf3.compareTo(numValueOf4) > 0) {
                                numValueOf3 = numValueOf4;
                            }
                        }
                        return numValueOf.compareTo(numValueOf3);
                    }
                }
                e83.b();
                return 0;
            case 4:
                String strK = xq7.K(((oq3) obj).a);
                String str = (String) obj3;
                if (oz3.d(strK, str)) {
                    i = 0;
                } else if (y27.t(strK, str, false)) {
                    i = 1;
                } else {
                    List listR = r27.R(strK, new String[]{" "});
                    if (listR.isEmpty()) {
                        i = 3;
                    } else {
                        Iterator it3 = listR.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                i = 3;
                            } else if (y27.t((String) it3.next(), str, false)) {
                                i = 2;
                            }
                        }
                    }
                }
                Integer numValueOf5 = Integer.valueOf(i);
                String strK2 = xq7.K(((oq3) obj2).a);
                if (!oz3.d(strK2, str)) {
                    if (y27.t(strK2, str, false)) {
                        i3 = 1;
                    } else {
                        List listR2 = r27.R(strK2, new String[]{" "});
                        if (listR2.isEmpty()) {
                            i3 = 3;
                        } else {
                            Iterator it4 = listR2.iterator();
                            while (it4.hasNext()) {
                                if (y27.t((String) it4.next(), str, false)) {
                                    i3 = 2;
                                }
                            }
                            i3 = 3;
                        }
                    }
                }
                return numValueOf5.compareTo(Integer.valueOf(i3));
            default:
                le8 le8Var = (le8) obj3;
                int iA = le8Var.a(obj) - le8Var.a(obj2);
                return iA != 0 ? iA : obj.getClass().getName().compareTo(obj2.getClass().getName());
        }
    }
}
