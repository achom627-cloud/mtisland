package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jl8 implements vc8 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ ql8 V;
    public ol8 W;

    public /* synthetic */ jl8(ql8 ql8Var, ol8 ol8Var) {
        this.V = ql8Var;
        this.W = ol8Var;
    }

    @Override // defpackage.vc8
    public final void a(eb8 eb8Var) {
        int i = this.U;
        ql8 ql8Var = this.V;
        switch (i) {
            case 0:
                boolean z = ql8Var.o;
                f fVar = ql8Var.i;
                if (z) {
                    ql8.s.logp(Level.WARNING, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy", new Object[]{eb8Var, this.W.a});
                    break;
                } else {
                    ql8.s.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Received health status {0} for subchannel {1}", new Object[]{eb8Var, this.W.a});
                    this.W.d = eb8Var;
                    if (fVar.h() && this.W == ql8Var.h.get(fVar.j())) {
                        ql8Var.h(this.W);
                        break;
                    }
                }
                break;
            default:
                ol8 ol8Var = this.W;
                nc8 nc8Var = ql8Var.g;
                f fVar2 = ql8Var.i;
                tc8 tc8Var = ol8Var.a;
                db8 db8Var = eb8Var.a;
                HashMap map = ql8Var.h;
                if (ol8Var == map.get(ql8.k(tc8Var)) && db8Var != db8.Y) {
                    db8 db8Var2 = db8.V;
                    db8 db8Var3 = db8.X;
                    if (db8Var == db8Var3 && ol8Var.b == db8Var2) {
                        nc8Var.c();
                    }
                    ol8Var.a(db8Var);
                    db8 db8Var4 = ql8Var.m;
                    db8 db8Var5 = db8.U;
                    db8 db8Var6 = db8.W;
                    if (db8Var4 == db8Var6 || ql8Var.n == db8Var6) {
                        if (db8Var != db8Var5) {
                            if (db8Var == db8Var3) {
                                ql8Var.e();
                            }
                        }
                    }
                    int iOrdinal = db8Var.ordinal();
                    if (iOrdinal == 0) {
                        ql8Var.m = db8Var5;
                        if ((!ql8Var.f && !fVar2.h()) || (fVar2.h() && !map.containsKey(fVar2.j()))) {
                            fVar2.l(ql8.k(tc8Var));
                        }
                        ql8Var.i(db8Var5, new mc8(pc8.b("pick_first: attempting to connect")));
                    } else if (iOrdinal == 1) {
                        i58 i58Var = ql8Var.p;
                        if (i58Var != null) {
                            i58Var.d();
                            ql8Var.p = null;
                        }
                        ql8Var.r = null;
                        i58 i58Var2 = ql8Var.l;
                        if (i58Var2 != null) {
                            i58Var2.d();
                            ql8Var.l = null;
                        }
                        for (ol8 ol8Var2 : map.values()) {
                            if (!ol8Var2.a.equals(tc8Var)) {
                                ol8Var2.a.b();
                            }
                        }
                        map.clear();
                        ol8Var.a(db8Var2);
                        map.put(ql8.k(tc8Var), ol8Var);
                        fVar2.l(ql8.k(tc8Var));
                        ql8Var.m = db8Var2;
                        ql8Var.h(ol8Var);
                    } else if (iOrdinal == 2) {
                        if (fVar2.h() && map.get(fVar2.j()) == ol8Var) {
                            if (fVar2.i()) {
                                i58 i58Var3 = ql8Var.l;
                                if (i58Var3 != null) {
                                    i58Var3.d();
                                    ql8Var.l = null;
                                }
                                ql8Var.e();
                            } else if (map.size() >= ((List) fVar2.c).size()) {
                                ql8Var.g();
                            } else {
                                fVar2.b = 0;
                                ql8Var.e();
                            }
                        }
                        if (map.size() >= ((List) fVar2.c).size()) {
                            Iterator it = map.values().iterator();
                            while (it.hasNext()) {
                                if (!((ol8) it.next()).c) {
                                    break;
                                }
                            }
                            ql8Var.m = db8Var6;
                            ql8Var.i(db8Var6, new mc8(pc8.a(eb8Var.b)));
                            int i2 = ql8Var.j + 1;
                            ql8Var.j = i2;
                            if (i2 >= ((List) fVar2.c).size() || ql8Var.k) {
                                ql8Var.k = false;
                                ql8Var.j = 0;
                                nc8Var.c();
                            }
                        }
                    } else if (iOrdinal == 3) {
                        fVar2.b = 0;
                        ql8Var.m = db8Var3;
                        ql8Var.i(db8Var3, new nl8(ql8Var, ql8Var));
                    } else {
                        ev2.o("Unsupported state:".concat(db8Var.toString()));
                    }
                }
                break;
        }
    }

    public /* synthetic */ jl8(ql8 ql8Var) {
        this.V = ql8Var;
    }
}
