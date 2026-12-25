package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ra implements xe6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ra(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.xe6
    public final float a(float f) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ta taVar = (ta) obj2;
                float fK = taVar.D0.k(f);
                float fI = fK - ((fi5) taVar.D0.i).i();
                ((cb) obj).a(fK, 0.0f);
                return fI;
            case 1:
                wf6 wf6Var = (wf6) obj2;
                if (Math.abs(f) == 0.0f || ((Boolean) wf6Var.h.c()).booleanValue()) {
                    return wf6Var.e(wf6Var.h(((vf6) obj).a(2, wf6Var.f(wf6Var.i(f)))));
                }
                throw new y03("The fling animation was cancelled", 0);
            default:
                gb gbVar = ((sq6) obj2).e;
                float fB = xu9.b((Float.isNaN(((fi5) gbVar.i).i()) ? 0.0f : ((fi5) gbVar.i).i()) + f, gbVar.g().e(), gbVar.g().d());
                float fI2 = fB - ((fi5) gbVar.i).i();
                ((cb) obj).a(fB, 0.0f);
                return fI2;
        }
    }
}
