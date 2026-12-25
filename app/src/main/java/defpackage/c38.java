package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c38 implements hb5 {
    public final ff3 U;
    public final int V;
    public final dn W;
    public final long X;
    public final long Y;

    public c38(ff3 ff3Var, int i, dn dnVar, long j, long j2) {
        this.U = ff3Var;
        this.V = i;
        this.W = dnVar;
        this.X = j;
        this.Y = j2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    public static rm1 a(w28 w28Var, a aVar, int i) {
        ba9 ba9Var = aVar.u;
        rm1 rm1Var = ba9Var == null ? null : ba9Var.X;
        if (rm1Var != null && rm1Var.V) {
            int[] iArr = rm1Var.X;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = rm1Var.Z;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] != i) {
                            i2++;
                        }
                    }
                    if (w28Var.o < rm1Var.Y) {
                        return rm1Var;
                    }
                } else if (w28Var.o < rm1Var.Y) {
                    return rm1Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (w28Var.o < rm1Var.Y) {
                        return rm1Var;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r10
      0x0086: PHI (r10v3 int) = (r10v0 int), (r10v2 int) binds: [B:38:0x0084, B:44:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.hb5
    public final void b(w5a w5aVar) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        if (this.U.a()) {
            j86 j86Var = (j86) i86.n().V;
            if (j86Var == null || j86Var.V) {
                w28 w28Var = (w28) this.U.j.get(this.W);
                if (w28Var != null) {
                    sm smVar = w28Var.e;
                    if (smVar instanceof a) {
                        a aVar = (a) smVar;
                        int i5 = 0;
                        boolean z = this.X > 0;
                        int i6 = aVar.p;
                        int i7 = 100;
                        if (j86Var != null) {
                            z &= j86Var.W;
                            int i8 = j86Var.X;
                            int i9 = j86Var.Y;
                            i = j86Var.U;
                            if (aVar.u != null && !aVar.d()) {
                                rm1 rm1VarA = a(w28Var, aVar, this.V);
                                if (rm1VarA == null) {
                                    return;
                                }
                                boolean z2 = rm1VarA.W && this.X > 0;
                                i9 = rm1VarA.Y;
                                z = z2;
                            }
                            i3 = i8;
                            i2 = i9;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        ff3 ff3Var = this.U;
                        int iElapsedRealtime = -1;
                        if (w5aVar.f()) {
                            i4 = 0;
                        } else if (w5aVar.d) {
                            i4 = i7;
                            i5 = -1;
                        } else {
                            Exception excC = w5aVar.c();
                            if (excC instanceof bn) {
                                Status status = ((bn) excC).U;
                                i7 = status.U;
                                nm1 nm1Var = status.X;
                                if (nm1Var == null) {
                                    i4 = i7;
                                    i5 = -1;
                                } else {
                                    i5 = nm1Var.V;
                                    i4 = i7;
                                }
                            } else {
                                i4 = 101;
                                i5 = -1;
                            }
                        }
                        if (z) {
                            long j3 = this.X;
                            long j4 = this.Y;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = jCurrentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        d38 d38Var = new d38(new qr4(this.V, i4, i5, j, j2, null, null, i6, iElapsedRealtime), i, i3, i2);
                        z38 z38Var = ff3Var.m;
                        z38Var.sendMessage(z38Var.obtainMessage(18, d38Var));
                    }
                }
            }
        }
    }
}
