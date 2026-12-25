package defpackage;

import java.io.Serializable;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uu8 {
    public final /* synthetic */ int a;
    public final String b;
    public volatile Logger c;
    public final Serializable d;

    public uu8(int i, Class cls) {
        this.a = i;
        switch (i) {
            case 1:
                this.d = new de0();
                this.b = cls.getName();
                break;
            default:
                this.d = new de0();
                this.b = cls.getName();
                break;
        }
    }

    public final Logger a() {
        Logger logger;
        switch (this.a) {
            case 0:
                Logger logger2 = this.c;
                if (logger2 != null) {
                    return logger2;
                }
                synchronized (((de0) this.d)) {
                    try {
                        logger = this.c;
                        if (logger == null) {
                            logger = Logger.getLogger(this.b);
                            this.c = logger;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return logger;
            default:
                Logger logger3 = this.c;
                if (logger3 == null) {
                    synchronized (((de0) this.d)) {
                        try {
                            Logger logger4 = this.c;
                            if (logger4 != null) {
                                logger3 = logger4;
                            } else {
                                this.c = Logger.getLogger(this.b);
                                logger3 = this.c;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    break;
                }
                return logger3;
        }
    }
}
