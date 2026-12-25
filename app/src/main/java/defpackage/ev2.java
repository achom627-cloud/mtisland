package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.io.FileNotFoundException;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ev2 implements ys5, xl0, ws3, pg2 {
    public static final ev2 V = new ev2(0);
    public final /* synthetic */ int U;

    public /* synthetic */ ev2(ic1 ic1Var) {
        this.U = 13;
    }

    public static /* synthetic */ void b() {
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e(int i, int i2, String str) {
        throw new IllegalArgumentException((str + i + ((char) i2)).toString());
    }

    public static /* synthetic */ void f(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void g(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void h(Object obj, Object obj2) {
        throw new w37("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void j(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void l(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static /* synthetic */ void m() {
        throw new ii1();
    }

    public static /* synthetic */ void n(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void o(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void p(String str, Object obj, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void q() {
        throw new ii1();
    }

    public static /* synthetic */ void r(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void s(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    @Override // defpackage.pg2
    public double a(double d) {
        switch (this.U) {
            case 14:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 15:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 16:
                float[] fArr = kg1.a;
                return kg1.b(kg1.c, d);
            case 17:
                float[] fArr2 = kg1.a;
                return kg1.a(kg1.c, d);
            case 18:
                float[] fArr3 = kg1.a;
                return kg1.d(kg1.d, d);
            default:
                float[] fArr4 = kg1.a;
                return kg1.c(kg1.d, d);
        }
    }

    @Override // defpackage.ys5
    public void c(t57 t57Var) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(t57Var.b.getWidth(), t57Var.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        t57Var.a(surface, faa.c(), new zk0(0, surface, surfaceTexture));
    }

    @Override // defpackage.ws3
    public void d(xs3 xs3Var) throws Exception {
        try {
            us3 us3VarF = xs3Var.f();
            StringBuilder sb = new StringBuilder("OnImageAvailableListener: mCurrentRequest ID = null, image.isNull = ");
            sb.append(us3VarF == null);
            cba.b("CaptureNode", sb.toString());
            if (us3VarF != null) {
                saa.a();
                cba.g("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + us3VarF);
                us3VarF.close();
            }
        } catch (IllegalStateException unused) {
        }
    }

    public /* synthetic */ ev2(int i) {
        this.U = i;
    }

    @Override // defpackage.xl0
    public void cancel() {
    }
}
