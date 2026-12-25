package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jj4 implements wg0 {
    public long U;
    public final Object V;
    public final Object W;

    public jj4() {
        this.V = new qs7();
        this.W = new qs7();
    }

    @Override // defpackage.wg0
    public u77 a() {
        return (u77) this.W;
    }

    @Override // defpackage.wg0
    public int b() {
        wg0 wg0Var = (wg0) this.V;
        if (wg0Var != null) {
            return wg0Var.b();
        }
        return 1;
    }

    @Override // defpackage.wg0
    public long c() {
        wg0 wg0Var = (wg0) this.V;
        if (wg0Var != null) {
            return wg0Var.c();
        }
        long j = this.U;
        if (j != -1) {
            return j;
        }
        ev2.r("No timestamp is available.");
        return 0L;
    }

    @Override // defpackage.wg0
    public tg0 d() {
        wg0 wg0Var = (wg0) this.V;
        return wg0Var != null ? wg0Var.d() : tg0.U;
    }

    @Override // defpackage.wg0
    public vg0 e() {
        wg0 wg0Var = (wg0) this.V;
        return wg0Var != null ? wg0Var.e() : vg0.U;
    }

    @Override // defpackage.wg0
    public ug0 f() {
        wg0 wg0Var = (wg0) this.V;
        return wg0Var != null ? wg0Var.f() : ug0.U;
    }

    public void g(long j, long j2) {
        ((qs7) this.V).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
        ((qs7) this.W).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
    }

    public void h(rp4 rp4Var, lr3 lr3Var, Map map, long j) {
        h16 h16Var = (h16) this.W;
        long j2 = h16Var.U;
        LinkedHashMap linkedHashMap = (LinkedHashMap) h16Var.W;
        if (j > j2) {
            Object objRemove = linkedHashMap.remove(rp4Var);
            if (objRemove != null) {
                h16Var.V = h16Var.d() - h16Var.g(rp4Var, objRemove);
                h16Var.c(rp4Var, objRemove, null);
            }
            ((ts8) this.V).m(rp4Var, lr3Var, map, j);
            return;
        }
        g16 g16Var = new g16(lr3Var, map, j);
        Object objPut = linkedHashMap.put(rp4Var, g16Var);
        h16Var.V = h16Var.g(rp4Var, g16Var) + h16Var.d();
        if (objPut != null) {
            h16Var.V = h16Var.d() - h16Var.g(rp4Var, objPut);
            h16Var.c(rp4Var, objPut, g16Var);
        }
        h16Var.h(h16Var.U);
    }

    public jj4(long j, ts8 ts8Var) {
        this.U = j;
        this.V = ts8Var;
        this.W = new h16(this, j);
    }

    public jj4(wg0 wg0Var, u77 u77Var, long j) {
        this.V = wg0Var;
        this.W = u77Var;
        this.U = j;
    }
}
