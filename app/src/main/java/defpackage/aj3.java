package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aj3 extends z {
    public final p34 a;
    public final p34 b;
    public final /* synthetic */ int c;
    public final zi3 d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public aj3(p34 p34Var, p34 p34Var2, int i) {
        this(p34Var, p34Var2, (byte) 0);
        this.c = i;
        p34Var.getClass();
        p34Var2.getClass();
        switch (i) {
            case 1:
                this(p34Var, p34Var2, (byte) 0);
                rl6 rl6VarC = p34Var.c();
                rl6 rl6VarC2 = p34Var2.c();
                rl6VarC.getClass();
                rl6VarC2.getClass();
                this.d = new zi3("kotlin.collections.LinkedHashMap", rl6VarC, rl6VarC2);
                break;
            default:
                rl6 rl6VarC3 = p34Var.c();
                rl6 rl6VarC4 = p34Var2.c();
                rl6VarC3.getClass();
                rl6VarC4.getClass();
                this.d = new zi3("kotlin.collections.HashMap", rl6VarC3, rl6VarC4);
                break;
        }
    }

    @Override // defpackage.p34
    public final rl6 c() {
        switch (this.c) {
            case 0:
                break;
        }
        return this.d;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        h(obj);
        rl6 rl6VarC = c();
        rl6VarC.getClass();
        e27 e27VarA = e27Var.a(rl6VarC);
        Iterator itG = g(obj);
        int i = 0;
        while (itG.hasNext()) {
            Map.Entry entry = (Map.Entry) itG.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            e27VarA.r(c(), i, this.a, key);
            i += 2;
            e27VarA.r(c(), i2, this.b, value);
        }
        e27VarA.w(rl6VarC);
    }

    @Override // defpackage.z
    public final Object e() {
        switch (this.c) {
            case 0:
                return new HashMap();
            default:
                return new LinkedHashMap();
        }
    }

    @Override // defpackage.z
    public final int f(Object obj) {
        int size;
        switch (this.c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                size = map.size();
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                size = linkedHashMap.size();
                break;
        }
        return size * 2;
    }

    @Override // defpackage.z
    public final Iterator g(Object obj) {
        switch (this.c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.entrySet().iterator();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.entrySet().iterator();
        }
    }

    @Override // defpackage.z
    public final int h(Object obj) {
        switch (this.c) {
            case 0:
                Map map = (Map) obj;
                map.getClass();
                return map.size();
            default:
                Map map2 = (Map) obj;
                map2.getClass();
                return map2.size();
        }
    }

    @Override // defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        Object objU = bl1Var.u(c(), i, this.a, null);
        int i2 = bl1Var.i(c());
        if (i2 != i + 1) {
            ev2.g(hi0.i(i, i2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objU);
        p34 p34Var = this.b;
        map.put(objU, (!zContainsKey || (p34Var.c().c() instanceof hu5)) ? bl1Var.u(c(), i2, p34Var, null) : bl1Var.u(c(), i2, p34Var, xl4.c(objU, map)));
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        switch (this.c) {
            case 0:
                throw null;
            default:
                throw null;
        }
    }

    @Override // defpackage.z
    public final Object l(Object obj) {
        switch (this.c) {
            case 0:
                HashMap map = (HashMap) obj;
                map.getClass();
                return map;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
                linkedHashMap.getClass();
                return linkedHashMap;
        }
    }

    public aj3(p34 p34Var, p34 p34Var2, byte b) {
        this.a = p34Var;
        this.b = p34Var2;
    }
}
