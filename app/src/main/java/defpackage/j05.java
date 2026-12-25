package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j05 {
    public static final /* synthetic */ int Y = 0;
    public final String U;
    public final xn V;
    public m05 W;
    public final hy6 X;

    static {
        new LinkedHashMap();
    }

    public j05(s15 s15Var) {
        s15Var.getClass();
        LinkedHashMap linkedHashMap = t15.b;
        this.U = k39.a(s15Var.getClass());
        xn xnVar = new xn();
        xnVar.b = this;
        xnVar.c = new ArrayList();
        xnVar.d = new LinkedHashMap();
        this.V = xnVar;
        this.X = new hy6(0);
    }

    public final Bundle b(Bundle bundle) {
        Object obj;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.V.d;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            sz4 sz4Var = (sz4) entry.getValue();
            sz4Var.getClass();
            str.getClass();
            if (sz4Var.b && (obj = sz4Var.c) != null) {
                sz4Var.a.e(bundleA, str, obj);
            }
        }
        if (bundle != null) {
            bundleA.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                sz4 sz4Var2 = (sz4) entry2.getValue();
                sz4Var2.getClass();
                f15 f15Var = sz4Var2.a;
                str2.getClass();
                if (!bundleA.containsKey(str2) || !zz9.e(str2, bundleA)) {
                    try {
                        f15Var.a(str2, bundleA);
                    } catch (IllegalStateException unused) {
                    }
                }
                e83.q(uq1.n("Wrong argument type for '", str2, "' in argument savedState. "), f15Var.b(), " expected.");
                return null;
            }
        }
        return bundleA;
    }

    public final Map c() {
        return xl4.j((LinkedHashMap) this.V.d);
    }

    public i05 e(uu4 uu4Var) {
        boolean zC;
        p26 p26Var;
        hm4 hm4VarB;
        xn xnVar = this.V;
        LinkedHashMap linkedHashMap = (LinkedHashMap) xnVar.d;
        Uri uri = (Uri) uu4Var.V;
        ArrayList arrayList = (ArrayList) xnVar.c;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        i05 i05Var = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h05 h05Var = (h05) obj;
            h05Var.getClass();
            g77 g77Var = h05Var.d;
            if (((p26) g77Var.getValue()) == null) {
                zC = true;
            } else if (uri == null) {
                zC = false;
            } else {
                p26 p26Var2 = (p26) g77Var.getValue();
                p26Var2.getClass();
                zC = p26Var2.c(uri.toString());
            }
            if (zC) {
                Bundle bundleD = uri != null ? h05Var.d(uri, linkedHashMap) : null;
                int iB = h05Var.b(uri);
                String str = (String) uu4Var.W;
                boolean z = str != null && str.equals(null);
                if (bundleD == null) {
                    if (z) {
                        linkedHashMap.getClass();
                        Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
                        if (uri != null && (p26Var = (p26) g77Var.getValue()) != null && (hm4VarB = p26Var.b(uri.toString())) != null) {
                            h05Var.e(hm4VarB, bundleA, linkedHashMap);
                            if (((Boolean) h05Var.e.getValue()).booleanValue()) {
                                h05Var.f(uri, bundleA, linkedHashMap);
                            }
                        }
                        if (o19.c(linkedHashMap, new f05(1, bundleA)).isEmpty()) {
                        }
                    }
                }
                i05 i05Var2 = new i05((j05) xnVar.b, bundleD, h05Var.l, iB, z);
                if (i05Var == null || i05Var2.compareTo(i05Var) > 0) {
                    i05Var = i05Var2;
                }
            }
        }
        return i05Var;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this != obj) {
            if (obj != null && (obj instanceof j05)) {
                xn xnVar = this.V;
                ArrayList arrayList = (ArrayList) xnVar.c;
                j05 j05Var = (j05) obj;
                hy6 hy6Var = j05Var.X;
                xn xnVar2 = j05Var.V;
                boolean zD = oz3.d(arrayList, (ArrayList) xnVar2.c);
                hy6 hy6Var2 = this.X;
                if (hy6Var2.e() != hy6Var.e()) {
                    z = false;
                    break;
                }
                Iterator it = ((hn1) nl6.b(new iy6(hy6Var2))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!oz3.d(hy6Var2.b(iIntValue), hy6Var.b(iIntValue))) {
                        z = false;
                        break;
                    }
                }
                if (c().size() != j05Var.c().size()) {
                    z2 = false;
                    break;
                }
                Set setEntrySet = c().entrySet();
                setEntrySet.getClass();
                Iterator it2 = setEntrySet.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!j05Var.c().containsKey(entry.getKey()) || !oz3.d(j05Var.c().get(entry.getKey()), entry.getValue())) {
                        z2 = false;
                        break;
                    }
                }
                if (xnVar.a != xnVar2.a || !oz3.d((String) xnVar.e, (String) xnVar2.e) || !zD || !z || !z2) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        xn xnVar = this.V;
        int i = xnVar.a * 31;
        String str = (String) xnVar.e;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        ArrayList arrayList = (ArrayList) xnVar.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            iHashCode = (((h05) obj).a.hashCode() + (iHashCode * 31)) * 961;
        }
        hy6 hy6Var = this.X;
        hy6Var.getClass();
        if (hy6Var.e() > 0) {
            hy6Var.f(0).getClass();
            e83.s();
            return 0;
        }
        for (String str2 : c().keySet()) {
            int iF = kq5.f(iHashCode * 31, 31, str2);
            Object obj2 = c().get(str2);
            iHashCode = iF + (obj2 != null ? obj2.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(0x");
        xn xnVar = this.V;
        xnVar.getClass();
        sb.append(Integer.toHexString(xnVar.a));
        sb.append(")");
        String str = (String) xnVar.e;
        if (str != null && !r27.G(str)) {
            sb.append(" route=");
            sb.append((String) xnVar.e);
        }
        return sb.toString();
    }
}
