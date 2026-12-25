package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oz1 {
    public final tz6 a;

    public oz1() {
        this.a = ws9.a(yl7.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public void a(xq0 xq0Var, sp1 sp1Var) {
        j95 j95Var;
        if (sp1Var instanceof j95) {
            j95Var = (j95) sp1Var;
            int i = j95Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                j95Var.Z = i - Integer.MIN_VALUE;
            } else {
                j95Var = new j95(this, sp1Var);
            }
        } else {
            j95Var = new j95(this, sp1Var);
        }
        Object obj = j95Var.X;
        int i2 = j95Var.Z;
        if (i2 == 0) {
            fy9.e(obj);
            j95Var.Z = 1;
            this.a.a(xq0Var, j95Var);
        } else if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
        } else {
            fy9.e(obj);
            ev2.q();
        }
    }

    public mz6 b() {
        return (mz6) this.a.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    public void c(mz6 mz6Var) {
        tz6 tz6Var;
        Object value;
        mz6 mz6Var2;
        mz6Var.getClass();
        do {
            tz6Var = this.a;
            value = tz6Var.getValue();
            mz6Var2 = (mz6) value;
            if ((mz6Var2 instanceof yz5) || oz3.d(mz6Var2, yl7.b)) {
                mz6Var2 = mz6Var;
            } else if (mz6Var2 instanceof iv1) {
                if (mz6Var.a > ((iv1) mz6Var2).a) {
                    mz6Var2 = mz6Var;
                }
            } else if (!(mz6Var2 instanceof b03)) {
                if (mz6Var2 instanceof t35) {
                    ev2.r("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return;
                } else {
                    ev2.m();
                    return;
                }
            }
        } while (!tz6Var.j(value, mz6Var2));
    }

    public oz1(int i) {
        this.a = ws9.a(new int[i]);
    }
}
