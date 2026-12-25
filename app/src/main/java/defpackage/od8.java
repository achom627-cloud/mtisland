package defpackage;

import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class od8 {
    public static final Logger c = Logger.getLogger(od8.class.getName());
    public static final gd8 d = new gd8();
    public static final wy8 e;
    public Object[] a;
    public int b;

    static {
        wy8 wy8Var = yy8.c;
        if (wy8Var.b != null) {
            wy8Var = new wy8(wy8Var.a, (Character) null);
        }
        e = wy8Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public final void a(jd8 jd8Var, Object obj) {
        c89.n(jd8Var, "key");
        c89.n(obj, "value");
        int i = this.b;
        int i2 = i + i;
        if (i2 == 0) {
            d(Math.max(i2 + i2, 8));
        } else {
            Object[] objArr = this.a;
            if (i2 == (objArr != null ? objArr.length : 0)) {
                d(Math.max(i2 + i2, 8));
            }
        }
        int i3 = this.b;
        int i4 = i3 + i3;
        this.a[i4] = jd8Var.b;
        if (jd8Var instanceof kd8) {
            Object obj2 = jd8Var.c;
            ig8 ig8Var = (ig8) (ig8.class.isInstance(obj2) ? ig8.class.cast(obj2) : null);
            ig8Var.getClass();
            ld8 ld8Var = new ld8(ig8Var, obj);
            Object[] objArr2 = this.a;
            if (objArr2 instanceof byte[][]) {
                d(objArr2.length);
            }
            this.a[i4 + 1] = ld8Var;
        } else {
            this.a[i4 + 1] = jd8Var.a(obj);
        }
        this.b++;
    }

    public final void b(jd8 jd8Var) {
        if (this.b == 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            if (i >= i3) {
                Arrays.fill(this.a, i2 + i2, i3 + i3, (Object) null);
                this.b = i2;
                return;
            }
            int i4 = i + i;
            if (!Arrays.equals(jd8Var.b, (byte[]) this.a[i4])) {
                int i5 = i2 + i2;
                Object[] objArr = this.a;
                objArr[i5] = (byte[]) objArr[i4];
                Object obj = objArr[i4 + 1];
                if (objArr instanceof byte[][]) {
                    d(objArr.length);
                }
                this.a[i5 + 1] = obj;
                i2++;
            }
            i++;
        }
    }

    public final void c(od8 od8Var) {
        int i = od8Var.b;
        if (i == 0) {
            return;
        }
        Object[] objArr = this.a;
        int length = objArr != null ? objArr.length : 0;
        int i2 = this.b;
        int i3 = i2 + i2;
        int i4 = length - i3;
        if (i2 == 0 || i4 < i + i) {
            d(i + i + i3);
        }
        Object[] objArr2 = od8Var.a;
        Object[] objArr3 = this.a;
        int i5 = this.b;
        int i6 = od8Var.b;
        System.arraycopy(objArr2, 0, objArr3, i5 + i5, i6 + i6);
        this.b += od8Var.b;
    }

    public final void d(int i) {
        Object[] objArr = new Object[i];
        int i2 = this.b;
        if (i2 != 0) {
            System.arraycopy(this.a, 0, objArr, 0, i2 + i2);
        }
        this.a = objArr;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i = 0; i < this.b; i++) {
            if (i != 0) {
                sb.append(',');
            }
            int i2 = i + i;
            byte[] bArr = (byte[]) this.a[i2];
            Charset charset = StandardCharsets.US_ASCII;
            String str = new String(bArr, charset);
            sb.append(str);
            sb.append('=');
            boolean zEndsWith = str.endsWith("-bin");
            Object[] objArr = this.a;
            if (zEndsWith) {
                Object obj = objArr[i2 + 1];
                byte[] bArrA = obj instanceof byte[] ? (byte[]) obj : ((ld8) obj).a();
                int length = bArrA.length;
                wy8 wy8Var = e;
                wy8Var.getClass();
                c89.q(0, length, bArrA.length);
                ry8 ry8Var = wy8Var.a;
                int i3 = ry8Var.f;
                RoundingMode roundingMode = RoundingMode.CEILING;
                StringBuilder sb2 = new StringBuilder(ry8Var.e * u89.c(length, i3));
                try {
                    wy8Var.a(sb2, bArrA, length);
                    sb.append(sb2.toString());
                } catch (IOException e2) {
                    throw new AssertionError(e2);
                }
            } else {
                Object obj2 = objArr[i2 + 1];
                sb.append(new String(obj2 instanceof byte[] ? (byte[]) obj2 : ((ld8) obj2).a(), charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
