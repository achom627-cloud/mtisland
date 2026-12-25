package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x06 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ x06(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw uq1.g(obj2);
            case 1:
                return x19.a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 2:
                return x19.a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 3:
                String str = ((oq3) obj).a;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((oq3) obj2).a.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 4:
                Iterator it = ((sk0) obj).b.iterator();
                if (it.hasNext()) {
                    Integer numValueOf = Integer.valueOf(df1.K(t17.h0, ((s17) it.next()).h));
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(df1.K(t17.h0, ((s17) it.next()).h));
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    Iterator it2 = ((sk0) obj2).b.iterator();
                    if (it2.hasNext()) {
                        Integer numValueOf3 = Integer.valueOf(df1.K(t17.h0, ((s17) it2.next()).h));
                        while (it2.hasNext()) {
                            Integer numValueOf4 = Integer.valueOf(df1.K(t17.h0, ((s17) it2.next()).h));
                            if (numValueOf3.compareTo(numValueOf4) < 0) {
                                numValueOf3 = numValueOf4;
                            }
                        }
                        return numValueOf.compareTo(numValueOf3);
                    }
                }
                e83.b();
                return 0;
            case 5:
                Iterator it3 = ((sk0) obj).b.iterator();
                if (it3.hasNext()) {
                    Integer numValueOf5 = Integer.valueOf(t17.j0.indexOf(new p17(((s17) it3.next()).c)));
                    while (it3.hasNext()) {
                        Integer numValueOf6 = Integer.valueOf(t17.j0.indexOf(new p17(((s17) it3.next()).c)));
                        if (numValueOf5.compareTo(numValueOf6) < 0) {
                            numValueOf5 = numValueOf6;
                        }
                    }
                    Iterator it4 = ((sk0) obj2).b.iterator();
                    if (it4.hasNext()) {
                        Integer numValueOf7 = Integer.valueOf(t17.j0.indexOf(new p17(((s17) it4.next()).c)));
                        while (it4.hasNext()) {
                            Integer numValueOf8 = Integer.valueOf(t17.j0.indexOf(new p17(((s17) it4.next()).c)));
                            if (numValueOf7.compareTo(numValueOf8) < 0) {
                                numValueOf7 = numValueOf8;
                            }
                        }
                        return numValueOf5.compareTo(numValueOf7);
                    }
                }
                e83.b();
                return 0;
            case 6:
                return x19.a(((q77) obj).a, ((q77) obj2).a);
            case 7:
                return x19.a(((s77) obj).a, ((s77) obj2).a);
            case 8:
                String str2 = ((sx7) obj).b;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str2.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((sx7) obj2).b.toLowerCase(locale2);
                lowerCase4.getClass();
                return lowerCase3.compareTo(lowerCase4);
            case 9:
                String str3 = ((sx7) obj).b;
                Locale locale3 = Locale.ROOT;
                String lowerCase5 = str3.toLowerCase(locale3);
                lowerCase5.getClass();
                String lowerCase6 = ((sx7) obj2).b.toLowerCase(locale3);
                lowerCase6.getClass();
                return lowerCase5.compareTo(lowerCase6);
            default:
                return x19.a(((w08) obj).a, ((w08) obj2).a);
        }
    }
}
