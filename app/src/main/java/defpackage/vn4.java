package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface vn4 extends fz3 {
    un4 U(int i, int i2, Map map, z83 z83Var, z83 z83Var2);

    default un4 p0(int i, int i2, Map map, z83 z83Var) {
        return U(i, i2, map, null, z83Var);
    }
}
