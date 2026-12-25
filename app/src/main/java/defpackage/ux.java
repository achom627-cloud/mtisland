package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ux extends w04 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e0 = AtomicReferenceFieldUpdater.newUpdater(ux.class, Object.class, "_disposer$volatile");
    public static final /* synthetic */ long f0 = fb0.a.objectFieldOffset(ux.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public final wl0 b0;
    public mf2 c0;
    public final /* synthetic */ wx d0;

    public ux(wx wxVar, wl0 wl0Var) {
        this.d0 = wxVar;
        this.b0 = wl0Var;
    }

    @Override // defpackage.w04
    public final boolean r() {
        return false;
    }

    @Override // defpackage.w04
    public final void s(Throwable th) {
        wl0 wl0Var = this.b0;
        if (th != null) {
            v2 v2VarK = wl0Var.K(new hi1(th, false), null);
            if (v2VarK != null) {
                wl0Var.t(v2VarK);
                vx vxVarT = t();
                if (vxVarT != null) {
                    vxVarT.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = wx.b;
        wx wxVar = this.d0;
        if (atomicIntegerFieldUpdater.decrementAndGet(wxVar) == 0) {
            eb2[] eb2VarArr = wxVar.a;
            ArrayList arrayList = new ArrayList(eb2VarArr.length);
            for (eb2 eb2Var : eb2VarArr) {
                arrayList.add(eb2Var.r());
            }
            wl0Var.j(arrayList);
        }
    }

    public final vx t() {
        e0.getClass();
        return (vx) fb0.a.getObjectVolatile(this, f0);
    }

    public final void u(vx vxVar) {
        e0.getClass();
        fb0.a.putObjectVolatile(this, f0, vxVar);
    }
}
