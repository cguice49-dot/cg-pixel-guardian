package com.cg.pixelguardian;

/** Pure diagnostic classification; no permissions, networking or device mutations. */
public final class RecoveryAdvisor {
 private RecoveryAdvisor() {}
 public static String advice(boolean auditRecent, boolean checkpointPresent,
                             boolean notificationsAllowed, boolean storageHealthy) {
  StringBuilder report = new StringBuilder("Guardian recovery guidance (advisory only)\n");
  if (!auditRecent) report.append("REVIEW — Audit is missing or older than six hours. Run a Guardian audit.\n");
  if (!checkpointPresent) report.append("REVIEW — FutureTrace baseline missing. Create a checkpoint before comparing changes.\n");
  if (!notificationsAllowed) report.append("REVIEW — Notifications unavailable. Review Android notification settings; do not change them automatically.\n");
  if (!storageHealthy) report.append("REVIEW — Less than 10 MiB free. Review Android storage settings.\n");
  if (auditRecent && checkpointPresent && notificationsAllowed && storageHealthy)
   report.append("PASS — Checked prerequisites are present. This does not prove the app or device is secure.\n");
  report.append("No automatic permission changes, app installs, data deletion or malware removal performed.");
  return report.toString();
 }
}