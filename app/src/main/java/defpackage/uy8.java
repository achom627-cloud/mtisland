package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uy8 implements x85 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final dz2 g = new dz2("key", uq1.p(zi8.g(py8.class, new ay8(1))));
    public static final dz2 h = new dz2("value", uq1.p(zi8.g(py8.class, new ay8(2))));
    public static final na8 i = new na8(4);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final w85 d;
    public final bx5 e = new bx5(this, 2);

    public uy8(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, w85 w85Var) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
        this.d = w85Var;
    }

    public static int f(dz2 dz2Var) {
        py8 py8Var = (py8) dz2Var.b(py8.class);
        if (py8Var != null) {
            return py8Var.zza();
        }
        throw new bs2("Field has no @Protobuf config");
    }

    @Override // defpackage.x85
    public final x85 a(dz2 dz2Var, Object obj) {
        b(dz2Var, obj, true);
        return this;
    }

    public final void b(dz2 dz2Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            h((f(dz2Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            h(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                b(dz2Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                g(i, dz2Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z && dDoubleValue == 0.0d) {
                return;
            }
            h((f(dz2Var) << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            h((f(dz2Var) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            e(dz2Var, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            c(dz2Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            h((f(dz2Var) << 3) | 2);
            h(bArr.length);
            this.a.write(bArr);
            return;
        }
        w85 w85Var = (w85) this.b.get(obj.getClass());
        if (w85Var != null) {
            g(w85Var, dz2Var, obj, z);
            return;
        }
        fr7 fr7Var = (fr7) this.c.get(obj.getClass());
        if (fr7Var != null) {
            bx5 bx5Var = this.e;
            bx5Var.b = false;
            bx5Var.d = dz2Var;
            bx5Var.c = z;
            fr7Var.a(obj, bx5Var);
            return;
        }
        if (obj instanceof ky8) {
            c(dz2Var, ((ky8) obj).zza(), true);
        } else if (obj instanceof Enum) {
            c(dz2Var, ((Enum) obj).ordinal(), true);
        } else {
            g(this.d, dz2Var, obj, z);
        }
    }

    public final void c(dz2 dz2Var, int i2, boolean z) {
        if (z && i2 == 0) {
            return;
        }
        py8 py8Var = (py8) dz2Var.b(py8.class);
        if (py8Var == null) {
            throw new bs2("Field has no @Protobuf config");
        }
        int iOrdinal = py8Var.zzb().ordinal();
        if (iOrdinal == 0) {
            h(py8Var.zza() << 3);
            h(i2);
        } else if (iOrdinal == 1) {
            h(py8Var.zza() << 3);
            h((i2 + i2) ^ (i2 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            h((py8Var.zza() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i2).array());
        }
    }

    @Override // defpackage.x85
    public final /* synthetic */ x85 d(dz2 dz2Var, long j) throws IOException {
        e(dz2Var, j, true);
        return this;
    }

    public final void e(dz2 dz2Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        py8 py8Var = (py8) dz2Var.b(py8.class);
        if (py8Var == null) {
            throw new bs2("Field has no @Protobuf config");
        }
        int iOrdinal = py8Var.zzb().ordinal();
        if (iOrdinal == 0) {
            h(py8Var.zza() << 3);
            i(j);
        } else if (iOrdinal == 1) {
            h(py8Var.zza() << 3);
            i((j >> 63) ^ (j + j));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            h((py8Var.zza() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void g(w85 w85Var, dz2 dz2Var, Object obj, boolean z) throws IOException {
        kb4 kb4Var = new kb4(2);
        kb4Var.V = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = kb4Var;
            try {
                w85Var.a(obj, this);
                this.a = outputStream;
                long j = kb4Var.V;
                kb4Var.close();
                if (z && j == 0) {
                    return;
                }
                h((f(dz2Var) << 3) | 2);
                i(j);
                w85Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                kb4Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void h(int i2) throws IOException {
        while (true) {
            long j = i2 & (-128);
            int i3 = i2 & 127;
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i3);
                return;
            } else {
                outputStream.write(i3 | 128);
                i2 >>>= 7;
            }
        }
    }

    public final void i(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            int i2 = ((int) j) & 127;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(i2);
                return;
            } else {
                outputStream.write(i2 | 128);
                j >>>= 7;
            }
        }
    }
}
