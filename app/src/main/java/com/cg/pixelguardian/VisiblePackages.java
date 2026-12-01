package com.cg.pixelguardian;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.List;

/**
 * Android 11+ returns only packages visible to this app under the platform's
 * package visibility rules. Callers must never interpret an empty or unchanged
 * inventory as proof that the device is safe or that all apps were examined.
 * The manifest deliberately does not request QUERY_ALL_PACKAGES.
 */
final class VisiblePackages {
    private VisiblePackages() {}

    @SuppressLint("QueryPermissionsNeeded")
    static List<PackageInfo> list(Context context, int flags) {
        return context.getPackageManager().getInstalledPackages(flags);
    }
}
