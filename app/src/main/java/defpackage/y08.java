package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y08 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ j26 V;
    public final /* synthetic */ k06 W;
    public final /* synthetic */ j26 X;
    public final /* synthetic */ j26 Y;

    public /* synthetic */ y08(k06 k06Var, j26 j26Var, j26 j26Var2, j26 j26Var3) {
        this.W = k06Var;
        this.V = j26Var;
        this.X = j26Var2;
        this.Y = j26Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws IOException {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        j26 j26Var = this.Y;
        j26 j26Var2 = this.X;
        k06 k06Var = this.W;
        j26 j26Var3 = this.V;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue != 21589) {
                    return mm7Var;
                }
                if (jLongValue >= 1) {
                    byte b = k06Var.readByte();
                    boolean z = (b & 1) == 1;
                    boolean z2 = (b & 2) == 2;
                    boolean z3 = (b & 4) == 4;
                    long j = z ? 5L : 1L;
                    if (z2) {
                        j += 4;
                    }
                    if (z3) {
                        j += 4;
                    }
                    if (jLongValue >= j) {
                        if (z) {
                            j26Var3.U = Integer.valueOf(k06Var.m());
                        }
                        if (z2) {
                            j26Var2.U = Integer.valueOf(k06Var.m());
                        }
                        if (!z3) {
                            return mm7Var;
                        }
                        j26Var.U = Integer.valueOf(k06Var.m());
                        return mm7Var;
                    }
                    e83.i("bad zip: extended timestamp extra too short");
                } else {
                    e83.i("bad zip: extended timestamp extra too short");
                }
                return null;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 != 1) {
                    return mm7Var;
                }
                if (j26Var3.U != null) {
                    e83.i("bad zip: NTFS extra attribute tag 0x0001 repeated");
                } else {
                    if (jLongValue2 == 24) {
                        j26Var3.U = Long.valueOf(k06Var.r());
                        j26Var2.U = Long.valueOf(k06Var.r());
                        j26Var.U = Long.valueOf(k06Var.r());
                        return mm7Var;
                    }
                    e83.i("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                }
                return null;
        }
    }

    public /* synthetic */ y08(j26 j26Var, k06 k06Var, j26 j26Var2, j26 j26Var3) {
        this.V = j26Var;
        this.W = k06Var;
        this.X = j26Var2;
        this.Y = j26Var3;
    }
}
