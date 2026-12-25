package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e07 implements u82 {
    public final el6 a;

    public e07(el6 el6Var) {
        this.a = el6Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    @Override // defpackage.u82
    public final h40 a(lx6 lx6Var, sd5 sd5Var) {
        ImageDecoder.Source sourceCreateSource;
        aj5 aj5VarP;
        Bitmap.Config configA = ft3.a(sd5Var);
        Context context = sd5Var.a;
        if (configA == Bitmap.Config.ARGB_8888 || configA == Bitmap.Config.HARDWARE) {
            ht3 ht3Var = lx6Var.a;
            if (ht3Var.getFileSystem() != tz2.U || (aj5VarP = ht3Var.P()) == null) {
                h5a h5aVarS = ht3Var.S();
                if (h5aVarS instanceof lt) {
                    sourceCreateSource = ImageDecoder.createSource(context.getAssets(), ((lt) h5aVarS).a);
                } else if (h5aVarS instanceof ko1) {
                    try {
                        final AssetFileDescriptor assetFileDescriptor = ((ko1) h5aVarS).a;
                        Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                        sourceCreateSource = ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: h07
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return assetFileDescriptor;
                            }
                        });
                    } catch (ErrnoException unused) {
                        sourceCreateSource = null;
                    }
                } else if (h5aVarS instanceof q56) {
                    q56 q56Var = (q56) h5aVarS;
                    if (q56Var.a.equals(context.getPackageName())) {
                        sourceCreateSource = ImageDecoder.createSource(context.getResources(), q56Var.b);
                    } else if (h5aVarS instanceof ua0) {
                        sourceCreateSource = ImageDecoder.createSource(((ua0) h5aVarS).a);
                    } else {
                        sourceCreateSource = null;
                    }
                } else if (h5aVarS instanceof ua0) {
                    sourceCreateSource = ImageDecoder.createSource(((ua0) h5aVarS).a);
                } else {
                    sourceCreateSource = null;
                }
            } else {
                sourceCreateSource = ImageDecoder.createSource(aj5VarP.toFile());
            }
            if (sourceCreateSource != null) {
                return new h40(sourceCreateSource, lx6Var.a, sd5Var, this.a);
            }
        }
        return null;
    }
}
