package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m8a {
    public static String a(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join("|", arrayList);
    }

    public static final boolean b(u64 u64Var) {
        if (u64Var.b0 == null) {
            return false;
        }
        u64 u64VarU = u64Var.u();
        return (u64VarU != null ? u64VarU.b0 : null) == null || u64Var.A0.b;
    }

    public static k35 c(k06 k06Var) throws EOFException {
        int i = Integer.parseInt(k06Var.W(Long.MAX_VALUE));
        long j = Long.parseLong(k06Var.W(Long.MAX_VALUE));
        long j2 = Long.parseLong(k06Var.W(Long.MAX_VALUE));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = Integer.parseInt(k06Var.W(Long.MAX_VALUE));
        for (int i3 = 0; i3 < i2; i3++) {
            String strW = k06Var.W(Long.MAX_VALUE);
            int iD = r27.D(strW, ':', 0, 6);
            if (iD == -1) {
                ev2.g("Unexpected header: ".concat(strW));
                return null;
            }
            String string = r27.Z(strW.substring(0, iD)).toString();
            String strSubstring = strW.substring(iD + 1);
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(strSubstring);
        }
        return new k35(i, j, j2, new h35(xl4.j(linkedHashMap)), null, null);
    }

    public static void d(k35 k35Var, i06 i06Var) {
        i06Var.h(k35Var.a);
        i06Var.writeByte(10);
        i06Var.h(k35Var.b);
        i06Var.writeByte(10);
        i06Var.h(k35Var.c);
        i06Var.writeByte(10);
        Set<Map.Entry> setEntrySet = k35Var.d.a.entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        i06Var.h(size);
        i06Var.writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            for (String str : (List) entry.getValue()) {
                i06Var.n0((String) entry.getKey());
                i06Var.n0(":");
                i06Var.n0(str);
                i06Var.writeByte(10);
            }
        }
    }
}
