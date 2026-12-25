package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface a06 extends zl1 {
    @Override // defpackage.zl1
    default boolean a(fw fwVar) {
        return s().a(fwVar);
    }

    @Override // defpackage.zl1
    default yl1 b(fw fwVar) {
        return s().b(fwVar);
    }

    @Override // defpackage.zl1
    default Object c(fw fwVar, Object obj) {
        return s().c(fwVar, obj);
    }

    @Override // defpackage.zl1
    default Set f() {
        return s().f();
    }

    @Override // defpackage.zl1
    default Object h(fw fwVar) {
        return s().h(fwVar);
    }

    @Override // defpackage.zl1
    default Set i(fw fwVar) {
        return s().i(fwVar);
    }

    @Override // defpackage.zl1
    default Object j(fw fwVar, yl1 yl1Var) {
        return s().j(fwVar, yl1Var);
    }

    @Override // defpackage.zl1
    default void k(d11 d11Var) {
        s().k(d11Var);
    }

    zl1 s();
}
