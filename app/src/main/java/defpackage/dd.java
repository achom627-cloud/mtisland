package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dd implements ViewTranslationCallback {
    public static final dd a = new dd();

    @Override // android.view.translation.ViewTranslationCallback
    public final boolean onClearTranslation(View view) {
        x83 x83Var;
        view.getClass();
        md contentCaptureManager$ui = ((uc) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.Z = jd.U;
        jx3 jx3VarC = contentCaptureManager$ui.c();
        Object[] objArr = jx3VarC.c;
        long[] jArr = jx3VarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        hy4 hy4Var = ((uk6) objArr[(i << 3) + i3]).a.d.U;
                        Object objG = hy4Var.g(wk6.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = hy4Var.g(mk6.n);
                            l1 l1Var = (l1) (objG2 != null ? objG2 : null);
                            if (l1Var != null && (x83Var = (x83) l1Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    @Override // android.view.translation.ViewTranslationCallback
    public final boolean onHideTranslation(View view) {
        z83 z83Var;
        view.getClass();
        md contentCaptureManager$ui = ((uc) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.Z = jd.U;
        jx3 jx3VarC = contentCaptureManager$ui.c();
        Object[] objArr = jx3VarC.c;
        long[] jArr = jx3VarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        hy4 hy4Var = ((uk6) objArr[(i << 3) + i3]).a.d.U;
                        Object objG = hy4Var.g(wk6.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (oz3.d(objG, Boolean.TRUE)) {
                            Object objG2 = hy4Var.g(mk6.m);
                            l1 l1Var = (l1) (objG2 != null ? objG2 : null);
                            if (l1Var != null && (z83Var = (z83) l1Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    @Override // android.view.translation.ViewTranslationCallback
    public final boolean onShowTranslation(View view) {
        z83 z83Var;
        view.getClass();
        md contentCaptureManager$ui = ((uc) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.Z = jd.V;
        jx3 jx3VarC = contentCaptureManager$ui.c();
        Object[] objArr = jx3VarC.c;
        long[] jArr = jx3VarC.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        hy4 hy4Var = ((uk6) objArr[(i << 3) + i3]).a.d.U;
                        Object objG = hy4Var.g(wk6.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (oz3.d(objG, Boolean.FALSE)) {
                            Object objG2 = hy4Var.g(mk6.m);
                            l1 l1Var = (l1) (objG2 != null ? objG2 : null);
                            if (l1Var != null && (z83Var = (z83) l1Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
