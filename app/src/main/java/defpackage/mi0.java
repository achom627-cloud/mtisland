package defpackage;

import android.graphics.Rect;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface mi0 {
    Set D();

    boolean H();

    void J(qg0 qg0Var);

    pe4 c();

    int d();

    int e();

    boolean f();

    String i();

    String j();

    int k(int i);

    Object l();

    default void n(gh5 gh5Var) {
        gh5Var.getClass();
        lf8.c = gh5Var;
    }

    void s(Executor executor, tt5 tt5Var);

    cz5 t();

    List u(int i);

    Rect w();

    Set x();

    default mi0 p() {
        return this;
    }
}
