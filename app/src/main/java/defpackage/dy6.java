package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dy6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public i26 Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ fy6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dy6(fy6 fy6Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = fy6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((dy6) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                dy6 dy6Var = new dy6(this.c0, rp1Var, 0);
                dy6Var.b0 = obj;
                return dy6Var;
            default:
                dy6 dy6Var2 = new dy6(this.c0, rp1Var, 1);
                dy6Var2.b0 = obj;
                return dy6Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        final i26 i26Var;
        final i26 i26Var2;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        final fy6 fy6Var = this.c0;
        rp1 rp1Var = null;
        final int i2 = 1;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) this.b0;
                int i3 = this.a0;
                if (i3 == 0) {
                    fy9.e(obj);
                    t7a.e(gr1Var, null, null, new by6(fy6Var, rp1Var, i2), 3);
                    t7a.e(gr1Var, null, null, new by6(fy6Var, rp1Var, 2), 3);
                    i26 i26Var3 = new i26();
                    i26Var3.U = -1L;
                    i26Var = i26Var3;
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i26Var = this.Z;
                    fy9.e(obj);
                }
                while (l69.f(gr1Var)) {
                    if (!fy6Var.r && ((Number) fy6Var.n.e()).floatValue() <= 0.0f && ((Number) fy6Var.v.e()).floatValue() <= 0.0f) {
                        return mm7Var;
                    }
                    final int i4 = 0;
                    z83 z83Var = new z83() { // from class: cy6
                        @Override // defpackage.z83
                        public final Object n(Object obj2) {
                            int i5 = i4;
                            mm7 mm7Var2 = mm7.a;
                            fy6 fy6Var2 = fy6Var;
                            i26 i26Var4 = i26Var;
                            long jLongValue = ((Long) obj2).longValue();
                            switch (i5) {
                                case 0:
                                    long j = i26Var4.U;
                                    if (j >= 0) {
                                        float f = jLongValue - j;
                                        fy6Var2.o.k(((f / 1000.0f) * 3.0f) + fy6Var2.o.i());
                                        fy6Var2.l.setValue(new p95(p95.h(fy6Var2.a(), p95.i(1.0f - ((float) Math.exp((-f) / 100.0f)), p95.g(fy6Var2.b(), fy6Var2.a())))));
                                    }
                                    i26Var4.U = jLongValue;
                                    fy6Var2.A.setValue(Long.valueOf(SystemClock.uptimeMillis()));
                                    break;
                                default:
                                    if (i26Var4.U >= 0) {
                                        dz6 dz6Var = fy6Var2.t;
                                        fi5 fi5Var = fy6Var2.o;
                                        if (dz6Var == null || !dz6Var.h()) {
                                            fi5Var.k((((jLongValue - i26Var4.U) / 1000.0f) * 3.0f) + fi5Var.i());
                                        }
                                    }
                                    i26Var4.U = jLongValue;
                                    fy6Var2.A.setValue(Long.valueOf(SystemClock.uptimeMillis()));
                                    break;
                            }
                            return mm7Var2;
                        }
                    };
                    this.b0 = gr1Var;
                    this.Z = i26Var;
                    this.a0 = 1;
                    if (op8.d(z83Var, this) == hr1Var) {
                        return hr1Var;
                    }
                }
                return mm7Var;
            default:
                gr1 gr1Var2 = (gr1) this.b0;
                int i5 = this.a0;
                if (i5 == 0) {
                    fy9.e(obj);
                    i26 i26Var4 = new i26();
                    i26Var4.U = -1L;
                    i26Var2 = i26Var4;
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i26Var2 = this.Z;
                    fy9.e(obj);
                }
                while (l69.f(gr1Var2) && !fy6Var.c.isEmpty()) {
                    z83 z83Var2 = new z83() { // from class: cy6
                        @Override // defpackage.z83
                        public final Object n(Object obj2) {
                            int i6 = i2;
                            mm7 mm7Var2 = mm7.a;
                            fy6 fy6Var2 = fy6Var;
                            i26 i26Var5 = i26Var2;
                            long jLongValue = ((Long) obj2).longValue();
                            switch (i6) {
                                case 0:
                                    long j = i26Var5.U;
                                    if (j >= 0) {
                                        float f = jLongValue - j;
                                        fy6Var2.o.k(((f / 1000.0f) * 3.0f) + fy6Var2.o.i());
                                        fy6Var2.l.setValue(new p95(p95.h(fy6Var2.a(), p95.i(1.0f - ((float) Math.exp((-f) / 100.0f)), p95.g(fy6Var2.b(), fy6Var2.a())))));
                                    }
                                    i26Var5.U = jLongValue;
                                    fy6Var2.A.setValue(Long.valueOf(SystemClock.uptimeMillis()));
                                    break;
                                default:
                                    if (i26Var5.U >= 0) {
                                        dz6 dz6Var = fy6Var2.t;
                                        fi5 fi5Var = fy6Var2.o;
                                        if (dz6Var == null || !dz6Var.h()) {
                                            fi5Var.k((((jLongValue - i26Var5.U) / 1000.0f) * 3.0f) + fi5Var.i());
                                        }
                                    }
                                    i26Var5.U = jLongValue;
                                    fy6Var2.A.setValue(Long.valueOf(SystemClock.uptimeMillis()));
                                    break;
                            }
                            return mm7Var2;
                        }
                    };
                    this.b0 = gr1Var2;
                    this.Z = i26Var2;
                    this.a0 = 1;
                    if (op8.d(z83Var2, this) == hr1Var) {
                        return hr1Var;
                    }
                }
                return mm7Var;
        }
    }
}
