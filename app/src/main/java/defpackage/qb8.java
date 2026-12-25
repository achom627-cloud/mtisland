package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qb8 {
    public static final qb8 c = new qb8(za8.a, false, new qb8(new ya8(), true, new qb8()));
    public final Map a;
    public final byte[] b;

    public qb8(ab8 ab8Var, boolean z, qb8 qb8Var) {
        String strZza = ab8Var.zza();
        c89.e("Comma is currently not allowed in message encoding", !strZza.contains(","));
        int size = qb8Var.a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(qb8Var.a.containsKey(ab8Var.zza()) ? size : size + 1);
        for (pb8 pb8Var : qb8Var.a.values()) {
            ab8 ab8Var2 = pb8Var.a;
            String strZza2 = ab8Var2.zza();
            if (!strZza2.equals(strZza)) {
                linkedHashMap.put(strZza2, new pb8(ab8Var2, pb8Var.b));
            }
        }
        linkedHashMap.put(strZza, new pb8(ab8Var, z));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.a = mapUnmodifiableMap;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((pb8) entry.getValue()).b) {
                hashSet.add((String) entry.getKey());
            }
        }
        Iterator it = Collections.unmodifiableSet(hashSet).iterator();
        StringBuilder sb = new StringBuilder();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) ",");
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
            this.b = sb.toString().getBytes(Charset.forName("US-ASCII"));
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    private qb8() {
        this.a = new LinkedHashMap(0);
        this.b = new byte[0];
    }
}
