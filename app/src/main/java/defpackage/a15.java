package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a15 extends e15 {
    public final Class l;

    public a15(Class cls) {
        super(0, cls);
        if (cls.isEnum()) {
            this.l = cls;
        } else {
            e83.g(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // defpackage.e15, defpackage.f15
    public final String b() {
        return this.l.getName();
    }

    @Override // defpackage.e15
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Enum d(String str) {
        Object obj;
        Class cls = this.l;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            if (y27.n(((Enum) obj).name(), str, true)) {
                break;
            }
            i++;
        }
        Enum r3 = (Enum) obj;
        if (r3 != null) {
            return r3;
        }
        StringBuilder sbN = uq1.n("Enum value ", str, " not found for type ");
        sbN.append(cls.getName());
        sbN.append('.');
        throw new IllegalArgumentException(sbN.toString());
    }
}
