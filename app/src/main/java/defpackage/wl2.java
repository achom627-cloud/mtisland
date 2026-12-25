package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wl2 {
    public static final LinkedHashMap a;
    public static final LinkedHashMap b;

    static {
        ul2 ul2Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        b = linkedHashMap2;
        ul2 ul2Var2 = ul2.d;
        linkedHashMap.put(1L, ul2Var2);
        linkedHashMap2.put(ul2Var2, qz8.k(1L));
        linkedHashMap.put(2L, ul2.e);
        linkedHashMap2.put(linkedHashMap.get(2L), qz8.k(2L));
        ul2 ul2Var3 = ul2.f;
        linkedHashMap.put(4L, ul2Var3);
        linkedHashMap2.put(ul2Var3, qz8.k(4L));
        ul2 ul2Var4 = ul2.g;
        linkedHashMap.put(8L, ul2Var4);
        linkedHashMap2.put(ul2Var4, qz8.k(8L));
        List listL = qz8.l(64L, 128L, 16L, 32L);
        Iterator it = listL.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ul2Var = ul2.h;
            if (!zHasNext) {
                break;
            }
            a.put(Long.valueOf(((Number) it.next()).longValue()), ul2Var);
        }
        b.put(ul2Var, listL);
        List listL2 = qz8.l(1024L, 2048L, 256L, 512L);
        Iterator it2 = listL2.iterator();
        while (true) {
            boolean zHasNext2 = it2.hasNext();
            ul2 ul2Var5 = ul2.i;
            if (!zHasNext2) {
                b.put(ul2Var5, listL2);
                return;
            } else {
                a.put(Long.valueOf(((Number) it2.next()).longValue()), ul2Var5);
            }
        }
    }

    public static Long a(ul2 ul2Var, DynamicRangeProfiles dynamicRangeProfiles) {
        ul2Var.getClass();
        dynamicRangeProfiles.getClass();
        List list = (List) b.get(ul2Var);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        supportedProfiles.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (supportedProfiles.contains(Long.valueOf(jLongValue))) {
                return Long.valueOf(jLongValue);
            }
        }
        return null;
    }
}
