package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kz2 {
    public final /* synthetic */ int a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public Object i;

    public kz2(e82 e82Var, fq2 fq2Var, mn mnVar) {
        int i;
        Object mm1Var;
        this.a = 1;
        b86 b86Var = e82Var.g;
        sv4 sv4Var = e82Var.c;
        m96 m96Var = e82Var.p;
        String str = e82Var.b;
        this.d = e82Var;
        this.e = fq2Var;
        Object obj = e82Var.e;
        this.f = obj == null ? kr2.U : obj;
        if (m96Var != null) {
            this.h = null;
            if (m96Var.s()) {
                mm1Var = new yi5(new fw3(this, m96Var), str == null ? ":memory:" : str, mnVar);
            } else if (str == null) {
                mm1Var = new mm1(new fw3(this, m96Var));
            } else {
                fw3 fw3Var = new fw3(this, m96Var);
                int iOrdinal = b86Var.ordinal();
                if (iOrdinal == 1) {
                    i = 1;
                } else {
                    if (iOrdinal != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + b86Var + '\'').toString());
                    }
                    i = 4;
                }
                int iOrdinal2 = b86Var.ordinal();
                if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + b86Var + '\'').toString());
                }
                mm1Var = new mm1(fw3Var, str, i);
            }
            this.g = mm1Var;
        } else {
            if (sv4Var == null) {
                ev2.o("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            t83 t83Var = new t83(e82Var.a, str, new ts8(this, fq2Var.a));
            this.h = t83Var;
            zm4 zm4Var = new zm4();
            zm4Var.U = t83Var;
            this.g = new yi5(zm4Var, str == null ? ":memory:" : str, mnVar);
        }
        boolean z = b86Var == b86.V;
        i47 i47Var = (i47) this.h;
        if (i47Var != null) {
            i47Var.setWriteAheadLoggingEnabled(z);
        }
    }

    public static final void a(kz2 kz2Var, l96 l96Var) throws Throwable {
        Object g66Var;
        fq2 fq2Var = (fq2) kz2Var.e;
        b(l96Var);
        e82 e82Var = (e82) kz2Var.d;
        b86 b86Var = e82Var.g;
        b86 b86Var2 = b86.V;
        if (b86Var == b86Var2) {
            dz9.b(l96Var, "PRAGMA journal_mode = WAL");
        } else {
            dz9.b(l96Var, "PRAGMA journal_mode = TRUNCATE");
        }
        if (e82Var.g == b86Var2) {
            dz9.b(l96Var, "PRAGMA synchronous = NORMAL");
        } else {
            dz9.b(l96Var, "PRAGMA synchronous = FULL");
        }
        s96 s96VarR0 = l96Var.r0("PRAGMA user_version");
        try {
            s96VarR0.m0();
            int i = (int) s96VarR0.getLong(0);
            q4a.c(s96VarR0, null);
            int i2 = fq2Var.a;
            if (i != i2) {
                dz9.b(l96Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i == 0) {
                        kz2Var.c(l96Var);
                    } else {
                        kz2Var.d(l96Var, i, i2);
                    }
                    dz9.b(l96Var, "PRAGMA user_version = " + i2);
                    g66Var = mm7.a;
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                if (!(g66Var instanceof g66)) {
                    dz9.b(l96Var, "END TRANSACTION");
                }
                Throwable thA = j66.a(g66Var);
                if (thA != null) {
                    dz9.b(l96Var, "ROLLBACK TRANSACTION");
                    throw thA;
                }
            }
            kz2Var.e(l96Var);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                q4a.c(s96VarR0, th2);
                throw th3;
            }
        }
    }

    public static void b(l96 l96Var) {
        s96 s96VarR0 = l96Var.r0("PRAGMA busy_timeout");
        try {
            s96VarR0.m0();
            long j = s96VarR0.getLong(0);
            q4a.c(s96VarR0, null);
            if (j < 3000) {
                dz9.b(l96Var, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q4a.c(s96VarR0, th);
                throw th2;
            }
        }
    }

    public void c(l96 l96Var) {
        fq2 fq2Var = (fq2) this.e;
        l96Var.getClass();
        s96 s96VarR0 = l96Var.r0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (s96VarR0.m0() && s96VarR0.getLong(0) == 0) {
                z = true;
            }
            q4a.c(s96VarR0, null);
            fq2Var.a(l96Var);
            if (!z) {
                e86 e86VarG = fq2Var.g(l96Var);
                if (!e86VarG.b) {
                    b66.c(e86VarG.a, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            f(l96Var);
            fq2Var.c(l96Var);
            Iterator it = ((List) this.f).iterator();
            while (it.hasNext()) {
                ((a86) it.next()).getClass();
                if (l96Var instanceof h47) {
                    ((h47) l96Var).U.getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q4a.c(s96VarR0, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[LOOP:4: B:9:0x002b->B:136:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:142:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    public void d(l96 l96Var, int i, int i2) {
        Iterable<rr4> iterable;
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        ch5 ch5Var;
        Iterator it;
        boolean z;
        int iIntValue;
        TreeMap treeMap2;
        boolean z2;
        fq2 fq2Var = (fq2) this.e;
        l96Var.getClass();
        e82 e82Var = (e82) this.d;
        o83 o83Var = e82Var.d;
        o83Var.getClass();
        if (i == i2) {
            iterable = kr2.U;
        } else {
            boolean z3 = i2 > i;
            ArrayList arrayList = new ArrayList();
            int i3 = i;
            while (true) {
                if (z3) {
                    if (i3 < i2) {
                        linkedHashMap = (LinkedHashMap) o83Var.U;
                        if (z3) {
                            treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                            if (treeMap2 == null) {
                                ch5Var = null;
                            } else {
                                ch5Var = new ch5(treeMap2, treeMap2.descendingKeySet());
                            }
                        } else {
                            treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                            if (treeMap == null) {
                                ch5Var = null;
                            } else {
                                ch5Var = new ch5(treeMap, treeMap.keySet());
                            }
                        }
                        if (ch5Var == null) {
                            Map map = (Map) ch5Var.U;
                            it = ((Iterable) ch5Var.V).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                iIntValue = ((Number) it.next()).intValue();
                                if (z3) {
                                    if (i3 + 1 <= iIntValue && iIntValue <= i2) {
                                        Object obj = map.get(Integer.valueOf(iIntValue));
                                        obj.getClass();
                                        arrayList.add(obj);
                                        z = true;
                                        i3 = iIntValue;
                                        break;
                                    }
                                } else {
                                    if (i2 <= iIntValue && iIntValue < i3) {
                                        Object obj2 = map.get(Integer.valueOf(iIntValue));
                                        obj2.getClass();
                                        arrayList.add(obj2);
                                        z = true;
                                        i3 = iIntValue;
                                        break;
                                        break;
                                    }
                                }
                            }
                            if (!z) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                } else if (i3 > i2) {
                    linkedHashMap = (LinkedHashMap) o83Var.U;
                    if (z3) {
                        treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                        if (treeMap2 == null) {
                            ch5Var = null;
                        } else {
                            ch5Var = new ch5(treeMap2, treeMap2.descendingKeySet());
                        }
                    } else {
                        treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i3));
                        if (treeMap == null) {
                            ch5Var = null;
                        } else {
                            ch5Var = new ch5(treeMap, treeMap.keySet());
                        }
                    }
                    if (ch5Var == null) {
                        Map map2 = (Map) ch5Var.U;
                        it = ((Iterable) ch5Var.V).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z = false;
                                break;
                                break;
                            }
                            iIntValue = ((Number) it.next()).intValue();
                            if (z3) {
                                if (i3 + 1 <= iIntValue) {
                                    continue;
                                }
                            } else if (i2 <= iIntValue) {
                                continue;
                            }
                        }
                        if (!z) {
                        }
                    }
                    iterable = null;
                } else {
                    iterable = arrayList;
                }
            }
        }
        if (iterable != null) {
            fq2Var.f(l96Var);
            for (rr4 rr4Var : iterable) {
                rr4Var.getClass();
                if (!(l96Var instanceof h47)) {
                    throw new q45("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
                }
                rr4Var.a(((h47) l96Var).U);
            }
            e86 e86VarG = fq2Var.g(l96Var);
            if (!e86VarG.b) {
                b66.c(e86VarG.a, "Migration didn't properly handle: ");
                return;
            } else {
                fq2Var.e(l96Var);
                f(l96Var);
                return;
            }
        }
        e82Var.getClass();
        if (i <= i2 || !e82Var.k) {
            Set set = e82Var.l;
            if (!e82Var.j || (set != null && set.contains(Integer.valueOf(i)))) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (e82Var.o) {
            s96 s96VarR0 = l96Var.r0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                pd4 pd4VarG = qz8.g();
                while (s96VarR0.m0()) {
                    String strT = s96VarR0.t(0);
                    if (!y27.t(strT, "sqlite_", false) && !strT.equals("android_metadata")) {
                        pd4VarG.add(new ch5(strT, Boolean.valueOf(oz3.d(s96VarR0.t(1), "view"))));
                    }
                }
                pd4 pd4VarF = qz8.f(pd4VarG);
                q4a.c(s96VarR0, null);
                ListIterator listIterator = pd4VarF.listIterator(0);
                while (true) {
                    hk3 hk3Var = (hk3) listIterator;
                    if (!hk3Var.hasNext()) {
                        break;
                    }
                    ch5 ch5Var2 = (ch5) hk3Var.next();
                    String str = (String) ch5Var2.U;
                    if (((Boolean) ch5Var2.V).booleanValue()) {
                        dz9.b(l96Var, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        dz9.b(l96Var, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    q4a.c(s96VarR0, th);
                    throw th2;
                }
            }
        } else {
            fq2Var.b(l96Var);
        }
        Iterator it2 = ((List) this.f).iterator();
        while (it2.hasNext()) {
            ((a86) it2.next()).getClass();
            if (l96Var instanceof h47) {
                ((h47) l96Var).U.getClass();
            }
        }
        fq2Var.a(l96Var);
    }

    public void e(l96 l96Var) throws Throwable {
        Object g66Var;
        l96Var.getClass();
        fq2 fq2Var = (fq2) this.e;
        s96 s96VarR0 = l96Var.r0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = s96VarR0.m0() && s96VarR0.getLong(0) != 0;
            q4a.c(s96VarR0, null);
            if (z) {
                s96 s96VarR1 = l96Var.r0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strT = s96VarR1.m0() ? s96VarR1.t(0) : null;
                    q4a.c(s96VarR1, null);
                    if (!((String) fq2Var.b).equals(strT) && !((String) fq2Var.c).equals(strT)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + ((String) fq2Var.b) + ", found: " + strT).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        q4a.c(s96VarR1, th);
                        throw th2;
                    }
                }
            } else {
                dz9.b(l96Var, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    e86 e86VarG = fq2Var.g(l96Var);
                    if (!e86VarG.b) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + e86VarG.a).toString());
                    }
                    fq2Var.e(l96Var);
                    f(l96Var);
                    g66Var = mm7.a;
                    if (!(g66Var instanceof g66)) {
                        dz9.b(l96Var, "END TRANSACTION");
                    }
                    Throwable thA = j66.a(g66Var);
                    if (thA != null) {
                        dz9.b(l96Var, "ROLLBACK TRANSACTION");
                        throw thA;
                    }
                } catch (Throwable th3) {
                    g66Var = new g66(th3);
                }
            }
            fq2Var.d(l96Var);
            for (a86 a86Var : (List) this.f) {
                a86Var.getClass();
                if (l96Var instanceof h47) {
                    n83 n83Var = ((h47) l96Var).U;
                    n83Var.getClass();
                    a86Var.a.n(n83Var);
                }
            }
            this.b = true;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                q4a.c(s96VarR0, th4);
                throw th5;
            }
        }
    }

    public void f(l96 l96Var) {
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        dz9.b(l96Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) ((fq2) this.e).b) + "')");
    }

    public String toString() {
        switch (this.a) {
            case 0:
                Map map = (Map) this.i;
                Long l = (Long) this.h;
                Long l2 = (Long) this.g;
                Long l3 = (Long) this.f;
                Long l4 = (Long) this.e;
                ArrayList arrayList = new ArrayList();
                if (this.b) {
                    arrayList.add("isRegularFile");
                }
                if (this.c) {
                    arrayList.add("isDirectory");
                }
                if (l4 != null) {
                    arrayList.add("byteCount=" + l4.longValue());
                }
                if (l3 != null) {
                    arrayList.add("createdAt=" + l3.longValue());
                }
                if (l2 != null) {
                    arrayList.add("lastModifiedAt=" + l2.longValue());
                }
                if (l != null) {
                    arrayList.add("lastAccessedAt=" + l.longValue());
                }
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return df1.O(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public kz2(e82 e82Var, sn5 sn5Var, mn mnVar) {
        this.a = 1;
        this.d = e82Var;
        this.e = new z76(-1, "", "");
        List list = e82Var.e;
        kr2 kr2Var = kr2.U;
        this.f = list == null ? kr2Var : list;
        df1.V(list == null ? kr2Var : list, new a86(new wv5(12, this)));
        e82Var.d.getClass();
        throw new q45(0);
    }

    public kz2(boolean z, boolean z2, aj5 aj5Var, Long l, Long l2, Long l3, Long l4, Map map) {
        this.a = 0;
        map.getClass();
        this.b = z;
        this.c = z2;
        this.d = aj5Var;
        this.e = l;
        this.f = l2;
        this.g = l3;
        this.h = l4;
        this.i = xl4.j(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kz2(boolean z, boolean z2, aj5 aj5Var, Long l, Long l2, Long l3, Long l4) {
        this(z, z2, aj5Var, l, l2, l3, l4, lr2.U);
        this.a = 0;
    }
}
