package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lb2 implements bp7 {
    public final ix5 a;
    public final cq7 b;
    public volatile ip7 c;
    public final AtomicBoolean d;

    public lb2(ix5 ix5Var, cq7 cq7Var) {
        ix5Var.getClass();
        cq7Var.getClass();
        this.a = ix5Var;
        this.b = cq7Var;
        this.d = new AtomicBoolean(false);
    }

    public static final ip7 j(lb2 lb2Var) {
        if (lb2Var.d.get()) {
            throw new CancellationException("UseCaseCameraRequestControl is closed");
        }
        ip7 ip7Var = lb2Var.c;
        if (ip7Var != null) {
            return ip7Var;
        }
        ip7 ip7Var2 = (ip7) lb2Var.a.get();
        if (lb2Var.d.get()) {
            ip7Var2.close();
            throw new CancellationException("UseCaseCameraRequestControl closed during initialization");
        }
        lb2Var.c = ip7Var2;
        ip7Var2.getClass();
        return ip7Var2;
    }

    @Override // defpackage.bp7
    public final eb2 a(List list) {
        ip7 ip7Var = this.c;
        return ip7Var != null ? ip7Var.a(list) : t7a.b(this.b.e, null, new ou0(this, (rp1) null, list), 3);
    }

    @Override // defpackage.bp7
    public final eb2 b(LinkedHashSet linkedHashSet, boolean z) {
        ip7 ip7Var = this.c;
        return ip7Var != null ? ip7Var.b(linkedHashSet, z) : t7a.b(this.b.e, null, new m10(this, null, z, linkedHashSet), 3);
    }

    @Override // defpackage.bp7
    public final eb2 c(Map map, ap7 ap7Var, yl1 yl1Var) {
        ap7Var.getClass();
        yl1Var.getClass();
        ip7 ip7Var = this.c;
        return ip7Var != null ? ip7Var.c(map, ap7Var, yl1Var) : t7a.b(this.b.e, null, new hf(this, (rp1) null, map, ap7Var, yl1Var), 3);
    }

    @Override // defpackage.bp7
    public final void close() {
        if (this.d.getAndSet(true)) {
            return;
        }
        t7a.e(this.b.e, null, null, new i7((rp1) null, this, 8), 3);
    }

    @Override // defpackage.bp7
    public final eb2 d(Map map, yl1 yl1Var) {
        yl1Var.getClass();
        ip7 ip7Var = this.c;
        if (ip7Var != null) {
            return ip7Var.d(map, yl1Var);
        }
        return t7a.b(this.b.e, null, new cz1(this, (rp1) null, map, yl1Var, 6), 3);
    }

    @Override // defpackage.bp7
    public final eb2 e() {
        ip7 ip7Var = this.c;
        if (ip7Var != null) {
            return ip7Var.e();
        }
        return t7a.b(this.b.e, null, new kb2(this, null, 2), 3);
    }

    @Override // defpackage.bp7
    public final Object f(e67 e67Var) {
        ip7 ip7Var = this.c;
        return ip7Var != null ? ip7Var.f(e67Var) : t7a.g(jv9.b(this.b.d), new kb2(this, null, 0), e67Var);
    }

    @Override // defpackage.bp7
    public final eb2 g() {
        ip7 ip7Var = this.c;
        if (ip7Var != null) {
            return ip7Var.g();
        }
        return t7a.b(this.b.e, null, new kb2(this, null, 1), 3);
    }

    @Override // defpackage.bp7
    public final eb2 h(bg0 bg0Var, Map map) {
        ip7 ip7Var = this.c;
        if (ip7Var != null) {
            return ip7Var.h(bg0Var, map);
        }
        return t7a.b(this.b.e, null, new cz1(this, (rp1) null, bg0Var, map, 7), 3);
    }

    @Override // defpackage.bp7
    public final eb2 i(int i) {
        ip7 ip7Var = this.c;
        return ip7Var != null ? ip7Var.i(i) : t7a.b(this.b.e, null, new e10(this, (rp1) null, i), 3);
    }
}
