package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cb3 implements vq4 {
    public static final cb3 b = new cb3(0);
    public final /* synthetic */ int a;

    public /* synthetic */ cb3(int i) {
        this.a = i;
    }

    @Override // defpackage.vq4
    public final uz5 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!ib3.class.isAssignableFrom(cls)) {
                    ev2.o("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (uz5) ib3.d(cls.asSubclass(ib3.class)).c(3);
                } catch (Exception e) {
                    e83.p("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.vq4
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return ib3.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
