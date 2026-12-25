package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class xy7 {
    public static final az7 b;
    public final az7 a;

    static {
        oy7 ly7Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            ly7Var = new ny7();
        } else if (i >= 35) {
            ly7Var = new my7();
        } else {
            ly7Var = i >= 34 ? new ly7() : new ky7();
        }
        b = ly7Var.b().a.a().a.b().a.c();
    }

    public xy7(az7 az7Var) {
        this.a = az7Var;
    }

    public az7 a() {
        return this.a;
    }

    public az7 b() {
        return this.a;
    }

    public az7 c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xy7)) {
            return false;
        }
        xy7 xy7Var = (xy7) obj;
        return t() == xy7Var.t() && s() == xy7Var.s() && Objects.equals(n(), xy7Var.n()) && Objects.equals(l(), xy7Var.l()) && Objects.equals(h(), xy7Var.h());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public List<Rect> g(int i) {
        return Collections.EMPTY_LIST;
    }

    public bf2 h() {
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
    }

    public ow3 i(int i) {
        return ow3.e;
    }

    public ow3 j(int i) {
        if ((i & 8) == 0) {
            return ow3.e;
        }
        ev2.o("Unable to query the maximum insets for IME");
        return null;
    }

    public ow3 k() {
        return n();
    }

    public ow3 l() {
        return ow3.e;
    }

    public ow3 m() {
        return n();
    }

    public ow3 n() {
        return ow3.e;
    }

    public ow3 o() {
        return n();
    }

    public az7 r(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u(int i) {
        return true;
    }

    public void A(Rect[][] rectArr) {
    }

    public void B(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void e(az7 az7Var) {
    }

    public void p(View view) {
    }

    public void v(ef2 ef2Var) {
    }

    public void w(ow3[] ow3VarArr) {
    }

    public void x(ow3 ow3Var) {
    }

    public void y(az7 az7Var) {
    }

    public void z(int i) {
    }

    public void q() {
    }
}
