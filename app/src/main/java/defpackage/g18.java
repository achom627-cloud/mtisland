package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.compat.quirk.ZslDisablerQuirk;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g18 implements f18 {
    public final vi0 a;
    public final g77 b = new g77(new gc7(12, this));
    public final uu4 c = new uu4(new b66(25));
    public boolean d;
    public final boolean e;
    public a16 f;
    public tt3 g;

    public g18(bj0 bj0Var) {
        this.a = bj0Var.b;
        this.e = xc2.a().b(ZslDisablerQuirk.class) != null;
    }

    @Override // defpackage.f18
    public final void a() throws Exception {
        g();
    }

    @Override // defpackage.f18
    public final void b(fm6 fm6Var) throws Exception {
        p01 p01Var = fm6Var.b;
        g();
        if (this.d) {
            p01Var.c = 1;
            return;
        }
        if (this.e) {
            p01Var.c = 1;
            return;
        }
        vi0.f.getClass();
        vi0 vi0Var = this.a;
        vi0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key.getClass();
        int[] iArr = (int[]) ((if0) vi0Var).c(key);
        if (iArr == null) {
            iArr = ui0.b;
        }
        if (!bt.e(iArr, 4)) {
            if (cba.f("CXCP", 4)) {
                Log.i("CXCP", "ZslControlImpl: Private reprocessing isn't supported");
            }
            p01Var.c = 1;
            return;
        }
        g77 g77Var = this.b;
        Size[] inputSizes = ((StreamConfigurationMap) g77Var.getValue()).getInputSizes(34);
        inputSizes.getClass();
        Iterator it = bt.I(inputSizes).iterator();
        if (!it.hasNext()) {
            e83.b();
            return;
        }
        Object next = it.next();
        if (it.hasNext()) {
            Size size = (Size) next;
            size.getClass();
            int height = size.getHeight() * size.getWidth();
            do {
                Object next2 = it.next();
                Size size2 = (Size) next2;
                size2.getClass();
                int height2 = size2.getHeight() * size2.getWidth();
                if (height < height2) {
                    next = next2;
                    height = height2;
                }
            } while (it.hasNext());
        }
        Size size3 = (Size) next;
        if (size3 == null) {
            if (cba.f("CXCP", 5)) {
                Log.w("CXCP", "ZslControlImpl: Unable to find a supported size for ZSL");
                return;
            }
            return;
        }
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "ZslControlImpl: Selected ZSL size: " + size3);
        }
        int[] validOutputFormatsForInput = ((StreamConfigurationMap) g77Var.getValue()).getValidOutputFormatsForInput(34);
        validOutputFormatsForInput.getClass();
        if (!bt.e(validOutputFormatsForInput, 256)) {
            if (cba.f("CXCP", 5)) {
                Log.w("CXCP", "ZslControlImpl: JPEG isn't valid output for ZSL format");
                return;
            }
            return;
        }
        gr4 gr4Var = new gr4(size3.getWidth(), size3.getHeight(), 34, 9);
        rg0 rg0Var = gr4Var.V;
        rg0Var.getClass();
        a16 a16Var = new a16(gr4Var);
        gr4Var.k(new tq1(16, this), faa.f());
        Surface surface = a16Var.getSurface();
        if (surface == null) {
            ev2.r("Required value was null.");
            return;
        }
        tt3 tt3Var = new tt3(surface, new Size(a16Var.c(), a16Var.b()), 34);
        d89.g(tt3Var.e).a(new w01(a16Var, 3), faa.g());
        fm6Var.b(tt3Var, ul2.d, -1);
        p01Var.d(rg0Var);
        ArrayList arrayList = fm6Var.e;
        if (!arrayList.contains(rg0Var)) {
            arrayList.add(rg0Var);
        }
        fm6Var.g = new InputConfiguration(a16Var.c(), a16Var.b(), a16Var.g());
        this.f = a16Var;
        this.g = tt3Var;
    }

    @Override // defpackage.f18
    public final boolean d(db2 db2Var, jm6 jm6Var) {
        Size size = db2Var.h;
        jm6Var.getClass();
        InputConfiguration inputConfiguration = jm6Var.i;
        return inputConfiguration != null && db2Var.i == inputConfiguration.getFormat() && size.getWidth() == inputConfiguration.getWidth() && size.getHeight() == inputConfiguration.getHeight();
    }

    @Override // defpackage.f18
    public final void e(boolean z) throws Exception {
        if (this.d != z && z) {
            f();
        }
        this.d = z;
    }

    public final void f() throws Exception {
        boolean zIsEmpty;
        uu4 uu4Var = this.c;
        while (true) {
            synchronized (uu4Var.W) {
                zIsEmpty = ((ArrayDeque) uu4Var.V).isEmpty();
            }
            if (zIsEmpty) {
                return;
            } else {
                ((us3) uu4Var.y()).close();
            }
        }
    }

    public final void g() throws Exception {
        tt3 tt3Var = this.g;
        if (tt3Var != null) {
            a16 a16Var = this.f;
            if (a16Var != null) {
                d89.g(tt3Var.e).a(new w01(a16Var, 4), faa.g());
                a16Var.j();
                this.f = null;
            }
            tt3Var.a();
            this.g = null;
        }
        f();
    }

    @Override // defpackage.f18
    public final void c(boolean z) {
    }
}
