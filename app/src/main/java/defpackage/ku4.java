package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ku4 implements ob2 {
    public lc0 V;
    public int W;
    public ku4 Y;
    public ku4 Z;
    public m95 a0;
    public z35 b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public zy2 g0;
    public boolean h0;
    public ku4 U = this;
    public int X = -1;

    public final gr1 L0() {
        lc0 lc0Var = this.V;
        if (lc0Var != null) {
            return lc0Var;
        }
        lc0 lc0VarA = l69.a(((uc) x99.i(this)).getCoroutineContext().F(new v04((t04) ((uc) x99.i(this)).getCoroutineContext().Q(m7a.d0))));
        this.V = lc0VarA;
        return lc0VarA;
    }

    public boolean M0() {
        return !(this instanceof zy);
    }

    public void N0() {
        if (this.h0) {
            vv3.b("node attached multiple times");
        }
        if (this.b0 == null) {
            vv3.b("attach invoked on a node without a coordinator");
        }
        this.h0 = true;
        this.e0 = true;
    }

    public void O0() {
        if (!this.h0) {
            vv3.b("Cannot detach a node that is not attached");
        }
        if (this.e0) {
            vv3.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.f0) {
            vv3.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.h0 = false;
        lc0 lc0Var = this.V;
        if (lc0Var != null) {
            l69.c(lc0Var, new pu4("The Modifier.Node was detached", 2));
            this.V = null;
        }
    }

    public void S0() {
        if (!this.h0) {
            vv3.b("reset() called on an unattached node");
        }
        R0();
    }

    public void T0() {
        if (!this.h0) {
            vv3.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.e0) {
            vv3.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.e0 = false;
        P0();
        this.f0 = true;
    }

    public void U0() {
        if (!this.h0) {
            vv3.b("node detached multiple times");
        }
        if (this.b0 == null) {
            vv3.b("detach invoked on a node without a coordinator");
        }
        if (!this.f0) {
            vv3.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.f0 = false;
        zy2 zy2Var = this.g0;
        if (zy2Var != null) {
            zy2Var.c();
        }
        Q0();
    }

    public void V0(ku4 ku4Var) {
        this.U = ku4Var;
    }

    public void W0(z35 z35Var) {
        this.b0 = z35Var;
    }

    public void P0() {
    }

    public void Q0() {
    }

    public void R0() {
    }
}
