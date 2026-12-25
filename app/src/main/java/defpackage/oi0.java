package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface oi0 extends fg0, so7 {
    le4 a();

    @Override // defpackage.fg0
    default mi0 b() {
        return m();
    }

    g95 c();

    default boolean f() {
        return false;
    }

    void g(Collection collection);

    default boolean h() {
        return b().e() == 0;
    }

    void i(ArrayList arrayList);

    default boolean k() {
        return true;
    }

    mi0 m();

    gh0 o();

    default ah0 q() {
        return dh0.a;
    }

    default void d(boolean z) {
    }

    default void l(boolean z) {
    }

    default void s(ah0 ah0Var) {
    }

    default void j() {
    }
}
