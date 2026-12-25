package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z47 {
    public static final b27 e = b27.V;
    public static final w47[] f = {w47.S720P_16_9, w47.S1080P_4_3, w47.S1080P_16_9, w47.S1440P_16_9, w47.UHD, w47.X_VGA};
    public static final Map g;
    public static final LinkedHashMap h;
    public final y47 a;
    public final w47 b;
    public final b27 c;
    public final int d;

    static {
        Map mapE = xl4.e(new ch5(y47.V, 35), new ch5(y47.W, 256), new ch5(y47.X, 4101), new ch5(y47.Y, 32), new ch5(y47.U, 34));
        g = mapE;
        Set<Map.Entry> setEntrySet = mapE.entrySet();
        int iD = xl4.d(ye1.r(setEntrySet, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (y47) entry.getKey());
        }
        h = linkedHashMap;
    }

    public z47(y47 y47Var, w47 w47Var, b27 b27Var) {
        w47Var.getClass();
        b27Var.getClass();
        this.a = y47Var;
        this.b = w47Var;
        this.c = b27Var;
        Integer num = (Integer) g.get(y47Var);
        this.d = num != null ? num.intValue() : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z47)) {
            return false;
        }
        z47 z47Var = (z47) obj;
        return this.a == z47Var.a && this.b == z47Var.b && this.c == z47Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SurfaceConfig(configType=" + this.a + ", configSize=" + this.b + ", streamUseCase=" + this.c + ')';
    }
}
