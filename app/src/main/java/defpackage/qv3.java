package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qv3 {
    public final LinkedHashMap a;

    public qv3(h35 h35Var) {
        Map map = h35Var.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), df1.o0((Collection) entry.getValue()));
        }
        this.a = linkedHashMap;
    }

    public void a(pb1 pb1Var, z83 z83Var) {
        z83Var.getClass();
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(pb1Var)) {
            ev2.g(kq5.o("A `initializer` with the same `clazz` has already been added: ", pb1Var.c(), "."));
        } else {
            linkedHashMap.put(pb1Var, new eu7(pb1Var, z83Var));
        }
    }

    public l4 b() {
        Collection collectionValues = this.a.values();
        collectionValues.getClass();
        eu7[] eu7VarArr = (eu7[]) collectionValues.toArray(new eu7[0]);
        return new l4(2, (eu7[]) Arrays.copyOf(eu7VarArr, eu7VarArr.length));
    }

    public void c(String str) {
        String lowerCase = "Cache-Control".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        this.a.put(lowerCase, qz8.m(str));
    }

    public qv3(int i) {
        switch (i) {
            case 1:
                this.a = new LinkedHashMap(0, 0.75f, true);
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }
}
