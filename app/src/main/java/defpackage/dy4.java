package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dy4 {
    public final LinkedHashMap a;
    public final i36 b;

    public dy4(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new i36(z);
    }

    public final Map a() {
        ch5 ch5Var;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        int iD = xl4.d(ye1.r(setEntrySet, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                ch5Var = new ch5(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                ch5Var = new ch5(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(ch5Var.U, ch5Var.V);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.V).get()) {
            ev2.r("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(bs5 bs5Var) {
        bs5Var.getClass();
        Object obj = this.a.get(bs5Var);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void d(bs5 bs5Var) {
        bs5Var.getClass();
        b();
        this.a.remove(bs5Var);
    }

    public final void e(bs5 bs5Var, Object obj) {
        bs5Var.getClass();
        f(bs5Var, obj);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean equals(Object obj) {
        boolean zD;
        if (obj instanceof dy4) {
            LinkedHashMap linkedHashMap = ((dy4) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zD = oz3.d(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zD = true;
                                } else {
                                    zD = false;
                                }
                            } else {
                                zD = false;
                            }
                            if (!zD) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void f(bs5 bs5Var, Object obj) {
        bs5Var.getClass();
        b();
        if (obj == null) {
            d(bs5Var);
            return;
        }
        boolean z = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.a;
        if (z) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(df1.r0((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(bs5Var, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(bs5Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(bs5Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return df1.O(this.a.entrySet(), ",\n", "{\n", "\n}", new ib4(17), 24);
    }

    public /* synthetic */ dy4(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
